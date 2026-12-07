package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Dk
public class Dk implements Bp {

    private p_ m; // La/p_;
    private static int j; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public Dk(p_ arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef381017c0  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture p() {
            long v6;
            long v13;
            long v18;
            long v22;
            long v38;
            long v40;
            long v41;
            long v43;
            long v46;
            long v49;
            long v57;
            long v60;
            long v64;
            long v70;
            long v71;
            long v73;
            long v76;
            long v77;
            long v78;
            long v79;
            long v83;

        v6 = new yH();
        if (v6 != 0) {
            if (v6 == 0) {
                // goto LABEL_27;
            }
            super.<init>();
            if (self.m == 0) {
                // label LABEL_27:
                return null;
            }
            v79 = self.m.K(1, v6);
            if (((int)(NativeSupport.raw(85280, v78))) == 0) {
                v18 = Object.lookup();
                v22 = new Class[1];
                v22[0] = Object.class;
                v83 = MethodType.methodType();
                v77 = new Class[1];
                v38 = env;
                NativeSupport.raw(a1, v77, 0);
                v71 = (int)(((int)(v77 >>> 32)) >>> 32);
                v40 = MethodType.methodType();
                v71 = 6;
                v41 = MethodHandleNatives.linkMethodHandleConstant();
                v43 = new Class[1];
                v43[0] = O5.class;
                v77 = MethodType.methodType();
                return null;
                v46 = new Class[6];
                v49 = env;
                NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
                v46[1] = String.class;
                v46[2] = MethodType.class;
                v46[3] = MethodType.class;
                v46[4] = MethodHandle.class;
                v46[5] = MethodType.class;
                v57 = MethodType.methodType();
                return null;
                v76 = v18.findStatic();
                return null;
                v73 = new Class[0];
                v60 = MethodType.methodType();
                v64 = new Object[6];
                v64[0] = v18;
                v64[1] = "apply";
                v64[2] = v60;
                v64[3] = v83;
                v64[4] = v41;
                v64[5] = v77;
                v78 = InternalUtil.invokeMethodHandle();
                v78 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v78);
                v78 = sub_46EF4360ED20(a1, 85280, v70);
            }
            new Object[0];
            v13 = InternalUtil.invokeSpread();
            if (v79 != 0) {
                v79 = v79.thenApply(v13);
                return null;
            }
            // goto LABEL_27;
        }
    }

    // native EA: 0x46ef38102680  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture T() {
            long v7;
            long v11;
            long v15;
            long v19;
            long v23;
            long v28;
            long v32;
            long v37;
            long v49;
            long v50;
            long v53;
            long v55;
            long v56;
            long v58;
            long v63;
            long v66;
            long v73;
            long v79;
            long v82;
            long v86;
            long v92;
            long v93;
            long v100;
            long v102;
            long v103;
            long v104;
            long v105;

