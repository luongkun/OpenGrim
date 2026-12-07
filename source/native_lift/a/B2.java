package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/B2
public abstract class B2 {

    private static float A; // F
    private static float l; // F
    protected xC w; // La/xC;
    protected AC H; // La/AC;
    private zD E; // La/zD;
    private int F; // I
    private int C; // I
    private static int f; // I
    private static long c; // J
    private static long g; // J
    private static Object[] m; // [Ljava/lang/Object;
    private static String[] o; // [Ljava/lang/String;

    public B2(xC arg0, AC arg1) {
        // non-native constructor; body in original jar
    }

    public boolean g() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean F() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public void h() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef36125a40  (()La/mz;)
    // lift confidence: medium
    public mz A() {
        return null;
    }

    // native EA: 0x46ef36125a50  (()Z)
    // lift confidence: medium
    public boolean M() {
        return false;
    }

    // native EA: 0x46ef36125a60  (()La/TU;)
    // lift confidence: medium
    public TU J() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v45;
            long v46;
            long v51;
            long v53;
            long v60;
            long v65;
            long v73;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v100;
            long v103;
            long v112;
            long v114;
            long v118;
            long v120;
            long v122;
            long v129;
            long v134;
            long v140;
            long v142;
            long v151;
            long v153;
            long v157;
            long v164;
            long v165;

