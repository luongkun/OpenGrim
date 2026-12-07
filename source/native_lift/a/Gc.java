package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Gc
public class Gc {

    private static v f; // La/v;
    private Bp I; // La/Bp;
    private Consumer C; // Ljava/util/function/Consumer;
    private Runnable x; // Ljava/lang/Runnable;
    private CopyOnWriteArrayList R; // Ljava/util/concurrent/CopyOnWriteArrayList;
    private wI U; // La/wI;
    private fg L; // La/fg;
    private v K; // La/v;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Gc(Bp arg0, Consumer arg1, Runnable arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39020280  (()V)
    // lift confidence: medium
    public void k() {
            long v8;
            long v12;
            long v16;
            long v20;
            long v24;
            long v28;
            long v32;
            long v36;
            long v40;
            long v48;
            long v50;
            long v60;
            long v67;
            long v69;
            long v75;
            long v80;
            long v83;
            long v90;
            long v93;
            long v99;
            long v103;
            long v109;
            long v113;
            long v119;
            long v131;
            long v147;
            long v152;
            long v155;
            long v163;
            long v167;
            long v181;
            long v186;
            long v192;
            long v202;
            long v203;
            long v204;
            long v206;
            long v207;
            long v208;
            long v210;
            long v211;
            int v212;
            int v213;

        v8 = Gc.a ^ 0x4495CBE8903D;
        v210 = Gc.a ^ 0x4495CBE8903D;
        if (((int)(NativeSupport.raw(82177, v202))) == 0) {
            v208 = Object.lookup();
            v48 = env;
            NativeSupport.raw(a1, Void.class);
            v50 = new Class[1];
            v50[0] = Object.class;
            v207 = MethodType.methodType();
            v60 = new Class[2];
            v60[0] = Long.TYPE;
            v67 = env;
            NativeSupport.raw(a1, v60, 1);
            v69 = MethodType.methodType();
            v203 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = new Class[1];
            v75[0] = fg.class;
            v206 = MethodType.methodType();
            v80 = new Class[6];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v80[3] = MethodType.class;
            v80[4] = MethodHandle.class;
            v80[5] = MethodType.class;
            v90 = MethodType.methodType();
            return;
            v204 = v208.findStatic();
            return;
            v93 = new Class[2];
            v93[0] = Gc.class;
            v93[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v103 = new Object[6];
            v103[0] = v208;
            v103[1] = "accept";
            v103[2] = v99;
            v103[3] = v207;
            v103[4] = v203;
            v103[5] = v206;
            v202 = InternalUtil.invokeMethodHandle();
            v202 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 82177, v109);
        }
        v12 = new Object[2];
        v12[0] = self;
        v16 = Long.valueOf();
        v12[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self.I == 0) {
            // label LABEL_95:
            return;
        }
        self.I.T(v20);
        if (self == 0) {
        }
        v211 = Gc.a >> 48;
        v212 = (Gc.a ^ 0x15E1DC9B6BA6) >> 16;
        v213 = ((int)Gc.a) ^ 0x6BA6;
        if (((int)(NativeSupport.raw(82178, v202))) == 0) {
            v113 = Object.lookup();
            v119 = new Class[1];
            v119[0] = Object.class;
            v208 = MethodType.methodType();
            v131 = new Class[4];
            v131[0] = Short.TYPE;
            v131[1] = Integer.TYPE;
            v131[2] = Character.TYPE;
            v131[3] = W8.class;
            v147 = MethodType.methodType();
            v203 = MethodHandleNatives.linkMethodHandleConstant();
            v152 = new Class[1];
            v152[0] = W8.class;
            v207 = MethodType.methodType();
            return;
            v155 = new Class[6];
            v155[0] = MethodHandles.Lookup.class;
            v155[1] = String.class;
            v155[2] = MethodType.class;
            v155[3] = MethodType.class;
            v155[4] = MethodHandle.class;
            v155[5] = MethodType.class;
            v163 = MethodType.methodType();
            return;
            v206 = v113.findStatic();
            return;
            v167 = new Class[4];
            v167[0] = Gc.class;
            v167[1] = Short.TYPE;
            v167[2] = Integer.TYPE;
            v167[3] = Character.TYPE;
            v181 = MethodType.methodType();
            v186 = new Object[6];
            v186[0] = v113;
            v186[1] = "accept";
            v186[2] = v181;
            v186[3] = v208;
            v186[4] = v203;
            v186[5] = v207;
            v202 = InternalUtil.invokeMethodHandle();
            v202 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 82178, v192);
        }
        v24 = new Object[4];
        v24[0] = self;
        v28 = Short.valueOf();
        v24[1] = v28;
        v32 = Integer.valueOf();
        v24[2] = v32;
        v36 = Character.valueOf();
        v24[3] = v36;
        v40 = InternalUtil.invokeSpread();
        if (self.I != 0) {
            self.I.Q(v40);
            return;
        }
        // goto LABEL_95;
    }

    // native EA: 0x46ef390225b0  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture W() {
            long v7;
            long v12;
            long v17;
            long v21;
            long v37;
            long v39;
            long v40;
            long v42;
            long v45;
            long v48;
            long v56;
            long v59;
            long v63;
            long v69;
            long v70;
            long v72;
            long v75;
            long v76;
            long v77;
            long v78;
            long v81;

        if (self.I == 0) {
            // label LABEL_22:
            return null;
        }
        v7 = self.I.p();
        if (((int)(NativeSupport.raw(82179, v77))) == 0) {
            v17 = Object.lookup();
            v21 = new Class[1];
            v21[0] = Object.class;
            v81 = MethodType.methodType();
            v76 = new Class[1];
            v37 = env;
            NativeSupport.raw(a1, v76, 0);
            v70 = (int)(((int)(v76 >>> 32)) >>> 32);
            v39 = MethodType.methodType();
            v70 = 6;
            v40 = MethodHandleNatives.linkMethodHandleConstant();
            v42 = new Class[1];
            v42[0] = Throwable.class;
            v76 = MethodType.methodType();
            return null;
            v45 = new Class[6];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v45[3] = MethodType.class;
            v45[4] = MethodHandle.class;
            v45[5] = MethodType.class;
            v56 = MethodType.methodType();
            return null;
            v75 = v17.findStatic();
            return null;
            v72 = new Class[0];
            v59 = MethodType.methodType();
            v63 = new Object[6];
            v63[0] = v17;
            v63[1] = "apply";
            v63[2] = v59;
            v63[3] = v81;
            v63[4] = v40;
            v63[5] = v76;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(a1, 82179, v69);
        }
        new Object[0];
        v12 = InternalUtil.invokeSpread();
        if (v7 != 0) {
            v78 = v7.exceptionally(v12);
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef39023310  ((La/_v;[I[I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture s(_v arg0, int[] arg1, int[] arg2) {
            long v18;
            long v26;
            long v30;
            long v46;
            long v48;
            long v49;
            long v51;
            long v54;
            long v57;
            long v65;
            long v68;
            long v72;
            long v78;
            long v79;
            long v81;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v92;

        v88 = Objects.requireNonNull(arg0);
        if ((v88 instanceof _v) == 0) {
            // goto LABEL_28;
        }
        if (self.I == 0) {
            // label LABEL_30:
            // label LABEL_28:
            return null;
        }
        v87 = self.I.W(v88);
        if (((int)(NativeSupport.raw(82180, v86))) == 0) {
            v26 = Object.lookup();
            v30 = new Class[1];
            v30[0] = Object.class;
            v92 = MethodType.methodType();
            v85 = new Class[1];
            v46 = env;
            NativeSupport.raw(a1, v85, 0);
            v79 = (int)(((int)(v85 >>> 32)) >>> 32);
            v48 = MethodType.methodType();
            v79 = 6;
            v49 = MethodHandleNatives.linkMethodHandleConstant();
            v51 = new Class[1];
            v51[0] = Throwable.class;
            v85 = MethodType.methodType();
            return null;
            v54 = new Class[6];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v54[3] = MethodType.class;
            v54[4] = MethodHandle.class;
            v54[5] = MethodType.class;
            v65 = MethodType.methodType();
            return null;
            v84 = v26.findStatic();
            return null;
            v81 = new Class[0];
            v68 = MethodType.methodType();
            v72 = new Object[6];
            v72[0] = v26;
            v72[1] = "apply";
            v72[2] = v68;
            v72[3] = v92;
            v72[4] = v49;
            v72[5] = v85;
            v86 = InternalUtil.invokeMethodHandle();
            v86 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(a1, 82180, v78);
        }
        new Object[0];
        v18 = InternalUtil.invokeSpread();
        if (v87 != 0) {
            v87 = v87.exceptionally(v18);
            return null;
        }
        // goto LABEL_30;
    }

    // native EA: 0x46ef390241a0  ((La/_v;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture I(_v arg0) {
            byte v10;
            long v17;
            long v25;
            long v29;
            long v45;
            long v47;
            long v48;
            long v50;
            long v53;
            long v56;
            long v64;
            long v67;
            long v71;
            long v77;
            long v78;
            long v80;
            long v83;
            long v84;
            long v85;
            long v86;
            long v89;

        v10 = Objects.requireNonNull(arg0, 0) instanceof _v;
        if (v10 == 0) {
            // goto LABEL_28;
        }
        if (self.I == 0) {
            // label LABEL_30:
            // label LABEL_28:
            return null;
        }
        v86 = self.I.k(Objects.requireNonNull(arg0, 0));
        if (((int)(NativeSupport.raw(82181, v85))) == 0) {
            v25 = Object.lookup();
            v29 = new Class[1];
            v29[0] = Object.class;
            v89 = MethodType.methodType();
            v84 = new Class[1];
            v45 = env;
            NativeSupport.raw(a1, v84, 0);
            v78 = (int)(((int)(v84 >>> 32)) >>> 32);
            v47 = MethodType.methodType();
            v78 = 6;
            v48 = MethodHandleNatives.linkMethodHandleConstant();
            v50 = new Class[1];
            v50[0] = Throwable.class;
            v84 = MethodType.methodType();
            return null;
            v53 = new Class[6];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v53[3] = MethodType.class;
            v53[4] = MethodHandle.class;
            v53[5] = MethodType.class;
            v64 = MethodType.methodType();
            return null;
            v83 = v25.findStatic();
            return null;
            v80 = new Class[0];
            v67 = MethodType.methodType();
            v71 = new Object[6];
            v71[0] = v25;
            v71[1] = "apply";
            v71[2] = v67;
            v71[3] = v89;
            v71[4] = v48;
            v71[5] = v84;
            v85 = InternalUtil.invokeMethodHandle();
            v85 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(a1, 82181, v77);
        }
        new Object[0];
        v17 = InternalUtil.invokeSpread();
        if (v86 != 0) {
            v86 = v86.exceptionally(v17);
            return null;
        }
        // goto LABEL_30;
    }

    // native EA: 0x46ef39025010  ((Ljava/util/List;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture I(List arg0) {
            long v11;
            long v16;
            long v20;
            long v36;
            long v38;
            long v39;
            long v41;
            long v44;
            long v47;
            long v55;
            long v58;
            long v62;
            long v68;
            long v69;
            long v71;
            long v74;
            long v75;
            long v76;
            long v77;
            long v80;

        if (self.I == 0) {
            // label LABEL_22:
            return null;
        }
        v77 = self.I.g(arg0);
        if (((int)(NativeSupport.raw(82182, v76))) == 0) {
            v16 = Object.lookup();
            v20 = new Class[1];
            v20[0] = Object.class;
            v80 = MethodType.methodType();
            v75 = new Class[1];
            v36 = env;
            NativeSupport.raw(a1, v75, 0);
            v69 = (int)(((int)(v75 >>> 32)) >>> 32);
            v38 = MethodType.methodType();
            v69 = 6;
            v39 = MethodHandleNatives.linkMethodHandleConstant();
            v41 = new Class[1];
            v41[0] = Throwable.class;
            v75 = MethodType.methodType();
            return null;
            v44 = new Class[6];
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v44[3] = MethodType.class;
            v44[4] = MethodHandle.class;
            v44[5] = MethodType.class;
            v55 = MethodType.methodType();
            return null;
            v74 = v16.findStatic();
            return null;
            v71 = new Class[0];
            v58 = MethodType.methodType();
            v62 = new Object[6];
            v62[0] = v16;
            v62[1] = "apply";
            v62[2] = v58;
            v62[3] = v80;
            v62[4] = v39;
            v62[5] = v75;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 82182, v68);
        }
        new Object[0];
        v11 = InternalUtil.invokeSpread();
        if (v77 != 0) {
            v77 = v77.exceptionally(v11);
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef39025d90  ((Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture n(String arg0, UUID arg1, String arg2) {
            long v14;
            long v19;
            long v20;
            long v23;
            long v27;
            long v32;
            long v36;
            long v52;
            long v54;
            long v55;
            long v57;
            long v60;
            long v63;
            long v71;
            long v74;
            long v78;
            long v84;
            long v85;
            long v87;
            long v90;
            long v91;
            long v92;
            long v93;
            long v96;

        if (arg1 == 0) {
            v19 = env;
            if (CompletableFuture.completedFuture == 0) {
                v20 = NativeSupport.raw(a1);
                // label LABEL_25:
                v23 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v20, Pl.class)) != 0) {
                        v93 = Gc.a(v20);
                        if (v93 == 0) {
                            // goto LABEL_41;
                        }
                        v27 = env;
                        // label LABEL_37:
                        NativeSupport.raw(a1);
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v27 = env;
                // goto LABEL_37;
            }
            v93 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v93);
            return null;
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_25;
        }
        if (self == 0) {
        }
        if (self.I == 0) {
            // label LABEL_41:
            return null;
        }
        v93 = self.I.a(arg0, arg1, arg2);
        if (((int)(NativeSupport.raw(82183, v92))) == 0) {
            v32 = Object.lookup();
            v36 = new Class[1];
            v36[0] = Object.class;
            v96 = MethodType.methodType();
            v91 = new Class[1];
            v52 = env;
            NativeSupport.raw(a1, v91, 0);
            v85 = (int)(((int)(v91 >>> 32)) >>> 32);
            v54 = MethodType.methodType();
            v85 = 6;
            v55 = MethodHandleNatives.linkMethodHandleConstant();
            v57 = new Class[1];
            v57[0] = Throwable.class;
            v91 = MethodType.methodType();
            return null;
            v60 = new Class[6];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v60[3] = MethodType.class;
            v60[4] = MethodHandle.class;
            v60[5] = MethodType.class;
            v71 = MethodType.methodType();
            return null;
            v90 = v32.findStatic();
            return null;
            v87 = new Class[0];
            v74 = MethodType.methodType();
            v78 = new Object[6];
            v78[0] = v32;
            v78[1] = "apply";
            v78[2] = v74;
            v78[3] = v96;
            v78[4] = v55;
            v78[5] = v91;
            v92 = InternalUtil.invokeMethodHandle();
            v92 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v92);
            v92 = sub_46EF4360ED20(a1, 82183, v84);
        }
        new Object[0];
        v14 = InternalUtil.invokeSpread();
        if (v93 != 0) {
            v93 = v93.exceptionally(v14);
            return null;
        }
        // goto LABEL_41;
    }

    // native EA: 0x46ef39026d20  (()V)
    // lift confidence: high
    public void o() {
        if (self.I != 0) {
            self.I.R();
        }
    }

    // native EA: 0x46ef39026f00  (()La/wI;)
    // lift confidence: high
    public wI F() {
            return self.U;
    }

    // native EA: 0x46ef39027000  (()La/fg;)
    // lift confidence: high
    public fg Y() {
            return self.L;
    }

    // native EA: 0x46ef39027100  (()La/c;)
    // lift confidence: high
    public c b() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v25;
            long v27;
            long v34;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            Object[] v64 = new Object[10];

        if (((int)(NativeSupport.raw(82184, stack))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v25;
            v53[1] = "\u00da";
            v53[2] = v51;
            v59 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (self.L != 0) {
            self.L.nB();
        }
    }

    // native EA: 0x46ef39027c60  (()La/Mt;)
    // lift confidence: high
    public Mt S() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v25;
            long v27;
            long v34;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            Object[] v64 = new Object[10];

        if (((int)(NativeSupport.raw(82187, stack))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v25;
            v53[1] = "\u00da";
            v53[2] = v51;
            v59 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (self.L != 0) {
            self.L._8();
        }
    }

    // native EA: 0x46ef39028790  (()La/v;)
    // lift confidence: high
    public v E() {
            return self.K;
    }

    // native EA: 0x46ef39028890  (()V)
    // lift confidence: low
    public void r() {
            long v9;
            long v14;
            long v15;
            long v19;
            byte v21;
            long v31;
            long v36;
            long v37;
            long v42;
            long v43;
            long v46;
            long v47;
            long v53;
            long v54;
            long v58;
            byte v60;
            long v62;
            long v64;
            long v71;
            long v79;
            long v91;
            long v93;
            long v99;
            long v101;
            long v105;
            long v110;
            long v111;
            long v117;
            long v119;
            long v126;
            long v134;
            long v140;
            long v143;
            long v145;
            long v151;
            long v155;
            long v157;
            long v160;
            long v165;
            long v174;
            long v177;
            long v185;
            long v187;
            long v193;
            long v195;
            long v198;
            long v200;
            long v202;
            long v204;
            long v205;
            long v211;
            long v212;
            long v216;
            long v218;
            long v219;
            long v221;
            long v223;
            long v230;
            long v232;
            long v237;
            long v238;
            long v243;
            long v245;
            long v249;
            long v251;
            long v257;
            long v271;
            long v308;
            long v310;
            long v311;
            long v318;
            long v320;
            long v326;
            long v328;
            long v333;
            long v336;
            long v338;
            long v344;
            long v347;
            long v349;
            long v351;
            long v359;
            long v360;
            long v361;

        self.L = 0;
        if (((int)(NativeSupport.raw(82190, v359))) == 0) {
            v117 = Object.lookup();
            return;
            v119 = new Class[3];
            v119[0] = MethodHandles.Lookup.class;
            v119[1] = String.class;
            v119[2] = MethodType.class;
            v126 = MethodType.methodType();
            return;
            v117.findStatic();
            v134 = new Class[2];
            v140 = GetStaticObjectField(Long.class);
            v134[0] = v140;
            v134[1] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v117;
            v145[1] = "\u00da";
            v145[2] = v143;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 82190, v151);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.booleanValue();
        self.K = Gc.f;
        if (((int)(NativeSupport.raw(82191, v359))) == 0) {
            v155 = Object.lookup();
            return;
            v157 = new Class[3];
            v160 = env;
            NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v165 = MethodType.methodType();
            v155.findStatic();
            v174 = new Class[3];
            v177 = env;
            NativeSupport.raw(a1, v174, 0, Object.class);
            v174[1] = Long.TYPE;
            v174[2] = Long.TYPE;
            v185 = MethodType.methodType();
            v187 = new Object[3];
            v187[0] = v155;
            v187[1] = "\u00f3";
            v187[2] = v185;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 82191, v193);
        }
        v31 = new Object[3];
        v31[0] = self.U;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (self == 0) {
            v42 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
        }
        if (Gc.class == 0) {
            // goto LABEL_181;
        }
        v42 = env;
        v43 = NativeSupport.raw(a1, self, self.R);
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (CopyOnWriteArrayList.class == 0) {
            // goto LABEL_181;
        }
        if (self.clear == 0) {
            // goto LABEL_181;
        }
        if (v43 != 0) {
            v43.clear();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (((int)(NativeSupport.raw(82192, v359))) != 0) {
                // goto LABEL_48;
            }
            if (Object.class == 0) {
                // goto LABEL_173;
            }
            if (lookup == 0) {
                // goto LABEL_173;
            }
            v308 = Object.lookup();
            // goto LABEL_173;
            v310 = env;
            v311 = NativeSupport.raw(a1, 3, Class.class, 0);
            v310 = env;
            NativeSupport.raw(a1, v311, 0, MethodHandles.Lookup.class);
            v310 = env;
            NativeSupport.raw(a1, v311, 1, String.class);
            v310 = env;
            NativeSupport.raw(a1, v311, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_173;
            }
            v318 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            // goto LABEL_173;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_173;
            }
            v320 = env;
            if (self.findStatic == 0) {
                v195 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, "a");
            v360 = v308.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Boolean.class == 0) {
                // goto LABEL_173;
            }
            v326 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_317;
            }
            v361 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v310 = env;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v328 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            v326 = env;
            if (Long.TYPE == 0) {
                // label LABEL_317:
                v195 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v328[0] = v333;
            v328[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_173;
            }
            v336 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v310 = env;
            v338 = NativeSupport.raw(a1, 3, Object.class, 0, v328, v318);
            v338[0] = v308;
            v338[1] = "\u00da";
            v338[2] = v336;
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_173;
            }
            v359 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_173;
            }
            v359 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v344 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 82192, v344);
            // label LABEL_48:
            v46 = env;
            if (Object.class == 0) {
                v200 = NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            v47 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_181;
            }
            if (Long.class == 0) {
                // goto LABEL_181;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_181;
            }
            v53 = Long.valueOf();
            v47[0] = v53;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v54 = Long.valueOf();
            v47[1] = v54;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v58 = InternalUtil.invokeSpread();
            v60 = v58.booleanValue();
            if (v60 == 0) {
                return;
            }
            LOBYTE(v360) = v21 == 0;
            if (((int)(NativeSupport.raw(82195, v359))) == 0) {
                v62 = Object.lookup();
                return;
                v64 = new Class[3];
                v64[0] = MethodHandles.Lookup.class;
                v64[1] = String.class;
                v64[2] = MethodType.class;
                v71 = MethodType.methodType();
                return;
                v361 = v62.findStatic();
                v79 = new Class[3];
                v79[0] = Boolean.TYPE;
                v79[1] = Long.TYPE;
                v79[2] = Long.TYPE;
                v91 = MethodType.methodType();
                v93 = new Object[3];
                v93[0] = v62;
                v93[1] = "\u00da";
                v93[2] = v91;
                v359 = InternalUtil.invokeMethodHandle();
                v359 = InternalUtil.spreadOf();
                v99 = NewGlobalRef(v359);
                v359 = sub_46EF4360ED20(a1, 82195, v99);
            }
            v101 = new Object[3];
            v105 = Boolean.valueOf();
            v101[0] = v105;
            v110 = Long.valueOf();
            v101[1] = v110;
            v111 = Long.valueOf();
            v101[2] = v111;
            InternalUtil.invokeSpread();
            return;
            // goto LABEL_173;
            // goto LABEL_181;
            // label LABEL_173:
            v195 = NativeSupport.exceptionOccurred();
            // label LABEL_174:
            v198 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_178:
                Throw(v195);
                return;
            }
            if ((NativeSupport.raw(a1, v195, Pl.class)) == 0) {
                // goto LABEL_178;
            }
            // goto LABEL_185;
            // label LABEL_181:
            v200 = NativeSupport.exceptionOccurred();
            // label LABEL_183:
            v202 = env;
            if (Pl.class == 0) {
                // goto LABEL_241;
            }
            if ((NativeSupport.raw(a1, v200, Pl.class)) == 0) {
                // goto LABEL_178;
            }
            // label LABEL_185:
            if (((int)(NativeSupport.raw(82193, v359))) != 0) {
                // goto LABEL_186;
            }
            if (Object.class == 0) {
                // goto LABEL_200;
            }
            if (lookup == 0) {
                // goto LABEL_200;
            }
            v221 = Object.lookup();
            // goto LABEL_200;
            v204 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v223 = NativeSupport.raw(a1, 3, Class.class, 0);
            v204 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v223, 0, MethodHandles.Lookup.class);
            v204 = env;
            if (String.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v223, 1, String.class);
            v204 = env;
            if (MethodType.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v223, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_200;
            }
            v230 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            // goto LABEL_200;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            v232 = env;
            if (self.findStatic == 0) {
                v219 = NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            v351 = NativeSupport.raw(a1, "a");
            v221.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_200:
                v219 = NativeSupport.exceptionOccurred();
                // goto LABEL_227;
            }
            if (Pl.class == 0) {
                v271 = NativeSupport.exceptionOccurred();
                // goto LABEL_240;
            }
            v237 = env;
            v238 = NativeSupport.raw(a1, 3, Class.class, 0, v351, v230);
            v237 = env;
            NativeSupport.raw(a1, v238, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            v243 = env;
            v245 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v238[1] = v245;
            v238[2] = Long.TYPE;
            // label LABEL_225:
            // goto LABEL_310;
            v237 = env;
            v251 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
            v251[0] = v221;
            v251[1] = "\u00da";
            v251[2] = v249;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 82193, v349);
            // label LABEL_186:
            v204 = env;
            v205 = NativeSupport.raw(a1, 3, Object.class, 0);
            v205[0] = v200;
            if (Long.class == 0) {
                // goto LABEL_200;
            }
            if (Long.class == 0) {
                // goto LABEL_200;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_200;
            }
            v211 = Long.valueOf();
            v205[1] = v211;
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            v212 = Long.valueOf();
            v205[2] = v212;
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_200;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_200;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_200;
            }
            v216 = InternalUtil.invokeSpread();
            v218 = env;
            if (NativeSupport.hasException()) {
                v219 = NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_200;
            }
            if (v216 != 0) {
                Throw(v216);
                // goto LABEL_200;
            }
            v347 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_200;
            v219 = NativeSupport.raw(a1);
            // label LABEL_227:
            v202 = env;
            if ((NativeSupport.raw(a1, v219, Pl.class)) == 0) {
                // goto LABEL_178;
            }
            // goto LABEL_229;
            // label LABEL_241:
            NativeSupport.raw(a1);
            // goto LABEL_178;
            // label LABEL_226:
            v219 = NativeSupport.raw(a1);
            // goto LABEL_227;
            // goto LABEL_225;
            v257 = NativeSupport.raw(a1);
            // goto LABEL_310;
            // label LABEL_303:
            v195 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        v42 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_181;
        // label LABEL_182:
        v200 = NativeSupport.raw(a1);
        // goto LABEL_183;
    }

    // native EA: 0x46ef3902c5b0  ((Ljava/lang/Runnable;)V)
    // lift confidence: high
    public void v(Runnable arg0) {
            long v12;

        if (self.R != 0) {
            v12 = self.R.add(arg0);
        }
    }

    // native EA: 0x46ef3902c780  ((Ljava/lang/Runnable;)V)
    // lift confidence: high
    public void p(Runnable arg0) {
            long v12;

        if (self.R != 0) {
            v12 = self.R.remove(arg0);
        }
    }

    // native EA: 0x46ef3902c950  ((JLa/fg;)V)
    // lift confidence: low
    private void y(long arg0, fg arg1) {
            long v11;
            long v16;
            long v21;
            long v22;
            long v26;
            long v33;
            long v37;
            long v39;
            long v43;
            long v45;
            long v51;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v83;
            long v85;
            int v94;
            long v96;
            long v98;
            long v101;
            long v109;
            long v116;
            long v120;
            long v126;
            long v128;
            long v129;
            long v131;
            long v133;
            long v134;
            long v140;
            long v141;
            long v145;
            long v147;
            long v148;
            long v152;
            long v153;
            long v155;
            long v157;
            long v159;
            byte v161;
            long v163;
            long v170;
            long v172;
            long v177;
            long v178;
            long v183;
            long v185;
            long v188;
            long v190;
            long v196;
            long v199;
            long v204;
            long v205;
            long v209;
            long v210;
            long v213;
            long v215;
            long v222;
            long v227;
            long v236;
            long v238;
            long v244;
            long v248;
            long v250;
            long v261;
            long v267;
            long v269;
            long v276;
            long v281;
            long v290;
            long v292;
            long v300;
            long v301;
            long v303;
            long v304;
            long v311;
            long v312;
            long v313;
            long v315;
            long v316;
            long v319;
            long v320;

        v11 = Gc.a ^ arg0;
        if (self == 0) {
        }
        self.L = arg1;
        if (arg1 == 0) {
            // goto LABEL_267;
        }
        v313 = arg1.YR();
        self.K = v313;
        if (((int)(NativeSupport.raw(82196, v311))) == 0) {
            v43 = Object.lookup();
            return;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v51 = MethodType.methodType();
            return;
            v43.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v43;
            v70[1] = "\u00da";
            v70[2] = v68;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 82196, v76);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v312 = (int)(v26.booleanValue());
        if (((int)(NativeSupport.raw(82197, v311))) == 0) {
            v315 = Object.lookup();
            v83 = env;
            NativeSupport.raw(a1, Void.class);
            v85 = new Class[1];
            v85[0] = Object.class;
            v320 = MethodType.methodType();
            v94 = ((long)(new Class[0])) >> 32;
            v301 = (int)(v94 >>> 32);
            v96 = MethodType.methodType();
            return;
            v301 = 9;
            v319 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = new Class[1];
            v98[0] = Runnable.class;
            v316 = MethodType.methodType();
            return;
            v101 = new Class[6];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v101[3] = MethodType.class;
            v101[4] = MethodHandle.class;
            v101[5] = MethodType.class;
            v109 = MethodType.methodType();
            v315 = v315.findStatic();
            return;
            v303 = new Class[0];
            v116 = MethodType.methodType();
            v120 = new Object[6];
            v120[0] = v315;
            v120[1] = "accept";
            v120[2] = v116;
            v120[3] = v320;
            v120[4] = v319;
            v120[5] = v316;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 82197, v126);
        }
        new Object[0];
        v33 = InternalUtil.invokeSpread();
        if (self.R == 0) {
            // goto LABEL_267;
        }
        self.R.forEach(v33);
        v312 = arg1.FD();
        if (NativeSupport.hasException()) {
            v37 = NativeSupport.exceptionOccurred();
            v39 = env;
            if ((NativeSupport.raw(a1, v37, Pl.class)) == 0) {
                // goto LABEL_330;
            }
            // goto LABEL_134;
            // goto LABEL_329;
        }
        v313 = v312;
        if (v312 != 0) {
            // label LABEL_153:
            if (nu.class == 0) {
                v37 = NativeSupport.exceptionOccurred();
                v131 = env;
                if (Pl.class == 0) {
                    // goto LABEL_240;
                }
                if ((NativeSupport.raw(a1, v37, Pl.class)) == 0) {
                    // goto LABEL_241;
                }
                // label LABEL_299:
                if (((int)(NativeSupport.raw(82200, v311))) != 0) {
                    // goto LABEL_198;
                }
                v267 = Object.lookup();
                return;
                v269 = new Class[3];
                v269[0] = MethodHandles.Lookup.class;
                v269[1] = String.class;
                v269[2] = MethodType.class;
                v276 = MethodType.methodType();
                return;
                v267.findStatic();
                return;
                v281 = new Class[3];
                v281[0] = Object.class;
                v281[1] = Long.TYPE;
                v281[2] = Long.TYPE;
                v290 = MethodType.methodType();
                v292 = new Object[3];
                v292[0] = v267;
                v292[1] = "\u00da";
                v292[2] = v290;
                v311 = InternalUtil.invokeMethodHandle();
                v311 = InternalUtil.spreadOf();
                v244 = NewGlobalRef(v311);
                // goto LABEL_328;
            }
            if (nu.class == 0) {
                // goto LABEL_157;
            }
            v152 = env;
            v313 = NativeSupport.raw(a1, nu.class, nu.F);
            if (NativeSupport.hasException()) {
                // label LABEL_157:
                v153 = NativeSupport.exceptionOccurred();
                // goto LABEL_297;
            }
            if (v37 != v313) {
                return;
            }
            if (self == 0) {
                v152 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_296;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_157;
                }
            }
            if (Gc.class == 0) {
                // goto LABEL_157;
            }
            if (self.x == 0) {
                // goto LABEL_157;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if (Runnable.class == 0) {
                // goto LABEL_157;
            }
            if (self.run == 0) {
                // goto LABEL_157;
            }
            if (self.x != 0) {
                self.x.run();
                return;
                // goto LABEL_157;
            }
            v152 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_157;
            // label LABEL_296:
            v153 = NativeSupport.raw(a1);
            // label LABEL_297:
            v39 = env;
            if ((NativeSupport.raw(a1, v153, Pl.class)) != 0) {
                // goto LABEL_299;
            }
            // label LABEL_330:
            Throw(v153);
            return;
            // label LABEL_329:
            NativeSupport.raw(a1);
            // goto LABEL_330;
        }
        v157 = env;
        v313 = NativeSupport.raw(a1, v155, Runnable.Q);
        if (NativeSupport.hasException()) {
            v37 = NativeSupport.exceptionOccurred();
            v159 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_330;
            }
            if ((NativeSupport.raw(a1, v37, Pl.class)) == 0) {
                v161 = v37 instanceof Pl;
                // goto LABEL_166;
            }
            // label LABEL_134:
            if (((int)(NativeSupport.raw(82198, v311))) != 0) {
                // goto LABEL_135;
            }
            if (Object.class == 0) {
                // goto LABEL_151;
            }
            if (lookup == 0) {
                // goto LABEL_151;
            }
            v147 = Object.lookup();
            // goto LABEL_151;
            v133 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v163 = NativeSupport.raw(a1, 3, Class.class, 0);
            v133 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v133 = env;
            if (String.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v163, 1, String.class);
            v133 = env;
            if (MethodType.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v163, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_151;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            // goto LABEL_151;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_151;
            }
            v172 = env;
            if (self.findStatic == 0) {
                v148 = NativeSupport.raw(a1);
                // goto LABEL_194;
            }
            v304 = NativeSupport.raw(a1, "a");
            v147.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            v177 = env;
            v178 = NativeSupport.raw(a1, 3, Class.class, 0, v304, v170);
            v177 = env;
            NativeSupport.raw(a1, v178, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_192;
            }
            v183 = env;
            if (Long.TYPE == 0) {
                v196 = NativeSupport.raw(a1);
                // goto LABEL_332;
            }
            v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v178[1] = v185;
            v178[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_192;
            }
            v188 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            v177 = env;
            v190 = NativeSupport.raw(a1, 3, Object.class, 0, v178);
            v190[0] = v147;
            v190[1] = "\u00da";
            v190[2] = v188;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v300 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 82198, v300);
            // label LABEL_135:
            v133 = env;
            v134 = NativeSupport.raw(a1, 3, Object.class, 0);
            v134[0] = v37;
            if (Long.class == 0) {
                // goto LABEL_151;
            }
            if (Long.class == 0) {
                // goto LABEL_151;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_151;
            }
            v140 = Long.valueOf();
            v134[1] = v140;
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            v141 = Long.valueOf();
            v134[2] = v141;
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_151;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_151;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_151;
            }
            v145 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (v145 != 0) {
                Throw();
                // label LABEL_151:
                v148 = NativeSupport.exceptionOccurred();
                // goto LABEL_194;
            }
            // goto LABEL_291;
            // label LABEL_193:
            v148 = NativeSupport.raw(a1);
            // goto LABEL_194;
            // label LABEL_192:
            v196 = NativeSupport.exceptionOccurred();
            // label LABEL_332:
            if ((v196 instanceof Pl) == 0) {
                v210 = env;
                // goto LABEL_242;
            }
            // goto LABEL_197;
            v196 = NativeSupport.raw(a1);
            // goto LABEL_332;
            NativeSupport.exceptionOccurred();
            // label LABEL_249:
            // goto LABEL_241;
        }
        if (v196 == 0x903FCB85701B33C2) {
            // goto LABEL_262;
        }
        // goto LABEL_340;
        v261 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_293:
            v148 = NativeSupport.raw(a1);
            // label LABEL_194:
            v131 = env;
            if ((NativeSupport.raw(a1, v148, Pl.class)) != 0) {
                // label LABEL_196:
                // label LABEL_197:
                if (((int)(NativeSupport.raw(82199, v311))) != 0) {
                    // label LABEL_198:
                    v199 = new Object[3];
                    v199[0] = v148;
                    v204 = Long.valueOf();
                    v199[1] = v204;
                    v205 = Long.valueOf();
                    v199[2] = v205;
                    v209 = InternalUtil.invokeSpread();
                    if (v209 != 0) {
                        v210 = env;
                        // label LABEL_242:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // goto LABEL_267;
                    return;
                }
                v213 = Object.lookup();
                return;
                v215 = new Class[3];
                v215[0] = MethodHandles.Lookup.class;
                v215[1] = String.class;
                v215[2] = MethodType.class;
                v222 = MethodType.methodType();
                return;
                v213.findStatic();
                return;
                v227 = new Class[3];
                v227[0] = Object.class;
                v227[1] = Long.TYPE;
                v227[2] = Long.TYPE;
                v236 = MethodType.methodType();
                v238 = new Object[3];
                v238[0] = v213;
                v238[1] = "\u00da";
                v238[2] = v236;
                v311 = InternalUtil.invokeMethodHandle();
                v311 = InternalUtil.spreadOf();
                v244 = NewGlobalRef(v311);
                // label LABEL_328:
                v311 = sub_46EF4360ED20(a1, 82199, v244);
                // goto LABEL_198;
            }
            // label LABEL_241:
            v210 = env;
            // goto LABEL_242;
            // label LABEL_240:
            NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_340:
        if (Gc.class == 0) {
            // goto LABEL_151;
        }
        if (self.C == 0) {
            // goto LABEL_151;
        }
        if (fg.class == 0) {
            // goto LABEL_151;
        }
        if (self.YR == 0) {
            // goto LABEL_151;
        }
        if (arg1 == 0) {
            // goto LABEL_291;
        }
        v313 = arg1.YR();
        if (NativeSupport.hasException()) {
            // goto LABEL_288;
        }
        if (Consumer.class == 0) {
            // goto LABEL_151;
        }
        if (self.accept == 0) {
            // goto LABEL_151;
        }
        if (v209.C == 0) {
            // label LABEL_291:
            v261 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_151;
            // goto LABEL_293;
        }
        v209.C.accept(v313);
        // label LABEL_262:
        v312 = arg1.FD();
        // goto LABEL_153;
        // label LABEL_267:
        return;
        // label LABEL_288:
        v37 = NativeSupport.exceptionOccurred();
        v39 = env;
        if (Pl.class == 0) {
            // goto LABEL_329;
        }
        v161 = NativeSupport.raw(a1, v37, Pl.class);
        // label LABEL_166:
        if (v161 == 0) {
            // goto LABEL_330;
        }
        // goto LABEL_196;
        v248 = NativeSupport.raw(a1);
        v250 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_249;
        }
        if ((NativeSupport.raw(a1, v248, Pl.class)) == 0) {
            if ((v248 instanceof Pl) != 0) {
                // goto LABEL_196;
            }
            // goto LABEL_241;
        }
        // goto LABEL_134;
        v128 = env;
        if (NullPointerException.class == 0) {
            v129 = NativeSupport.raw(a1);
            // goto LABEL_132;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v129 = NativeSupport.exceptionOccurred();
        // label LABEL_132:
        v131 = env;
        if (Pl.class == 0) {
            // goto LABEL_240;
        }
        if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
            // goto LABEL_241;
        }
        // goto LABEL_134;
    }

    // native EA: 0x46ef39030570  ((SICLa/W8;)V)
    // lift confidence: low
    private void Y(short arg0, int arg1, char arg2, W8 arg3) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v32;
            long v33;
            int v43;
            long v52;
            long v57;
            long v59;
            long v62;
            long v67;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v110;
            long v118;
            long v121;
            long v123;
            long v129;
            long v131;
            long v134;
            long v136;
            long v141;
            long v142;
            long v146;
            long v152;
            long v154;
            long v161;
            long v166;
            long v175;
            long v177;
            long v183;
            long v188;
            long v189;
            long v190;
            long v191;
            long v194;
            long v195;

        v191 = 48;
        v189 = (arg2 | (((long)arg0) << 48)) | (((long)arg1) << 16);
        if (Gc.class == 0) {
            // goto LABEL_4;
        }
        if (Gc.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = v189 ^ Gc.a;
        if (((int)(NativeSupport.raw(82201, v188))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v57 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v59 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v59[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v59[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v57.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v74 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v83 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v85 = new Object[3];
            v85[0] = v57;
            v85[1] = "\u00da";
            v85[2] = v83;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v188 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v188 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v91 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 82201, v91);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v189 = (int)(v23.booleanValue());
        if (((int)(NativeSupport.raw(82202, v188))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v94 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v96 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v96[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v96[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v96[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v102 = MethodType.methodType();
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
            v94.findStatic();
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
            v110 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v110[0] = Object.class;
            v110[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v118 = GetStaticObjectField(Long.class);
            v110[2] = v118;
            v110[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v121 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v123 = new Object[3];
            v123[0] = v94;
            v123[1] = "\u00f3";
            v123[2] = v121;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v188 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v188 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v129 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 82202, v129);
        }
        v27 = new Object[4];
        v27[0] = self.U;
        v27[1] = arg3;
        v32 = Long.valueOf();
        v27[2] = v32;
        v33 = Long.valueOf();
        v27[3] = v33;
        InternalUtil.invokeSpread();
        if (arg3 == 0) {
            // goto LABEL_161;
        }
        v190 = arg3.j0();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v190 != 0) {
            v190 = v190.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v194 = v189;
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
            v195 = arg2;
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_4;
                }
                if (v190 == 0) {
                    // goto LABEL_161;
                }
                v189 = (int)(v190.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v189) == 0) {
                    // goto LABEL_4;
                }
                if (self.next == 0) {
                    // goto LABEL_4;
                }
                if (v190 == 0) {
                    // goto LABEL_161;
                }
                v189 = v190.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (ad.class == 0) {
                    // goto LABEL_4;
                }
                if ((v189 instanceof ad) == 0) {
                    break;
                }
                if (W8.class == 0) {
                    // goto LABEL_146;
                }
                if (self.jm == 0) {
                    // goto LABEL_146;
                }
                if (arg3 == 0) {
                    // goto LABEL_144;
                }
                v189 = arg3.jm();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                if (ad.class == 0) {
                    // goto LABEL_146;
                }
                if (self.GG == 0) {
                    // goto LABEL_146;
                }
                if (v189 == 0) {
                    // goto LABEL_144;
                }
                v190 = v189.GG();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                if (List.class == 0) {
                    // goto LABEL_146;
                }
                if (self.contains == 0) {
                    // goto LABEL_146;
                }
                if (v189 == 0) {
                    // goto LABEL_144;
                }
                v189 = v189.contains(v190);
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                v190 = v195;
                if (((int)v189) != 0) {
                    if (self == 0) {
                        v52 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_194;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_146;
                        }
                    }
                    if (Gc.class == 0) {
                        // goto LABEL_146;
                    }
                    if (self.C == 0) {
                        // goto LABEL_146;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_146;
                    }
                    if (ad.class == 0) {
                        // goto LABEL_146;
                    }
                    if (self.PJ == 0) {
                        // goto LABEL_146;
                    }
                    if (v189 == 0) {
                        // goto LABEL_144;
                    }
                    v190 = v189.PJ();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_146;
                    }
                    if (Consumer.class == 0) {
                        // goto LABEL_146;
                    }
                    if (self.accept == 0) {
                        // goto LABEL_146;
                    }
                    if (self.C == 0) {
                        // label LABEL_144:
                        v52 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_146:
                            v131 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_194:
                            v131 = NativeSupport.raw(a1);
                        }
                        v134 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v131, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(82203, v188))) != 0) {
                                    // goto LABEL_150;
                                }
                                v152 = Object.lookup();
                                v154 = new Class[3];
                                v154[0] = MethodHandles.Lookup.class;
                                v154[1] = String.class;
                                v154[2] = MethodType.class;
                                v161 = MethodType.methodType();
                                v152.findStatic();
                                v166 = new Class[3];
                                v166[0] = Object.class;
                                v166[1] = Long.TYPE;
                                v166[2] = Long.TYPE;
                                v175 = MethodType.methodType();
                                v177 = new Object[3];
                                v177[0] = v152;
                                v177[1] = "\u00da";
                                v177[2] = v175;
                                v188 = InternalUtil.invokeMethodHandle();
                                v188 = InternalUtil.spreadOf();
                                v183 = NewGlobalRef(v188);
                                v188 = sub_46EF4360ED20(a1, 82203, v183);
                                // label LABEL_150:
                                v136 = new Object[3];
                                v136[0] = v131;
                                v141 = Long.valueOf();
                                v136[1] = v141;
                                v142 = Long.valueOf();
                                v136[2] = v142;
                                v146 = InternalUtil.invokeSpread();
                                if (v146 == 0) {
                                    // goto LABEL_161;
                                }
                                Throw();
                                // goto LABEL_4;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        Throw(v131);
                        // goto LABEL_4;
                    }
                    v146.accept(&0x6BA49AF16768C859);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_146;
                    }
                }
                v189 = v194;
                if (((int)v194) == 0) {
                    if (0 >= 0xFF) {
                    } else {
                        ++v43;
                    }
                    continue;
                }
                // goto LABEL_4;
            }
        } else {
            // label LABEL_161:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef39032a40  ((Ljava/lang/Throwable;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$syncLoadout$0(Throwable arg0) {
        return null;
    }

    // native EA: 0x46ef39032a50  ((Ljava/lang/Throwable;)La/Mt;)
    // lift confidence: medium
    private static Mt lambda$saveEmoteWheel$0(Throwable arg0) {
        return null;
    }

    // native EA: 0x46ef39032a60  ((Ljava/lang/Throwable;)La/c;)
    // lift confidence: medium
    private static c lambda$unequip$0(Throwable arg0) {
        return null;
    }

    // native EA: 0x46ef39032a70  ((Ljava/lang/Throwable;)La/c;)
    // lift confidence: medium
    private static c lambda$equip$0(Throwable arg0) {
        return null;
    }

    // native EA: 0x46ef39032a80  ((Ljava/lang/Throwable;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$refreshCatalog$0(Throwable arg0) {
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39032a90  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39032aa0  ((JJ)I)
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
        if (Gc.class == 0) {
            // goto LABEL_138;
        }
        if (Gc.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Gc.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Gc.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Gc.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Gc.class == 0) {
            // goto LABEL_138;
        }
        if (Gc.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Gc.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Gc.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Gc.b[0] != 0) && ((Gc.b[0] instanceof String) != 0)) {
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
                    v62 = ((-45) + ((v5 >> 35) & 0x7F)) + ((((-45) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Gc.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Gc.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Gc.b[0].toCharArray();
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
                        if (Gc.class == 0) {
                            break;
                        }
                        if (Gc.c == 0) {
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
                        if (Gc.c == 0) {
                            // goto LABEL_135;
                        }
                        Gc.c[(int)v6] = v50;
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

    // native EA: 0x46ef39033ac0  (()V)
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
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            Object[] v129 = new Object[3];
            Object[] v131 = new Object[4];
            Object[] v133 = new Object[8];
            Object[] v136 = new Object[8];
            Object[] v139 = new Object[8];
            Object[] v142 = new Object[4];
            Object[] v143 = new Object[6];
            Object[] v144 = new Object[6];
            Object[] v145 = new Object[6];
            Object[] v146 = new Object[6];
            Object[] v147 = new Object[13];

        if (((int)(NativeSupport.raw(82204, v105))) != 0) {
            if (Gc.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x47007D0073002A);
            v105 = v35.intern();
            v37 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 82204, v37);
            if (Gc.b == 0) {
                // goto LABEL_70;
            }
        }
        Gc.b[0] = v105;
        if (((int)(NativeSupport.raw(82205, v104))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x75000E003B007B);
            v104 = v39.intern();
            v41 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 82205, v41);
        }
        Gc.b[1] = v104;
        if (((int)(NativeSupport.raw(82206, v103))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x4C0078006B006B);
            v103 = v42.intern();
            v44 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 82206, v44);
        }
        Gc.b[2] = v103;
        Gc.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(82207, v102))) != 0) {
            if (Gc.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v102 = v45.intern();
            v47 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 82207, v47);
            if (Gc.c == 0) {
                // goto LABEL_70;
            }
        }
        Gc.c[3] = v102;
        if (((int)(NativeSupport.raw(82208, v101))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x6B001E001D0017);
            v101 = v48.intern();
            v50 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 82208, v50);
        }
        Gc.b[4] = v101;
        Gc.b[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(82209, v100))) != 0) {
            if (Gc.c != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v100 = v51.intern();
            v53 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 82209, v53);
            if (Gc.c != 0) {
                // label LABEL_36:
                Gc.c[5] = v100;
                if (((int)(NativeSupport.raw(82210, v99))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x50006D0050001D);
                    v99 = v54.intern();
                    v56 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 82210, v56);
                }
                Gc.b[6] = v99;
                if (((int)(NativeSupport.raw(82211, v98))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0xE00030025007D);
                    v98 = v57.intern();
                    v59 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 82211, v59);
                }
                Gc.b[7] = v98;
                if (((int)(NativeSupport.raw(82212, v97))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v97 = v60.intern();
                    v62 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 82212, v62);
                }
                Gc.b[8] = v97;
                if (((int)(NativeSupport.raw(82213, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v96 = v63.intern();
                    v65 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 82213, v65);
                }
                Gc.b[9] = v96;
                if (((int)(NativeSupport.raw(82214, v95))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v95 = v66.intern();
                    v68 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 82214, v68);
                }
                Gc.b[10] = v95;
                if (((int)(NativeSupport.raw(82215, v94))) != 0) {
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
                    v94 = v69.intern();
                    v71 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 82215, v71);
                }
                Gc.b[11] = v94;
                if (((int)(NativeSupport.raw(82216, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v93 = v72.intern();
                    v74 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 82216, v74);
                }
                Gc.b[12] = v93;
                if (((int)(NativeSupport.raw(82217, v92))) != 0) {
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
                    v75 = NativeSupport.newString(stack);
                    v92 = v75.intern();
                    v77 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 82217, v77);
                }
                Gc.b[13] = v92;
                if (((int)(NativeSupport.raw(82218, v91))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v91 = v78.intern();
                    v80 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 82218, v80);
                }
                Gc.b[14] = v91;
                if (((int)(NativeSupport.raw(82219, v90))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v90 = v81.intern();
                    v83 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 82219, v83);
                }
                Gc.b[15] = v90;
                if (((int)(NativeSupport.raw(82220, v89))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v89 = v85.intern();
                    v87 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 82220, v87);
                }
                Gc.b[16] = v89;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef39035810  ((JJ)Ljava/lang/Class;)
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

        v53 = Gc.a(arg0);
        v54 = v53;
        if (Gc.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Gc.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Gc.b[0] == 0) || (v15 = Gc.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Gc.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Gc.class == 0) {
            // goto LABEL_41;
        }
        if (Gc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Gc.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Gc.class, Gc.c);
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
        if (Gc.class == 0) {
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
        if (Gc.class == 0) {
            // goto LABEL_41;
        }
        if (Gc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Gc.class, Gc.b);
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

    // native EA: 0x46ef39035ff0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39036470  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Gc.class == 0) {
            // goto LABEL_4;
        }
        if (Gc.a == 0) {
            // goto LABEL_4;
        }
        v30 = Gc.a(arg0);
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
                if (Gc.class == 0) {
                    // goto LABEL_4;
                }
                if (Gc.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Gc.b(v30);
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

    // native EA: 0x46ef39036850  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Gc.class == 0) {
            // goto LABEL_4;
        }
        if (Gc.a == 0) {
            // goto LABEL_4;
        }
        v150 = Gc.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gc.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Gc.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Gc.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Gc.b[0] != 0) {
            v16 = Gc.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Gc.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Gc.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Gc.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Gc.c[0] != 0) {
                        v150 = Gc.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Gc.c[0] != 0) {
                            v150 = Gc.c[0].substring(v151);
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
                            if (Gc.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Gc.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Gc.b(v150);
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
                            if (Gc.c[0] != 0) {
                                v150 = Gc.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Gc.c[0] != 0) {
                                    v150 = Gc.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Gc.c[0] != 0) {
                                        v150 = Gc.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Gc.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Gc.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Gc.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Gc.b == 0) {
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
                                                if (Gc.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Gc.b[(int)v151] = v124;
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
                                                        if (Gc.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Gc.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Gc.b(v150);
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
                                            if (Gc.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Gc.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(82221, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 82221, v94);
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
                                                if (((int)(NativeSupport.raw(82222, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 82222, v148);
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
                                            if (Gc.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Gc.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Gc.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Gc.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Gc.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Gc.b(&0x22A6079C1AEB3);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Gc.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Gc.class == 0) {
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
        v108 = Gc.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Gc.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Gc.b[0].getKey();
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

    // native EA: 0x46ef39038860  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39038fe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Gc.class == 0) {
            // goto LABEL_4;
        }
        if (Gc.a == 0) {
            // goto LABEL_4;
        }
        v37 = Gc.a(arg0);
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
                if (Gc.class == 0) {
                    // goto LABEL_4;
                }
                if (Gc.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Gc.b(v37);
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

    // native EA: 0x46ef39039440  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Gc.class == 0) {
            // goto LABEL_4;
        }
        if (Gc.a == 0) {
            // goto LABEL_4;
        }
        v315 = Gc.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gc.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Gc.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Gc.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Gc.b[0] == 0) || (v16 = Gc.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Gc.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Gc.b[0] != 0) {
                v315 = Gc.b[0].getKey();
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
        if (Gc.class == 0) {
            // goto LABEL_4;
        }
        if (Gc.b == 0) {
            // goto LABEL_4;
        }
        v315 = Gc.b(v315);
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
                if (Gc.class == 0) {
                    // goto LABEL_4;
                }
                if (Gc.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Gc.b(v315);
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
        if (Gc.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Gc.a == 0) {
                // goto LABEL_4;
            }
            v315 = Gc.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(82223, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 82223, v105);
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
                v315 = Gc.b(&0x22A6079C1AEB3);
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
                            if (Gc.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Gc.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Gc.b(v315);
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
                        if (Gc.b == 0) {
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
                        if (Gc.b == 0) {
                            // goto LABEL_289;
                        }
                        Gc.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(82224, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 82224, v172);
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
                        if (((int)(NativeSupport.raw(82225, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 82225, v197);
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
                        if (Gc.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Gc.b[0].getName();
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
                        if (Gc.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Gc.b[0].getName();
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
                                if (((int)(NativeSupport.raw(82226, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 82226, v223);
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
                        if (Gc.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Gc.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Gc.b(&0x22A6079C1AEB3);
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
            if (Gc.class == 0) {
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

    // native EA: 0x46ef3903c960  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 71)) > 0x25) || (, !(_bittest64(&0x2000001001, (int)(v139 - 71))))) {
            if (((int)v139) != 209) {
                if (Gc.class == 0) {
                    // goto LABEL_19;
                }
                if (Gc.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Gc.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Gc.class, Gc.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Gc.b == 0) {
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
                v139 = NativeSupport.raw(a1, Gc.class, Gc.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Gc.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Gc.class, Gc.a, arg4);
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
                                    if (v139 == 218) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 243) {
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
        if (Gc.class == 0) {
            // goto LABEL_19;
        }
        if (Gc.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Gc.class, Gc.c, arg4);
        v20 = env;
        if (Gc.b == 0) {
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
        v139 = NativeSupport.raw(a1, Gc.class, Gc.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Gc.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Gc.class, Gc.a, arg4);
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
                            case 'G':
                                // [stmt char_literal] 'G'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'S':
                                // [stmt char_literal] 'S'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'l':
                                // [stmt char_literal] 'l'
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
        if (((int)(NativeSupport.raw(82227, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 82227, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(82228, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 82228, v111);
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
        if (((int)(NativeSupport.raw(82229, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 82229, v114);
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

    // native EA: 0x46ef3903e7a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Gc.a(arg0);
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

    // native EA: 0x46ef3903ee50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Gc.class == 0) {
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
        if (Gc.class == 0) {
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
        if (((int)(NativeSupport.raw(82230, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 82230, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(82231, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 82231, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(82232, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 82232, v79);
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
            super.<init>(v86, Gc.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39040000  (()V)
    // lift confidence: low
    private static void _96a1384b2239ffa1763a7bdf3e1eeff3() {
            long v5;
            long v22;
            long v34;
            long v38;

        v5 = Object.lookup();
        if (v5 == 0) {
            // goto LABEL_37;
        }
        v34 = v5.lookupClass();
        v34 = odd.Uv(v34);
        Gc.a = v34;
        v34 = 17;
        v34 = new Object[(int)v34];
        if (v34 == 0) {
            return;
        }
        Gc.b = v34;
        v34 = 17;
        v34 = new String[(int)v34];
        if (v34 == 0) {
            return;
        }
        Gc.c = v34;
        Gc.a();
        v22 = new v();
        if (v22 == 0) {
            return;
        }
        v38 = List.of();
        if (v22 != 0) {
            super.<init>(&0);
            Gc.f = v22;
        } else {
            // label LABEL_37:
        }
    }

}