        v7 = Dk.a ^ 0x273E3F04CE88;
        v105 = Dk.a ^ 0x273E3F04CE88;
        v105 = 2;
        v11 = new yH();
        if (v11 != 0) {
            if (v11 == 0) {
                // goto LABEL_33;
            }
            super.<init>();
            if (self.m == 0) {
                // label LABEL_33:
                return null;
            }
            v104 = self.m.K(v105);
            if (((int)(NativeSupport.raw(85243, v102))) == 0) {
                v28 = Object.lookup();
                v32 = new Class[1];
                v32[0] = Object.class;
                v37 = MethodType.methodType();
                v100 = new Class[2];
                v49 = env;
                v50 = NativeSupport.raw(a1, Long.class);
                v100[0] = v50;
                v53 = env;
                NativeSupport.raw(a1, v100, 1);
                v93 = (int)(((int)(v100 >>> 32)) >>> 32);
                v55 = MethodType.methodType();
                return null;
                v93 = 6;
                v56 = MethodHandleNatives.linkMethodHandleConstant();
                v58 = new Class[1];
                v58[0] = O5.class;
                v103 = MethodType.methodType();
                v63 = new Class[6];
                v66 = env;
                NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
                v63[1] = String.class;
                v63[2] = MethodType.class;
                v63[3] = MethodType.class;
                v63[4] = MethodHandle.class;
                v63[5] = MethodType.class;
                v73 = MethodType.methodType();
                v28.findStatic();
                return null;
                v79 = new Class[1];
                v79[0] = Long.TYPE;
                v82 = MethodType.methodType();
                v86 = new Object[6];
                v86[0] = v28;
                v86[1] = "apply";
                v86[2] = v82;
                v86[3] = v37;
                v86[4] = v56;
                v86[5] = v103;
                v102 = InternalUtil.invokeMethodHandle();
                v102 = InternalUtil.spreadOf();
                v92 = NewGlobalRef(v102);
                v102 = sub_46EF4360ED20(a1, 85243, v92);
            }
            v15 = new Object[1];
            v19 = Long.valueOf();
            v15[0] = v19;
            v23 = InternalUtil.invokeSpread();
            if (v104 != 0) {
                v104 = v104.thenApply(v23);
                return null;
            }
            // goto LABEL_33;
        }
    }

    // native EA: 0x46ef38103720  ((La/_v;[I[I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture W(_v arg0, int[] arg1, int[] arg2) {
        Object[] stack = new Object[256];
            long v12;
            long v22;
            long v23;
            long v27;
            long v31;
            long v35;
            long v39;
            long v47;
            long v51;
            long v56;
            long v68;
            long v69;
            long v72;
            long v74;
            long v75;
            long v77;
            long v82;
            long v85;
            long v92;
            long v98;
            long v101;
            long v105;
            long v111;
            long v112;
            long v119;
            long v121;
            long v123;
            long v124;

        v12 = Dk.a ^ 0x273E3F04CE88;
        Dk.a = arg0;
        if ((Objects.requireNonNull(Dk.a, stack[1]) instanceof _v) == 0) {
            // goto LABEL_44;
        }
        v121 = 2;
        if (arg2 == 0) {
            // goto LABEL_43;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_43;
        }
        arg1[0] = /*value unresolved*/ null;
        v22 = Objects.requireNonNull(Dk.a, stack[1]);
        v23 = Objects.requireNonNull(Dk.a, stack[1]);
        if ((Objects.requireNonNull(Dk.a, stack[1])) == 0) {
            // goto LABEL_43;
        }
        v23[0] = /*value unresolved*/ null;
        v27 = Rh.X(Objects.requireNonNull(Dk.a, stack[1]));
        if (self.m == 0) {
            // label LABEL_43:
            // label LABEL_44:
            return null;
        }
        if (((int)(NativeSupport.raw(85244, v123))) == 0) {
            v47 = Object.lookup();
            v51 = new Class[1];
            v51[0] = Object.class;
            v56 = MethodType.methodType();
            v119 = new Class[2];
            v68 = env;
            v69 = NativeSupport.raw(a1, Long.class);
            v119[0] = v69;
            v72 = env;
            NativeSupport.raw(a1, v119, 1);
            v112 = (int)(((int)(v119 >>> 32)) >>> 32);
            v74 = MethodType.methodType();
            return null;
            v112 = 6;
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v77 = new Class[1];
            v77[0] = O5.class;
            v124 = MethodType.methodType();
            v82 = new Class[6];
            v85 = env;
            NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v82[3] = MethodType.class;
            v82[4] = MethodHandle.class;
            v82[5] = MethodType.class;
            v92 = MethodType.methodType();
            v47.findStatic();
            return null;
            v98 = new Class[1];
            v98[0] = Long.TYPE;
            v101 = MethodType.methodType();
            v105 = new Object[6];
            v105[0] = v47;
            v105[1] = "apply";
            v105[2] = v101;
            v105[3] = v56;
            v105[4] = v75;
            v105[5] = v124;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 85244, v111);
        }
        v31 = new Object[1];
        v35 = Long.valueOf();
        v31[0] = v35;
        v39 = InternalUtil.invokeSpread();
        if ((self.m.K(3, v27)) != 0) {
            return null;
        }
        // goto LABEL_43;
    }

    // native EA: 0x46ef38104be0  ((La/_v;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture k(_v arg0) {
        Object[] stack = new Object[256];
            long v9;
            long v15;
            long v16;
            long v20;
            long v24;
            long v28;
            long v32;
            long v40;
            long v44;
            long v49;
            long v61;
            long v62;
            long v65;
            long v67;
            long v68;
            long v70;
            long v75;
            long v78;
            long v85;
            long v91;
            long v94;
            long v98;
            long v104;
            long v105;
            long v112;
            long v114;
            long v116;
            long v117;

        v9 = Dk.a ^ 0x273E3F04CE88;
        Dk.a = arg0;
        if ((Objects.requireNonNull(Dk.a, stack[1]) instanceof _v) == 0) {
            // goto LABEL_39;
        }
        v15 = Objects.requireNonNull(Dk.a, stack[1]);
        v16 = Objects.requireNonNull(Dk.a, stack[1]);
        v116 = 0;
        if ((Objects.requireNonNull(Dk.a, stack[1])) == 0) {
            // goto LABEL_41;
        }
        v16[0] = /*value unresolved*/ null;
        v20 = Rh.d(Objects.requireNonNull(Dk.a, stack[1]));
        if (self == 0) {
        }
        if (self.m == 0) {
            // label LABEL_41:
            // label LABEL_39:
            return null;
        }
        if (((int)(NativeSupport.raw(85245, v114))) == 0) {
            v40 = Object.lookup();
            v44 = new Class[1];
            v44[0] = Object.class;
            v49 = MethodType.methodType();
            v112 = new Class[2];
            v61 = env;
            v62 = NativeSupport.raw(a1, Long.class);
            v112[0] = v62;
            v65 = env;
            NativeSupport.raw(a1, v112, 1);
            v105 = (int)(((int)(v112 >>> 32)) >>> 32);
            v67 = MethodType.methodType();
            return null;
            v105 = 6;
            v68 = MethodHandleNatives.linkMethodHandleConstant();
            v70 = new Class[1];
            v70[0] = O5.class;
            v117 = MethodType.methodType();
            v75 = new Class[6];
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v75[3] = MethodType.class;
            v75[4] = MethodHandle.class;
            v75[5] = MethodType.class;
            v85 = MethodType.methodType();
            v40.findStatic();
            return null;
            v91 = new Class[1];
            v91[0] = Long.TYPE;
            v94 = MethodType.methodType();
            v98 = new Object[6];
            v98[0] = v40;
            v98[1] = "apply";
            v98[2] = v94;
            v98[3] = v49;
            v98[4] = v68;
            v98[5] = v117;
            v114 = InternalUtil.invokeMethodHandle();
            v114 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(a1, 85245, v104);
        }
        v24 = new Object[1];
        v28 = Long.valueOf();
        v24[0] = v28;
        v32 = InternalUtil.invokeSpread();
        if ((self.m.K(4, v20)) != 0) {
            return null;
        }
        // goto LABEL_41;
    }

    // native EA: 0x46ef38105e40  ((Ljava/util/List;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture g(List arg0) {
            long v10;
            long v16;
            long v24;
            long v28;
            long v32;
            long v37;
            long v41;
            long v56;
            long v57;
            long v60;
            long v62;
            long v63;
            long v65;
            long v68;
            long v76;
            long v82;
            long v85;
            long v88;
            long v94;
            long v95;
            long v99;
            long v101;
            long v102;
            long v103;
            long v104;
            long v106;

        v10 = Dk.a ^ 0x6B16EE5882E5;
        v104 = Dk.a ^ 0x6B16EE5882E5;
        v104 = 5;
        v16 = Long.valueOf(v10);
        v10[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_39;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self.m == 0) {
            // label LABEL_39:
            return null;
        }
        v103 = self.m.K(v104);
        v104 = Dk.a ^ 0x119B2EAE476D;
        if (((int)(NativeSupport.raw(85246, v102))) == 0) {
            v37 = Object.lookup();
            v41 = new Class[1];
            v41[0] = Object.class;
            v106 = MethodType.methodType();
            v101 = new Class[2];
            v56 = env;
            v57 = NativeSupport.raw(a1, Long.class);
            v101[0] = v57;
            v60 = env;
            NativeSupport.raw(a1, v101, 1);
            v95 = (int)(((int)(v101 >>> 32)) >>> 32);
            v62 = MethodType.methodType();
            return null;
            v99 = &aBxes[3];
            v95 = 6;
            v63 = MethodHandleNatives.linkMethodHandleConstant();
            v65 = new Class[1];
            v65[0] = O5.class;
            v101 = MethodType.methodType();
            return null;
            v68 = new Class[6];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v68[3] = MethodType.class;
            v68[4] = MethodHandle.class;
            v68[5] = MethodType.class;
            v76 = MethodType.methodType();
            return null;
            v37.findStatic();
            return null;
            v82 = new Class[1];
            v82[0] = Long.TYPE;
            v85 = MethodType.methodType();
            v88 = new Object[6];
            v88[0] = v37;
            v88[1] = "apply";
            v88[2] = v85;
            v88[3] = v106;
            v88[4] = v63;
            v88[5] = v101;
            v102 = InternalUtil.invokeMethodHandle();
            v102 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(a1, 85246, v94);
        }
        v24 = new Object[1];
        v28 = Long.valueOf();
        v24[0] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v103 != 0) {
            v103 = v103.thenApply(v32);
            return null;
        }
        // goto LABEL_39;
    }

    // native EA: 0x46ef38107080  ((Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture a(String arg0, UUID arg1, String arg2) {
            long v23;
            long v24;
            long v25;
            long v31;
            long v34;
            long v38;
            long v42;
            long v46;
            long v53;
            long v61;
            long v63;
            long v70;
            long v79;
            long v86;
            long v88;
            long v94;
            long v96;
            long v100;
            long v116;
            long v118;
            long v120;
            long v123;
            long v131;
            long v135;
            long v140;
            long v144;
            long v146;
            long v148;
            long v152;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;

        if ((Objects.requireNonNull(arg1, 0) instanceof UUID) == 0) {
            // goto LABEL_58;
        }
        return null;
        v154 = 3;
        if (arg2 == 0) {
            // goto LABEL_60;
        }
        arg2[0] = /*value unresolved*/ null;
        v23 = Long.valueOf(Dk.a ^ 0x6EF123B9D8B0);
        // [invalid target] Dk.a ^ 0x6EF123B9D8B0[0] = /*value unresolved*/ null;
        v24 = Objects.requireNonNull(arg1, 0);
        v25 = Objects.requireNonNull(arg1, 0);
        if ((Objects.requireNonNull(arg1, 0)) == 0) {
            // goto LABEL_60;
        }
        v25[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_60;
        }
        arg0[0] = /*value unresolved*/ null;
        v31 = Rh.P(arg0);
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(85247, v152))) == 0) {
            v61 = Object.lookup();
            return null;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            return null;
            v61.findStatic();
            v79 = new Class[2];
            v79[0] = Integer.TYPE;
            v79[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v61;
            v88[1] = "c";
            v88[2] = v86;
            v152 = InternalUtil.invokeMethodHandle();
            v152 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(a1, 85247, v94);
        }
        v34 = new Object[2];
        v38 = Integer.valueOf();
        v34[0] = v38;
        v42 = Long.valueOf();
        v34[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (self.m == 0) {
            // label LABEL_60:
            // label LABEL_58:
            return null;
        }
        if (((int)(NativeSupport.raw(85248, v152))) == 0) {
            v96 = Object.lookup();
            v100 = new Class[1];
            v100[0] = Object.class;
            v158 = MethodType.methodType();
            v156 = new Class[1];
            v116 = env;
            NativeSupport.raw(a1, v156, 0);
            v146 = (int)(((int)(v156 >>> 32)) >>> 32);
            v118 = MethodType.methodType();
            v146 = 6;
            v157 = MethodHandleNatives.linkMethodHandleConstant();
            v120 = new Class[1];
            v120[0] = O5.class;
            v156 = MethodType.methodType();
            return null;
            v123 = new Class[6];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v123[3] = MethodType.class;
            v123[4] = MethodHandle.class;
            v123[5] = MethodType.class;
            v131 = MethodType.methodType();
            return null;
            v155 = v96.findStatic();
            return null;
            v148 = new Class[0];
            v135 = MethodType.methodType();
            v140 = new Object[6];
            v140[0] = v96;
            v140[1] = "apply";
            v140[2] = v135;
            v140[3] = v158;
            v140[4] = v157;
            v140[5] = v156;
            v152 = InternalUtil.invokeMethodHandle();
            v152 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(a1, 85248, v144);
        }
        new Object[0];
        v53 = InternalUtil.invokeSpread();
        if ((self.m.K(v46.intValue(), v31)) != 0) {
            return null;
        }
        // goto LABEL_60;
    }

    // native EA: 0x46ef38108c60  (()V)
    // lift confidence: low
    public void R() {
            long v11;
            long v15;
            long v19;
            long v23;
            long v27;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            Object[] v70 = new Object[2];
            long v71;
            long v72;
            long v73;
            long v74;

        v74 = Dk.a ^ 0x6FCDD5B5226F;
        v73 = Dk.a ^ 0x1760DD08E0E9A2AC;
        if (((int)(NativeSupport.raw(85249, stack))) == 0) {
            v33 = Object.lookup();
            return;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            return;
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = "c";
            v60[2] = v58;
            v66 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72 = v23.intValue();
        v27 = new yH();
        if (v27 != 0) {
            super.<init>();
            if (self.m != 0) {
                v71 = self.m.K(v72);
        }
        }
    }

    // native EA: 0x46ef381098a0  ((Ljava/util/function/Consumer;)V)
    // lift confidence: low
    public void T(Consumer arg0) {
            long v9;
            int v10;
            long v16;
            long v21;
            long v23;
            long v24;
            long v28;
            long v32;
            long v38;
            long v50;
            long v57;
            long v58;
            long v59;
            long v66;
            long v67;
            long v72;
            long v75;
            long v83;
            long v89;
            long v100;
            long v104;
            long v110;
            long v118;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            int v125;
            long v129;

        v9 = Dk.a ^ 0x6A75E30EA752;
        v10 = ((int)Dk.a) ^ 0xA752;
        v124 = ((int)Dk.a) ^ 0xA752;
        v122 = Objects.requireNonNull(arg0);
        v123 = 1;
        v124 = (int)(v9 >>> 32);
        v125 = WORD1(v9);
        if (((int)(NativeSupport.raw(85250, v118))) == 0) {
            v32 = Object.lookup();
            v38 = new Class[1];
            v38[0] = Object.class;
            v129 = MethodType.methodType();
            v50 = new Class[5];
            v50[0] = Integer.TYPE;
            v57 = env;
            v58 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v59 = env;
            NativeSupport.raw(a1, v50, 1, v58);
            v50[2] = Consumer.class;
            v50[3] = Integer.TYPE;
            v50[4] = O5.class;
            v66 = MethodType.methodType();
            v67 = MethodHandleNatives.linkMethodHandleConstant();
            v72 = new Class[1];
            v72[0] = O5.class;
            v121 = MethodType.methodType();
            return;
            v75 = new Class[6];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v75[3] = MethodType.class;
            v75[4] = MethodHandle.class;
            v75[5] = MethodType.class;
            v83 = MethodType.methodType();
            return;
            v120 = v32.findStatic();
            v89 = new Class[4];
            v89[0] = Integer.TYPE;
            v89[1] = Integer.TYPE;
            v89[0] = /*value unresolved*/ null;
            v89[3] = Integer.TYPE;
            v100 = MethodType.methodType();
            v104 = new Object[6];
            v104[0] = v32;
            v104[1] = "accept";
            v104[2] = v100;
            v104[3] = v129;
            v104[4] = v67;
            v104[5] = v121;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 85250, v110);
        }
        v16 = new Object[4];
        v21 = Integer.valueOf();
        v16[0] = v21;
        v23 = Integer.valueOf();
        v16[1] = v23;
        v16[2] = arg0;
        v24 = Integer.valueOf();
        v16[3] = v24;
        v28 = InternalUtil.invokeSpread();
        if (self.m != 0) {
            self.m.L(v123);
        }
    }

    // native EA: 0x46ef3810ab40  ((Ljava/util/function/Consumer;)V)
    // lift confidence: medium
    public void Q(Consumer arg0) {
            long v9;
            long v15;
            long v19;
            long v23;
            long v27;
            long v33;
            long v46;
            long v55;
            long v56;
            long v61;
            long v63;
            long v65;
            long v73;
            long v81;
            long v82;
            long v88;
            long v91;
            long v97;
            long v106;
            long v108;
            long v109;
            long v112;

        v9 = Dk.a ^ 0x75006F7A1C76;
        v108 = Objects.requireNonNull(arg0);
        v109 = 2;
        if (((int)(NativeSupport.raw(85251, v106))) == 0) {
            v27 = Object.lookup();
            v33 = new Class[1];
            v33[0] = Object.class;
            v112 = MethodType.methodType();
            v46 = new Class[3];
            v46[0] = Consumer.class;
            v46[1] = Long.TYPE;
            v46[2] = O5.class;
            v55 = MethodType.methodType();
            v56 = MethodHandleNatives.linkMethodHandleConstant();
            v61 = new Class[1];
            v61[0] = O5.class;
            v63 = MethodType.methodType();
            return;
            v65 = new Class[6];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v65[3] = MethodType.class;
            v65[4] = MethodHandle.class;
            v65[5] = MethodType.class;
            v73 = MethodType.methodType();
            return;
            v27.findStatic();
            v81 = new Class[2];
            v82 = env;
            NativeSupport.raw(a1, v81, 0, Consumer.class);
            v81[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v91 = new Object[6];
            v91[0] = v27;
            v91[1] = "accept";
            v91[2] = v88;
            v91[3] = v112;
            v91[4] = v56;
            v91[5] = v63;
            v106 = InternalUtil.invokeMethodHandle();
            v106 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(a1, 85251, v97);
        }
        v15 = new Object[2];
        v15[0] = arg0;
        v19 = Long.valueOf();
        v15[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (self.m != 0) {
            self.m.L(v109);
        }
    }

    // native EA: 0x46ef3810bc30  ((Ljava/util/function/Consumer;JLa/O5;)V)
    // lift confidence: low
    private static void lambda$onRosterChanged$0(Consumer arg0, long arg1, O5 arg2) {
            long v16;

        v16 = Long.valueOf((arg1 ^ Dk.a) ^ 0x3B64B3DF8C77);
        // [invalid target] (arg1 ^ Dk.a) ^ 0x3B64B3DF8C77[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // label LABEL_20:
            return;
        }
        arg2[0] = /*value unresolved*/ null;
        arg0.accept(Rh.f(arg2));
        return;
        // goto LABEL_20;
    }

    // native EA: 0x46ef3810c000  ((IILjava/util/function/Consumer;ILa/O5;)V)
    // lift confidence: low
    private static void lambda$onStateChanged$0(int arg0, int arg1, Consumer arg2, int arg3, O5 arg4) {
            long v18;

        v18 = Long.valueOf((((arg3 | (((long)arg0) << 32)) | ((int)(arg1 << 16))) ^ Dk.a) ^ 0x5D2A0BA71F4E);
        // [invalid target] (((arg3 | (((long)arg0) << 32)) | ((int)(arg1 << 16))) ^ Dk.a) ^ 0x5D2A0BA71F4E[0] = /*value unresolved*/ null;
        if (arg4 == 0) {
            // label LABEL_20:
            return;
        }
        arg4[0] = /*value unresolved*/ null;
        arg2.accept(Rh.D(arg4));
        return;
        // goto LABEL_20;
    }

    // native EA: 0x46ef3810c3f0  ((La/O5;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$syncLoadout$0(O5 arg0) {
        return null;
    }

    // native EA: 0x46ef3810c400  ((La/O5;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$refresh$0(O5 arg0) {
        return null;
    }

    public static void f(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3810c410  (()I)
    // lift confidence: high
    public static int b() {
            return Dk.j;
    }

    public static int s() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3810c4b0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2224;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Dk.c == 0) {
            // goto LABEL_206;
        }
        v158 = Dk.c.get(v9);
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
        if (Dk.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Dk.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Dk.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Dk.b, v40, 2);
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
        if (Dk.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Dk.d.get(v158);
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
            if (((int)(NativeSupport.raw(85252, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 85252, v119);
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
            if (((int)(NativeSupport.raw(85253, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 85253, v125);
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
                        if (((int)(NativeSupport.raw(85254, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6B0044002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 85254, v155);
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
            if (Dk.class == 0) {
                // goto LABEL_185;
            }
            if (Dk.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Dk.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Dk.class, Dk.d);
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
        if (Dk.c == 0) {
            // goto LABEL_206;
        }
        v158 = Dk.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3810e7c0  ((IJIIJ)I)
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

    // native EA: 0x46ef3810e890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Dk.a(v73);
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

    // native EA: 0x46ef3810f490  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Dk.class == 0) {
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
        if (((int)(NativeSupport.raw(85255, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 85255, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(85256, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 85256, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(85257, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 85257, v86);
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

    // native EA: 0x46ef38110700  ((JJ)I)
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
        if (Dk.class == 0) {
            // goto LABEL_138;
        }
        if (Dk.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Dk.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Dk.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Dk.f[0] != 0) {
            // goto LABEL_7;
        }
        if (Dk.class == 0) {
            // goto LABEL_138;
        }
        if (Dk.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Dk.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Dk.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Dk.e[0] != 0) && ((Dk.e[0] instanceof String) != 0)) {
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
                    v62 = ((-25) + ((v5 >> 35) & 0x7F)) + ((((-25) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Dk.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Dk.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Dk.e[0].toCharArray();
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
                        if (Dk.class == 0) {
                            break;
                        }
                        if (Dk.f == 0) {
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
                        if (Dk.f == 0) {
                            // goto LABEL_135;
                        }
                        Dk.f[(int)v6] = v50;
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

    // native EA: 0x46ef381115c0  (()V)
    // lift confidence: low
    private static void a() {
            long v24;
            long v26;
            long v28;
            long v30;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v41;
            long v42;
            long v43;
            long v44;
            long v45;
            Object[] v52 = new Object[3];
            Object[] v54 = new Object[4];
            Object[] v56 = new Object[4];
            Object[] v57 = new Object[8];

        if (((int)(NativeSupport.raw(85258, v45))) != 0) {
            if (Dk.e == 0) {
                // goto LABEL_38;
            }
        } else {
            __rdtsc();
            v24 = NativeSupport.newString(&0x39001E006A0036);
            v45 = v24.intern();
            v26 = NewGlobalRef(v45);
            v45 = sub_46EF4360ED20(env, 85258, v26);
            if (Dk.e == 0) {
                // goto LABEL_38;
            }
        }
        Dk.e[0] = v45;
        Dk.e[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(85259, v44))) != 0) {
            if (Dk.f == 0) {
                // goto LABEL_38;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v28 = NativeSupport.newString(stack);
            v44 = v28.intern();
            v30 = NewGlobalRef(v44);
            v44 = sub_46EF4360ED20(env, 85259, v30);
            if (Dk.f == 0) {
                // goto LABEL_38;
            }
        }
        Dk.f[1] = v44;
        Dk.e[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(85260, v43))) != 0) {
            if (Dk.f != 0) {
                // goto LABEL_27;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v31 = NativeSupport.newString(stack);
            v43 = v31.intern();
            v33 = NewGlobalRef(v43);
            v43 = sub_46EF4360ED20(env, 85260, v33);
            if (Dk.f != 0) {
                // label LABEL_27:
                Dk.f[2] = v43;
                if (((int)(NativeSupport.raw(85261, v42))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v34 = NativeSupport.newString(stack);
                    v42 = v34.intern();
                    v36 = NewGlobalRef(v42);
                    v42 = sub_46EF4360ED20(env, 85261, v36);
                }
                Dk.e[3] = v42;
                if (((int)(NativeSupport.raw(85262, v41))) != 0) {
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
                    v37 = NativeSupport.newString(stack);
                    v41 = v37.intern();
                    v39 = NewGlobalRef(v41);
                    v41 = sub_46EF4360ED20(env, 85262, v39);
                }
                Dk.e[4] = v41;
                return;
            }
        }
        // label LABEL_38:
    }

    // native EA: 0x46ef38112090  ((JJ)Ljava/lang/Class;)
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

        v53 = Dk.a(arg0);
        v54 = v53;
        if (Dk.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Dk.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Dk.e[0] == 0) || (v15 = Dk.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Dk.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Dk.class == 0) {
            // goto LABEL_41;
        }
        if (Dk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Dk.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Dk.class, Dk.f);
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
        if (Dk.class == 0) {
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
        if (Dk.class == 0) {
            // goto LABEL_41;
        }
        if (Dk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Dk.class, Dk.e);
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

    // native EA: 0x46ef38112870  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38112cf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Dk.class == 0) {
            // goto LABEL_4;
        }
        if (Dk.a == 0) {
            // goto LABEL_4;
        }
        v30 = Dk.a(arg0);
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
                if (Dk.class == 0) {
                    // goto LABEL_4;
                }
                if (Dk.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Dk.b(v30);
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

    // native EA: 0x46ef381130d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Dk.class == 0) {
            // goto LABEL_4;
        }
        if (Dk.a == 0) {
            // goto LABEL_4;
        }
        v150 = Dk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dk.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Dk.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Dk.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Dk.e[0] != 0) {
            v16 = Dk.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Dk.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Dk.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Dk.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Dk.f[0] != 0) {
                        v150 = Dk.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Dk.f[0] != 0) {
                            v150 = Dk.f[0].substring(v151);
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
                            if (Dk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Dk.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Dk.b(v150);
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
                            if (Dk.f[0] != 0) {
                                v150 = Dk.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Dk.f[0] != 0) {
                                    v150 = Dk.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Dk.f[0] != 0) {
                                        v150 = Dk.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Dk.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Dk.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Dk.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Dk.e == 0) {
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
                                                if (Dk.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Dk.e[(int)v151] = v124;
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
                                                        if (Dk.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Dk.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Dk.b(v150);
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
                                            if (Dk.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Dk.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(85263, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 85263, v94);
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
                                                if (((int)(NativeSupport.raw(85264, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 85264, v148);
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
                                            if (Dk.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Dk.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Dk.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Dk.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Dk.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Dk.b(&0xEBC29F0F3E01);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Dk.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Dk.class == 0) {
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
        v108 = Dk.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Dk.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Dk.e[0].getKey();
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

    // native EA: 0x46ef381150b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38115830  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Dk.class == 0) {
            // goto LABEL_4;
        }
        if (Dk.a == 0) {
            // goto LABEL_4;
        }
        v37 = Dk.a(arg0);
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
                if (Dk.class == 0) {
                    // goto LABEL_4;
                }
                if (Dk.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Dk.b(v37);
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

    // native EA: 0x46ef38115c90  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Dk.class == 0) {
            // goto LABEL_4;
        }
        if (Dk.a == 0) {
            // goto LABEL_4;
        }
        v315 = Dk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dk.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Dk.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Dk.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Dk.e[0] == 0) || (v16 = Dk.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Dk.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Dk.e[0] != 0) {
                v315 = Dk.e[0].getKey();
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
        if (Dk.class == 0) {
            // goto LABEL_4;
        }
        if (Dk.b == 0) {
            // goto LABEL_4;
        }
        v315 = Dk.b(v315);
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
                if (Dk.class == 0) {
                    // goto LABEL_4;
                }
                if (Dk.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Dk.b(v315);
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
        if (Dk.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Dk.a == 0) {
                // goto LABEL_4;
            }
            v315 = Dk.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(85265, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 85265, v105);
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
                v315 = Dk.b(&0xEBC29F0F3E01);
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
                            if (Dk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Dk.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Dk.b(v315);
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
                        if (Dk.e == 0) {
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
                        if (Dk.e == 0) {
                            // goto LABEL_289;
                        }
                        Dk.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(85266, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 85266, v172);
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
                        if (((int)(NativeSupport.raw(85267, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 85267, v197);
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
                        if (Dk.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Dk.e[0].getName();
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
                        if (Dk.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Dk.e[0].getName();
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
                                if (((int)(NativeSupport.raw(85268, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 85268, v223);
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
                        if (Dk.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Dk.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Dk.b(&0xEBC29F0F3E01);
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
            if (Dk.class == 0) {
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

    // native EA: 0x46ef381191b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 192)) > 0x34) || (, !(_bittest64(&0x10000000004001, (int)(v139 + 64))))) {
            if (((int)v139) != 69) {
                if (Dk.class == 0) {
                    // goto LABEL_19;
                }
                if (Dk.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Dk.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Dk.class, Dk.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Dk.e == 0) {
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
                v139 = NativeSupport.raw(a1, Dk.class, Dk.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Dk.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Dk.class, Dk.a, arg4);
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
                                    if (v139 == 211) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 163) {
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
        if (Dk.class == 0) {
            // goto LABEL_19;
        }
        if (Dk.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Dk.class, Dk.c, arg4);
        v20 = env;
        if (Dk.e == 0) {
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
        v139 = NativeSupport.raw(a1, Dk.class, Dk.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Dk.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Dk.class, Dk.a, arg4);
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
                            case 69:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 244:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 192:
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
        if (((int)(NativeSupport.raw(85269, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 85269, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(85270, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 85270, v111);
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
        if (((int)(NativeSupport.raw(85271, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 85271, v114);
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

    // native EA: 0x46ef3811afd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Dk.a(arg0);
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

    // native EA: 0x46ef3811b650  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Dk.class == 0) {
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
        if (Dk.class == 0) {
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
        if (((int)(NativeSupport.raw(85272, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 85272, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(85273, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 85273, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(85274, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 85274, v79);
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
            super.<init>(v86, Dk.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3811c800  (()V)
    // lift confidence: low
    private static void _0957bc84dd11c633b28969ce17541c52() {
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
            int v130;
            long v133;
            long v134;
            long v136;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            int v160;
            int v162;
            long v164;
            int v165;
            long v167;
            int v168;
            long v170;
            int v171;
            long v173;
            int v174;
            int v176;
            int v180;
            long v181;
            int v182;
            long v183;
            int v184;
            long v185;
            int v186;
            long v187;
            int v188;
            long v189;
            int v190;
            long v191;
            int v192;
            long v193;
            int v194;
            long v195;
            int v196;
            int v204;
            int v205;
            long v214;
            long v222;
            long v223;
            long v224;
            long v225;
            long v240;
            long v241;
            long v243;
            long v244;
            long v245;
            long v246;
            int v268;
            Object[] v269 = new Object[2];
            Object[] v271 = new Object[4];
            Object[] v273 = new Object[13];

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
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v222 == 0) {
            // goto LABEL_227;
        }
        v222 = v222.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ew == 0) {
            // goto LABEL_4;
        }
        v222 = odd.ew(v222);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dk.class == 0) {
            // goto LABEL_4;
        }
        if (Dk.a == 0) {
            // goto LABEL_4;
        }
        Dk.a = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Dk.a ^ 0x21E679136959;
        v222 = (int)(((Dk.a ^ 0x21E679136959) >> 32) >>> 32);
        v222 = 5;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v222 = new Object[(int)v222];
        if (v222 == 0) {
            // goto LABEL_4;
        }
        if (Dk.e == 0) {
            // goto LABEL_4;
        }
        Dk.e = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v222 = 5;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v222 = new String[(int)v222];
        if (v222 == 0) {
            // goto LABEL_4;
        }
        if (Dk.f == 0) {
            // goto LABEL_4;
        }
        Dk.f = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dk.a == 0) {
            // goto LABEL_4;
        }
        Dk.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v222 = 49;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v224.m256i_i64[0] = v25;
        v224.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v224.m256i_i64[0] == 0) {
            // goto LABEL_227;
        }
        super.<init>(v224.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dk.class == 0) {
            // goto LABEL_4;
        }
        if (Dk.d == 0) {
            // goto LABEL_4;
        }
        Dk.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(85275, v241))) == 0) {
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
            v95[1] = "\u00d3";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v241 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v241 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 85275, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(85276, v246))) != 0) {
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
            v246 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v246);
            v45 = sub_46EF4360ED20(a1, 85276, v104);
        }
        v222 = Cipher.getInstance(v45);
        v223 = (int)(((int)(v222 >>> 32)) >>> 32);
        v223 = 2;
        if (((int)(NativeSupport.raw(85277, v245))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v245 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v245);
            v50 = sub_46EF4360ED20(a1, 85277, v107);
        }
        v224.m256i_i64[0] = v50;
        v224.m256i_i64[0] = SecretKeyFactory.getInstance(v224);
        v224.m256i_i32[2] = 8;
        v54 = new byte[8];
        v224.m256i_i64[1] = v54;
        if (v54 != 0) {
            v224.m256i_i64[2] = v54;
            v224.m256i_i32[6] = 0;
            v56 = HIBYTE(Dk.a);
            v225 = (int)(((int)(v56 >>> 32)) >>> 32);
            v225 = (byte)v56;
            if ((v224.m256i_i32[6] >= v54.length) || (v224.m256i_i32[6] < 0)) {
                // label LABEL_215:
                // goto LABEL_228;
            }
            NativeSupport.setByteArrayRegion(v54, v224.m256i_u32[6], 1, v225);
            while (1) {
                v224.m256i_i64[2] = v224.m256i_i64[1];
                v224.m256i_i32[6] = 1;
                v225 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v224.m256i_i64[1] == 0) {
                    break;
                }
                v111 = v224.m256i_i64[1].length;
                if ((v224.m256i_i32[6] >= v111) || (v224.m256i_i32[6] < 0)) {
                    // goto LABEL_215;
                }
                NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v268 = *v224.m256i_i8;
                    *v224.m256i_i8 = v268;
                }
                v224.m256i_i32[4] = ++v59;
                v224.m256i_i32[6] = 8;
                if (8 == 64) {
                    v224.m256i_i64[2] = new DESKeySpec();
                    if (v224.m256i_i64[2] != 0) {
                        *(v224.m256i_u64[2]) = *(v224.m256i_u64[1]);
                        v224.m256i_i64[1] = v224.m256i_i64[3];
                        v224.m256i_i64[2] = v224.m256i_i64[3];
                        v224.m256i_i64[3] = v224.m256i_i64[2];
                        if (v224.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v224.m256i_u64[3]);
                        if (v224.m256i_i64[0] == 0) {
                            break;
                        }
                        v224.m256i_i64[0] = v224.m256i_i64[0].generateSecret(v224.m256i_u64[1]);
                        v118 = new IvParameterSpec();
                        v224.m256i_i64[1] = v118;
                        if (v118 != 0) {
                            v224.m256i_i64[2] = v118;
                            v224.m256i_i32[6] = 8;
                            v224.m256i_i64[3] = new byte[8];
                            if (v224.m256i_i64[3] != 0) {
                                if (v224.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v224.m256i_u64[3]);
                                if (v222 == 0) {
                                    break;
                                }
                                v222.init(v223);
                                v222 = 2;
                                v123 = new long[2];
                                if (v123 != 0) {
                                    v222 = 0;
                                    if (((int)(NativeSupport.raw(85278, v244))) != 0) {
                                    } else {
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
                                        v244 = v126.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v128 = NewGlobalRef(v244);
                                        v125 = sub_46EF4360ED20(a1, 85278, v128);
                                    }
                                    v222 = sub_46EF4360F510(a1, v125);
                                    v223 = 0;
                                    v224.m256i_i32[0] = 8;
                                    while (1) {
                                        v240 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v125 == 0) {
                                            // goto LABEL_227;
                                        }
                                        v222 = v125.substring(v223);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(85279, v243))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v134 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v243 = v134.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v136 = NewGlobalRef(v243);
                                            v133 = sub_46EF4360ED20(a1, 85279, v136);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v222 == 0) {
                                            // goto LABEL_227;
                                        }
                                        v222 = v222.getBytes(v133);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v223 = v240;
                                        v224.m256i_i64[0] = v222;
                                        v224.m256i_i32[2] = 0;
                                        if (v222 == 0) {
                                            // goto LABEL_227;
                                        }
                                        if (v224.m256i_i32[2] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[2] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v140 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[0] = *(v140 + v224.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v222, v140, 2);
                                        v224.m256i_i64[0] = ((long)v224.m256i_u32[0]) << 56;
                                        v224.m256i_i64[1] = v222;
                                        v224.m256i_i32[4] = 1;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v142 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v142 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v142, 2);
                                        v224.m256i_i64[2] = 2;
                                        v224.m256i_i64[0] = ((long)v224.m256i_u8[8]) << 48;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v144 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v144 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v144, 2);
                                        v224.m256i_i64[2] = 3;
                                        v224.m256i_i64[0] = ((long)v224.m256i_u8[8]) << 40;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v146 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v146 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v146, 2);
                                        v224.m256i_i64[2] = 4;
                                        v224.m256i_i64[0] = ((long)v224.m256i_u8[8]) << 32;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v148 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v148 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v148, 2);
                                        v224.m256i_i64[2] = 5;
                                        v224.m256i_i64[0] = (int)(v224.m256i_i32[2] << 24);
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v150 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v150 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v150, 2);
                                        v224.m256i_i64[2] = 6;
                                        v224.m256i_i64[0] = v224.m256i_u8[8] << 16;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v152 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v152 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v152, 2);
                                        v224.m256i_i64[2] = 7;
                                        v224.m256i_i64[0] = (int)(v224.m256i_i16[4] << 8);
                                        v224.m256i_i64[1] = v222;
                                        if ((v224.m256i_i32[4] >= v222.length) || (v224.m256i_i32[4] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        v154 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v154 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v154, 2);
                                        v224.m256i_i64[0] = v224.m256i_u8[8];
                                        v224.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v224.m256i_u64[1]) = *v224.m256i_i8;
                                        v224.m256i_i64[0] = v224.m256i_i64[2];
                                        v224.m256i_i32[2] = 8;
                                        v156 = new byte[8];
                                        v224.m256i_i64[1] = v156;
                                        if (v156 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v224.m256i_i64[2] = v156;
                                        v224.m256i_i32[6] = 0;
                                        v225 = (int)(SHIBYTE(v224.m256i_u64[1]));
                                        if (v224.m256i_i32[6] >= v156.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v156, v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 1;
                                        v225 = (int)(SBYTE6(v224.m256i_u64[1]));
                                        v160 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v160) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 2;
                                        v225 = (int)(SBYTE5(v224.m256i_u64[1]));
                                        v162 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v162) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 3;
                                        v164 = (int)(v224.m256i_u64[1] >>> 32);
                                        v164 = SBYTE4(v224.m256i_u64[1]);
                                        v165 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v165) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v164);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 4;
                                        v167 = v224.m256i_u64[1] >> 24;
                                        v167 = SBYTE3(v224.m256i_u64[1]);
                                        v168 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v168) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v167);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 5;
                                        v170 = v224.m256i_u64[1] >> 16;
                                        v170 = SBYTE2(v224.m256i_u64[1]);
                                        v171 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v171) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v170);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 6;
                                        v173 = v224.m256i_u64[1] >> 8;
                                        v173 = SBYTE1(v224.m256i_u64[1]);
                                        v174 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v174) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v173);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 7;
                                        v225 = (int)(((int)(v224.m256i_u64[1] >>> 32)) >>> 32);
                                        v225 = (byte)v224.m256i_u64[1];
                                        v176 = v224.m256i_i64[1].length;
                                        if ((v224.m256i_i32[6] >= v176) || (v224.m256i_i32[6] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[1] = v222;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v224.m256i_i64[1] == 0) {
                                            // goto LABEL_227;
                                        }
                                        v224.m256i_i64[1] = v224.m256i_i64[1].doFinal(v224.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v224.m256i_i32[4] = 0;
                                        if (v224.m256i_i64[1] == 0) {
                                            // goto LABEL_227;
                                        }
                                        v180 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[4] >= v180) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v181 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[2] = *(v181 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v181, 2);
                                        v224.m256i_i64[1] = ((long)v224.m256i_u32[2]) << 56;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 1;
                                        v182 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v182) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v183 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v183 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v183, 2);
                                        v224.m256i_i64[3] = 2;
                                        v224.m256i_i64[1] = ((long)v224.m256i_u8[16]) << 48;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v184 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v184) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v185 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v185 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v185, 2);
                                        v224.m256i_i64[3] = 3;
                                        v224.m256i_i64[1] = ((long)v224.m256i_u8[16]) << 40;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v186 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v186) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v187 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v187 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v187, 2);
                                        v224.m256i_i64[3] = 4;
                                        v224.m256i_i64[1] = ((long)v224.m256i_u8[16]) << 32;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v188 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v188) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v189 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v189 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v189, 2);
                                        v224.m256i_i64[3] = 5;
                                        v224.m256i_i64[1] = (int)(v224.m256i_i32[4] << 24);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v190 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v190) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v191 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v191 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v191, 2);
                                        v224.m256i_i64[3] = 6;
                                        v224.m256i_i64[1] = v224.m256i_u8[16] << 16;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v192 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v192) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v193 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v193 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v193, 2);
                                        v224.m256i_i64[3] = 7;
                                        v224.m256i_i64[1] = (int)(v224.m256i_i16[8] << 8);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v194 = v224.m256i_i64[1].length;
                                        if ((v224.m256i_i32[6] >= v194) || (v224.m256i_i32[6] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        v195 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v195 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v195, 2);
                                        v224.m256i_i64[3] = 255;
                                        v224.m256i_i64[1] = v224.m256i_u8[16];
                                        *(v224.m256i_u64[1]) = *v224.m256i_i8;
                                        v224.m256i_i64[0] = v224.m256i_i64[2];
                                        v196 = 0 + 1;
                                        if ((0 + 1) < 0x100) {
        }
                                        if (v123 == 0) {
                                            // goto LABEL_227;
                                        }
                                        if ((((int)v223) >= v123.length) || (((int)v223) < 0)) {
                                            // goto LABEL_215;
                                        }
                                        SetLongArrayRegion(v123, (int)v223, 1, v224.m256i_i64[0]);
                                        v222 = 8;
                                        v223 = v222;
                                        if (8 >= v222) {
                                            Dk.b = v123;
                                            v214 = new ConcurrentHashMap();
                                            if (v214 != 0) {
                                                if (v214 == 0) {
                                                    // goto LABEL_227;
                                                }
                                                super.<init>();
                                                Dk.c = v214;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v204 = 0 + 1;
                                        }
                                        v223 = 8;
                                        v205 = 8 + 8;
                                        v224.m256i_i32[0] = 8 + 8;
                                        v130 = v240 + 1;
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
            // label LABEL_227:
            // label LABEL_228:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
