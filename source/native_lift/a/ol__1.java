package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ol
public class ol {

    private static String J; // Ljava/lang/String;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public ol() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3dcdd360  ((Ljava/lang/Throwable;)V)
    // lift confidence: low
    public static void X(Throwable arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            byte v34;
            long v41;
            long v42;
            long v44;
            long v46;
            long v49;
            long v55;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v76;
            long v77;
            long v86;
            long v87;
            long v89;
            long v94;
            long v95;
            long v99;
            long v102;
            long v104;
            long v111;
            long v116;
            long v125;
            long v127;
            long v133;
            long v135;
            long v140;
            long v141;
            long v142;
            long v143;
            long v144;

        v9 = ol.a ^ 0x1E3F6B138BB9;
        v142.m256i_i64[1] = 0x7A4708E38D5A;
        v142.m256i_i64[0] = v9;
        if (((int)(NativeSupport.raw(24604, v140))) == 0) {
            v44 = Object.lookup();
            return;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v55 = MethodType.methodType();
            v144 = v44.findStatic();
            return;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "\u00c5";
            v69[2] = v67;
            v140 = InternalUtil.invokeMethodHandle();
            v140 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(a1, 24604, v75);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v142.m256i_i64[0] = ol.a ^ 0x647863F006E3;
        v142.m256i_i64[1] = arg0;
        v142.m256i_i32[4] = 2;
        v142.m256i_i64[2] = new Object[v142.m256i_u32[4]];
        if (v142.m256i_i64[2] == 0) {
            return;
        }
        *(v142.m256i_u64[2]) = *(v142.m256i_u64[1]);
        v23 = *(v142.m256i_u64[2]);
        v142.m256i_i64[1] = v142.m256i_i64[3];
        v142.m256i_i64[2] = v142.m256i_i64[3];
        v143 = 1;
        v142.m256i_i64[3] = v143;
        if (v142.m256i_i64[1] == 0) {
            // goto LABEL_93;
        }
        *((v23) + 1)[0] = /*value unresolved*/ null;
        *(v142.m256i_u64[1]) = *v142.m256i_i8;
        v142.m256i_i64[0] = v142.m256i_i64[2];
        *(v142.m256i_u64[2]) = *(v142.m256i_u64[1]);
        v142.m256i_i64[1] = v142.m256i_i64[3];
        v142.m256i_i64[2] = Long.valueOf(v142.m256i_u64[2]);
        v142.m256i_i32[6] = 0;
        v142.m256i_i64[2] = v142.m256i_i64[3];
        v142.m256i_i64[3] = v142.m256i_i64[2];
        v142.m256i_i64[1][0] = /*value unresolved*/ null;
        v142.m256i_i64[0] = ol.d(v142);
        if (VJ.class == 0) {
            v76 = NativeSupport.exceptionOccurred();
            v77 = env;
            // goto LABEL_68;
        }
        if (v142.m256i_i64[0] != 0) {
            v34 = v142.m256i_i64[0] instanceof VJ;
            v141 = v34 != 0;
            v142.m256i_i64[0] = v21;
            if (v21 == 0) {
                if (v34 != 0) {
                    if ((v142.m256i_i64[0] instanceof VJ) == 0) {
                        // goto LABEL_94;
                    }
                    v142.m256i_i64[0] = v142.m256i_i64[0];
                    if (v142.m256i_i64[0] != 0) {
                        v142.m256i_i32[0] = v142.m256i_i64[0].c();
                        v41 = env;
                        if (ol.v == 0) {
                            v42 = NativeSupport.raw(a1);
                            // goto LABEL_126;
                        }
                        NativeSupport.raw(a1, ol.class, ol.v, v142);
                        if (0 == 0) {
                            return;
                        }
                        // goto LABEL_71;
                        v42 = NativeSupport.exceptionOccurred();
                        // label LABEL_126:
                        v135 = env;
                        if ((NativeSupport.raw(a1, v42, VJ.class)) == 0) {
                            // goto LABEL_69;
                        }
                        // goto LABEL_81;
                        NativeSupport.raw(a1);
                        // goto LABEL_69;
                    } else {
                        v86 = env;
                        if (NullPointerException.class == 0) {
                            v87 = NativeSupport.raw(a1);
                            // label LABEL_79:
                            v77 = env;
                            if ((NativeSupport.raw(a1, v87)) != 0) {
                                // label LABEL_81:
                                v142.m256i_i64[0] = 0xCBA1261D3560E087;
                                v142.m256i_i64[1] = v9;
                                if (((int)(NativeSupport.raw(24607, v140))) == 0) {
                                    v102 = Object.lookup();
                                    return;
                                    v104 = new Class[3];
                                    v104[0] = MethodHandles.Lookup.class;
                                    v104[1] = String.class;
                                    v104[2] = MethodType.class;
                                    v111 = MethodType.methodType();
                                    return;
                                    v102.findStatic();
                                    return;
                                    v116 = new Class[3];
                                    v116[0] = Object.class;
                                    v116[1] = Long.TYPE;
                                    v116[2] = Long.TYPE;
                                    v125 = MethodType.methodType();
                                    v127 = new Object[3];
                                    v127[0] = v102;
                                    v127[1] = "\u00c5";
                                    v127[2] = v125;
                                    v140 = InternalUtil.invokeMethodHandle();
                                    v140 = InternalUtil.spreadOf();
                                    v133 = NewGlobalRef(v140);
                                    v140 = sub_46EF4360ED20(a1, 24607, v133);
                                }
                                v89 = new Object[3];
                                v89[0] = v87;
                                v94 = Long.valueOf();
                                v89[1] = v94;
                                v95 = Long.valueOf();
                                v89[2] = v95;
                                v99 = InternalUtil.invokeSpread();
                                if (v99 != 0) {
                                    Throw();
                                    return;
                                }
                                // label LABEL_93:
                                // label LABEL_94:
                                return;
                            }
                            // label LABEL_69:
                            Throw(v87);
                            return;
                            // label LABEL_68:
                            NativeSupport.raw(a1);
                            // goto LABEL_69;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v87 = NativeSupport.exceptionOccurred();
                    // goto LABEL_79;
                }
                // label LABEL_71:
                v141 = -1;
            }
        } else {
            v141 = 0;
            v142.m256i_i64[0] = v21;
            if (v21 == 0) {
                // goto LABEL_71;
            }
        }
        ol.v(v141);
    }

    // native EA: 0x46ef3dcded60  ((Ljava/lang/Object;)Ljava/util/function/Function;)
    // lift confidence: medium
    public static Function y(Object arg0) {
            long v6;
            long v11;
            long v15;
            long v20;
            long v27;
            long v30;
            long v32;
            long v33;
            long v35;
            long v38;
            long v46;
            long v50;
            long v54;
            long v57;
            long v63;
            long v64;
            long v70;
            long v71;
            long v72;

        if (((int)(NativeSupport.raw(24609, v70))) == 0) {
            v11 = Object.lookup();
            v15 = new Class[1];
            v15[0] = Object.class;
            v20 = MethodType.methodType();
            v27 = new Class[2];
            v27[0] = Object.class;
            v30 = env;
            NativeSupport.raw(a1, v27, 1);
            v64 = (int)(((int)(v27 >>> 32)) >>> 32);
            v32 = MethodType.methodType();
            v64 = 6;
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = new Class[1];
            v35[0] = Throwable.class;
            v72 = MethodType.methodType();
            return null;
            v38 = new Class[6];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v38[3] = MethodType.class;
            v38[4] = MethodHandle.class;
            v38[5] = MethodType.class;
            v46 = MethodType.methodType();
            return null;
            v71 = v11.findStatic();
            return null;
            v50 = new Class[1];
            v50[0] = Object.class;
            v54 = MethodType.methodType();
            v57 = new Object[6];
            v57[0] = v11;
            v57[1] = "apply";
            v57[2] = v54;
            v57[3] = v20;
            v57[4] = v33;
            v57[5] = v72;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 24609, v63);
        }
        v6 = new Object[1];
        v6[0] = arg0;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3dcdf870  ((Ljava/lang/Object;Ljava/lang/String;)Ljava/util/function/Function;)
    // lift confidence: medium
    public static Function N(Object arg0, String arg1) {
            long v11;
            long v15;
            long v20;
            long v24;
            long v25;
            long v30;
            long v34;
            long v39;
            long v40;
            long v43;
            long v45;
            long v47;
            long v52;
            long v55;
            long v62;
            long v68;
            long v73;
            long v75;
            long v77;
            long v83;
            long v84;
            long v92;
            long v93;
            long v94;

        if (((int)(NativeSupport.raw(24611, v93))) == 0) {
            v20 = Object.lookup();
            v24 = new Class[1];
            v25 = env;
            NativeSupport.raw(a1, v24, 0, Object.class);
            v30 = MethodType.methodType();
            v34 = new Class[4];
            v34[0] = String.class;
            v39 = env;
            v40 = NativeSupport.raw(a1, Long.class);
            v34[1] = v40;
            v34[2] = Object.class;
            v43 = env;
            NativeSupport.raw(a1, v34, 3);
            v84 = (int)(((int)(v34 >>> 32)) >>> 32);
            v45 = MethodType.methodType();
            v84 = 6;
            v94 = MethodHandleNatives.linkMethodHandleConstant();
            v47 = new Class[1];
            v47[0] = Throwable.class;
            v92 = MethodType.methodType();
            v52 = new Class[6];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v52[3] = MethodType.class;
            v52[4] = MethodHandle.class;
            v52[5] = MethodType.class;
            v62 = MethodType.methodType();
            v20.findStatic();
            return null;
            v68 = new Class[3];
            v68[0] = String.class;
            v68[1] = Long.TYPE;
            v73 = env;
            NativeSupport.raw(a1, v68, 2);
            v75 = MethodType.methodType();
            v77 = new Object[6];
            v77[0] = v20;
            v77[1] = "apply";
            v77[2] = v75;
            v77[3] = v30;
            v77[4] = v94;
            v77[5] = v92;
            v93 = InternalUtil.invokeMethodHandle();
            v93 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v93);
            v93 = sub_46EF4360ED20(a1, 24611, v83);
        }
        v11 = new Object[3];
        v11[0] = arg1;
        v15 = Long.valueOf();
        v11[1] = v15;
        v11[2] = arg0;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3dce0630  ((Ljava/lang/String;)Ljava/util/function/Function;)
    // lift confidence: medium
    public static Function B(String arg0) {
            long v9;
            long v13;
            long v17;
            long v22;
            long v26;
            long v31;
            long v47;
            long v49;
            long v50;
            long v52;
            long v57;
            long v60;
            long v67;
            long v73;
            long v78;
            long v85;
            long v89;
            long v95;
            long v96;
            long v103;
            long v104;
            long v105;
            long v107;

        if (((int)(NativeSupport.raw(24612, v105))) == 0) {
            v22 = Object.lookup();
            v26 = new Class[1];
            v26[0] = Object.class;
            v31 = MethodType.methodType();
            v104 = new Class[4];
            v104[0] = Short.TYPE;
            v104[1] = Long.TYPE;
            v104[2] = String.class;
            v47 = env;
            NativeSupport.raw(a1, v104, 3);
            v96 = (int)(((int)(v104 >>> 32)) >>> 32);
            v49 = MethodType.methodType();
            v96 = 6;
            v50 = MethodHandleNatives.linkMethodHandleConstant();
            v52 = new Class[1];
            v52[0] = Throwable.class;
            v107 = MethodType.methodType();
            v57 = new Class[6];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v57[3] = MethodType.class;
            v57[4] = MethodHandle.class;
            v57[5] = MethodType.class;
            v67 = MethodType.methodType();
            v103 = v22.findStatic();
            return null;
            v73 = new Class[3];
            v78 = env;
            NativeSupport.raw(a1, v73, 0, Short.TYPE);
            v73[1] = Long.TYPE;
            v73[2] = String.class;
            v85 = MethodType.methodType();
            v89 = new Object[6];
            v89[0] = v22;
            v89[1] = "apply";
            v89[2] = v85;
            v89[3] = v31;
            v89[4] = v50;
            v89[5] = v107;
            v105 = InternalUtil.invokeMethodHandle();
            v105 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(a1, 24612, v95);
        }
        v9 = new Object[3];
        v13 = Short.valueOf();
        v9[0] = v13;
        v17 = Long.valueOf();
        v9[1] = v17;
        v9[2] = arg0;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3dce1600  ((Ljava/util/concurrent/CompletableFuture;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public static CompletableFuture E(CompletableFuture arg0) {
            long v9;
            long v16;
            long v20;
            long v25;
            long v32;
            long v35;
            long v37;
            long v38;
            long v40;
            long v43;
            long v46;
            long v54;
            long v57;
            long v61;
            long v67;
            long v69;
            long v71;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;

        if (((int)(NativeSupport.raw(24614, v76))) == 0) {
            v16 = Object.lookup();
            v20 = new Class[1];
            v20[0] = Object.class;
            v25 = MethodType.methodType();
            v32 = new Class[1];
            v35 = env;
            NativeSupport.raw(a1, v32, 0);
            v69 = (int)(((int)(v32 >>> 32)) >>> 32);
            v37 = MethodType.methodType();
            v69 = 6;
            v38 = MethodHandleNatives.linkMethodHandleConstant();
            v40 = new Class[1];
            v40[0] = L6.class;
            v79 = MethodType.methodType();
            return null;
            v43 = new Class[6];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v43[3] = MethodType.class;
            v43[4] = MethodHandle.class;
            v43[5] = MethodType.class;
            v54 = MethodType.methodType();
            return null;
            v75 = v16.findStatic();
            return null;
            v71 = new Class[0];
            v57 = MethodType.methodType();
            v61 = new Object[6];
            v61[0] = v16;
            v61[1] = "apply";
            v61[2] = v57;
            v61[3] = v25;
            v61[4] = v38;
            v61[5] = v79;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 24614, v67);
        }
        new Object[0];
        v9 = InternalUtil.invokeSpread();
        v77 = arg0.thenApply(v9);
        v78 = ol.y(&0);
        if (v77 != 0) {
            v77 = v77.exceptionally(v78);
            return null;
        }
        // goto LABEL_60;
    }

    // native EA: 0x46ef3dce22f0  ((Ljava/util/concurrent/CompletableFuture;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public static CompletableFuture G(CompletableFuture arg0) {
            long v9;
            long v19;
            long v23;
            long v28;
            long v39;
            long v41;
            long v42;
            long v44;
            long v49;
            long v52;
            long v59;
            long v62;
            long v66;
            long v72;
            long v74;
            long v76;
            long v80;
            long v81;
            long v82;
            long v83;
            long v85;

        if (((int)(NativeSupport.raw(24615, v82))) == 0) {
            v19 = Object.lookup();
            v23 = new Class[1];
            v23[0] = Object.class;
            v28 = MethodType.methodType();
            v80 = new Class[1];
            v39 = env;
            NativeSupport.raw(a1, v80, 0);
            v74 = (int)(((int)(v80 >>> 32)) >>> 32);
            v41 = MethodType.methodType();
            v74 = 6;
            v42 = MethodHandleNatives.linkMethodHandleConstant();
            v44 = new Class[1];
            v44[0] = L6.class;
            v85 = MethodType.methodType();
            v49 = new Class[6];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v49[3] = MethodType.class;
            v49[4] = MethodHandle.class;
            v49[5] = MethodType.class;
            v59 = MethodType.methodType();
            return null;
            v81 = v19.findStatic();
            return null;
            v76 = new Class[0];
            v62 = MethodType.methodType();
            v66 = new Object[6];
            v66[0] = v19;
            v66[1] = "apply";
            v66[2] = v62;
            v66[3] = v28;
            v66[4] = v42;
            v66[5] = v85;
            v82 = InternalUtil.invokeMethodHandle();
            v82 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(a1, 24615, v72);
        }
        new Object[0];
        v9 = InternalUtil.invokeSpread();
        v83 = arg0.thenApply(v9);
        if (v83 != 0) {
            v83 = v83.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_64;
    }

    // native EA: 0x46ef3dce30b0  ((La/L6;)V)
    // lift confidence: low
    public static void d(L6 arg0) {
            long v9;
            long v14;
            long v16;
            long v18;
            long v19;
            long v21;
            long v25;
            long v28;

        if (L6.class == 0) {
            v14 = NativeSupport.exceptionOccurred();
            v16 = env;
            if (VJ.class != 0) {
                if ((NativeSupport.raw(a1, v14, VJ.class)) != 0) {
                    // goto LABEL_27;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v14);
            return;
        }
        if (self.Uq == 0) {
            // goto LABEL_24;
        }
        if (arg0 == 0) {
            // goto LABEL_22;
        }
        v28 = arg0.Uq();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (ol.class == 0) {
            // goto LABEL_24;
        }
        if (ol.class == 0) {
            // goto LABEL_24;
        }
        v9 = env;
        if (ol.v == 0) {
            v19 = NativeSupport.raw(a1);
            // goto LABEL_25;
        }
        NativeSupport.raw(a1, ol.class, ol.v, v28);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (L6.class == 0) {
            // goto LABEL_24;
        }
        if (self.U0 == 0) {
            // goto LABEL_24;
        }
        if (arg0 == 0) {
            // label LABEL_22:
            v18 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_24:
            v19 = NativeSupport.exceptionOccurred();
            // goto LABEL_25;
            v19 = NativeSupport.raw(a1);
            // label LABEL_25:
            v21 = env;
            if (VJ.class != 0) {
                if ((NativeSupport.raw(a1, v19, VJ.class)) != 0) {
                    // label LABEL_27:
                    v28 = ol.a(v19);
                    if (v28 == 0) {
                        return;
                    }
                    v25 = env;
                    // label LABEL_34:
                    NativeSupport.raw(a1);
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v25 = env;
            // goto LABEL_34;
        }
        v28 = v28.U0();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (((int)v28) != 0) {
            if (ol.class == 0) {
                // goto LABEL_24;
            }
            if (ol.class == 0) {
                // goto LABEL_24;
            }
            if (ol.W == 0) {
                // goto LABEL_24;
            }
            ol.W();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
        }
    }

    // native EA: 0x46ef3dce35c0  (()V)
    // lift confidence: low
    public static void W() {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x573, ExceptionClear x188, ExceptionOccurred x80, GetArrayLength x28, GetStaticLongField x1, GetStaticObjectField x168, IsInstanceOf x119, NewGlobalRef x57, NewIntArray x1, NewObjectArray x228, NewStringUTF x114, SetIntArrayRegion x28, SetObjectArrayElement x578, Throw x82, ThrowNew x31
        return;
    }

    // native EA: 0x46ef3dd08b10  ((Ljava/lang/Throwable;)Ljava/lang/String;)
    // lift confidence: low
    public static String X(Throwable arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v38;
            long v41;
            long v49;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            byte v73;
            long v77;
            long v79;
            long v81;
            long v83;
            long v84;
            long v87;
            long v88;
            long v94;
            long v95;
            long v99;
            long v101;
            long v102;
            long v104;
            long v111;
            long v113;
            long v118;
            long v119;
            long v124;
            long v126;
            long v129;
            long v130;
            long v133;
            long v135;
            long v140;
            long v141;
            long v145;
            long v146;
            long v150;
            long v152;
            long v159;
            long v164;
            long v173;
            long v175;
            long v181;
            long v183;
            long v184;
            long v186;
            long v188;
            long v194;
            long v199;
            long v203;
            long v205;
            long v206;
            long v207;
            Object[] v208 = new Object[2];

        v9 = ol.a ^ 0x69DFDA6B5C1A;
        v206.m256i_i64[1] = 0xDA7B99B5AF9;
        v206.m256i_i64[0] = v9;
        if (((int)(NativeSupport.raw(24623, v203))) == 0) {
            v38 = Object.lookup();
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            return null;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "\u00c5";
            v65[2] = v63;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 24623, v71);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v206.m256i_i64[0] = ol.a ^ 0x647863F006E3;
        v206.m256i_i64[1] = arg0;
        v206.m256i_i32[4] = 2;
        v206.m256i_i64[2] = new Object[v206.m256i_u32[4]];
        if (v206.m256i_i64[2] == 0) {
            return null;
        }
        *(v206.m256i_u64[2]) = *(v206.m256i_u64[1]);
        v23 = *(v206.m256i_u64[2]);
        v206.m256i_i64[1] = v206.m256i_i64[3];
        v206.m256i_i64[2] = v206.m256i_i64[3];
        v207 = 1;
        v206.m256i_i64[3] = v207;
        if (v206.m256i_i64[1] == 0) {
            // label LABEL_138:
            // label LABEL_139:
            return null;
        }
        *((v23) + 1)[0] = /*value unresolved*/ null;
        *(v206.m256i_u64[1]) = *v206.m256i_i8;
        v206.m256i_i64[0] = v206.m256i_i64[2];
        *(v206.m256i_u64[2]) = *(v206.m256i_u64[1]);
        v206.m256i_i64[1] = v206.m256i_i64[3];
        v206.m256i_i64[2] = Long.valueOf(v206.m256i_u64[2]);
        v206.m256i_i32[6] = 0;
        v206.m256i_i64[2] = v206.m256i_i64[3];
        v206.m256i_i64[3] = v206.m256i_i64[2];
        v206.m256i_i64[1][0] = /*value unresolved*/ null;
        v206.m256i_i64[0] = ol.d(v206);
        v206.m256i_i64[0] = v21;
        if (v21 != 0) {
            // label LABEL_27:
            if ((v206.m256i_i64[0] instanceof VJ) == 0) {
                // goto LABEL_139;
            }
            if (v206.m256i_i64[0] != 0) {
                v205 = v206.m256i_i64[0].x();
                v206.m256i_i64[0] = v21;
                if (v21 != 0) {
                    return null;
                }
                if (v205 != 0) {
                    if (v206.m256i_i64[0] != 0) {
                        v205 = v206.m256i_i64[0].x();
                        return null;
                    } else {
                        v183 = env;
                        if (NullPointerException.class == 0) {
                            v184 = NativeSupport.raw(a1);
                            // label LABEL_173:
                            v77 = env;
                            if ((NativeSupport.raw(a1, v184)) == 0) {
                                // goto LABEL_177;
                            }
                            // goto LABEL_125;
                            // goto LABEL_176;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v184 = NativeSupport.exceptionOccurred();
                    // goto LABEL_173;
                }
                // goto LABEL_74;
            } else {
                v83 = env;
                if (NullPointerException.class == 0) {
                    v84 = NativeSupport.raw(a1);
                    // goto LABEL_82;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v84 = NativeSupport.exceptionOccurred();
            // label LABEL_82:
            v77 = env;
            if (VJ.class == 0) {
                // goto LABEL_176;
            }
            if ((NativeSupport.raw(a1, v84)) == 0) {
                // goto LABEL_177;
            }
            v206.m256i_i64[0] = 0x1C0251FD84183724;
            v206.m256i_i64[1] = v9;
            if (((int)(NativeSupport.raw(24633, v203))) != 0) {
                // label LABEL_85:
                v87 = env;
                v88 = NativeSupport.raw(a1, 3, Object.class, 0);
                v88[0] = v84;
                if (Long.class == 0) {
                    // goto LABEL_101;
                }
                if (Long.class == 0) {
                    // goto LABEL_101;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_101;
                }
                v94 = Long.valueOf();
                v88[1] = v94;
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                v95 = Long.valueOf();
                v88[2] = v95;
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_101;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_101;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_101;
                }
                v99 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                if (v99 != 0) {
                    Throw();
                    // label LABEL_101:
                    v102 = NativeSupport.exceptionOccurred();
                    // goto LABEL_123;
                }
                v186 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_101;
                v102 = NativeSupport.raw(a1);
                // label LABEL_123:
                v133 = env;
                if (VJ.class != 0) {
                    if ((NativeSupport.raw(a1, v102, VJ.class)) != 0) {
                        // label LABEL_125:
                        // goto LABEL_126;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_177:
                v146 = env;
                // goto LABEL_178;
                // label LABEL_122:
                v102 = NativeSupport.raw(a1);
                // goto LABEL_123;
            }
            if (Object.class == 0) {
                // goto LABEL_101;
            }
            if (lookup == 0) {
                // goto LABEL_101;
            }
            v101 = Object.lookup();
            // goto LABEL_101;
            v87 = env;
            if (Class.class == 0) {
                // goto LABEL_122;
            }
            v104 = NativeSupport.raw(a1, 3, Class.class, 0);
            v87 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_122;
            }
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v87 = env;
            if (String.class == 0) {
                // goto LABEL_122;
            }
            NativeSupport.raw(a1, v104, 1, String.class);
            v87 = env;
            if (MethodType.class == 0) {
                // goto LABEL_122;
            }
            NativeSupport.raw(a1, v104, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_101;
            }
            v111 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            // goto LABEL_101;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_101;
            }
            v113 = env;
            if (self.findStatic == 0) {
                v102 = NativeSupport.raw(a1);
                // goto LABEL_123;
            }
            v199 = NativeSupport.raw(a1, aBxes);
            v101.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v118 = env;
            v119 = NativeSupport.raw(a1, 3, Class.class, 0, v199, v111);
            v118 = env;
            NativeSupport.raw(a1, v119, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            v124 = env;
            if (Long.TYPE == 0) {
                v130 = NativeSupport.raw(a1);
                // goto LABEL_194;
            }
            v126 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v119[1] = v126;
            v119[2] = Long.TYPE;
            // label LABEL_121:
            // label LABEL_194:
            if ((v130 instanceof VJ) == 0) {
                v146 = env;
                // goto LABEL_178;
            }
            // label LABEL_126:
            v206.m256i_i64[0] = 0x1C0251FD84183724;
            v206.m256i_i64[1] = v9;
            if (((int)(NativeSupport.raw(24639, v203))) == 0) {
                v150 = Object.lookup();
                return null;
                v152 = new Class[3];
                v152[0] = MethodHandles.Lookup.class;
                v152[1] = String.class;
                v152[2] = MethodType.class;
                v159 = MethodType.methodType();
                return null;
                v150.findStatic();
                return null;
                v164 = new Class[3];
                v164[0] = Object.class;
                v164[1] = Long.TYPE;
                v164[2] = Long.TYPE;
                v173 = MethodType.methodType();
                v175 = new Object[3];
                v175[0] = v150;
                v175[1] = "\u00c5";
                v175[2] = v173;
                v203 = InternalUtil.invokeMethodHandle();
                v203 = InternalUtil.spreadOf();
                v181 = NewGlobalRef(v203);
                v203 = sub_46EF4360ED20(a1, 24639, v181);
            }
            v135 = new Object[3];
            v135[0] = v130;
            v140 = Long.valueOf();
            v135[1] = v140;
            v141 = Long.valueOf();
            v135[2] = v141;
            v145 = InternalUtil.invokeSpread();
            if (v145 != 0) {
                v146 = env;
                // label LABEL_178:
                NativeSupport.raw(a1);
                return null;
            }
            // goto LABEL_138;
            v118 = env;
            v188 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
            v188[0] = v101;
            v188[1] = "\u00c5";
            v188[2] = v129;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v194 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 24633, v194);
            // goto LABEL_85;
            // goto LABEL_121;
            v130 = NativeSupport.raw(a1);
            // goto LABEL_194;
            NativeSupport.exceptionOccurred();
            // label LABEL_72:
            v77 = env;
            // label LABEL_176:
            NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        if (VJ.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_72;
        }
        if (v145 == 0) {
            v205 = 0;
            // goto LABEL_74;
        }
        v73 = v205 instanceof VJ;
        v205 = v73 != 0;
        if (v73 != 0) {
            // goto LABEL_27;
        }
        // label LABEL_74:
        if (((int)(NativeSupport.raw(24641, stack))) == 0) {
            v79 = NativeSupport.newString(0);
            v81 = NewGlobalRef(v79.intern());
            sub_46EF4360ED20(a1, 24641, v81);
        }
    }

    // native EA: 0x46ef3dd0ada0  ((I)V)
    // lift confidence: low
    public static void v(int arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x9, ExceptionCheck x9381, ExceptionClear x33346, ExceptionOccurred x32939, GetArrayLength x477, GetStaticLongField x1, GetStaticObjectField x2790, IsInstanceOf x65470, NewGlobalRef x938, NewIntArray x9, NewObjectArray x3748, NewString x1, NewStringUTF x1874, PopLocalFrame x1, SetIntArrayRegion x477, SetObjectArrayElement x9412, Throw x20, ThrowNew x406
        return;
    }

    // native EA: 0x46ef3e339c60  (([Ljava/lang/Object;)Ljava/lang/Throwable;)
    // lift confidence: low
    private static Throwable d(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v35;
            long v40;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v64;
            long v66;
            long v69;
            long v70;
            long v76;
            long v77;
            long v81;
            long v83;
            long v84;
            long v85;
            byte v89;
            long v91;
            long v93;
            long v95;
            long v101;
            long v102;
            long v106;
            long v107;
            long v112;
            long v114;
            long v121;
            long v126;
            long v129;
            long v137;
            long v139;
            long v145;
            long v147;
            long v150;
            long v154;
            long v156;
            long v161;
            long v162;
            long v167;
            long v169;
            long v173;
            long v174;
            long v176;
            long v178;
            long v184;
            long v190;
            long v193;
            long v194;

        if (arg0 == 0) {
            // goto LABEL_100;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_101;
        }
        if ((arg0[1] instanceof Throwable) == 0) {
            // label LABEL_29:
            // goto LABEL_101;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_29;
        }
        if (arg0[0] == 0) {
            // label LABEL_100:
            // label LABEL_101:
            return null;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(24692, v194))) != 0) {
            // label LABEL_17:
            v19 = new Object[2];
            v24 = Long.valueOf();
            v19[0] = v24;
            v25 = Long.valueOf();
            v19[1] = v25;
            v29 = InternalUtil.invokeSpread();
            if (arg0[1] == 0) {
                return null;
            }
            if ((arg0[1] instanceof CompletionException) == 0) {
                return null;
            }
            arg0[1].getCause();
            return null;
            // goto LABEL_84;
            v64 = NativeSupport.exceptionOccurred();
            v66 = env;
            if (VJ.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_105;
            }
            if ((NativeSupport.raw(a1, v64, VJ.class)) == 0) {
                v85 = env;
                // label LABEL_80:
                v89 = NativeSupport.raw(a1, v64, VJ.class);
                // label LABEL_87:
                if (v89 != 0) {
                    if (((int)(NativeSupport.raw(24696, v194))) == 0) {
                        v112 = Object.lookup();
                        return null;
                        v114 = new Class[3];
                        v114[0] = MethodHandles.Lookup.class;
                        v114[1] = String.class;
                        v114[2] = MethodType.class;
                        v121 = MethodType.methodType();
                        return null;
                        v112.findStatic();
                        return null;
                        v126 = new Class[3];
                        v129 = env;
                        NativeSupport.raw(a1, v126, 0, Object.class);
                        v126[1] = Long.TYPE;
                        v126[2] = Long.TYPE;
                        v137 = MethodType.methodType();
                        v139 = new Object[3];
                        v139[0] = v112;
                        v139[1] = "\u00c5";
                        v139[2] = v137;
                        v194 = InternalUtil.invokeMethodHandle();
                        v194 = InternalUtil.spreadOf();
                        v145 = NewGlobalRef(v194);
                        v194 = sub_46EF4360ED20(a1, 24696, v145);
                    }
                    v95 = new Object[3];
                    v95[0] = v64;
                    v101 = Long.valueOf();
                    v95[1] = v101;
                    v102 = Long.valueOf();
                    v95[2] = v102;
                    v106 = InternalUtil.invokeSpread();
                    if (v106 != 0) {
                        // goto LABEL_99;
                    }
                    // goto LABEL_100;
                }
                // label LABEL_105:
                v107 = env;
                // goto LABEL_106;
            }
            if (((int)(NativeSupport.raw(24693, v194))) != 0) {
                // goto LABEL_67;
            }
            if (Object.class == 0) {
                // goto LABEL_84;
            }
            if (lookup == 0) {
                // goto LABEL_84;
            }
            v91 = Object.lookup();
            // goto LABEL_84;
            v69 = env;
            if (Class.class == 0) {
                // goto LABEL_154;
            }
            v147 = NativeSupport.raw(a1, 3, Class.class, 0);
            v69 = env;
            // label LABEL_154:
            v84 = NativeSupport.raw(a1);
            // goto LABEL_85;
            NativeSupport.raw(a1, v147, 2, v150);
            if (methodType == 0) {
                // goto LABEL_84;
            }
            v154 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            // goto LABEL_84;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_84;
            }
            v156 = env;
            if (self.findStatic == 0) {
                v84 = NativeSupport.raw(a1);
                // goto LABEL_85;
            }
            v190 = NativeSupport.raw(a1, aBxes);
            v91.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (VJ.class == 0) {
                v106 = NativeSupport.exceptionOccurred();
                // label LABEL_99:
                v107 = env;
                // label LABEL_106:
                NativeSupport.raw(a1, v106);
                return null;
            }
            v161 = env;
            v162 = NativeSupport.raw(a1, 3, Class.class, 0, v190, v154, MethodHandles.Lookup.class);
            v161 = env;
            NativeSupport.raw(a1, v162, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_153;
            }
            v167 = env;
            if (Long.TYPE == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_172;
            }
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v162[1] = v169;
            v162[2] = Long.TYPE;
            // label LABEL_153:
            // label LABEL_172:
            v85 = env;
            // goto LABEL_80;
            v161 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
            v178[0] = v91;
            v178[1] = "\u00c5";
            v178[2] = v173;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 24693, v184);
            // label LABEL_67:
            v69 = env;
            v70 = NativeSupport.raw(a1, 3, Object.class, 0, v19);
            v70[0] = v174;
            v76 = Long.valueOf();
            v70[1] = v76;
            v77 = Long.valueOf();
            v70[2] = v77;
            v81 = InternalUtil.invokeSpread();
            v83 = env;
            if (NativeSupport.hasException()) {
                v84 = NativeSupport.raw(a1);
                // label LABEL_85:
                v93 = env;
                if (VJ.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_105;
                }
                v89 = NativeSupport.raw(a1, v84, VJ.class);
                // goto LABEL_87;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v81 != 0) {
                    Throw(v81);
                } else {
                    v176 = env;
                    if (NullPointerException.class == 0) {
                        v84 = NativeSupport.raw(a1);
                        // goto LABEL_85;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_84:
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_85;
            // goto LABEL_154;
            // goto LABEL_153;
            v174 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        v193 = Object.lookup();
        v32 = new Class[3];
        v35 = env;
        NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
        v32[1] = String.class;
        v32[2] = MethodType.class;
        v40 = MethodType.methodType();
        v193 = v193.findStatic();
        v44 = new Class[2];
        v50 = GetStaticObjectField(Long.class);
        v44[0] = v50;
        v44[1] = Long.TYPE;
        v53 = MethodType.methodType();
        v55 = new Object[3];
        v55[0] = v193;
        v55[1] = "\u00c5";
        v55[2] = v53;
        v194 = InternalUtil.invokeMethodHandle();
        v194 = InternalUtil.spreadOf();
        v61 = NewGlobalRef(v194);
        v194 = sub_46EF4360ED20(a1, 24692, v61);
        // goto LABEL_17;
    }

    // native EA: 0x46ef3e33bb50  ((La/L6;)Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$reportedTaken$0(L6 arg0) {
            long v13;

        ol.d(arg0);
        if (arg0 != 0) {
            v13 = (int)(arg0.aZ());
            v13 = Boolean.valueOf(v13);
        }
            return v13 = Boolean.valueOf(v13);
    }

    // native EA: 0x46ef3e33bd60  ((La/L6;)Ljava/lang/Object;)
    // lift confidence: high
    private static Object lambda$reportedEntry$0(L6 arg0) {
            long v10;

        ol.d(arg0);
        if (arg0 != 0) {
            v10 = arg0.TV();
        }
            return v10 = arg0.TV();
    }

    // native EA: 0x46ef3e33bed0  ((SJLjava/lang/String;Ljava/lang/Throwable;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$reportedListing$0(short arg0, long arg1, String arg2, Throwable arg3) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v43;
            long v47;
            long v50;
            long v52;
            long v55;
            long v61;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v84;
            long v87;
            long v92;
            long v98;
            long v101;
            long v109;
            long v111;
            long v115;
            long v121;
            long v128;
            long v135;
            long v141;
            long v146;
            long v149;
            long v156;
            long v162;
            long v169;
            long v171;
            long v175;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v193;
            long v194;
            long v196;

        v12 = ((((long)arg0) << 48) | (arg1 & 0xFFFFFFFFFFFF)) ^ ol.a;
        if (((int)(NativeSupport.raw(24697, v187))) == 0) {
            v50 = Object.lookup();
            return null;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v61 = MethodType.methodType();
            v190 = v50.findStatic();
            return null;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "\u00c5";
            v75[2] = v73;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 24697, v81);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24698, v187))) == 0) {
            v190 = Object.lookup();
            return null;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v189 = v190.findStatic();
            return null;
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, Object.class);
            v98[1] = Long.TYPE;
            v98[2] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v190;
            v111[1] = "\u00f8";
            v111[2] = v109;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 24698, v115);
        }
        v26 = new Object[3];
        v26[0] = v24;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v196 = v12 ^ 0x27C875608263;
        if (((int)(NativeSupport.raw(24700, v187))) == 0) {
            v190 = Object.lookup();
            v121 = env;
            v188 = NativeSupport.raw(a1, Void.class);
            v193 = new Class[0];
            v193 = MethodType.methodType();
            v128 = new Class[2];
            v128[0] = Long.TYPE;
            v128[1] = String.class;
            v135 = MethodType.methodType();
            v189 = MethodHandleNatives.linkMethodHandleConstant();
            v141 = new Class[0];
            v194 = MethodType.methodType();
            v146 = new Class[6];
            v149 = env;
            NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
            v146[1] = String.class;
            v146[2] = MethodType.class;
            v146[3] = MethodType.class;
            v146[4] = MethodHandle.class;
            v146[5] = MethodType.class;
            v156 = MethodType.methodType();
            v191 = v190.findStatic();
            v162 = new Class[2];
            v162[0] = Long.TYPE;
            v162[1] = String.class;
            v169 = MethodType.methodType();
            v171 = new Object[6];
            v171[0] = v190;
            v171[1] = "run";
            v171[2] = v169;
            v171[3] = v193;
            v171[4] = v189;
            v171[5] = v194;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 24700, v175);
        }
        v39 = new Object[2];
        v43 = Long.valueOf();
        v39[0] = v43;
        v39[1] = arg2;
        v47 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            v37.execute(v47);
        }
    }

    // native EA: 0x46ef3e33dec0  ((JLjava/lang/String;)V)
    // lift confidence: low
    private static void lambda$reportedListing$1(long arg0, String arg1) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x342, GetArrayLength x17, GetStaticLongField x1, GetStaticObjectField x96, NewGlobalRef x34, NewIntArray x2, NewObjectArray x136, NewStringUTF x68, SetIntArrayRegion x17, SetObjectArrayElement x356, ThrowNew x18
        return;
    }

    // native EA: 0x46ef3e3525d0  ((Ljava/lang/String;JLjava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;)
    // lift confidence: medium
    private static Object lambda$reported$1(String arg0, long arg1, Object arg2, Throwable arg3) {
            long v12;
            long v13;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v45;
            long v49;
            long v52;
            long v55;
            long v61;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v93;
            long v98;
            long v101;
            long v109;
            long v111;
            long v115;
            long v117;
            long v133;
            long v140;
            long v141;
            long v146;
            long v149;
            long v157;
            long v163;
            long v170;
            long v174;
            long v178;
            long v191;
            long v192;
            long v193;
            long v194;
            long v196;

        v12 = ol.a ^ arg1;
        v13 = v12 ^ 0x6922D4FBEADB;
        v196 = v12 ^ 0x6922D4FBEADB;
        ol.X(arg3);
        if (((int)(NativeSupport.raw(24703, v191))) == 0) {
            v52 = Object.lookup();
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v61 = MethodType.methodType();
            v192 = v52.findStatic();
            return null;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "\u00c5";
            v77[2] = v75;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 24703, v83);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24705, v191))) == 0) {
            v85 = Object.lookup();
            return null;
            v87 = new Class[3];
            v87[0] = MethodHandles.Lookup.class;
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v93 = MethodType.methodType();
            return null;
            v85.findStatic();
            return null;
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, Object.class);
            v98[1] = Long.TYPE;
            v98[2] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v85;
            v111[1] = "\u00f8";
            v111[2] = v109;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 24705, v115);
        }
        v29 = new Object[3];
        v29[0] = v27;
        v34 = Long.valueOf();
        v29[1] = v34;
        v35 = Long.valueOf();
        v29[2] = v35;
        v39 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24707, v191))) == 0) {
            v117 = Object.lookup();
            new Class[0];
            v193 = MethodType.methodType();
            v133 = new Class[2];
            v133[0] = String.class;
            v133[1] = Long.TYPE;
            v140 = MethodType.methodType();
            v141 = MethodHandleNatives.linkMethodHandleConstant();
            v146 = new Class[0];
            v192 = MethodType.methodType();
            return null;
            v149 = new Class[6];
            v149[0] = MethodHandles.Lookup.class;
            v149[1] = String.class;
            v149[2] = MethodType.class;
            v149[3] = MethodType.class;
            v149[4] = MethodHandle.class;
            v149[5] = MethodType.class;
            v157 = MethodType.methodType();
            return null;
            v194 = v117.findStatic();
            return null;
            v163 = new Class[2];
            v163[0] = String.class;
            v163[1] = Long.TYPE;
            v170 = MethodType.methodType();
            v174 = new Object[6];
            v174[0] = v117;
            v174[1] = "run";
            v174[2] = v170;
            v174[3] = v193;
            v174[4] = v141;
            v174[5] = v192;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v178 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 24707, v178);
        }
        v41 = new Object[2];
        v41[0] = arg0;
        v45 = Long.valueOf();
        v41[1] = v45;
        v49 = InternalUtil.invokeSpread();
        if (v39 != 0) {
            v39.execute(v49);
        }
    }

    // native EA: 0x46ef3e3545c0  ((Ljava/lang/String;J)V)
    // lift confidence: medium
    private static void lambda$reported$2(String arg0, long arg1) {
            long v12;
            long v18;
            long v19;
            long v23;
            long v28;
            long v30;
            long v37;
            long v43;
            long v51;
            long v53;
            long v59;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(24710, v62))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            v66 = v28.findStatic();
            return;
            v43 = new Class[3];
            v43[0] = Object.class;
            v43[1] = Long.TYPE;
            v43[2] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v28;
            v53[1] = "\u00c5";
            v53[2] = v51;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 24710, v59);
        }
        v12 = new Object[3];
        v12[0] = arg0;
        v18 = Long.valueOf();
        v12[1] = v18;
        v19 = Long.valueOf();
        v12[2] = v19;
        v23 = InternalUtil.invokeSpread();
        sm.o(v23);
    }

    // native EA: 0x46ef3e354f60  ((Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;)
    // lift confidence: high
    private static Object lambda$reported$0(Object arg0, Throwable arg1) {
        ol.X(arg1);
            return null;
    }

    // native EA: 0x46ef3e355010  ((Ljava/lang/String;)V)
    // lift confidence: high
    public static void c(String arg0) {
        ol.J = arg0;
    }

    public static String t() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e3550a0  ((La/VJ;)La/VJ;)
    // lift confidence: high
    private static VJ a(VJ arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e3550b0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1BC1;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (ol.c == 0) {
            // goto LABEL_206;
        }
        v158 = ol.c.get(v9);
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
        if (ol.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= ol.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(ol.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(ol.b, v40, 2);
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
        if (ol.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = ol.d.get(v158);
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
            if (((int)(NativeSupport.raw(24721, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 24721, v119);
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
            if (((int)(NativeSupport.raw(24725, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 24725, v125);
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
                        if (((int)(NativeSupport.raw(24731, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6C006F002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 24731, v155);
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
            if (ol.class == 0) {
                // goto LABEL_185;
            }
            if (ol.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (ol.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, ol.class, ol.d);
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
        if (ol.c == 0) {
            // goto LABEL_206;
        }
        v158 = ol.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3e357390  ((IJIIJ)I)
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

    // native EA: 0x46ef3e357490  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = ol.a(v73);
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

    // native EA: 0x46ef3e358090  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ol.class == 0) {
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
        if (((int)(NativeSupport.raw(24741, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 24741, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(24742, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 24742, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(24743, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 24743, v86);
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

    // native EA: 0x46ef3e359300  ((JJ)I)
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
        if (ol.class == 0) {
            // goto LABEL_138;
        }
        if (ol.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ol.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ol.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ol.f[0] != 0) {
            // goto LABEL_7;
        }
        if (ol.class == 0) {
            // goto LABEL_138;
        }
        if (ol.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ol.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ol.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ol.e[0] != 0) && ((ol.e[0] instanceof String) != 0)) {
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
                    v62 = ((-12) + ((v5 >> 35) & 0x7F)) + ((((-12) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ol.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ol.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ol.e[0].toCharArray();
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
                        if (ol.class == 0) {
                            break;
                        }
                        if (ol.f == 0) {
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
                        if (ol.f == 0) {
                            // goto LABEL_135;
                        }
                        ol.f[(int)v6] = v50;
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

    // native EA: 0x46ef3e35a1c0  (()V)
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
            Object[] v163 = new Object[29];
            Object[] v171 = new Object[3];
            Object[] v173 = new Object[4];
            Object[] v175 = new Object[5];
            Object[] v184 = new Object[5];
            Object[] v196 = new Object[8];
            Object[] v229 = new Object[8];
            Object[] v232 = new Object[8];
            Object[] v235 = new Object[4];
            Object[] v236 = new Object[4];
            Object[] v237 = new Object[6];
            Object[] v238 = new Object[6];
            Object[] v239 = new Object[6];
            Object[] v240 = new Object[11];

        if (((int)(NativeSupport.raw(24744, v160))) != 0) {
            if (ol.e == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x2F00520047000D);
            v160 = v35.intern();
            v37 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(env, 24744, v37);
            if (ol.e == 0) {
                // goto LABEL_70;
            }
        }
        ol.e[0] = v160;
        if (((int)(NativeSupport.raw(24745, v159))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x7C003E004C0014);
            v159 = v39.intern();
            v41 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(env, 24745, v41);
        }
        ol.e[1] = v159;
        if (((int)(NativeSupport.raw(24746, v158))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x4C001D0031001D);
            v158 = v42.intern();
            v44 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(env, 24746, v44);
        }
        ol.e[2] = v158;
        if (((int)(NativeSupport.raw(24747, v157))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x4D005400440015);
            v157 = v45.intern();
            v47 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(env, 24747, v47);
        }
        ol.e[3] = v157;
        if (((int)(NativeSupport.raw(24748, v156))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v156 = v48.intern();
            v50 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(env, 24748, v50);
        }
        ol.e[4] = v156;
        if (((int)(NativeSupport.raw(24749, v155))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x19006A0056);
            v155 = v51.intern();
            v53 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(env, 24749, v53);
        }
        ol.e[5] = v155;
        ol.e[6] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(24750, v154))) != 0) {
            if (ol.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v154 = v54.intern();
            v56 = NewGlobalRef(v154);
            v154 = sub_46EF4360ED20(env, 24750, v56);
            if (ol.f == 0) {
                // goto LABEL_70;
            }
        }
        ol.f[6] = v154;
        ol.e[7] = Void.TYPE;
        if (((int)(NativeSupport.raw(24751, v153))) != 0) {
            if (ol.f != 0) {
                // goto LABEL_42;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v153 = v57.intern();
            v59 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(env, 24751, v59);
            if (ol.f != 0) {
                // label LABEL_42:
                ol.f[7] = v153;
                if (((int)(NativeSupport.raw(24752, v152))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x78000B006C0016);
                    v152 = v60.intern();
                    v62 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(env, 24752, v62);
                }
                ol.e[8] = v152;
                if (((int)(NativeSupport.raw(24753, v151))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v151 = v63.intern();
                    v65 = NewGlobalRef(v151);
                    v151 = sub_46EF4360ED20(env, 24753, v65);
                }
                ol.e[9] = v151;
                if (((int)(NativeSupport.raw(24754, v150))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x6A0039007F0040);
                    v150 = v66.intern();
                    v68 = NewGlobalRef(v150);
                    v150 = sub_46EF4360ED20(env, 24754, v68);
                }
                ol.e[10] = v150;
                if (((int)(NativeSupport.raw(24755, v149))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v149 = v69.intern();
                    v71 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 24755, v71);
                }
                ol.e[11] = v149;
                if (((int)(NativeSupport.raw(24756, v148))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&5570568);
                    v148 = v72.intern();
                    v74 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 24756, v74);
                }
                ol.e[12] = v148;
                if (((int)(NativeSupport.raw(24757, v147))) != 0) {
                } else {
                    __rdtsc();
                    v75 = NativeSupport.newString(&1310786);
                    v147 = v75.intern();
                    v77 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 24757, v77);
                }
                ol.e[13] = v147;
                if (((int)(NativeSupport.raw(24758, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v146 = v78.intern();
                    v80 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 24758, v80);
                }
                ol.e[14] = v146;
                if (((int)(NativeSupport.raw(24759, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(&0x4A00100034007D);
                    v145 = v81.intern();
                    v83 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 24759, v83);
                }
                ol.e[15] = v145;
                if (((int)(NativeSupport.raw(24761, v144))) != 0) {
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
                    v144 = sub_46EF4360ED20(env, 24761, v87);
                }
                ol.e[16] = v144;
                if (((int)(NativeSupport.raw(24763, v143))) != 0) {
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
                    v143 = sub_46EF4360ED20(env, 24763, v91);
                }
                ol.e[17] = v143;
                if (((int)(NativeSupport.raw(24764, v142))) != 0) {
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
                    v93 = NativeSupport.newString(&0x65005F00250075);
                    v142 = v93.intern();
                    v95 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 24764, v95);
                }
                ol.e[18] = v142;
                if (((int)(NativeSupport.raw(24765, v141))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v141 = v97.intern();
                    v99 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 24765, v99);
                }
                ol.e[19] = v141;
                if (((int)(NativeSupport.raw(24766, v140))) != 0) {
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
                    v101 = NativeSupport.newString(&0x510021005B0063);
                    v140 = v101.intern();
                    v103 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 24766, v103);
                }
                ol.e[20] = v140;
                if (((int)(NativeSupport.raw(24767, v139))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v139 = v105.intern();
                    v107 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 24767, v107);
                }
                ol.e[21] = v139;
                if (((int)(NativeSupport.raw(24768, v138))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v138 = v109.intern();
                    v111 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 24768, v111);
                }
                ol.e[22] = v138;
                if (((int)(NativeSupport.raw(24769, v137))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v137 = v113.intern();
                    v115 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 24769, v115);
                }
                ol.e[23] = v137;
                if (((int)(NativeSupport.raw(24770, v136))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v117 = NativeSupport.newString(stack);
                    v136 = v117.intern();
                    v119 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 24770, v119);
                }
                ol.e[24] = v136;
                if (((int)(NativeSupport.raw(24771, v135))) != 0) {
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
                    v121 = NativeSupport.newString(&0x40007500040014);
                    v135 = v121.intern();
                    v123 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 24771, v123);
                }
                ol.e[25] = v135;
                if (((int)(NativeSupport.raw(24773, v134))) != 0) {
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
                    v134 = sub_46EF4360ED20(env, 24773, v127);
                }
                ol.e[26] = v134;
                if (((int)(NativeSupport.raw(24775, v133))) != 0) {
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
                    v129 = NativeSupport.newString(&0x260046005C0012);
                    v133 = v129.intern();
                    v131 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 24775, v131);
                }
                ol.e[27] = v133;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3e35cfe0  ((JJ)Ljava/lang/Class;)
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

        v53 = ol.a(arg0);
        v54 = v53;
        if (ol.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ol.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ol.e[0] == 0) || (v15 = ol.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ol.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ol.class == 0) {
            // goto LABEL_41;
        }
        if (ol.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ol.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ol.class, ol.f);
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
        if (ol.class == 0) {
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
        if (ol.class == 0) {
            // goto LABEL_41;
        }
        if (ol.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ol.class, ol.e);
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

    // native EA: 0x46ef3e35d7c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e35dc40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ol.class == 0) {
            // goto LABEL_4;
        }
        if (ol.a == 0) {
            // goto LABEL_4;
        }
        v30 = ol.a(arg0);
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
                if (ol.class == 0) {
                    // goto LABEL_4;
                }
                if (ol.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ol.b(v30);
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

    // native EA: 0x46ef3e35e020  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ol.class == 0) {
            // goto LABEL_4;
        }
        if (ol.a == 0) {
            // goto LABEL_4;
        }
        v150 = ol.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ol.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ol.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ol.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ol.e[0] != 0) {
            v16 = ol.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ol.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ol.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ol.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ol.f[0] != 0) {
                        v150 = ol.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ol.f[0] != 0) {
                            v150 = ol.f[0].substring(v151);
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
                            if (ol.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ol.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ol.b(v150);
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
                            if (ol.f[0] != 0) {
                                v150 = ol.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ol.f[0] != 0) {
                                    v150 = ol.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ol.f[0] != 0) {
                                        v150 = ol.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ol.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ol.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ol.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ol.e == 0) {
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
                                                if (ol.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ol.e[(int)v151] = v124;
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
                                                        if (ol.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ol.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ol.b(v150);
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
                                            if (ol.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ol.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(24760, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 24760, v94);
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
                                                if (((int)(NativeSupport.raw(24762, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 24762, v148);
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
                                            if (ol.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ol.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ol.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ol.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ol.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ol.b(&0x3A8F26A1DF620);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ol.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ol.class == 0) {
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
        v108 = ol.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ol.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ol.e[0].getKey();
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

    // native EA: 0x46ef3e360000  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e360780  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ol.class == 0) {
            // goto LABEL_4;
        }
        if (ol.a == 0) {
            // goto LABEL_4;
        }
        v37 = ol.a(arg0);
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
                if (ol.class == 0) {
                    // goto LABEL_4;
                }
                if (ol.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ol.b(v37);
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

    // native EA: 0x46ef3e360be0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ol.class == 0) {
            // goto LABEL_4;
        }
        if (ol.a == 0) {
            // goto LABEL_4;
        }
        v315 = ol.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ol.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ol.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ol.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ol.e[0] == 0) || (v16 = ol.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ol.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ol.e[0] != 0) {
                v315 = ol.e[0].getKey();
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
        if (ol.class == 0) {
            // goto LABEL_4;
        }
        if (ol.b == 0) {
            // goto LABEL_4;
        }
        v315 = ol.b(v315);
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
                if (ol.class == 0) {
                    // goto LABEL_4;
                }
                if (ol.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ol.b(v315);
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
        if (ol.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ol.a == 0) {
                // goto LABEL_4;
            }
            v315 = ol.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(24772, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 24772, v105);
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
                v315 = ol.b(&0x3A8F26A1DF620);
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
                            if (ol.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ol.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ol.b(v315);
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
                        if (ol.e == 0) {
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
                        if (ol.e == 0) {
                            // goto LABEL_289;
                        }
                        ol.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(24774, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 24774, v172);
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
                        if (((int)(NativeSupport.raw(24776, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 24776, v197);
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
                        if (ol.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ol.e[0].getName();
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
                        if (ol.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ol.e[0].getName();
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
                                if (((int)(NativeSupport.raw(24777, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 24777, v223);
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
                        if (ol.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ol.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ol.b(&0x3A8F26A1DF620);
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
            if (ol.class == 0) {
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

    // native EA: 0x46ef3e364100  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 103) {
            if ((((int)v138) != 36) && (((int)v138) != 77)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 199) || (((int)v138) == 104)) {
            // label LABEL_11:
            if (ol.class == 0) {
                // goto LABEL_22;
            }
            if (ol.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (ol.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, ol.class, ol.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (ol.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, ol.class, ol.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (ol.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, ol.class, ol.a, arg4);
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
                        case 'h':
                            // [stmt char_literal] 'h'
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 'M':
                            // [stmt char_literal] 'M'
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case '$':
                            // [stmt char_literal] '$'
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
        if (ol.class == 0) {
            // goto LABEL_22;
        }
        if (ol.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, ol.class, ol.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (ol.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, ol.class, ol.e);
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
        if (ol.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, ol.class, ol.a, arg4);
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
                                if (v138 == 197) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 248) {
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
        if (((int)(NativeSupport.raw(24785, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 24785, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(24786, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 24786, v110);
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
        if (((int)(NativeSupport.raw(24789, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 24789, v113);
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

    // native EA: 0x46ef3e365f10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ol.a(arg0);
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

    // native EA: 0x46ef3e366590  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ol.class == 0) {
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
        if (ol.class == 0) {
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
        if (((int)(NativeSupport.raw(24778, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 24778, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(24779, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 24779, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(24780, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 24780, v79);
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
            super.<init>(v86, ol.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e367740  (()V)
    // lift confidence: low
    private static void _71759a5ac11439a1f0a74da3fcb20e53() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v83;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            int v105;
            long v112;
            long v117;
            long v119;
            long v120;
            long v122;
            long v130;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            int v154;
            int v161;
            int v168;
            int v170;
            int v172;
            long v174;
            int v175;
            long v177;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            int v186;
            int v190;
            long v191;
            int v192;
            long v193;
            int v194;
            long v195;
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
            long v213;
            long v219;
            long v221;
            long v224;
            long v225;
            long v227;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            int v247;
            int v248;
            long v257;
            long v265;
            long v266;
            long v267;
            long v268;
            long v271;
            long v282;
            long v284;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            int v321;
            Object[] v322 = new Object[2];
            Object[] v324 = new Object[2];
            Object[] v326 = new Object[4];
            Object[] v328 = new Object[4];
            Object[] v329 = new Object[203];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v265 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v265 == 0) {
            // goto LABEL_272;
        }
        v265 = v265.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Sv == 0) {
            // goto LABEL_4;
        }
        v265 = odd.Sv(v265);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ol.class == 0) {
            // goto LABEL_4;
        }
        if (ol.a == 0) {
            // goto LABEL_4;
        }
        ol.a = v265;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = ol.a ^ 0xDDB7F67A01E;
        v265 = (int)(((ol.a ^ 0xDDB7F67A01E) >> 32) >>> 32);
        v265 = 28;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v265 = new Object[(int)v265];
        if (v265 == 0) {
            // goto LABEL_4;
        }
        if (ol.e == 0) {
            // goto LABEL_4;
        }
        ol.e = v265;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v265 = 28;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v265 = new String[(int)v265];
        if (v265 == 0) {
            // goto LABEL_4;
        }
        if (ol.f == 0) {
            // goto LABEL_4;
        }
        ol.f = v265;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ol.a == 0) {
            // goto LABEL_4;
        }
        ol.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v267.m256i_i64[0] = v25;
        v267.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v267.m256i_i64[0] == 0) {
            // goto LABEL_272;
        }
        super.<init>(v267.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ol.class == 0) {
            // goto LABEL_4;
        }
        if (ol.d == 0) {
            // goto LABEL_4;
        }
        ol.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v267.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(24788, v286))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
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
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "\u00c5";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v286 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v286 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 24788, v94);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24791, v292))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v292 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v292);
            v41 = sub_46EF4360ED20(a1, 24791, v97);
        }
        v265 = Cipher.getInstance(v41);
        v266 = (int)(((int)(v265 >>> 32)) >>> 32);
        v266 = 2;
        if (((int)(NativeSupport.raw(24793, v291))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v291 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v291);
            v46 = sub_46EF4360ED20(a1, 24793, v100);
        }
        v267.m256i_i64[0] = v46;
        v267.m256i_i64[0] = SecretKeyFactory.getInstance(v267);
        v267.m256i_i32[2] = 8;
        v50 = new byte[8];
        v267.m256i_i64[1] = v50;
        if (v50 != 0) {
            v267.m256i_i64[2] = v50;
            v267.m256i_i32[6] = 0;
            v52 = HIBYTE(ol.a);
            v268 = (int)(((int)(v52 >>> 32)) >>> 32);
            v268 = (byte)v52;
            if ((v267.m256i_i32[6] >= v50.length) || (v267.m256i_i32[6] < 0)) {
                // label LABEL_260:
                // goto LABEL_273;
            }
            NativeSupport.setByteArrayRegion(v50, v267.m256i_u32[6], 1, v268);
            do {
                v267.m256i_i64[2] = v267.m256i_i64[1];
                v267.m256i_i32[6] = 1;
                v268 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v267.m256i_i64[1] == 0) {
                    // goto LABEL_272;
                }
                v105 = v267.m256i_i64[1].length;
                if ((v267.m256i_i32[6] >= v105) || (v267.m256i_i32[6] < 0)) {
                    // goto LABEL_260;
                }
                NativeSupport.setByteArrayRegion(v267.m256i_i64[1], v267.m256i_u32[6], 1, v268);
                if (0 >= 0xFF) {
                    v321 = *v267.m256i_i8;
                    *v267.m256i_i8 = v321;
                } else {
                    v102 = 0 + 1;
                }
                v267.m256i_i32[4] = ++v55;
                v267.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v267.m256i_i64[2] = new DESKeySpec();
            if (v267.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v267.m256i_u64[2]) = *(v267.m256i_u64[1]);
            v267.m256i_i64[1] = v267.m256i_i64[3];
            v267.m256i_i64[2] = v267.m256i_i64[3];
            v267.m256i_i64[3] = v267.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v267.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v267.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v267.m256i_i64[0] == 0) {
                // goto LABEL_272;
            }
            v267.m256i_i64[0] = v267.m256i_i64[0].generateSecret(v267.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v112 = new IvParameterSpec();
            v267.m256i_i64[1] = v112;
            if (v112 == 0) {
                // goto LABEL_4;
            }
            v267.m256i_i64[2] = v112;
            v267.m256i_i32[6] = 8;
            v267.m256i_i64[3] = new byte[8];
            if (v267.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v267.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v267.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v265 == 0) {
                // label LABEL_272:
                // label LABEL_273:
                // goto LABEL_4;
            }
            v265.init(v266);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v265 = 108;
            v117 = new long[108];
            if (v117 == 0) {
                // goto LABEL_4;
            }
            v265 = 0;
            if (((int)(NativeSupport.raw(24795, v290))) != 0) {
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
                v120 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v290 = v120.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v122 = NewGlobalRef(v290);
                v119 = sub_46EF4360ED20(a1, 24795, v122);
            }
            v265 = sub_46EF4360F510(a1, v119);
            v266 = 0;
            v267.m256i_i32[0] = 8;
            // label LABEL_133:
            v271 = v265;
            v284 = 8;
            if (v119 == 0) {
                // goto LABEL_272;
            }
            v265 = v119.substring(v266);
            if (((int)(NativeSupport.raw(24835, v289))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v131 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v289 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v133 = NewGlobalRef(v289);
                v130 = sub_46EF4360ED20(a1, 24835, v133);
            }
            if (v265 != 0) {
                v265 = v265.getBytes(v130);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v266 = 0;
                v267.m256i_i64[0] = v265;
                v267.m256i_i32[2] = 0;
                if (v265 != 0) {
                    if ((v267.m256i_i32[2] < v265.length) && (v267.m256i_i32[2] >= 0)) {
                        v137 = GetPrimitiveArrayCritical(v265, 0);
                        v267.m256i_i32[0] = *(v137 + v267.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v265, v137, 2);
                        v267.m256i_i64[0] = ((long)v267.m256i_u32[0]) << 56;
                        v267.m256i_i64[1] = v265;
                        v267.m256i_i32[4] = 1;
                        if ((v267.m256i_i32[4] < v265.length) && (v267.m256i_i32[4] >= 0)) {
                            v139 = GetPrimitiveArrayCritical(v265, 0);
                            v267.m256i_i32[2] = *(v139 + v267.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v265, v139, 2);
                            v267.m256i_i64[2] = 2;
                            v267.m256i_i64[0] = ((long)v267.m256i_u8[8]) << 48;
                            v267.m256i_i64[1] = v265;
                            if ((v267.m256i_i32[4] < v265.length) && (v267.m256i_i32[4] >= 0)) {
                                v141 = GetPrimitiveArrayCritical(v265, 0);
                                v267.m256i_i32[2] = *(v141 + v267.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v265, v141, 2);
                                v267.m256i_i64[2] = 3;
                                v267.m256i_i64[0] = ((long)v267.m256i_u8[8]) << 40;
                                v267.m256i_i64[1] = v265;
                                if ((v267.m256i_i32[4] < v265.length) && (v267.m256i_i32[4] >= 0)) {
                                    v143 = GetPrimitiveArrayCritical(v265, 0);
                                    v267.m256i_i32[2] = *(v143 + v267.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v265, v143, 2);
                                    v267.m256i_i64[2] = 4;
                                    v267.m256i_i64[0] = ((long)v267.m256i_u8[8]) << 32;
                                    v267.m256i_i64[1] = v265;
                                    if ((v267.m256i_i32[4] < v265.length) && (v267.m256i_i32[4] >= 0)) {
                                        v145 = GetPrimitiveArrayCritical(v265, 0);
                                        v267.m256i_i32[2] = *(v145 + v267.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v265, v145, 2);
                                        v267.m256i_i64[2] = 5;
                                        v267.m256i_i64[0] = (int)(v267.m256i_i32[2] << 24);
                                        v267.m256i_i64[1] = v265;
                                        if ((v267.m256i_i32[4] < v265.length) && (v267.m256i_i32[4] >= 0)) {
                                            v147 = GetPrimitiveArrayCritical(v265, 0);
                                            v267.m256i_i32[2] = *(v147 + v267.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v265, v147, 2);
                                            v267.m256i_i64[2] = 6;
                                            v267.m256i_i64[0] = v267.m256i_u8[8] << 16;
                                            v267.m256i_i64[1] = v265;
                                            if ((v267.m256i_i32[4] < v265.length) && (v267.m256i_i32[4] >= 0)) {
                                                v149 = GetPrimitiveArrayCritical(v265, 0);
                                                v267.m256i_i32[2] = *(v149 + v267.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v265, v149, 2);
                                                v267.m256i_i64[2] = 7;
                                                v267.m256i_i64[0] = (int)(v267.m256i_i16[4] << 8);
                                                v267.m256i_i64[1] = v265;
                                                if ((v267.m256i_i32[4] < v265.length) && (v267.m256i_i32[4] >= 0)) {
                                                    v151 = GetPrimitiveArrayCritical(v265, 0);
                                                    v267.m256i_i32[2] = *(v151 + v267.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v265, v151, 2);
                                                    v267.m256i_i64[0] = v267.m256i_u8[8];
                                                    v267.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v267.m256i_u64[1]) = *v267.m256i_i8;
                                                    v267.m256i_i64[0] = v267.m256i_i64[2];
                                                    v267.m256i_i32[2] = 8;
                                                    v153 = new byte[8];
                                                    v267.m256i_i64[1] = v153;
                                                    if (v153 != 0) {
                                                        v154 = 0 + 1;
                                                        while (1) {
                                                            v282 = v284;
                                                            v271 = v271;
                                                            v267.m256i_i64[2] = v153;
                                                            v267.m256i_i32[6] = 0;
                                                            v268 = (int)(SHIBYTE(v267.m256i_i64[1]));
                                                            v168 = jni_558(a1);
                                                            if (v267.m256i_i32[6] >= v168) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v153, v267.m256i_u32[6], 1, v268);
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v267.m256i_i32[6] = 1;
                                                            v268 = (int)(SBYTE6(v267.m256i_i64[1]));
                                                            v170 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v170) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v267.m256i_i64[1], v267.m256i_u32[6], 1, v268);
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v267.m256i_i32[6] = 2;
                                                            v268 = (int)(SBYTE5(v267.m256i_i64[1]));
                                                            v172 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v172) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v267.m256i_i64[1], v267.m256i_u32[6], 1, v268);
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v267.m256i_i32[6] = 3;
                                                            v174 = (int)(v267.m256i_i64[1] >>> 32);
                                                            v174 = SBYTE4(v267.m256i_i64[1]);
                                                            v175 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v175) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v267.m256i_i64[1], v267.m256i_u32[6], 1, v174);
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v267.m256i_i32[6] = 4;
                                                            v177 = v267.m256i_i64[1] >> 24;
                                                            v177 = SBYTE3(v267.m256i_i64[1]);
                                                            v178 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v178) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v267.m256i_i64[1], v267.m256i_u32[6], 1, v177);
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v267.m256i_i32[6] = 5;
                                                            v180 = v267.m256i_i64[1] >> 16;
                                                            v180 = SBYTE2(v267.m256i_i64[1]);
                                                            v181 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v181) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v267.m256i_i64[1], v267.m256i_u32[6], 1, v180);
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v267.m256i_i32[6] = 6;
                                                            v183 = v267.m256i_i64[1] >> 8;
                                                            v183 = SBYTE1(v267.m256i_i64[1]);
                                                            v184 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v184) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v267.m256i_i64[1], v267.m256i_u32[6], 1, v183);
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v267.m256i_i32[6] = 7;
                                                            v268 = (int)(((int)(v267.m256i_i64[1] >>> 32)) >>> 32);
                                                            v268 = (byte)v267.m256i_i64[1];
                                                            v186 = v267.m256i_i64[1].length;
                                                            if ((v267.m256i_i32[6] >= v186) || (v267.m256i_i32[6] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v267.m256i_i64[1], v267.m256i_u32[6], 1, v268);
                                                            v267.m256i_i64[1] = v265;
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v267.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v267.m256i_i64[1] = v267.m256i_i64[1].doFinal(v267.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v267.m256i_i32[4] = 0;
                                                            if (v267.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v190 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[4] >= v190) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v267.m256i_i64[1], 0);
                                                            v267.m256i_i32[2] = *(v191 + v267.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v267.m256i_i64[1], v191, 2);
                                                            v267.m256i_i64[1] = ((long)v267.m256i_u32[2]) << 56;
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v267.m256i_i32[6] = 1;
                                                            v192 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v192) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v267.m256i_i64[1], 0);
                                                            v267.m256i_i32[4] = *(v193 + v267.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v267.m256i_i64[1], v193, 2);
                                                            v267.m256i_i64[3] = 2;
                                                            v267.m256i_i64[1] = ((long)v267.m256i_u8[16]) << 48;
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v194 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v194) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v267.m256i_i64[1], 0);
                                                            v267.m256i_i32[4] = *(v195 + v267.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v267.m256i_i64[1], v195, 2);
                                                            v267.m256i_i64[3] = 3;
                                                            v267.m256i_i64[1] = ((long)v267.m256i_u8[16]) << 40;
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v196 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v196) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v267.m256i_i64[1], 0);
                                                            v267.m256i_i32[4] = *(v197 + v267.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v267.m256i_i64[1], v197, 2);
                                                            v267.m256i_i64[3] = 4;
                                                            v267.m256i_i64[1] = ((long)v267.m256i_u8[16]) << 32;
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v198 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v198) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v267.m256i_i64[1], 0);
                                                            v267.m256i_i32[4] = *(v199 + v267.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v267.m256i_i64[1], v199, 2);
                                                            v267.m256i_i64[3] = 5;
                                                            v267.m256i_i64[1] = (int)(v267.m256i_i32[4] << 24);
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v200 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v200) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v267.m256i_i64[1], 0);
                                                            v267.m256i_i32[4] = *(v201 + v267.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v267.m256i_i64[1], v201, 2);
                                                            v267.m256i_i64[3] = 6;
                                                            v267.m256i_i64[1] = v267.m256i_u8[16] << 16;
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v202 = v267.m256i_i64[1].length;
                                                            if (v267.m256i_i32[6] >= v202) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v267.m256i_i64[1], 0);
                                                            v267.m256i_i32[4] = *(v203 + v267.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v267.m256i_i64[1], v203, 2);
                                                            v267.m256i_i64[3] = 7;
                                                            v267.m256i_i64[1] = (int)(v267.m256i_i16[8] << 8);
                                                            v267.m256i_i64[2] = v267.m256i_i64[1];
                                                            v204 = v267.m256i_i64[1].length;
                                                            if ((v267.m256i_i32[6] >= v204) || (v267.m256i_i32[6] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v267.m256i_i64[1], 0);
                                                            v267.m256i_i32[4] = *(v205 + v267.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v267.m256i_i64[1], v205, 2);
                                                            v267.m256i_i64[3] = 255;
                                                            v267.m256i_i64[1] = v267.m256i_u8[16];
                                                            *(v267.m256i_u64[1]) = *v267.m256i_i8;
                                                            v267.m256i_i64[0] = v267.m256i_i64[2];
                                                            if (v102 >= 0xFF) {
                                                            } else {
                                                                v206 = v102 + 1;
                                                            }
                                                            if (v267.m256i_i32[2] != 0) {
                                                                if (v117 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v266) >= v117.length) || ((v266 & 0x80000000) != 0)) {
                                                                    // goto LABEL_260;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v266, 1, v267.m256i_i64[0]);
                                                                v265 = v282;
                                                                v266 = v271;
                                                                if (((int)v282) < ((int)v271)) {
                                                                    if (v206 == 255) {
                                                                    } else {
                                                                        v247 = v206 + 1;
                                                                    }
                                                                    v266 = v282;
                                                                    v248 = v282 + 8;
                                                                    v267.m256i_i32[0] = v282 + 8;
                                                                    // goto LABEL_133;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(24837, v288))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v219 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v288 = v219.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v221 = NewGlobalRef(v288);
                                                                    v213 = sub_46EF4360ED20(a1, 24837, v221);
                                                                }
                                                                v265 = sub_46EF4360F510(a1, v213);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v265 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v213) >= v265.length) || ((v213 & 0x80000000) != 0)) {
                                                                    // goto LABEL_260;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v213, 1, v267.m256i_i64[0]);
                                                                v265 = v282;
                                                                v266 = v271;
                                                                if (((int)v282) >= ((int)v271)) {
                                                                    ol.b = v117;
                                                                    v257 = new ConcurrentHashMap();
                                                                    if (v257 != 0) {
                                                                        if (v257 == 0) {
                                                                            // goto LABEL_272;
                                                                        }
                                                                        super.<init>();
                                                                        ol.c = v257;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v206 == 255) {
                                                                    // goto LABEL_224;
                                                                }
                                                                ++v206;
                                                            }
                                                            // label LABEL_224:
                                                            v282 = 0;
                                                            v271 = v271;
                                                            v266 = v282;
                                                            v161 = v282 + 8;
                                                            v267.m256i_i32[0] = v161;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v119 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v265 = v119.substring(v266);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(24840, v287))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v225 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v287 = v225.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v227 = NewGlobalRef(v287);
                                                                v224 = sub_46EF4360ED20(a1, 24840, v227);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v265 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v265 = v265.getBytes(v224);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v266 = v154;
                                                            v267.m256i_i64[0] = v265;
                                                            v267.m256i_i32[2] = 0;
                                                            if (v265 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            if (v267.m256i_i32[2] >= v265.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[2] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v230 = GetPrimitiveArrayCritical(v265, 0);
                                                            v267.m256i_i32[0] = *(v230 + v267.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v265, v230, 2);
                                                            v267.m256i_i64[0] = ((long)v267.m256i_u32[0]) << 56;
                                                            v267.m256i_i64[1] = v265;
                                                            v267.m256i_i32[4] = 1;
                                                            if (v267.m256i_i32[4] >= v265.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v232 = GetPrimitiveArrayCritical(v265, 0);
                                                            v267.m256i_i32[2] = *(v232 + v267.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v265, v232, 2);
                                                            v267.m256i_i64[2] = 2;
                                                            v267.m256i_i64[0] = ((long)v267.m256i_u8[8]) << 48;
                                                            v267.m256i_i64[1] = v265;
                                                            if (v267.m256i_i32[4] >= v265.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v234 = GetPrimitiveArrayCritical(v265, 0);
                                                            v267.m256i_i32[2] = *(v234 + v267.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v265, v234, 2);
                                                            v267.m256i_i64[2] = 3;
                                                            v267.m256i_i64[0] = ((long)v267.m256i_u8[8]) << 40;
                                                            v267.m256i_i64[1] = v265;
                                                            if (v267.m256i_i32[4] >= v265.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v236 = GetPrimitiveArrayCritical(v265, 0);
                                                            v267.m256i_i32[2] = *(v236 + v267.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v265, v236, 2);
                                                            v267.m256i_i64[2] = 4;
                                                            v267.m256i_i64[0] = ((long)v267.m256i_u8[8]) << 32;
                                                            v267.m256i_i64[1] = v265;
                                                            if (v267.m256i_i32[4] >= v265.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v238 = GetPrimitiveArrayCritical(v265, 0);
                                                            v267.m256i_i32[2] = *(v238 + v267.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v265, v238, 2);
                                                            v267.m256i_i64[2] = 5;
                                                            v267.m256i_i64[0] = (int)(v267.m256i_i32[2] << 24);
                                                            v267.m256i_i64[1] = v265;
                                                            if (v267.m256i_i32[4] >= v265.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v240 = GetPrimitiveArrayCritical(v265, 0);
                                                            v267.m256i_i32[2] = *(v240 + v267.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v265, v240, 2);
                                                            v267.m256i_i64[2] = 6;
                                                            v267.m256i_i64[0] = v267.m256i_u8[8] << 16;
                                                            v267.m256i_i64[1] = v265;
                                                            if (v267.m256i_i32[4] >= v265.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v267.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v242 = GetPrimitiveArrayCritical(v265, 0);
                                                            v267.m256i_i32[2] = *(v242 + v267.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v265, v242, 2);
                                                            v267.m256i_i64[2] = 7;
                                                            v267.m256i_i64[0] = (int)(v267.m256i_i16[4] << 8);
                                                            v267.m256i_i64[1] = v265;
                                                            if ((v267.m256i_i32[4] >= v265.length) || (v267.m256i_i32[4] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            v244 = GetPrimitiveArrayCritical(v265, 0);
                                                            v267.m256i_i32[2] = *(v244 + v267.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v265, v244, 2);
                                                            *v267.m256i_i8 = v267.m256i_u8[8] | ((int)v267.m256i_u64[0]);
                                                            *(v267.m256i_u64[1]) = *v267.m256i_i8;
                                                            v267.m256i_i64[0] = v267.m256i_i64[2];
                                                            v267.m256i_i32[2] = 8;
                                                            v267.m256i_i64[1] = new byte[8];
                                                            v154 = v154 + 1;
                                                            if (v267.m256i_i64[1] == 0) {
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
                    // goto LABEL_260;
                }
            }
            // goto LABEL_272;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