        if (((int)(NativeSupport.raw(96213, v164))) == 0) {
            v51 = Object.lookup();
            return null;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v165 = v51.findStatic();
            return null;
            v65 = new Class[2];
            v65[0] = Long.TYPE;
            v65[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v51;
            v75[1] = "\u00fd";
            v75[2] = v73;
            v164 = InternalUtil.invokeMethodHandle();
            v164 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(a1, 96213, v81);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (v16 != 0) {
            v18 = v16.y();
            if (((int)(NativeSupport.raw(96215, v164))) == 0) {
                v84 = Object.lookup();
                return null;
                v86 = new Class[3];
                v86[0] = MethodHandles.Lookup.class;
                v86[1] = String.class;
                v86[2] = MethodType.class;
                v92 = MethodType.methodType();
                return null;
                v84.findStatic();
                v100 = new Class[3];
                v103 = env;
                NativeSupport.raw(a1, v100, 0, Object.class);
                v100[1] = Long.TYPE;
                v100[2] = Long.TYPE;
                v112 = MethodType.methodType();
                v114 = new Object[3];
                v114[0] = v84;
                v114[1] = "o";
                v114[2] = v112;
                v164 = InternalUtil.invokeMethodHandle();
                v164 = InternalUtil.spreadOf();
                v118 = NewGlobalRef(v164);
                v164 = sub_46EF4360ED20(a1, 96215, v118);
            }
            v21 = new Object[3];
            v21[0] = v18;
            v26 = Long.valueOf();
            v21[1] = v26;
            v27 = Long.valueOf();
            v21[2] = v27;
            v31 = InternalUtil.invokeSpread();
            v31.floatValue();
            if (((int)(NativeSupport.raw(96216, v164))) == 0) {
                v120 = Object.lookup();
                return null;
                v122 = new Class[3];
                v122[0] = MethodHandles.Lookup.class;
                v122[1] = String.class;
                v122[2] = MethodType.class;
                v129 = MethodType.methodType();
                return null;
                v165 = v120.findStatic();
                return null;
                v134 = new Class[4];
                v140 = GetStaticObjectField(Float.class);
                v134[0] = v140;
                v142 = env;
                NativeSupport.raw(a1, v134, 1, Float.TYPE);
                v134[2] = Long.TYPE;
                v134[3] = Long.TYPE;
                v151 = MethodType.methodType();
                v153 = new Object[3];
                v153[0] = v120;
                v153[1] = "\u00fd";
                v153[2] = v151;
                v164 = InternalUtil.invokeMethodHandle();
                v164 = InternalUtil.spreadOf();
                v157 = NewGlobalRef(v164);
                v164 = sub_46EF4360ED20(a1, 96216, v157);
            }
            v34 = new Object[4];
            v39 = Float.valueOf();
            v34[0] = v39;
            v40 = Float.valueOf();
            v34[1] = v40;
            v45 = Long.valueOf();
            v34[2] = v45;
            v46 = Long.valueOf();
            v34[3] = v46;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36127720  (()Z)
    // lift confidence: medium
    public boolean h() {
        return false;
    }

    // native EA: 0x46ef36127730  (()Z)
    // lift confidence: medium
    public boolean s() {
        return false;
    }

    // native EA: 0x46ef36127740  (()La/C01;)
    // lift confidence: medium
    protected C01 K() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v41;
            long v45;
            long v47;
            long v54;
            long v59;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v85;
            long v90;
            long v96;
            long v99;
            long v101;
            long v105;
            long v107;
            long v109;
            long v112;
            long v117;
            long v123;
            long v126;
            long v135;
            long v137;
            long v141;
            long v149;
            long v150;
            long v151;

        if (((int)(NativeSupport.raw(96217, v149))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v150 = v45.findStatic();
            return null;
            v59 = new Class[2];
            v59[0] = Long.TYPE;
            v59[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v45;
            v69[1] = "\u00fd";
            v69[2] = v67;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 96217, v75);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(96218, v149))) == 0) {
            v77 = Object.lookup();
            return null;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v85 = MethodType.methodType();
            return null;
            v151 = v77.findStatic();
            return null;
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v77;
            v101[1] = aBxes;
            v101[2] = v99;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 96218, v105);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(96220, v149))) == 0) {
            v107 = Object.lookup();
            return null;
            v109 = new Class[3];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v117 = MethodType.methodType();
            v151 = v107.findStatic();
            return null;
            v123 = new Class[4];
            v123[0] = Object.class;
            v126 = env;
            NativeSupport.raw(a1, v123, 1, Object.class);
            v123[2] = Long.TYPE;
            v123[3] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v107;
            v137[1] = "o";
            v137[2] = v135;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 96220, v141);
        }
        v31 = new Object[4];
        v31[0] = v16;
        v31[1] = v28;
        v36 = Long.valueOf();
        v31[2] = v36;
        v37 = Long.valueOf();
        v31[3] = v37;
        v41 = InternalUtil.invokeSpread();
        if ((C01.class != 0) && ((v41 instanceof C01) == 0)) {
        }
    }

    // native EA: 0x46ef361290f0  (()La/C01;)
    // lift confidence: medium
    protected C01 Z() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v41;
            long v45;
            long v47;
            long v54;
            long v59;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v85;
            long v90;
            long v96;
            long v99;
            long v101;
            long v105;
            long v107;
            long v109;
            long v112;
            long v117;
            long v123;
            long v126;
            long v135;
            long v137;
            long v141;
            long v149;
            long v150;
            long v151;

        if (((int)(NativeSupport.raw(96221, v149))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v150 = v45.findStatic();
            return null;
            v59 = new Class[2];
            v59[0] = Long.TYPE;
            v59[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v45;
            v69[1] = "\u00fd";
            v69[2] = v67;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 96221, v75);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(96222, v149))) == 0) {
            v77 = Object.lookup();
            return null;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v85 = MethodType.methodType();
            return null;
            v151 = v77.findStatic();
            return null;
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v77;
            v101[1] = aBxes;
            v101[2] = v99;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 96222, v105);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(96224, v149))) == 0) {
            v107 = Object.lookup();
            return null;
            v109 = new Class[3];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v117 = MethodType.methodType();
            v151 = v107.findStatic();
            return null;
            v123 = new Class[4];
            v123[0] = Object.class;
            v126 = env;
            NativeSupport.raw(a1, v123, 1, Object.class);
            v123[2] = Long.TYPE;
            v123[3] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v107;
            v137[1] = "o";
            v137[2] = v135;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 96224, v141);
        }
        v31 = new Object[4];
        v31[0] = v16;
        v31[1] = v28;
        v36 = Long.valueOf();
        v31[2] = v36;
        v37 = Long.valueOf();
        v31[3] = v37;
        v41 = InternalUtil.invokeSpread();
        if ((C01.class != 0) && ((v41 instanceof C01) == 0)) {
        }
    }

    // native EA: 0x46ef3612aaa0  (()Z)
    // lift confidence: low
    protected boolean C() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v23;
            long v25;
            long v32;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v61;
            long v62;
            long v65;
            long v67;
            long v69;
            long v76;
            long v81;
            long v84;
            long v92;
            long v94;
            long v100;
            long v104;
            long v105;
            long v233;

        if (((int)(NativeSupport.raw(96225, v233))) == 0) {
            v23 = Object.lookup();
            return false;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v23;
            v51[1] = "\u00fd";
            v51[2] = v49;
            v233 = InternalUtil.invokeMethodHandle();
            v233 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 96225, v57);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 != 0) {
            // label LABEL_18:
            if (self != 0) {
                self.Z();
                return false;
            } else {
                v61 = env;
                if (NullPointerException.class == 0) {
                    v62 = NativeSupport.raw(a1);
                    // label LABEL_59:
                    v65 = env;
                    if ((NativeSupport.raw(a1, v62, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(96230, v233))) != 0) {
                            // goto LABEL_140;
                        }
                        v67 = Object.lookup();
                        return false;
                        v69 = new Class[3];
                        v69[0] = MethodHandles.Lookup.class;
                        v69[1] = String.class;
                        v69[2] = MethodType.class;
                        v76 = MethodType.methodType();
                        return false;
                        v67.findStatic();
                        return false;
                        v81 = new Class[3];
                        v84 = env;
                        NativeSupport.raw(a1, v81, 0, Object.class);
                        v81[1] = Long.TYPE;
                        v81[2] = Long.TYPE;
                        v92 = MethodType.methodType();
                        v94 = new Object[3];
                        v94[0] = v67;
                        v94[1] = "\u00fd";
                        v94[2] = v92;
                        v233 = InternalUtil.invokeMethodHandle();
                        v233 = InternalUtil.spreadOf();
                        v100 = NewGlobalRef(v233);
                        // goto LABEL_182;
                    }
                    // goto LABEL_152;
                    // label LABEL_151:
                    NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v62 = NativeSupport.exceptionOccurred();
            // goto LABEL_59;
        }
        if (self != 0) {
            v59 = self.K();
            if (v59 == 0) {
                return false;
            }
            // goto LABEL_18;
        } else {
            v104 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v105 = NativeSupport.exceptionOccurred();
        // goto LABEL_93;
    }

    // native EA: 0x46ef3612d000  (()I)
    // lift confidence: high
    protected int v() {
            long v7;
            long v12;
            long v13;
            long v17;
            long v22;
            long v24;
            long v31;
            long v36;
            long v42;
            long v45;
            long v47;
            long v53;
            Object[] v56 = new Object[2];

        if (((int)(NativeSupport.raw(96231, stack))) == 0) {
            v22 = Object.lookup();
            return 0;
            v24 = new Class[3];
            v24[0] = MethodHandles.Lookup.class;
            v24[1] = String.class;
            v24[2] = MethodType.class;
            v31 = MethodType.methodType();
            return 0;
            v36 = new Class[2];
            v42 = GetStaticObjectField(Long.class);
            v36[0] = v42;
            v36[1] = Long.TYPE;
            v45 = MethodType.methodType();
            v47 = new Object[3];
            v47[0] = v22;
            v47[1] = aBxes;
            v47[2] = v45;
            v53 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v7 = new Object[2];
        v12 = Long.valueOf();
        v7[0] = v12;
        v13 = Long.valueOf();
        v7[1] = v13;
        v17 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3612d970  (()I)
    // lift confidence: high
    protected int f() {
            long v7;
            long v12;
            long v13;
            long v17;
            long v22;
            long v24;
            long v31;
            long v36;
            long v42;
            long v45;
            long v47;
            long v53;
            Object[] v56 = new Object[2];

        if (((int)(NativeSupport.raw(96232, stack))) == 0) {
            v22 = Object.lookup();
            return 0;
            v24 = new Class[3];
            v24[0] = MethodHandles.Lookup.class;
            v24[1] = String.class;
            v24[2] = MethodType.class;
            v31 = MethodType.methodType();
            return 0;
            v36 = new Class[2];
            v42 = GetStaticObjectField(Long.class);
            v36[0] = v42;
            v36[1] = Long.TYPE;
            v45 = MethodType.methodType();
            v47 = new Object[3];
            v47[0] = v22;
            v47[1] = aBxes;
            v47[2] = v45;
            v53 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v7 = new Object[2];
        v12 = Long.valueOf();
        v7[0] = v12;
        v13 = Long.valueOf();
        v7[1] = v13;
        v17 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3612e2e0  (()Z)
    // lift confidence: medium
    protected boolean p() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            int v22;
            long v24;
            long v26;
            long v33;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v60;
            long v61;
            long v62;
            long v135;
            long v137;
            byte v141;
            long v255;

        if (((int)(NativeSupport.raw(96233, v255))) == 0) {
            v24 = Object.lookup();
            return false;
            v26 = new Class[3];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = MethodType.class;
            v33 = MethodType.methodType();
            v24.findStatic();
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v24;
            v52[1] = "\u00fd";
            v52[2] = v50;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 96233, v58);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (self != 0) {
            v22 = self.v();
            if (v20 == 0) {
                return false;
            }
            if (v22 > 0) {
                return false;
            }
            self.f();
            return false;
            v62 = NativeSupport.exceptionOccurred();
            v135 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                v137 = env;
                // label LABEL_118:
                v141 = NativeSupport.raw(a1, v62, Pl.class);
                // goto LABEL_141;
            }
            // goto LABEL_96;
        } else {
            v60 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v61 = NativeSupport.exceptionOccurred();
        // goto LABEL_54;
    }

    // native EA: 0x46ef36130b40  (()Z)
    // lift confidence: low
    protected boolean R() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            long v27;
            long v34;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v62;
            long v63;
            long v65;
            long v68;
            long v69;
            long v75;
            long v76;
            long v80;
            long v82;
            long v83;
            long v85;
            long v87;
            long v89;
            long v96;
            long v101;
            long v110;
            long v112;
            long v118;
            long v122;
            long v123;
            long v125;
            long v131;
            long v132;
            long v136;
            long v139;
            long v145;
            long v146;
            long v150;
            long v154;
            long v155;
            long v162;
            long v169;
            long v171;
            long v176;
            long v177;
            long v182;
            long v184;
            long v187;
            long v188;
            long v190;
            long v192;
            long v199;
            long v204;
            long v210;
            long v213;
            long v215;
            long v221;
            long v225;
            long v231;
            long v234;
            long v238;
            long v240;
            long v247;
            long v252;
            long v258;
            long v261;
            long v263;
            long v269;
            long v272;
            long v277;
            long v278;
            long v282;
            long v284;
            long v286;
            long v293;
            long v298;
            long v307;
            long v309;
            long v318;
            long v320;
            long v321;
            long v325;
            long v326;
            long v327;
            long v330;
            long v331;
            long v334;
            long v335;

        v7 = B2.c ^ 0x4454091A92AB;
        if (((int)(NativeSupport.raw(96237, v325))) == 0) {
            v25 = Object.lookup();
            return false;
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
            v53[1] = "\u00fd";
            v53[2] = v51;
            v325 = InternalUtil.invokeMethodHandle();
            v325 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v325);
            v325 = sub_46EF4360ED20(a1, 96237, v59);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v326 = v19.intValue();
        v327 = v326;
        if (v326 == 0) {
            // goto LABEL_24;
        }
        // goto LABEL_19;
        v61 = env;
        if (NullPointerException.class == 0) {
            v62 = NativeSupport.raw(a1);
            // label LABEL_59:
            v65 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    if ((v62 instanceof Pl) == 0) {
                        // goto LABEL_274;
                    }
                    // label LABEL_260:
                    // label LABEL_261:
                    if (((int)(NativeSupport.raw(96241, v325))) == 0) {
                        v284 = Object.lookup();
                        return false;
                        v286 = new Class[3];
                        v286[0] = MethodHandles.Lookup.class;
                        v286[1] = String.class;
                        v286[2] = MethodType.class;
                        v293 = MethodType.methodType();
                        return false;
                        v284.findStatic();
                        return false;
                        v298 = new Class[3];
                        v298[0] = Object.class;
                        v298[1] = Long.TYPE;
                        v298[2] = Long.TYPE;
                        v307 = MethodType.methodType();
                        v309 = new Object[3];
                        v309[0] = v284;
                        v309[1] = "\u00fd";
                        v309[2] = v307;
                        v325 = InternalUtil.invokeMethodHandle();
                        v325 = InternalUtil.spreadOf();
                        v118 = NewGlobalRef(v325);
                        // label LABEL_304:
                        v325 = sub_46EF4360ED20(a1, 96241, v118);
                    }
                    // label LABEL_262:
                    v272 = new Object[3];
                    v272[0] = v62;
                    v277 = Long.valueOf();
                    v272[1] = v277;
                    v278 = Long.valueOf();
                    v272[2] = v278;
                    v282 = InternalUtil.invokeSpread();
                    if (v282 == 0) {
                        return false;
                    }
                    v234 = env;
                    // label LABEL_275:
                    NativeSupport.raw(a1, v282);
                    return false;
                }
                if (((int)(NativeSupport.raw(96238, v325))) != 0) {
                    // label LABEL_62:
                    v68 = env;
                    v69 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v69[0] = v62;
                    if (Long.class == 0) {
                        // goto LABEL_116;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_116;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_116;
                    }
                    v75 = Long.valueOf();
                    v69[1] = v75;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_116;
                    }
                    v76 = Long.valueOf();
                    v69[2] = v76;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_116;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_116;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_116;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_116;
                    }
                    v80 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_116;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_116;
                    }
                    if (v80 != 0) {
                        Throw();
                        // goto LABEL_116;
                    }
                    // goto LABEL_212;
                    // label LABEL_257:
                    v123 = NativeSupport.raw(a1);
                    // goto LABEL_258;
                }
                if (Object.class == 0) {
                    // goto LABEL_116;
                }
                if (lookup == 0) {
                    // goto LABEL_116;
                }
                v122 = Object.lookup();
                // goto LABEL_116;
                v68 = env;
                if (Class.class == 0) {
                    // goto LABEL_257;
                }
                v162 = NativeSupport.raw(a1, 3, Class.class, 0);
                v68 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_257;
                }
                NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
                v68 = env;
                if (String.class == 0) {
                    // goto LABEL_257;
                }
                NativeSupport.raw(a1, v162, 1, String.class);
                v68 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_257;
                }
                NativeSupport.raw(a1, v162, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_116;
                }
                v169 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                // goto LABEL_116;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_116;
                }
                v171 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_307;
                }
                v318 = NativeSupport.raw(a1, aBxes);
                v122.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v176 = env;
                v177 = NativeSupport.raw(a1, 3, Class.class, 0, v318, v169, MethodHandles.Lookup.class, v325);
                v176 = env;
                NativeSupport.raw(a1, v177, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_184;
                }
                v182 = env;
                if (Long.TYPE == 0) {
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_227;
                }
                v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v177[1] = v184;
                v177[2] = Long.TYPE;
                // label LABEL_184:
                // label LABEL_227:
                if ((v188 instanceof Pl) == 0) {
                    v234 = env;
                    // goto LABEL_275;
                }
                // goto LABEL_261;
                v176 = env;
                v225 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
                v225[0] = v122;
                v225[1] = "\u00fd";
                v225[2] = v187;
                v325 = InternalUtil.invokeMethodHandle();
                v325 = InternalUtil.spreadOf();
                v231 = NewGlobalRef(v325);
                v325 = sub_46EF4360ED20(a1, 96238, v231);
                // goto LABEL_62;
                // goto LABEL_184;
                v188 = NativeSupport.raw(a1);
                // goto LABEL_227;
                v63 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_274;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        if (v188.E != 0) {
            // label LABEL_23:
            // label LABEL_24:
            // goto LABEL_25;
            v82 = env;
            if (NullPointerException.class == 0) {
                v83 = NativeSupport.raw(a1);
                // label LABEL_80:
                v85 = env;
                if ((NativeSupport.raw(a1, v83, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(96242, v325))) != 0) {
                        // goto LABEL_262;
                    }
                    v87 = Object.lookup();
                    return false;
                    v89 = new Class[3];
                    v89[0] = MethodHandles.Lookup.class;
                    v89[1] = String.class;
                    v89[2] = MethodType.class;
                    v96 = MethodType.methodType();
                    return false;
                    v87.findStatic();
                    return false;
                    v101 = new Class[3];
                    v101[0] = Object.class;
                    v101[1] = Long.TYPE;
                    v101[2] = Long.TYPE;
                    v110 = MethodType.methodType();
                    v112 = new Object[3];
                    v112[0] = v87;
                    v112[1] = "\u00fd";
                    v112[2] = v110;
                    v325 = InternalUtil.invokeMethodHandle();
                    v325 = InternalUtil.spreadOf();
                    v118 = NewGlobalRef(v325);
                    // goto LABEL_304;
                }
                // label LABEL_274:
                v234 = env;
                // goto LABEL_275;
                // label LABEL_273:
                NativeSupport.raw(a1);
                // goto LABEL_274;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_25:
            return false;
            v83 = NativeSupport.exceptionOccurred();
            // goto LABEL_80;
        }
        if (((int)(NativeSupport.raw(96239, v325))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_116;
            }
            if (lookup == 0) {
                // goto LABEL_116;
            }
            v190 = Object.lookup();
            // goto LABEL_116;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_257;
            }
            v192 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_257;
            }
            NativeSupport.raw(a1, v192, 0, MethodHandles.Lookup.class);
            v68 = env;
            if (String.class == 0) {
                // goto LABEL_257;
            }
            NativeSupport.raw(a1, v192, 1, String.class);
            v68 = env;
            if (MethodType.class == 0) {
                // goto LABEL_257;
            }
            NativeSupport.raw(a1, v192, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_116;
            }
            v199 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            // goto LABEL_116;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v171 = env;
            if (self.findStatic == 0) {
                // goto LABEL_307;
            }
            v320 = NativeSupport.raw(a1, aBxes);
            v335 = v190.findStatic();
            // goto LABEL_116;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_257;
            }
            v204 = NativeSupport.raw(a1, 2, Class.class, 0, v320, v199, MethodHandles.Lookup.class, v325);
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            v154 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_308;
            }
            v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v204[0] = v210;
            v204[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_116;
            }
            v213 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_257;
            }
            v215 = NativeSupport.raw(a1, 3, Object.class, 0, v204);
            v215[0] = v190;
            v215[1] = "\u00fd";
            v215[2] = v213;
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_116;
            }
            v325 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_116;
            }
            v325 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v221 = NewGlobalRef(v325);
            v325 = sub_46EF4360ED20(a1, 96239, v221);
        }
        v68 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        v125 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_116;
        }
        if (Long.class == 0) {
            // goto LABEL_116;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_116;
        }
        v131 = Long.valueOf();
        v125[0] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        v132 = Long.valueOf();
        v125[1] = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_116;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_116;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_116;
        }
        v136 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (self == 0) {
            v154 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
        }
        if (B2.class == 0) {
            // goto LABEL_116;
        }
        if (self.w == 0) {
            // goto LABEL_116;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (((int)(NativeSupport.raw(96240, v325))) != 0) {
            // label LABEL_136:
            v68 = env;
            v139 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_116;
            }
            v145 = Long.valueOf();
            v139[0] = v145;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v146 = Long.valueOf();
            v139[1] = v146;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_116;
            }
            v150 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (CEb.class == 0) {
                // goto LABEL_116;
            }
            if (CEb.class == 0) {
                // goto LABEL_116;
            }
            v154 = env;
            if (CEb.W == 0) {
                // goto LABEL_308;
            }
            v330 = NativeSupport.raw(a1, CEb.class, CEb.W);
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v331 = 1;
            v155 = new CEb[1];
            if (v155 == 0) {
                // goto LABEL_116;
            }
            v154 = env;
            if (CEb.y == 0) {
                // goto LABEL_308;
            }
            v334 = NativeSupport.raw(a1, CEb.class, CEb.y);
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v155[0] = v334;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (dh.class == 0) {
                // goto LABEL_116;
            }
            if (self.M == 0) {
                // goto LABEL_116;
            }
            if (v136 != 0) {
                v327 = v136.M(self.w);
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                // label LABEL_162:
                self.E = v327;
                // goto LABEL_23;
                // goto LABEL_116;
                v154 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_162;
                // label LABEL_116:
                v123 = NativeSupport.exceptionOccurred();
                // label LABEL_258:
                v85 = env;
                if (Pl.class == 0) {
                    // goto LABEL_273;
                }
                if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                    // goto LABEL_274;
                }
                // goto LABEL_260;
                // label LABEL_308:
                v123 = NativeSupport.raw(a1);
                // goto LABEL_258;
            }
            // label LABEL_212:
            v154 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_116;
            // goto LABEL_308;
            // goto LABEL_257;
        }
        if (Object.class == 0) {
            // goto LABEL_116;
        }
        if (lookup == 0) {
            // goto LABEL_116;
        }
        v238 = Object.lookup();
        // goto LABEL_116;
        v68 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v240 = NativeSupport.raw(a1, 3, Class.class, 0);
        v68 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v240, 0, MethodHandles.Lookup.class);
        v68 = env;
        if (String.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v240, 1, String.class);
        v68 = env;
        if (MethodType.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v240, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_116;
        }
        v247 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        // goto LABEL_116;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_116;
        }
        v171 = env;
        v321 = NativeSupport.raw(a1, aBxes);
        v335 = v238.findStatic();
        // goto LABEL_116;
        v68 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v252 = NativeSupport.raw(a1, 2, Class.class, 0, v321, v247, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_116;
        }
        v154 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_308;
        }
        v258 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v252[0] = v258;
        v252[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_116;
        }
        v261 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        v68 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        v263 = NativeSupport.raw(a1, 3, Object.class, 0, v252);
        v263[0] = v238;
        v263[1] = aBxes;
        v263[2] = v261;
        if (InternalUtil.class == 0) {
            // goto LABEL_116;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_116;
        }
        v325 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_116;
        }
        v325 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        v269 = NewGlobalRef(v325);
        v325 = sub_46EF4360ED20(a1, 96240, v269);
        // goto LABEL_136;
        // label LABEL_307:
        v123 = NativeSupport.raw(a1);
        // goto LABEL_258;
        v62 = NativeSupport.exceptionOccurred();
        // goto LABEL_59;
    }

    // native EA: 0x46ef36134780  (()V)
    // lift confidence: low
    protected void p() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v23;
            long v25;
            long v26;
            long v30;
            long v32;
            long v39;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            long v69;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            long v89;
            byte v93;
            long v95;
            long v97;
            long v100;
            long v104;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v123;
            long v124;
            long v128;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v145;
            long v152;
            long v157;
            long v160;
            long v168;
            long v170;
            long v176;
            long v179;
            long v185;
            long v187;
            long v193;

        if (((int)(NativeSupport.raw(96243, v193))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            v30.findStatic();
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v30;
            v58[1] = "\u00fd";
            v58[2] = v56;
            v193 = InternalUtil.invokeMethodHandle();
            v193 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 96243, v64);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 == 0) {
            // goto LABEL_31;
        }
        // goto LABEL_19;
        v22 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_65;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.E);
        if (v23 == 0) {
            return;
        }
        // goto LABEL_180;
        v25 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_118;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_180:
        v25 = env;
        if (self.E == 0) {
            // goto LABEL_118;
        }
        v26 = NativeSupport.raw(a1, self, self.E);
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (zD.class == 0) {
            // goto LABEL_89;
        }
        if (self.G == 0) {
            // goto LABEL_89;
        }
        if (v26 != 0) {
            v26.G();
            // label LABEL_31:
            self.E = 0;
            return;
            // goto LABEL_89;
        }
        // label LABEL_116:
        v25 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_89;
        // label LABEL_118:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_119;
        // goto LABEL_89;
        // goto LABEL_64;
        // label LABEL_65:
        v66 = NativeSupport.raw(a1);
        // goto LABEL_66;
        // label LABEL_64:
        v66 = NativeSupport.exceptionOccurred();
        // label LABEL_66:
        v69 = env;
        if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
            v89 = env;
            // label LABEL_85:
            v93 = NativeSupport.raw(a1, v66, Pl.class);
            // goto LABEL_121;
        }
        if (((int)(NativeSupport.raw(96244, v193))) != 0) {
            // goto LABEL_69;
        }
        if (Object.class == 0) {
            // goto LABEL_89;
        }
        if (lookup == 0) {
            // goto LABEL_89;
        }
        v95 = Object.lookup();
        // goto LABEL_89;
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_109;
        }
        v97 = NativeSupport.raw(a1, 3, Class.class, 0);
        v72 = env;
        // label LABEL_109:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_119;
        NativeSupport.raw(a1, v97, 2, v100);
        if (methodType == 0) {
            // goto LABEL_89;
        }
        v104 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        // goto LABEL_89;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_89;
        }
        v106 = env;
        if (self.findStatic == 0) {
            v87 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        v187 = NativeSupport.raw(a1, aBxes);
        v95.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Pl.class == 0) {
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v111 = env;
        if (Class.class == 0) {
            // goto LABEL_176;
        }
        v112 = NativeSupport.raw(a1, 3, Class.class, 0, v187, v104);
        v111 = env;
        if (Object.class == 0) {
            // goto LABEL_176;
        }
        NativeSupport.raw(a1, v112, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        v117 = env;
        if (Long.TYPE == 0) {
            v124 = NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v112[1] = v119;
        v112[2] = Long.TYPE;
        // label LABEL_108:
        // label LABEL_177:
        v89 = env;
        // goto LABEL_85;
        v111 = env;
        if (Object.class == 0) {
            // label LABEL_176:
            v124 = NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        v179 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
        v179[0] = v95;
        v179[1] = "\u00fd";
        v179[2] = v123;
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_108;
        }
        v193 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_108;
        }
        v193 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v185 = NewGlobalRef(v193);
        v193 = sub_46EF4360ED20(a1, 96244, v185);
        // label LABEL_69:
        v72 = env;
        if (Object.class == 0) {
            // goto LABEL_109;
        }
        v73 = NativeSupport.raw(a1, 3, Object.class, 0);
        v73[0] = v124;
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v79 = Long.valueOf();
        v73[1] = v79;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v80 = Long.valueOf();
        v73[2] = v80;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v84 = InternalUtil.invokeSpread();
        v86 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v84 == 0) {
                // goto LABEL_116;
            }
            Throw(v84);
        }
        // label LABEL_89:
        v87 = NativeSupport.exceptionOccurred();
        // goto LABEL_119;
        v87 = NativeSupport.raw(a1);
        // label LABEL_119:
        v128 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        v93 = NativeSupport.raw(a1, v87, Pl.class);
        // label LABEL_121:
        if (v93 == 0) {
            // goto LABEL_135;
        }
        if (((int)(NativeSupport.raw(96245, v193))) == 0) {
            v143 = Object.lookup();
            return;
            v145 = new Class[3];
            v145[0] = MethodHandles.Lookup.class;
            v145[1] = String.class;
            v145[2] = MethodType.class;
            v152 = MethodType.methodType();
            return;
            v143.findStatic();
            return;
            v157 = new Class[3];
            v160 = env;
            NativeSupport.raw(a1, v157, 0, Object.class);
            v157[1] = Long.TYPE;
            v157[2] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[3];
            v170[0] = v143;
            v170[1] = "\u00fd";
            v170[2] = v168;
            v193 = InternalUtil.invokeMethodHandle();
            v193 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 96245, v176);
        }
        v130 = new Object[3];
        v130[0] = v87;
        v136 = Long.valueOf();
        v130[1] = v136;
        v137 = Long.valueOf();
        v130[2] = v137;
        v141 = InternalUtil.invokeSpread();
        if (v141 != 0) {
            // label LABEL_133:
            Throw(v141);
            return;
        }
    }

    // native EA: 0x46ef36136790  ((I)V)
    // lift confidence: high
    protected void L(int arg0) {
        self.F = B2.g;
        self.C = arg0;
    }

    // native EA: 0x46ef36136a00  (()Z)
    // lift confidence: low
    protected boolean Z() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v25;
            long v28;
            long v30;
            long v37;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v64;
            long v65;
            long v68;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            long v84;
            long v85;
            long v88;
            long v95;
            long v97;
            long v102;
            long v103;
            long v108;
            long v110;
            long v113;
            long v114;
            long v117;
            long v122;
            long v123;
            long v127;
            long v128;
            long v131;
            long v133;
            long v140;
            long v145;
            long v154;
            long v156;
            long v162;
            long v164;
            long v165;
            long v167;
            long v171;
            long v173;
            long v179;
            long v183;
            Object[] v188 = new Object[3];
            long v189;

        v7 = B2.c ^ 0x23A60D5F6ABC;
        if (((int)(NativeSupport.raw(96246, v189))) == 0) {
            v28 = Object.lookup();
            return false;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            v28.findStatic();
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v28;
            v56[1] = "\u00fd";
            v56[2] = v54;
            v189 = InternalUtil.invokeMethodHandle();
            v189 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 96246, v62);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (self == 0) {
            v64 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_82;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
        }
        if (B2.class == 0) {
            // goto LABEL_58;
        }
        if (self.F == 0) {
            // goto LABEL_58;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        ++LODWORD(v188[2]);
        v25 = (int)self;
        // goto LABEL_22;
        v64 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v25 = (int)self;
        // label LABEL_22:
        self.F = v25;
        if (v21 == 0) {
            return false;
        }
        // goto LABEL_25;
        v164 = env;
        if (NullPointerException.class == 0) {
            v165 = NativeSupport.raw(a1);
            // goto LABEL_153;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_25:
        return false;
        v165 = NativeSupport.exceptionOccurred();
        // label LABEL_153:
        v167 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        if ((NativeSupport.raw(a1, v165, Pl.class)) == 0) {
            if ((v165 instanceof Pl) == 0) {
                // goto LABEL_119;
            }
            // goto LABEL_105;
        }
        // label LABEL_61:
        if (((int)(NativeSupport.raw(96247, v189))) != 0) {
            // goto LABEL_62;
        }
        if (Object.class == 0) {
            // goto LABEL_78;
        }
        if (lookup == 0) {
            // goto LABEL_78;
        }
        v84 = Object.lookup();
        // goto LABEL_78;
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_102;
        }
        v88 = NativeSupport.raw(a1, 3, Class.class, 0);
        v70 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_102;
        }
        NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
        v70 = env;
        if (String.class == 0) {
            // goto LABEL_102;
        }
        NativeSupport.raw(a1, v88, 1, String.class);
        v70 = env;
        if (MethodType.class == 0) {
            // goto LABEL_102;
        }
        NativeSupport.raw(a1, v88, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_78;
        }
        v95 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        // goto LABEL_78;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_78;
        }
        v97 = env;
        if (self.findStatic == 0) {
            v85 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v183 = NativeSupport.raw(a1, aBxes);
        v84.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        v102 = env;
        v103 = NativeSupport.raw(a1, 3, Class.class, 0, v183, v95);
        v102 = env;
        NativeSupport.raw(a1, v103, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        v108 = env;
        if (Long.TYPE == 0) {
            v114 = NativeSupport.raw(a1);
            // goto LABEL_176;
        }
        v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v103[1] = v110;
        v103[2] = Long.TYPE;
        // label LABEL_101:
        // label LABEL_176:
        if ((v114 instanceof Pl) == 0) {
            v128 = env;
            // goto LABEL_120;
        }
        // goto LABEL_106;
        v102 = env;
        v173 = NativeSupport.raw(a1, 3, Object.class, 0, v103);
        v173[0] = v84;
        v173[1] = "\u00fd";
        v173[2] = v113;
        v189 = InternalUtil.invokeMethodHandle();
        v189 = InternalUtil.spreadOf();
        v179 = NewGlobalRef(v189);
        v189 = sub_46EF4360ED20(a1, 96247, v179);
        // label LABEL_62:
        v70 = env;
        v71 = NativeSupport.raw(a1, 3, Object.class, 0);
        v71[0] = v114;
        if (Long.class == 0) {
            // goto LABEL_78;
        }
        if (Long.class == 0) {
            // goto LABEL_78;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_78;
        }
        v77 = Long.valueOf();
        v71[1] = v77;
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        v78 = Long.valueOf();
        v71[2] = v78;
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_78;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_78;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_78;
        }
        v82 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (v82 != 0) {
            Throw();
            // label LABEL_78:
            v85 = NativeSupport.exceptionOccurred();
            // goto LABEL_103;
        }
        v171 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_78;
        v85 = NativeSupport.raw(a1);
        // label LABEL_103:
        v68 = env;
        if ((NativeSupport.raw(a1, v85, Pl.class)) != 0) {
            // label LABEL_105:
            // label LABEL_106:
            if (((int)(NativeSupport.raw(96248, v189))) == 0) {
                v131 = Object.lookup();
                return false;
                v133 = new Class[3];
                v133[0] = MethodHandles.Lookup.class;
                v133[1] = String.class;
                v133[2] = MethodType.class;
                v140 = MethodType.methodType();
                return false;
                v131.findStatic();
                return false;
                v145 = new Class[3];
                v145[0] = Object.class;
                v145[1] = Long.TYPE;
                v145[2] = Long.TYPE;
                v154 = MethodType.methodType();
                v156 = new Object[3];
                v156[0] = v131;
                v156[1] = "\u00fd";
                v156[2] = v154;
                v189 = InternalUtil.invokeMethodHandle();
                v189 = InternalUtil.spreadOf();
                v162 = NewGlobalRef(v189);
                v189 = sub_46EF4360ED20(a1, 96248, v162);
            }
            v117 = new Object[3];
            v117[0] = v85;
            v122 = Long.valueOf();
            v117[1] = v122;
            v123 = Long.valueOf();
            v117[2] = v123;
            v127 = InternalUtil.invokeSpread();
            if (v127 == 0) {
                return false;
            }
            v128 = env;
            // label LABEL_120:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_119:
        v128 = env;
        // goto LABEL_120;
        // label LABEL_118:
        NativeSupport.raw(a1);
        // goto LABEL_119;
        // label LABEL_102:
        v85 = NativeSupport.raw(a1);
        // goto LABEL_103;
        // goto LABEL_101;
        v114 = NativeSupport.raw(a1);
        // goto LABEL_176;
        NativeSupport.exceptionOccurred();
        // label LABEL_158:
        // goto LABEL_119;
        // label LABEL_58:
        v65 = NativeSupport.exceptionOccurred();
        // label LABEL_59:
        v68 = env;
        if (Pl.class == 0) {
            // goto LABEL_118;
        }
        if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
            // goto LABEL_119;
        }
        // goto LABEL_61;
        // label LABEL_82:
        v65 = NativeSupport.raw(a1);
        // goto LABEL_59;
    }

    // native EA: 0x46ef36138a00  ((La/C01;)Z)
    // lift confidence: low
    protected boolean o(C01 arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v39;
            long v41;
            long v44;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v86;
            long v90;
            long v93;
            long v97;
            long v100;
            long v103;
            long v105;
            long v111;
            long v112;
            long v114;
            long v116;
            long v117;
            long v123;
            long v124;
            long v128;
            long v130;
            long v131;
            long v133;
            long v134;
            byte v136;
            long v138;
            long v141;
            long v145;
            long v147;
            long v152;
            long v153;
            long v158;
            long v160;
            long v164;
            long v165;
            int v167;
            long v170;
            long v173;
            long v174;
            long v180;
            long v181;
            long v185;
            long v187;
            long v188;
            long v190;
            long v192;
            long v199;
            long v201;
            long v206;
            long v207;
            long v212;
            long v214;
            long v218;
            long v219;
            long v222;
            long v228;
            long v229;
            long v233;
            long v235;
            long v239;
            long v241;
            long v248;
            long v253;
            long v256;
            long v264;
            long v266;
            long v272;
            long v274;
            long v276;
            long v277;
            long v283;
            long v284;
            long v288;
            long v290;
            long v292;
            long v297;
            long v298;
            long v300;
            long v306;
            long v309;
            long v315;
            long v319;
            long v324;
            long v326;
            long v331;
            long v335;
            long v337;
            long v343;
            long v347;
            long v353;
            int v356;
            long v358;
            long v359;
            long v361;
            long v363;
            long v369;
            long v370;
            long v374;
            long v377;
            long v379;
            long v381;
            long v384;
            long v387;
            long v389;
            long v396;
            long v403;
            long v406;
            long v408;
            long v414;
            long v418;
            long v419;
            long v421;
            long v429;
            long v430;
            long v431;

        if (((int)(NativeSupport.raw(96249, v430))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v41.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v41;
            v70[1] = "\u00fd";
            v70[2] = v68;
            v430 = InternalUtil.invokeMethodHandle();
            v430 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 96249, v76);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        if (((int)(NativeSupport.raw(96250, v430))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v78 = Object.lookup();
            // goto LABEL_59;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_84;
            }
            v80 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_84;
            }
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v24 = env;
            if (String.class == 0) {
                // goto LABEL_84;
            }
            NativeSupport.raw(a1, v80, 1, String.class);
            v24 = env;
            if (MethodType.class == 0) {
                // goto LABEL_84;
            }
            NativeSupport.raw(a1, v80, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (B2.class == 0) {
                // goto LABEL_59;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v90 = env;
            if (self.findStatic == 0) {
                v39 = NativeSupport.raw(a1);
                // goto LABEL_85;
            }
            v418 = NativeSupport.raw(a1, aBxes);
            v431 = v78.findStatic();
            // goto LABEL_59;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_84;
            }
            v93 = NativeSupport.raw(a1, 2, Class.class, 0, v418, v86);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v97 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_232;
            }
            v100 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v93[0] = v100;
            v93[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v103 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v24 = env;
            if (Object.class == 0) {
                // label LABEL_84:
                v39 = NativeSupport.raw(a1);
                // goto LABEL_85;
            }
            v105 = NativeSupport.raw(a1, 3, Object.class, 0, v93);
            v105[0] = v78;
            v105[1] = "\u00fd";
            v105[2] = v103;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v430 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v430 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v111 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 96250, v111);
        }
        v24 = env;
        v25 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_59;
        }
        v31 = Long.valueOf();
        v25[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v32 = Long.valueOf();
        v25[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_59;
        }
        v36 = InternalUtil.invokeSpread();
        v38 = env;
        if (NativeSupport.hasException()) {
            v39 = NativeSupport.raw(a1);
            // label LABEL_85:
            v114 = env;
            if (Pl.class == 0) {
                // goto LABEL_197;
            }
            if ((NativeSupport.raw(a1, v39, Pl.class)) == 0) {
                // goto LABEL_198;
            }
            // goto LABEL_87;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (jE.class == 0) {
            // goto LABEL_59;
        }
        if (self.r == 0) {
            // goto LABEL_59;
        }
        if (v36 != 0) {
            v167 = v36.r();
            if (v22 != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(96251, v430))) != 0) {
                // label LABEL_239:
                v276 = env;
                v277 = NativeSupport.raw(a1, 3, Object.class, 0);
                v277[0] = arg0;
                v283 = Long.valueOf();
                v277[1] = v283;
                v284 = Long.valueOf();
                v277[2] = v284;
                v288 = InternalUtil.invokeSpread();
                v356 = v288.intValue();
                if (v167 == v356) {
                    return false;
                }
                if (self == 0) {
                    v358 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_368;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_338;
                    }
                }
                if (B2.class == 0) {
                    // goto LABEL_338;
                }
                v358 = env;
                v359 = NativeSupport.raw(a1, self, self.H);
                if (NativeSupport.hasException()) {
                    // goto LABEL_338;
                }
                if (((int)(NativeSupport.raw(96253, v430))) != 0) {
                    // goto LABEL_321;
                }
                // label LABEL_338:
                v377 = NativeSupport.exceptionOccurred();
                // goto LABEL_369;
                v361 = env;
                if (Class.class == 0) {
                    // goto LABEL_374;
                }
                v381 = NativeSupport.raw(a1, 3, Class.class, 0);
                v361 = env;
                // label LABEL_374:
                v377 = NativeSupport.raw(a1);
                // goto LABEL_369;
                NativeSupport.raw(a1, v381, 2, v384);
                if (methodType == 0) {
                    // goto LABEL_338;
                }
                v387 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_338;
                }
                // goto LABEL_338;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_338;
                }
                v389 = env;
                if (self.findStatic == 0) {
                    v377 = NativeSupport.raw(a1);
                    // label LABEL_369:
                    v290 = env;
                    if ((NativeSupport.raw(a1, v377, Pl.class)) == 0) {
                        if ((v377 instanceof Pl) != 0) {
                            // goto LABEL_184;
                        }
                        // goto LABEL_198;
                    }
                    // goto LABEL_146;
                    // label LABEL_373:
                    NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                NativeSupport.raw(a1, aBxes);
                v429 = v379.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_338;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_338;
                }
                v358 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v361 = env;
                if (Class.class == 0) {
                    // goto LABEL_374;
                }
                v396 = NativeSupport.raw(a1, 4, Class.class, 0);
                v361 = env;
                if (Object.class == 0) {
                    // goto LABEL_374;
                }
                NativeSupport.raw(a1, v396, 0, Object.class);
                v396[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_338;
                }
                v358 = env;
                v403 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v396[2] = v403;
                v396[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_338;
                }
                v406 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_338;
                }
                v361 = env;
                v408 = NativeSupport.raw(a1, 3, Object.class, 0, v396, v387);
                v408[0] = v379;
                v408[1] = "o";
                v408[2] = v406;
                v430 = InternalUtil.invokeMethodHandle();
                v430 = InternalUtil.spreadOf();
                v414 = NewGlobalRef(v430);
                v430 = sub_46EF4360ED20(a1, 96253, v414);
                // label LABEL_321:
                v361 = env;
                v363 = NativeSupport.raw(a1, 4, Object.class, 0);
                v363[0] = v359;
                v363[1] = arg0;
                v369 = Long.valueOf();
                v363[2] = v369;
                v370 = Long.valueOf();
                v363[3] = v370;
                v374 = InternalUtil.invokeSpread();
                v374.booleanValue();
                return false;
                // goto LABEL_338;
                // goto LABEL_374;
                // goto LABEL_338;
                // goto LABEL_374;
                // label LABEL_368:
                v377 = NativeSupport.raw(a1);
                // goto LABEL_369;
                v112 = NativeSupport.exceptionOccurred();
                v290 = env;
                if (Pl.class == 0) {
                    // goto LABEL_373;
                }
                if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                    v292 = env;
                    // label LABEL_268:
                    v136 = NativeSupport.raw(a1, v112, Pl.class);
                    // label LABEL_105:
                    if (v136 == 0) {
                        // goto LABEL_198;
                    }
                    // goto LABEL_146;
                }
                // label LABEL_87:
                if (((int)(NativeSupport.raw(96252, v430))) != 0) {
                    // goto LABEL_88;
                }
                if (Object.class == 0) {
                    // goto LABEL_143;
                }
                if (lookup == 0) {
                    // goto LABEL_143;
                }
                v133 = Object.lookup();
                // goto LABEL_143;
                v116 = env;
                if (Class.class == 0) {
                    // goto LABEL_126;
                }
                v138 = NativeSupport.raw(a1, 3, Class.class, 0);
                v116 = env;
                // label LABEL_126:
                v131 = NativeSupport.raw(a1);
                // goto LABEL_144;
                NativeSupport.raw(a1, v138, 2, v141);
                v145 = Object.methodType();
                v147 = env;
                if (self.findStatic == 0) {
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_103;
                }
                v419 = NativeSupport.raw(a1, aBxes);
                v133.findStatic();
                if (Pl.class == 0) {
                    // goto LABEL_233;
                }
                v152 = env;
                v153 = NativeSupport.raw(a1, 3, Class.class, 0, v419, v145);
                v152 = env;
                NativeSupport.raw(a1, v153, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_125;
                }
                v158 = env;
                if (Long.TYPE == 0) {
                    v165 = NativeSupport.raw(a1);
                    // goto LABEL_267;
                }
                v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v153[1] = v160;
                v153[2] = Long.TYPE;
                // label LABEL_125:
                // label LABEL_267:
                v292 = env;
                // goto LABEL_268;
                v152 = env;
                v300 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
                v300[0] = v133;
                v300[1] = "\u00fd";
                v300[2] = v164;
                v430 = InternalUtil.invokeMethodHandle();
                v430 = InternalUtil.spreadOf();
                v306 = NewGlobalRef(v430);
                v430 = sub_46EF4360ED20(a1, 96252, v306);
                // label LABEL_88:
                v116 = env;
                v117 = NativeSupport.raw(a1, 3, Object.class, 0);
                v117[0] = v165;
                v123 = Long.valueOf();
                v117[1] = v123;
                v124 = Long.valueOf();
                v117[2] = v124;
                v128 = InternalUtil.invokeSpread();
                v130 = env;
                if (NativeSupport.hasException()) {
                    v131 = NativeSupport.raw(a1);
                    // label LABEL_144:
                    v114 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_197;
                    }
                    if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                        // goto LABEL_198;
                    }
                    // label LABEL_146:
                    if (((int)(NativeSupport.raw(96254, v430))) != 0) {
                        // goto LABEL_147;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_161;
                    }
                    if (lookup == 0) {
                        // goto LABEL_161;
                    }
                    v190 = Object.lookup();
                    // goto LABEL_161;
                    v173 = env;
                    if (Class.class == 0) {
                        // goto LABEL_181;
                    }
                    v192 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v173 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_181;
                    }
                    NativeSupport.raw(a1, v192, 0, MethodHandles.Lookup.class);
                    v173 = env;
                    if (String.class == 0) {
                        // goto LABEL_181;
                    }
                    NativeSupport.raw(a1, v192, 1, String.class);
                    v173 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_181;
                    }
                    NativeSupport.raw(a1, v192, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_161;
                    }
                    v199 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_161;
                    }
                    // goto LABEL_161;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_161;
                    }
                    v201 = env;
                    if (self.findStatic == 0) {
                        v188 = NativeSupport.raw(a1);
                        // goto LABEL_182;
                    }
                    v421 = NativeSupport.raw(a1, aBxes);
                    v190.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_161:
                        v188 = NativeSupport.exceptionOccurred();
                        // goto LABEL_182;
                    }
                    v206 = env;
                    v207 = NativeSupport.raw(a1, 3, Class.class, 0, v421, v199);
                    v206 = env;
                    NativeSupport.raw(a1, v207, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_180:
                        v219 = NativeSupport.exceptionOccurred();
                        // goto LABEL_308;
                    }
                    v212 = env;
                    if (Long.TYPE == 0) {
                        v219 = NativeSupport.raw(a1);
                        // goto LABEL_308;
                    }
                    v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v207[1] = v214;
                    v207[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_180;
                    }
                    v218 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_180;
                    }
                    v206 = env;
                    v347 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                    v347[0] = v190;
                    v347[1] = "\u00fd";
                    v347[2] = v218;
                    v430 = InternalUtil.invokeMethodHandle();
                    v430 = InternalUtil.spreadOf();
                    v353 = NewGlobalRef(v430);
                    v430 = sub_46EF4360ED20(a1, 96254, v353);
                    // label LABEL_147:
                    v173 = env;
                    v174 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v174[0] = v131;
                    if (Long.class == 0) {
                        // goto LABEL_161;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_161;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_161;
                    }
                    v180 = Long.valueOf();
                    v174[1] = v180;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_161;
                    }
                    v181 = Long.valueOf();
                    v174[2] = v181;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_161;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_161;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_161;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_161;
                    }
                    v185 = InternalUtil.invokeSpread();
                    v187 = env;
                    if (NativeSupport.hasException()) {
                        v188 = NativeSupport.raw(a1);
                        // goto LABEL_182;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_161;
                    }
                    if (v185 != 0) {
                        Throw(v185);
                        // goto LABEL_161;
                    }
                    v274 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_161;
                    v188 = NativeSupport.raw(a1);
                    // label LABEL_182:
                    v114 = env;
                    if ((NativeSupport.raw(a1, v188, Pl.class)) != 0) {
                        // label LABEL_184:
                        if (((int)(NativeSupport.raw(96255, v430))) == 0) {
                            v239 = Object.lookup();
                            return false;
                            v241 = new Class[3];
                            v241[0] = MethodHandles.Lookup.class;
                            v241[1] = String.class;
                            v241[2] = MethodType.class;
                            v248 = MethodType.methodType();
                            return false;
                            v239.findStatic();
                            return false;
                            v253 = new Class[3];
                            v256 = env;
                            NativeSupport.raw(a1, v253, 0, Object.class);
                            v253[1] = Long.TYPE;
                            v253[2] = Long.TYPE;
                            v264 = MethodType.methodType();
                            v266 = new Object[3];
                            v266[0] = v239;
                            v266[1] = "\u00fd";
                            v266[2] = v264;
                            v430 = InternalUtil.invokeMethodHandle();
                            v430 = InternalUtil.spreadOf();
                            v272 = NewGlobalRef(v430);
                            v430 = sub_46EF4360ED20(a1, 96255, v272);
                        }
                        v222 = new Object[3];
                        v222[0] = v188;
                        v228 = Long.valueOf();
                        v222[1] = v228;
                        v229 = Long.valueOf();
                        v222[2] = v229;
                        v233 = InternalUtil.invokeSpread();
                        if (v233 == 0) {
                            return false;
                        }
                        // goto LABEL_234;
                    }
                    // label LABEL_198:
                    v235 = env;
                    // label LABEL_199:
                    NativeSupport.raw(a1, v188);
                    return false;
                    // label LABEL_197:
                    NativeSupport.raw(a1);
                    // goto LABEL_198;
                    // label LABEL_181:
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                    // goto LABEL_180;
                    v219 = NativeSupport.raw(a1);
                    // label LABEL_308:
                    if ((v219 instanceof v253) != 0) {
                        // goto LABEL_184;
                    }
                    // goto LABEL_198;
                    // label LABEL_233:
                    v233 = NativeSupport.exceptionOccurred();
                    // label LABEL_234:
                    v235 = env;
                    // goto LABEL_199;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v128 != 0) {
                        Throw(v128);
                    } else {
                        v170 = env;
                        if (NullPointerException.class == 0) {
                            v131 = NativeSupport.raw(a1);
                            // goto LABEL_144;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_143:
                v131 = NativeSupport.exceptionOccurred();
                // goto LABEL_144;
                // goto LABEL_126;
                // goto LABEL_125;
                v165 = NativeSupport.raw(a1);
                // goto LABEL_267;
                v134 = NativeSupport.exceptionOccurred();
                // label LABEL_103:
                v114 = env;
                if (Pl.class == 0) {
                    // goto LABEL_197;
                }
                v136 = NativeSupport.raw(a1, v134, Pl.class);
                // goto LABEL_105;
                // goto LABEL_256;
                // label LABEL_295:
                v298 = NativeSupport.raw(a1);
                // goto LABEL_296;
            }
            v297 = Object.lookup();
            v276 = env;
            if (Class.class == 0) {
                // goto LABEL_295;
            }
            v309 = NativeSupport.raw(a1, 3, Class.class, 0);
            v276 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_295;
            }
            NativeSupport.raw(a1, v309, 0, MethodHandles.Lookup.class);
            v276 = env;
            if (String.class == 0) {
                // goto LABEL_295;
            }
            NativeSupport.raw(a1, v309, 1, String.class);
            v276 = env;
            if (MethodType.class == 0) {
                // goto LABEL_295;
            }
            NativeSupport.raw(a1, v309, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_256;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (B2.class == 0) {
                // goto LABEL_256;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_256;
            }
            v319 = env;
            if (self.findStatic == 0) {
                v298 = NativeSupport.raw(a1);
                // goto LABEL_296;
            }
            NativeSupport.raw(a1, aBxes);
            v297.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (Integer.class == 0) {
                // goto LABEL_256;
            }
            v324 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_335;
            }
            v431 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v276 = env;
            if (Class.class == 0) {
                // goto LABEL_295;
            }
            v326 = NativeSupport.raw(a1, 3, Class.class, 0);
            v276 = env;
            if (Object.class == 0) {
                // goto LABEL_295;
            }
            NativeSupport.raw(a1, v326, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_256;
            }
            v324 = env;
            if (Long.TYPE == 0) {
                // label LABEL_335:
                v298 = NativeSupport.raw(a1);
                // goto LABEL_296;
            }
            v331 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v326[1] = v331;
            v326[2] = Long.TYPE;
            v335 = MethodType.methodType();
            v276 = env;
            if (Object.class == 0) {
                // goto LABEL_295;
            }
            v337 = NativeSupport.raw(a1, 3, Object.class, 0, v326, v315);
            v337[0] = v297;
            v337[1] = "o";
            v337[2] = v335;
            v430 = InternalUtil.invokeMethodHandle();
            v430 = InternalUtil.spreadOf();
            v343 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 96251, v343);
            // goto LABEL_239;
            // label LABEL_256:
            v298 = NativeSupport.exceptionOccurred();
            // label LABEL_296:
            v290 = env;
            if (Pl.class == 0) {
                // goto LABEL_373;
            }
            if ((NativeSupport.raw(a1, v298, Pl.class)) == 0) {
                if ((v298 instanceof Pl) == 0) {
                    // goto LABEL_198;
                }
                // goto LABEL_146;
            }
            // goto LABEL_87;
            // label LABEL_59:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_85;
        }
        v97 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_59;
        // label LABEL_232:
        v39 = NativeSupport.raw(a1);
        // goto LABEL_85;
        // goto LABEL_84;
    }

    // native EA: 0x46ef3613d060  (()Z)
    // lift confidence: low
    protected boolean c() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v20;
            long v26;
            long v27;
            long v31;
            long v33;
            long v34;
            long v36;
            long v38;
            long v45;
            long v53;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v80;
            long v82;
            long v86;
            long v90;
            long v93;
            long v96;
            long v98;
            long v104;
            long v106;
            long v109;
            long v115;
            long v116;
            long v120;
            long v124;
            long v126;
            long v129;
            long v132;
            long v140;
            long v146;
            long v150;
            long v152;
            long v158;
            long v161;
            long v163;
            long v169;
            long v170;
            long v174;
            long v175;
            long v179;
            long v181;
            long v188;
            long v193;
            long v196;
            long v204;
            long v206;
            long v212;
            long v214;
            long v221;
            long v222;
            long v223;

        if (((int)(NativeSupport.raw(96256, v221))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v36.findStatic();
            v53 = new Class[2];
            v53[0] = Long.TYPE;
            v53[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v36;
            v63[1] = "\u00fd";
            v63[2] = v61;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 96256, v69);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        v16.intValue();
        if (((int)(NativeSupport.raw(96257, v221))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v71 = Object.lookup();
            // goto LABEL_59;
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v73 = NativeSupport.raw(a1, 3, Class.class, 0);
            v19 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v19 = env;
            if (String.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v73, 1, String.class);
            v19 = env;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v73, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            // goto LABEL_59;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v82 = env;
            if (self.findStatic == 0) {
                // goto LABEL_181;
            }
            v214 = NativeSupport.raw(a1, aBxes);
            v222 = v71.findStatic();
            // goto LABEL_59;
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v86 = NativeSupport.raw(a1, 2, Class.class, 0, v214, v80);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v90 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_184;
            }
            v93 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v86[0] = v93;
            v86[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v19 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            v98 = NativeSupport.raw(a1, 3, Object.class, 0, v86);
            v98[0] = v71;
            v98[1] = "\u00fd";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v221 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v221 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v104 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 96257, v104);
        }
        v19 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v20 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_59;
        }
        v26 = Long.valueOf();
        v20[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v27 = Long.valueOf();
        v20[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_59;
        }
        v31 = InternalUtil.invokeSpread();
        v33 = env;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (ER.class == 0) {
            // goto LABEL_59;
        }
        if (self.y == 0) {
            // goto LABEL_59;
        }
        if (v31 != 0) {
            v106 = v31.y();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(96258, v221))) != 0) {
                // goto LABEL_90;
            }
            // label LABEL_59:
            v34 = NativeSupport.exceptionOccurred();
            // goto LABEL_136;
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v126 = NativeSupport.raw(a1, 3, Class.class, 0);
            v19 = env;
            // label LABEL_135:
            v34 = NativeSupport.raw(a1);
            // goto LABEL_136;
            NativeSupport.raw(a1, v126, 2, v129);
            if (methodType == 0) {
                // goto LABEL_59;
            }
            v132 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            // goto LABEL_59;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v82 = env;
            NativeSupport.raw(a1, aBxes);
            v124.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (Float.class == 0) {
                // goto LABEL_59;
            }
            v90 = env;
            v223 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v140 = NativeSupport.raw(a1, 3, Class.class, 0);
            v19 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v140, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v90 = env;
            v146 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v140[1] = v146;
            v140[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v150 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v19 = env;
            v152 = NativeSupport.raw(a1, 3, Object.class, 0, v140, v132);
            v152[0] = v124;
            v152[1] = "o";
            v152[2] = v150;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v158 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 96258, v158);
            // label LABEL_90:
            v19 = env;
            v109 = NativeSupport.raw(a1, 3, Object.class, 0);
            v109[0] = v106;
            v115 = Long.valueOf();
            v109[1] = v115;
            v116 = Long.valueOf();
            v109[2] = v116;
            v120 = InternalUtil.invokeSpread();
            v120.floatValue();
            return false;
            // goto LABEL_59;
            // goto LABEL_135;
            // goto LABEL_59;
            // goto LABEL_135;
            // goto LABEL_184;
            // label LABEL_181:
            v34 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        v90 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_59;
        // label LABEL_184:
        v34 = NativeSupport.raw(a1);
        // label LABEL_136:
        v161 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v34, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(96259, v221))) == 0) {
                    v179 = Object.lookup();
                    return false;
                    v181 = new Class[3];
                    v181[0] = MethodHandles.Lookup.class;
                    v181[1] = String.class;
                    v181[2] = MethodType.class;
                    v188 = MethodType.methodType();
                    return false;
                    v179.findStatic();
                    return false;
                    v193 = new Class[3];
                    v196 = env;
                    NativeSupport.raw(a1, v193, 0, Object.class);
                    v193[1] = Long.TYPE;
                    v193[2] = Long.TYPE;
                    v204 = MethodType.methodType();
                    v206 = new Object[3];
                    v206[0] = v179;
                    v206[1] = "\u00fd";
                    v206[2] = v204;
                    v221 = InternalUtil.invokeMethodHandle();
                    v221 = InternalUtil.spreadOf();
                    v212 = NewGlobalRef(v221);
                    v221 = sub_46EF4360ED20(a1, 96259, v212);
                }
                v163 = new Object[3];
                v163[0] = v34;
                v169 = Long.valueOf();
                v163[1] = v169;
                v170 = Long.valueOf();
                v163[2] = v170;
                v174 = InternalUtil.invokeSpread();
                if (v174 == 0) {
                    return false;
                }
                v175 = env;
                // label LABEL_152:
                NativeSupport.raw(a1, v174);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v175 = env;
        // goto LABEL_152;
    }

    // native EA: 0x46ef3613f5f0  ((Z)V)
    // lift confidence: low
    protected void b(boolean arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v43;
            byte v45;
            long v47;
            long v49;
            long v56;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v84;
            long v89;
            long v90;
            long v94;
            long v97;
            long v102;
            long v103;
            long v107;
            long v112;
            long v113;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v132;
            long v134;
            long v136;
            long v143;
            long v151;
            long v160;
            long v162;
            long v168;
            long v170;
            long v173;
            long v177;
            long v179;
            long v185;
            long v186;
            long v191;
            long v193;
            long v196;
            long v197;
            long v199;
            long v201;
            long v202;
            long v208;
            long v209;
            long v213;
            long v215;
            long v216;
            long v219;
            long v222;
            long v226;
            long v228;
            long v234;
            long v235;
            long v240;
            long v242;
            long v245;
            long v246;
            long v247;
            long v249;
            long v250;
            long v254;
            long v256;
            long v259;
            long v263;
            long v265;
            long v272;
            long v278;
            long v281;
            long v283;
            long v289;
            long v291;
            long v293;
            long v296;
            long v301;
            long v302;
            long v306;
            long v308;
            long v310;
            long v317;
            long v322;
            long v331;
            long v333;
            long v339;
            long v342;
            long v344;
            long v351;
            long v356;
            long v364;
            long v366;
            long v372;
            long v374;
            long v380;
            long v384;
            long v390;
            long v393;
            long v395;
            long v403;
            long v404;
            long v405;
            long v407;
            long v408;

        v9 = B2.c ^ 0x2A5803CA7D9F;
        if (((int)(NativeSupport.raw(96260, v403))) == 0) {
            v47 = Object.lookup();
            return;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            v47.findStatic();
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v47;
            v75[1] = "\u00fd";
            v75[2] = v73;
            v403 = InternalUtil.invokeMethodHandle();
            v403 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v403);
            v403 = sub_46EF4360ED20(a1, 96260, v81);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v404 = v21.intValue();
        v405 = v404;
        if (v404 == 0) {
            // goto LABEL_71;
        }
        if (B2.class == 0) {
            // goto LABEL_110;
        }
        if (self.p == 0) {
            // goto LABEL_110;
        }
        if (self == 0) {
            v112 = env;
            if (NullPointerException.class == 0) {
                v113 = NativeSupport.raw(a1);
                // label LABEL_111:
                v43 = env;
                if (Pl.class == 0) {
                    // goto LABEL_235;
                }
                if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                    if ((v113 instanceof Pl) == 0) {
                        // goto LABEL_291;
                    }
                    // goto LABEL_185;
                }
                if (((int)(NativeSupport.raw(96261, v403))) != 0) {
                    // label LABEL_114:
                    v117 = env;
                    v118 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v118[0] = v113;
                    v124 = Long.valueOf();
                    v118[1] = v124;
                    v125 = Long.valueOf();
                    v118[2] = v125;
                    v129 = InternalUtil.invokeSpread();
                    if (v129 != 0) {
                        Throw();
                    } else {
                        v291 = env;
                        if (NullPointerException.class == 0) {
                            v132 = NativeSupport.raw(a1);
                            // goto LABEL_183;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_132;
                    // goto LABEL_182;
                }
                // label LABEL_132:
                v132 = NativeSupport.exceptionOccurred();
                // label LABEL_183:
                v199 = env;
                if (Pl.class == 0) {
                    // goto LABEL_290;
                }
                if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                    // goto LABEL_291;
                }
                // goto LABEL_185;
                v117 = env;
                if (Class.class == 0) {
                    // goto LABEL_182;
                }
                v170 = NativeSupport.raw(a1, 3, Class.class, 0);
                v117 = env;
                // label LABEL_182:
                v132 = NativeSupport.raw(a1);
                // goto LABEL_183;
                NativeSupport.raw(a1, v170, 2, v173);
                if (methodType == 0) {
                    // goto LABEL_132;
                }
                v177 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_132;
                }
                // goto LABEL_132;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_132;
                }
                v179 = env;
                if (self.findStatic == 0) {
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                v393 = NativeSupport.raw(a1, aBxes);
                v131.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_132;
                }
                if (Pl.class == 0) {
                    // label LABEL_322:
                    v41 = NativeSupport.exceptionOccurred();
                    // goto LABEL_236;
                }
                v185 = env;
                v186 = NativeSupport.raw(a1, 3, Class.class, 0, v393, v177, MethodHandles.Lookup.class, v403);
                v185 = env;
                NativeSupport.raw(a1, v186, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_181;
                }
                v191 = env;
                if (Long.TYPE == 0) {
                    v197 = NativeSupport.raw(a1);
                    // goto LABEL_363;
                }
                v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v186[1] = v193;
                v186[2] = Long.TYPE;
                // label LABEL_181:
                // label LABEL_363:
                if ((v197 instanceof Pl) == 0) {
                    // goto LABEL_375;
                }
                // label LABEL_186:
                if (((int)(NativeSupport.raw(96263, v403))) != 0) {
                    // goto LABEL_187;
                }
                if (Object.class == 0) {
                    // goto LABEL_274;
                }
                if (lookup == 0) {
                    // goto LABEL_274;
                }
                v215 = Object.lookup();
                // goto LABEL_274;
                v201 = env;
                if (Class.class == 0) {
                    // goto LABEL_227;
                }
                v219 = NativeSupport.raw(a1, 3, Class.class, 0);
                v201 = env;
                // label LABEL_227:
                v247 = NativeSupport.raw(a1);
                // goto LABEL_275;
                NativeSupport.raw(a1, v219, 2, v222);
                v226 = Object.methodType();
                v228 = env;
                if (self.findStatic == 0) {
                    v216 = NativeSupport.raw(a1);
                    // label LABEL_204:
                    v199 = env;
                    v45 = NativeSupport.raw(a1, v216, Pl.class);
                    // label LABEL_206:
                    if (v45 == 0) {
                        // goto LABEL_291;
                    }
                    // goto LABEL_277;
                    // goto LABEL_290;
                }
                v395 = NativeSupport.raw(a1, aBxes);
                v215.findStatic();
                v234 = env;
                v235 = NativeSupport.raw(a1, 3, Class.class, 0, v395, v226, MethodHandles.Lookup.class);
                v234 = env;
                NativeSupport.raw(a1, v235, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_226:
                    v246 = NativeSupport.exceptionOccurred();
                    // goto LABEL_373;
                }
                v240 = env;
                if (Long.TYPE == 0) {
                    v246 = NativeSupport.raw(a1);
                    // goto LABEL_373;
                }
                v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v235[1] = v242;
                v235[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_226;
                }
                v245 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_226;
                }
                v234 = env;
                v384 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
                v384[0] = v215;
                v384[1] = "\u00fd";
                v384[2] = v245;
                v403 = InternalUtil.invokeMethodHandle();
                v403 = InternalUtil.spreadOf();
                v390 = NewGlobalRef(v403);
                v403 = sub_46EF4360ED20(a1, 96263, v390);
                // label LABEL_187:
                v201 = env;
                v202 = NativeSupport.raw(a1, 3, Object.class, 0);
                v202[0] = v197;
                v208 = Long.valueOf();
                v202[1] = v208;
                v209 = Long.valueOf();
                v202[2] = v209;
                v213 = InternalUtil.invokeSpread();
                if (v213 != 0) {
                    Throw();
                } else {
                    v293 = env;
                    if (NullPointerException.class == 0) {
                        v247 = NativeSupport.raw(a1);
                        // label LABEL_275:
                        v199 = env;
                        if ((NativeSupport.raw(a1, v247, Pl.class)) != 0) {
                            // label LABEL_277:
                            // label LABEL_278:
                            if (((int)(NativeSupport.raw(96264, v403))) == 0) {
                                v308 = Object.lookup();
                                return;
                                v310 = new Class[3];
                                v310[0] = MethodHandles.Lookup.class;
                                v310[1] = String.class;
                                v310[2] = MethodType.class;
                                v317 = MethodType.methodType();
                                return;
                                v308.findStatic();
                                return;
                                v322 = new Class[3];
                                v322[0] = Object.class;
                                v322[1] = Long.TYPE;
                                v322[2] = Long.TYPE;
                                v331 = MethodType.methodType();
                                v333 = new Object[3];
                                v333[0] = v308;
                                v333[1] = "\u00fd";
                                v333[2] = v331;
                                v403 = InternalUtil.invokeMethodHandle();
                                v403 = InternalUtil.spreadOf();
                                v339 = NewGlobalRef(v403);
                                v403 = sub_46EF4360ED20(a1, 96264, v339);
                            }
                            v296 = new Object[3];
                            v296[0] = v247;
                            v301 = Long.valueOf();
                            v296[1] = v301;
                            v302 = Long.valueOf();
                            v296[2] = v302;
                            v306 = InternalUtil.invokeSpread();
                            if (v306 != 0) {
                                Throw();
                                return;
                            }
                            // label LABEL_320:
                            return;
                        }
                        // label LABEL_291:
                        Throw(v247);
                        return;
                        // label LABEL_290:
                        NativeSupport.raw(a1);
                        // goto LABEL_291;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_274:
                v247 = NativeSupport.exceptionOccurred();
                // goto LABEL_275;
                // goto LABEL_227;
                // goto LABEL_226;
                v246 = NativeSupport.raw(a1);
                // label LABEL_373:
                if ((v246 instanceof Pl) != 0) {
                    // goto LABEL_278;
                }
                // label LABEL_375:
                Throw(v246);
                return;
                // goto LABEL_322;
                v216 = NativeSupport.exceptionOccurred();
                // goto LABEL_204;
                v185 = env;
                v374 = NativeSupport.raw(a1, 3, Object.class, 0, v186);
                v374[0] = v131;
                v374[1] = "\u00fd";
                v374[2] = v196;
                v403 = InternalUtil.invokeMethodHandle();
                v403 = InternalUtil.spreadOf();
                v380 = NewGlobalRef(v403);
                v403 = sub_46EF4360ED20(a1, 96261, v380);
                // goto LABEL_114;
                // goto LABEL_181;
                v197 = NativeSupport.raw(a1);
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_110:
            v113 = NativeSupport.exceptionOccurred();
            // goto LABEL_111;
        }
        v246.p();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (self == 0) {
            v249 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
        }
        if (B2.class == 0) {
            // goto LABEL_230;
        }
        if (self.H == 0) {
            // goto LABEL_230;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (((int)(NativeSupport.raw(96262, v403))) != 0) {
            // goto LABEL_28;
        }
        // label LABEL_230:
        v250 = NativeSupport.exceptionOccurred();
        // goto LABEL_231;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_267;
        }
        v256 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        // label LABEL_267:
        v250 = NativeSupport.raw(a1);
        // goto LABEL_231;
        NativeSupport.raw(a1, v256, 2, v259);
        if (methodType == 0) {
            // goto LABEL_230;
        }
        v263 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        // goto LABEL_230;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_230;
        }
        v265 = env;
        if (self.findStatic == 0) {
            v250 = NativeSupport.raw(a1);
            // label LABEL_231:
            v43 = env;
            if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
                if ((v250 instanceof Pl) == 0) {
                    // goto LABEL_291;
                }
                // goto LABEL_277;
            }
            // goto LABEL_185;
            // label LABEL_235:
            NativeSupport.raw(a1);
            // label LABEL_236:
            // goto LABEL_291;
        }
        NativeSupport.raw(a1, aBxes);
        v254.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (Boolean.class == 0) {
            // goto LABEL_230;
        }
        v249 = env;
        v408 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_267;
        }
        v272 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_267;
        }
        NativeSupport.raw(a1, v272, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        v249 = env;
        v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v272[1] = v278;
        v272[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_230;
        }
        v281 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        v27 = env;
        v283 = NativeSupport.raw(a1, 3, Object.class, 0, v272, v263);
        v283[0] = v254;
        v283[1] = "o";
        v283[2] = v281;
        v403 = InternalUtil.invokeMethodHandle();
        v403 = InternalUtil.spreadOf();
        v289 = NewGlobalRef(v403);
        v403 = sub_46EF4360ED20(a1, 96262, v289);
        // label LABEL_28:
        v27 = env;
        v28 = NativeSupport.raw(a1, 3, Object.class, 0);
        v28[0] = self.H;
        v34 = Long.valueOf();
        v28[1] = v34;
        v35 = Long.valueOf();
        v28[2] = v35;
        v39 = InternalUtil.invokeSpread();
        v41 = NativeSupport.exceptionOccurred();
        v43 = env;
        if ((NativeSupport.raw(a1, v41, Pl.class)) == 0) {
            v45 = v41 instanceof Pl;
            // goto LABEL_206;
        }
        // label LABEL_185:
        // goto LABEL_186;
        // goto LABEL_235;
        // goto LABEL_87;
        // goto LABEL_230;
        // goto LABEL_267;
        // goto LABEL_230;
        // goto LABEL_267;
        // label LABEL_266:
        v250 = NativeSupport.raw(a1);
        // goto LABEL_231;
        // label LABEL_71:
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(96265, v403))) == 0) {
            v134 = Object.lookup();
            return;
            v136 = new Class[3];
            v136[0] = MethodHandles.Lookup.class;
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v143 = MethodType.methodType();
            return;
            v134.findStatic();
            v151 = new Class[3];
            v151[0] = Object.class;
            v151[1] = Long.TYPE;
            v151[2] = Long.TYPE;
            v160 = MethodType.methodType();
            v162 = new Object[3];
            v162[0] = v134;
            v162[1] = "o";
            v162[2] = v160;
            v403 = InternalUtil.invokeMethodHandle();
            v403 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v403);
            v403 = sub_46EF4360ED20(a1, 96265, v168);
        }
        v84 = new Object[3];
        v84[0] = v41.H;
        v89 = Long.valueOf();
        v84[1] = v89;
        v90 = Long.valueOf();
        v84[2] = v90;
        v94 = InternalUtil.invokeSpread();
        v404 = (int)(v94.booleanValue());
        // label LABEL_87:
        if (((int)(NativeSupport.raw(96266, v403))) == 0) {
            v342 = Object.lookup();
            return;
            v344 = new Class[3];
            v344[0] = MethodHandles.Lookup.class;
            v344[1] = String.class;
            v344[2] = MethodType.class;
            v351 = MethodType.methodType();
            return;
            v407 = v342.findStatic();
            return;
            v356 = new Class[2];
            v356[0] = Long.TYPE;
            v356[1] = Long.TYPE;
            v364 = MethodType.methodType();
            v366 = new Object[3];
            v366[0] = v342;
            v366[1] = "\u00fd";
            v366[2] = v364;
            v403 = InternalUtil.invokeMethodHandle();
            v403 = InternalUtil.spreadOf();
            v372 = NewGlobalRef(v403);
            v403 = sub_46EF4360ED20(a1, 96266, v372);
        }
        v97 = new Object[2];
        v102 = Long.valueOf();
        v97[0] = v102;
        v103 = Long.valueOf();
        v97[1] = v103;
        v107 = InternalUtil.invokeSpread();
        if (v107 != 0) {
            v107.c(self.w);
            return;
        }
        // goto LABEL_320;
    }

    public static void O(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int I() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int q() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36143d50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl b(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36143d60  ((JJ)I)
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
        if (B2.class == 0) {
            // goto LABEL_138;
        }
        if (B2.o == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (B2.o == 0) {
            // goto LABEL_135;
        }
        if (v6 >= B2.o.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (B2.o[0] != 0) {
            // goto LABEL_7;
        }
        if (B2.class == 0) {
            // goto LABEL_138;
        }
        if (B2.m == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (B2.m == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= B2.m.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((B2.m[0] != 0) && ((B2.m[0] instanceof String) != 0)) {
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
                    v62 = ((-38) + ((v5 >> 35) & 0x7F)) + ((((-38) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = B2.m[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (B2.m[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = B2.m[0].toCharArray();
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
                        if (B2.class == 0) {
                            break;
                        }
                        if (B2.o == 0) {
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
                        if (B2.o == 0) {
                            // goto LABEL_135;
                        }
                        B2.o[(int)v6] = v50;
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

    // native EA: 0x46ef36144c20  (()V)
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
            long v96;
            long v98;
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
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            Object[] v286 = new Object[3];
            Object[] v289 = new Object[2];
            Object[] v291 = new Object[3];
            Object[] v293 = new Object[4];
            Object[] v295 = new Object[4];
            Object[] v297 = new Object[5];
            Object[] v300 = new Object[5];
            Object[] v303 = new Object[5];
            Object[] v306 = new Object[5];
            Object[] v309 = new Object[8];
            Object[] v312 = new Object[8];
            Object[] v315 = new Object[4];
            Object[] v316 = new Object[6];
            Object[] v318 = new Object[8];
            Object[] v320 = new Object[8];
            Object[] v322 = new Object[6];
            Object[] v323 = new Object[6];
            Object[] v324 = new Object[6];
            Object[] v325 = new Object[6];
            Object[] v326 = new Object[6];
            Object[] v327 = new Object[6];
            Object[] v328 = new Object[6];
            Object[] v329 = new Object[6];
            Object[] v330 = new Object[6];
            Object[] v331 = new Object[11];

        if (((int)(NativeSupport.raw(96267, v229))) != 0) {
            if (B2.m != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x1A0001003B0014);
            v229 = v35.intern();
            v37 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 96267, v37);
            if (B2.m != 0) {
                // label LABEL_7:
                B2.m[0] = v229;
                B2.m[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(96268, v228))) != 0) {
                    if (B2.o != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v228 = v39.intern();
                    v41 = NewGlobalRef(v228);
                    v228 = sub_46EF4360ED20(env, 96268, v41);
                    if (B2.o != 0) {
                        // label LABEL_17:
                        B2.o[1] = v228;
                        if (((int)(NativeSupport.raw(96269, v227))) != 0) {
                        } else {
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x21002E001A0077);
                            v227 = v42.intern();
                            v44 = NewGlobalRef(v227);
                            v227 = sub_46EF4360ED20(env, 96269, v44);
                        }
                        B2.m[2] = v227;
                        if (((int)(NativeSupport.raw(96270, v226))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v226 = v45.intern();
                            v47 = NewGlobalRef(v226);
                            v226 = sub_46EF4360ED20(env, 96270, v47);
                        }
                        B2.m[3] = v226;
                        if (((int)(NativeSupport.raw(96271, v225))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x4200620020003B);
                            v225 = v48.intern();
                            v50 = NewGlobalRef(v225);
                            v225 = sub_46EF4360ED20(env, 96271, v50);
                        }
                        B2.m[4] = v225;
                        if (((int)(NativeSupport.raw(96272, v224))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x5A002200780072);
                            v224 = v51.intern();
                            v53 = NewGlobalRef(v224);
                            v224 = sub_46EF4360ED20(env, 96272, v53);
                        }
                        B2.m[5] = v224;
                        if (((int)(NativeSupport.raw(96273, v223))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x2E000C00230054);
                            v223 = v54.intern();
                            v56 = NewGlobalRef(v223);
                            v223 = sub_46EF4360ED20(env, 96273, v56);
                        }
                        B2.m[6] = v223;
                        if (((int)(NativeSupport.raw(96274, v222))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x4007B003E0021);
                            v222 = v57.intern();
                            v59 = NewGlobalRef(v222);
                            v222 = sub_46EF4360ED20(env, 96274, v59);
                        }
                        B2.m[7] = v222;
                        if (((int)(NativeSupport.raw(96275, v221))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x58005A001C0022);
                            v221 = v60.intern();
                            v62 = NewGlobalRef(v221);
                            v221 = sub_46EF4360ED20(env, 96275, v62);
                        }
                        B2.m[8] = v221;
                        if (((int)(NativeSupport.raw(96276, v220))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x73003D00580045);
                            v220 = v63.intern();
                            v65 = NewGlobalRef(v220);
                            v220 = sub_46EF4360ED20(env, 96276, v65);
                        }
                        B2.m[9] = v220;
                        B2.m[10] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(96277, v219))) != 0) {
                            if (B2.o != 0) {
                                // label LABEL_51:
                                B2.o[10] = v219;
                                if (((int)(NativeSupport.raw(96284, v218))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x70004D001C006A);
                                    v218 = v69.intern();
                                    v71 = NewGlobalRef(v218);
                                    v218 = sub_46EF4360ED20(env, 96284, v71);
                                }
                                B2.m[11] = v218;
                                if (((int)(NativeSupport.raw(96285, v217))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x6000E00330033);
                                    v217 = v72.intern();
                                    v74 = NewGlobalRef(v217);
                                    v217 = sub_46EF4360ED20(env, 96285, v74);
                                }
                                B2.m[12] = v217;
                                if (((int)(NativeSupport.raw(96287, v216))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x6E000E00630025);
                                    v216 = v75.intern();
                                    v77 = NewGlobalRef(v216);
                                    v216 = sub_46EF4360ED20(env, 96287, v77);
                                }
                                B2.m[13] = v216;
                                if (((int)(NativeSupport.raw(96289, v215))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x2800180048007D);
                                    v215 = v78.intern();
                                    v80 = NewGlobalRef(v215);
                                    v215 = sub_46EF4360ED20(env, 96289, v80);
                                }
                                B2.m[14] = v215;
                                if (((int)(NativeSupport.raw(96290, v214))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x5E005A00480079);
                                    v214 = v81.intern();
                                    v83 = NewGlobalRef(v214);
                                    v214 = sub_46EF4360ED20(env, 96290, v83);
                                }
                                B2.m[15] = v214;
                                if (((int)(NativeSupport.raw(96291, v213))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x6500330068001D);
                                    v213 = v85.intern();
                                    v87 = NewGlobalRef(v213);
                                    v213 = sub_46EF4360ED20(env, 96291, v87);
                                }
                                B2.m[16] = v213;
                                B2.m[17] = Float.TYPE;
                                if (((int)(NativeSupport.raw(96292, v212))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v212 = v96.intern();
                                    v98 = NewGlobalRef(v212);
                                    v212 = sub_46EF4360ED20(env, 96292, v98);
                                }
                                if (B2.o != 0) {
                                    B2.o[17] = v212;
                                    B2.m[18] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(96293, v211))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v107 = NativeSupport.newString(stack);
                                        v211 = v107.intern();
                                        v109 = NewGlobalRef(v211);
                                        v211 = sub_46EF4360ED20(env, 96293, v109);
                                    }
                                    if (B2.o != 0) {
                                        B2.o[18] = v211;
                                        if (((int)(NativeSupport.raw(96294, v210))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v111 = NativeSupport.newString(stack);
                                            v210 = v111.intern();
                                            v113 = NewGlobalRef(v210);
                                            v210 = sub_46EF4360ED20(env, 96294, v113);
                                        }
                                        B2.m[19] = v210;
                                        if (((int)(NativeSupport.raw(96295, v209))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v209 = v115.intern();
                                            v117 = NewGlobalRef(v209);
                                            v209 = sub_46EF4360ED20(env, 96295, v117);
                                        }
                                        B2.m[20] = v209;
                                        if (((int)(NativeSupport.raw(96296, v208))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v119 = NativeSupport.newString(stack);
                                            v208 = v119.intern();
                                            v121 = NewGlobalRef(v208);
                                            v208 = sub_46EF4360ED20(env, 96296, v121);
                                        }
                                        B2.m[21] = v208;
                                        if (((int)(NativeSupport.raw(96297, v207))) != 0) {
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
                                            v123 = NativeSupport.newString(stack);
                                            v207 = v123.intern();
                                            v125 = NewGlobalRef(v207);
                                            v207 = sub_46EF4360ED20(env, 96297, v125);
                                        }
                                        B2.m[22] = v207;
                                        if (((int)(NativeSupport.raw(96300, v206))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v206 = v127.intern();
                                            v129 = NewGlobalRef(v206);
                                            v206 = sub_46EF4360ED20(env, 96300, v129);
                                        }
                                        B2.m[23] = v206;
                                        if (((int)(NativeSupport.raw(96303, v205))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v205 = v131.intern();
                                            v133 = NewGlobalRef(v205);
                                            v205 = sub_46EF4360ED20(env, 96303, v133);
                                        }
                                        B2.m[24] = v205;
                                        if (((int)(NativeSupport.raw(96304, v204))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v204 = v135.intern();
                                            v137 = NewGlobalRef(v204);
                                            v204 = sub_46EF4360ED20(env, 96304, v137);
                                        }
                                        B2.m[25] = v204;
                                        if (((int)(NativeSupport.raw(96305, v203))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v203 = v139.intern();
                                            v141 = NewGlobalRef(v203);
                                            v203 = sub_46EF4360ED20(env, 96305, v141);
                                        }
                                        B2.m[26] = v203;
                                        if (((int)(NativeSupport.raw(96306, v202))) != 0) {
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
                                            v202 = v143.intern();
                                            v145 = NewGlobalRef(v202);
                                            v202 = sub_46EF4360ED20(env, 96306, v145);
                                        }
                                        B2.m[27] = v202;
                                        if (((int)(NativeSupport.raw(96307, v201))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v201 = v147.intern();
                                            v149 = NewGlobalRef(v201);
                                            v201 = sub_46EF4360ED20(env, 96307, v149);
                                        }
                                        B2.m[28] = v201;
                                        if (((int)(NativeSupport.raw(96308, v200))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v200 = v151.intern();
                                            v153 = NewGlobalRef(v200);
                                            v200 = sub_46EF4360ED20(env, 96308, v153);
                                        }
                                        B2.m[29] = v200;
                                        if (((int)(NativeSupport.raw(96309, v199))) != 0) {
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
                                            v155 = NativeSupport.newString(stack);
                                            v199 = v155.intern();
                                            v157 = NewGlobalRef(v199);
                                            v199 = sub_46EF4360ED20(env, 96309, v157);
                                        }
                                        B2.m[30] = v199;
                                        if (((int)(NativeSupport.raw(96310, v198))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v198 = v159.intern();
                                            v161 = NewGlobalRef(v198);
                                            v198 = sub_46EF4360ED20(env, 96310, v161);
                                        }
                                        B2.m[31] = v198;
                                        if (((int)(NativeSupport.raw(96311, v197))) != 0) {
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
                                            v197 = v163.intern();
                                            v165 = NewGlobalRef(v197);
                                            v197 = sub_46EF4360ED20(env, 96311, v165);
                                        }
                                        B2.m[32] = v197;
                                        if (((int)(NativeSupport.raw(96312, v196))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v196 = v167.intern();
                                            v169 = NewGlobalRef(v196);
                                            v196 = sub_46EF4360ED20(env, 96312, v169);
                                        }
                                        B2.m[33] = v196;
                                        if (((int)(NativeSupport.raw(96315, v195))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v195 = v171.intern();
                                            v173 = NewGlobalRef(v195);
                                            v195 = sub_46EF4360ED20(env, 96315, v173);
                                        }
                                        B2.m[34] = v195;
                                        if (((int)(NativeSupport.raw(96317, v194))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v194 = v175.intern();
                                            v177 = NewGlobalRef(v194);
                                            v194 = sub_46EF4360ED20(env, 96317, v177);
                                        }
                                        B2.m[35] = v194;
                                        if (((int)(NativeSupport.raw(96318, v193))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v193 = v179.intern();
                                            v181 = NewGlobalRef(v193);
                                            v193 = sub_46EF4360ED20(env, 96318, v181);
                                        }
                                        B2.m[36] = v193;
                                        if (((int)(NativeSupport.raw(96319, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v192 = v183.intern();
                                            v185 = NewGlobalRef(v192);
                                            v192 = sub_46EF4360ED20(env, 96319, v185);
                                        }
                                        B2.m[37] = v192;
                                        if (((int)(NativeSupport.raw(96320, v191))) != 0) {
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
                                            v191 = v187.intern();
                                            v189 = NewGlobalRef(v191);
                                            v191 = sub_46EF4360ED20(env, 96320, v189);
                                        }
                                        B2.m[38] = v191;
                                        return;
                                    }
        }
                                // label LABEL_177:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v66 = NativeSupport.newString(stack);
                            v219 = v66.intern();
                            v68 = NewGlobalRef(v219);
                            v219 = sub_46EF4360ED20(env, 96277, v68);
                            if (B2.o != 0) {
                                // goto LABEL_51;
                            }
                        }
                        // goto LABEL_177;
                    }
                }
                // goto LABEL_177;
            }
        }
        // goto LABEL_177;
    }

    // native EA: 0x46ef36148e50  ((JJ)Ljava/lang/Class;)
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

        v53 = B2.a(arg0);
        v54 = v53;
        if (B2.m == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= B2.m.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((B2.m[0] == 0) || (v15 = B2.m[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((B2.m[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (B2.class == 0) {
            // goto LABEL_41;
        }
        if (B2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (B2.o == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, B2.class, B2.o);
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
        if (B2.class == 0) {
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
        if (B2.class == 0) {
            // goto LABEL_41;
        }
        if (B2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, B2.class, B2.m);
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

    // native EA: 0x46ef36149630  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36149ab0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (B2.class == 0) {
            // goto LABEL_4;
        }
        if (B2.a == 0) {
            // goto LABEL_4;
        }
        v30 = B2.a(arg0);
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
                if (B2.class == 0) {
                    // goto LABEL_4;
                }
                if (B2.b == 0) {
                    // goto LABEL_4;
                }
                v30 = B2.b(v30);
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

    // native EA: 0x46ef36149e90  ((JJ)Ljava/lang/reflect/Field;)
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

        if (B2.class == 0) {
            // goto LABEL_4;
        }
        if (B2.a == 0) {
            // goto LABEL_4;
        }
        v150 = B2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (B2.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (B2.m == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= B2.m.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (B2.m[0] != 0) {
            v16 = B2.m[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (B2.o == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (B2.o == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < B2.o.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (B2.o[0] != 0) {
                        v150 = B2.o[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (B2.o[0] != 0) {
                            v150 = B2.o[0].substring(v151);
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
                            if (B2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (B2.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = B2.b(v150);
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
                            if (B2.o[0] != 0) {
                                v150 = B2.o[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (B2.o[0] != 0) {
                                    v150 = B2.o[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (B2.o[0] != 0) {
                                        v150 = B2.o[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = B2.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (B2.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = B2.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (B2.m == 0) {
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
                                                if (B2.m == 0) {
                                                    // goto LABEL_182;
                                                }
                                                B2.m[(int)v151] = v124;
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
                                                        if (B2.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (B2.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = B2.b(v150);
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
                                            if (B2.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = B2.o[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(96286, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 96286, v94);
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
                                                if (((int)(NativeSupport.raw(96288, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 96288, v148);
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
                                            if (B2.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = B2.o[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = B2.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (B2.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (B2.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = B2.b(&0x4EEAE0F3D5143);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = B2.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (B2.class == 0) {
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
        v108 = B2.m[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (B2.m[0] == 0) {
            // goto LABEL_182;
        }
        v150 = B2.m[0].getKey();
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

    // native EA: 0x46ef3614bea0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3614c620  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (B2.class == 0) {
            // goto LABEL_4;
        }
        if (B2.a == 0) {
            // goto LABEL_4;
        }
        v37 = B2.a(arg0);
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
                if (B2.class == 0) {
                    // goto LABEL_4;
                }
                if (B2.b == 0) {
                    // goto LABEL_4;
                }
                v37 = B2.b(v37);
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

    // native EA: 0x46ef3614ca80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (B2.class == 0) {
            // goto LABEL_4;
        }
        if (B2.a == 0) {
            // goto LABEL_4;
        }
        v315 = B2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (B2.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (B2.m == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= B2.m.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((B2.m[0] == 0) || (v16 = B2.m[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = B2.m[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (B2.m[0] != 0) {
                v315 = B2.m[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.o.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
        if (B2.class == 0) {
            // goto LABEL_4;
        }
        if (B2.b == 0) {
            // goto LABEL_4;
        }
        v315 = B2.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
                if (B2.class == 0) {
                    // goto LABEL_4;
                }
                if (B2.b == 0) {
                    // goto LABEL_4;
                }
                v315 = B2.b(v315);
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
        if (B2.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (B2.a == 0) {
                // goto LABEL_4;
            }
            v315 = B2.a(&AbstractMap.SimpleImmutableEntry.o[0]);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(96298, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 96298, v105);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = B2.b(&0x4EEAE0F3D5143);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.o[0].getInterfaces();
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
                            if (B2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (B2.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = B2.b(v315);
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
                        if (B2.m == 0) {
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
                        if (B2.m == 0) {
                            // goto LABEL_289;
                        }
                        B2.m[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(96299, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 96299, v172);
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
                        if (((int)(NativeSupport.raw(96301, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 96301, v197);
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
                        if (B2.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = B2.m[0].getName();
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
                        if (B2.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = B2.m[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.o[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.o[0][0];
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
                                if (((int)(NativeSupport.raw(96302, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 96302, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.o[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.o[0].toString();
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
                        if (B2.class == 0) {
                            // goto LABEL_4;
                        }
                        if (B2.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = B2.b(&0x4EEAE0F3D5143);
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
            if (B2.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.m == 0) {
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
        if (Class.m == 0) {
            // goto LABEL_289;
        }
        Class.m[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3614ffa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 230) {
            if ((((int)v138) != 98) && (((int)v138) != 114)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 243) || (((int)v138) == 231)) {
            // label LABEL_11:
            if (B2.class == 0) {
                // goto LABEL_22;
            }
            if (B2.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (B2.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, B2.class, B2.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (B2.m == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, B2.class, B2.m);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (B2.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, B2.class, B2.a, arg4);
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
                        case 98:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 231:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 243:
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
        if (B2.class == 0) {
            // goto LABEL_22;
        }
        if (B2.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, B2.class, B2.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (B2.m == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, B2.class, B2.m);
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
        if (B2.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, B2.class, B2.a, arg4);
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
                                if (v138 == 253) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 111) {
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
        if (((int)(NativeSupport.raw(96313, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 96313, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(96314, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 96314, v110);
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
        if (((int)(NativeSupport.raw(96316, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 96316, v113);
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

    // native EA: 0x46ef36151dc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = B2.a(arg0);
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

    // native EA: 0x46ef36152470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (B2.class == 0) {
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
        if (B2.class == 0) {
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
        if (((int)(NativeSupport.raw(96321, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 96321, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(96322, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 96322, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(96323, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 96323, v79);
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
            super.<init>(v86, B2.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36153620  (()V)
    // lift confidence: low
    private static void _a3184472025afbb10b92cc78cc4c6330() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v40;
            long v41;
            long v45;
            long v47;
            long v55;
            long v57;
            long v64;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v95;
            long v100;
            long v101;
            long v105;
            long v107;
            long v109;
            long v111;
            long v117;
            long v125;
            long v130;
            long v136;
            long v140;
            long v142;
            long v146;
            long v147;
            long v149;
            int v151;
            long v161;
            long v167;
            long v175;
            long v178;
            long v181;
            long v184;
            long v190;
            int v191;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v220;
            byte v228;
            byte v229;
            byte v230;
            long v233;
            long v235;
            long v236;
            long v245;
            int v246;
            Object[] v248 = new Object[4];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_203;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Sz == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (B2.class == 0) {
            // goto LABEL_4;
        }
        if (B2.c == 0) {
            // goto LABEL_4;
        }
        B2.c = odd.Sz(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = B2.c ^ 0xF2355FD0097;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (B2.m == 0) {
            // goto LABEL_4;
        }
        B2.m = new Object[(int)39];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (B2.o == 0) {
            // goto LABEL_4;
        }
        B2.o = new String[(int)39];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (B2.a == 0) {
            // goto LABEL_4;
        }
        B2.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(96324, v233))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v55 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v57 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v57[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v57[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v57[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v55.findStatic();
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
            v72 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "\u00fd";
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v89 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 96324, v89);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(v34.intValue())) != 0) {
            // goto LABEL_41;
        }
        if (((int)(NativeSupport.raw(96326, v233))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v109 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v111 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v111[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v111[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v111[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v117 = MethodType.methodType();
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
            v109.findStatic();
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
            v125 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v130 = env;
            NativeSupport.raw(a1, v125, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v136 = GetStaticObjectField(Long.class);
            v125[1] = v136;
            v125[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v140 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v142 = new Object[3];
            v142[0] = v109;
            v142[1] = "\u00fd";
            v142[2] = v140;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v146 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 96326, v146);
        }
        v91 = new Object[3];
        v95 = Integer.valueOf();
        v91[0] = v95;
        v100 = Long.valueOf();
        v91[1] = v100;
        v101 = Long.valueOf();
        v91[2] = v101;
        InternalUtil.invokeSpread();
        // label LABEL_41:
        if (((int)(NativeSupport.raw(96327, v236))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v105 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v236 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v236);
            v36 = sub_46EF4360ED20(a1, 96327, v107);
        }
        v40 = Cipher.getInstance(v36);
        if (((int)(NativeSupport.raw(96329, v235))) != 0) {
        } else {
            __rdtsc();
            v147 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v235 = v147.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v149 = NewGlobalRef(v235);
            v41 = sub_46EF4360ED20(a1, 96329, v149);
        }
        v45 = new byte[8];
        if (v45 != 0) {
            v47 = HIBYTE(B2.c);
            v220 = (int)(((int)(v47 >>> 32)) >>> 32);
            v220 = (byte)v47;
            if ((((int)0) >= v45.length) || (((int)0) < 0)) {
                // label LABEL_206:
                // label LABEL_204:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v45, (int)0, 1, v220);
            while (1) {
                v220 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v45 == 0) {
                    break;
                }
                if ((((int)1) >= v45.length) || (((int)1) < 0)) {
                    // goto LABEL_206;
                }
                NativeSupport.setByteArrayRegion(v45, (int)1, 1, v220);
                if (0 >= 0xFF) {
                    v245 = Cipher.getInstance(v36);
                    v246 = SecretKeyFactory.getInstance(v41);
                    SecretKeyFactory.getInstance(v41) = v246;
                } else {
                    v151 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v45 == 0) {
                        break;
                    }
                    super.<init>(v45);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v41)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v161 = new IvParameterSpec();
                    if (v161 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v161 == 0) {
                        break;
                    }
                    super.<init>(new byte[8]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v245 == 0) {
                        break;
                    }
                    v245.init(2, SecretKeyFactory.getInstance(v41).generateSecret(v45), v161);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v167 = new byte[8];
                    if (v167 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_206;
                    }
                    v230 = (int)(SHIBYTE(0x5C5D538C5888E298));
                    NativeSupport.setByteArrayRegion(v167, (int)0, 1, v230);
                    if (((int)1) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_206;
                    }
                    v229 = (int)(SBYTE6(0x5C5D538C5888E298));
                    NativeSupport.setByteArrayRegion(v167, (int)1, 1, v229);
                    if (((int)2) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_206;
                    }
                    v228 = (int)(SBYTE5(0x5C5D538C5888E298));
                    NativeSupport.setByteArrayRegion(v167, (int)2, 1, v228);
                    v175 = (int)(0x5C5D538C5888E298 >>> 32);
                    v175 = SBYTE4(0x5C5D538C5888E298);
                    if (((int)3) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)3, 1, v175);
                    v178 = 0x5C5D538C5888E298 >> 24;
                    v178 = SBYTE3(0x5C5D538C5888E298);
                    if (((int)4) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)4, 1, v178);
                    v181 = 0x5C5D538C5888E298 >> 16;
                    v181 = SBYTE2(0x5C5D538C5888E298);
                    if (((int)5) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)5, 1, v181);
                    v184 = 0x5C5D538C5888E298 >> 8;
                    v184 = SBYTE1(0x5C5D538C5888E298);
                    if (((int)6) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)6, 1, v184);
                    if ((((int)7) >= v167.length) || (((int)7) < 0)) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)7, 1, &0x5C5D538C5888E298);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v40 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v190 = v40.doFinal(v167);
                    if ((v40.doFinal(v167)) == 0) {
                        break;
                    }
                    v191 = v40.doFinal(v167).length;
                    if ((((int)0) < v191) && (((int)0) >= 0)) {
                        v192 = GetPrimitiveArrayCritical(v190, 0);
                        ReleasePrimitiveArrayCritical(v190, v192, 2);
                        if ((((int)1) < v190.length) && (((int)1) >= 0)) {
                            v194 = GetPrimitiveArrayCritical(v190, 0);
                            ReleasePrimitiveArrayCritical(v190, v194, 2);
                            if ((((int)2) < v190.length) && (((int)2) >= 0)) {
                                v196 = GetPrimitiveArrayCritical(v190, 0);
                                ReleasePrimitiveArrayCritical(v190, v196, 2);
                                if ((((int)3) < v190.length) && (((int)3) >= 0)) {
                                    v198 = GetPrimitiveArrayCritical(v190, 0);
                                    ReleasePrimitiveArrayCritical(v190, v198, 2);
                                    if ((((int)4) < v190.length) && (((int)4) >= 0)) {
                                        v200 = GetPrimitiveArrayCritical(v190, 0);
                                        ReleasePrimitiveArrayCritical(v190, v200, 2);
                                        if ((((int)5) < v190.length) && (((int)5) >= 0)) {
                                            v202 = GetPrimitiveArrayCritical(v190, 0);
                                            ReleasePrimitiveArrayCritical(v190, v202, 2);
                                            if ((((int)6) < v190.length) && (((int)6) >= 0)) {
                                                v204 = GetPrimitiveArrayCritical(v190, 0);
                                                ReleasePrimitiveArrayCritical(v190, v204, 2);
                                                if ((((int)7) < v190.length) && (((int)7) >= 0)) {
                                                    v206 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v206, 2);
                                                    if ((v151 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    B2.g = 0x5C5D538C5888E298;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_206;
                }
            }
            // label LABEL_203:
            // goto LABEL_204;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
