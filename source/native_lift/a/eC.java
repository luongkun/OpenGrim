package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/eC
public class eC {

    private SI V; // La/SI;
    private Class U; // Ljava/lang/Class;
    private float m; // F
    private float k; // F
    private boolean F; // Z
    private boolean v; // Z
    private boolean g; // Z
    private boolean c; // Z
    private boolean Z; // Z
    private boolean w; // Z
    private W5 i; // La/W5;
    private Predicate p; // Ljava/util/function/Predicate;
    private Comparator a; // Ljava/util/Comparator;
    private static int[] A; // [I
    private static long b; // J
    private static long d; // J
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public eC(SI arg0, long arg1, Class arg2, float arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef383ace90  ((La/SI;Ljava/lang/Class;)La/eC;)
    // lift confidence: low
    public static eC b(SI arg0, Class arg1) {
        Object[] stack = new Object[256];
            long v12;

        v12 = new eC();
        if (v12 != 0) {
            super.<init>(arg0, eC.b ^ 0x280DBF9BA408, arg1, stack[3]);
        }
            return v12 = new eC();
    }

    // native EA: 0x46ef383ad000  ((Ljava/lang/Class;)La/eC;)
    // lift confidence: medium
    public static eC y(Class arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v29;
            long v30;
            long v34;
            long v39;
            long v42;
            long v50;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v74;
            long v77;
            long v82;
            long v85;
            long v88;
            long v96;
            long v98;
            long v102;
            long v108;
            long v109;
            long v110;
            long v111;
            long v113;

        v9 = eC.b ^ 0x811C4C1D4F4;
        if (((int)(NativeSupport.raw(54133, v108))) == 0) {
            v39 = Object.lookup();
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v109 = v39.findStatic();
            return null;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v39;
            v65[1] = "\u00d4";
            v65[2] = v63;
            v108 = InternalUtil.invokeMethodHandle();
            v108 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(a1, 54133, v71);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(54134, v108))) == 0) {
            v110 = Object.lookup();
            return null;
            v74 = new Class[3];
            v77 = env;
            NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v82 = MethodType.methodType();
            return null;
            v111 = v110.findStatic();
            return null;
            v85 = new Class[3];
            v88 = env;
            NativeSupport.raw(a1, v85, 0, Object.class);
            v85[1] = Long.TYPE;
            v85[2] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v110;
            v98[1] = "J";
            v98[2] = v96;
            v108 = InternalUtil.invokeMethodHandle();
            v108 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(a1, 54134, v102);
        }
        v23 = new Object[3];
        v23[0] = v21;
        v29 = Long.valueOf();
        v23[1] = v29;
        v30 = Long.valueOf();
        v23[2] = v30;
        v34 = InternalUtil.invokeSpread();
        v113 = eC.b(v34);
    }

    // native EA: 0x46ef383ae250  ((Ljava/lang/Class;)La/eC;)
    // lift confidence: low
    public static eC b(Class arg0) {
            long v9;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v30;
            long v31;
            long v35;
            long v40;
            long v42;
            long v45;
            long v51;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v75;
            long v78;
            long v86;
            long v89;
            long v97;
            long v99;
            long v103;
            long v111;
            long v112;
            long v114;
            long v122;
            long v123;

        v9 = new eC();
        if (v9 != 0) {
            v122 = eC.b ^ 0x564413C65116;
            if (((int)(NativeSupport.raw(54135, v112))) == 0) {
                v40 = Object.lookup();
                return null;
                v42 = new Class[3];
                v45 = env;
                NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v51 = MethodType.methodType();
                v114 = v40.findStatic();
                return null;
                v55 = new Class[2];
                v61 = GetStaticObjectField(Long.class);
                v55[0] = v61;
                v55[1] = Long.TYPE;
                v64 = MethodType.methodType();
                v66 = new Object[3];
                v66[0] = v40;
                v66[1] = "\u00d4";
                v66[2] = v64;
                v112 = InternalUtil.invokeMethodHandle();
                v112 = InternalUtil.spreadOf();
                v72 = NewGlobalRef(v112);
                v112 = sub_46EF4360ED20(a1, 54135, v72);
            }
            v12 = new Object[2];
            v17 = Long.valueOf();
            v12[0] = v17;
            v18 = Long.valueOf();
            v12[1] = v18;
            v22 = InternalUtil.invokeSpread();
            v123 = eC.b ^ 0x564413C65116;
            if (((int)(NativeSupport.raw(54136, v112))) == 0) {
                v114 = Object.lookup();
                v75 = new Class[3];
                v78 = env;
                NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
                v75[1] = String.class;
                v75[2] = MethodType.class;
                v111 = MethodType.methodType();
                return null;
                v111 = v114.findStatic();
                v86 = new Class[3];
                v89 = env;
                NativeSupport.raw(a1, v86, 0, Object.class);
                v86[1] = Long.TYPE;
                v86[2] = Long.TYPE;
                v97 = MethodType.methodType();
                v99 = new Object[3];
                v99[0] = v114;
                v99[1] = "J";
                v99[2] = v97;
                v112 = InternalUtil.invokeMethodHandle();
                v112 = InternalUtil.spreadOf();
                v103 = NewGlobalRef(v112);
                v112 = sub_46EF4360ED20(a1, 54136, v103);
            }
            v24 = new Object[3];
            v24[0] = v22;
            v30 = Long.valueOf();
            v24[1] = v30;
            v31 = Long.valueOf();
            v24[2] = v31;
            v35 = InternalUtil.invokeSpread();
            v122 = eC.b ^ 0x280DBF9BA408;
            super.<init>(v35);
        }
    }

    public eC f(float arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public eC j(float arg0, float arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public eC D(bJ arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef383af500  ((La/W5;)La/eC;)
    // lift confidence: low
    public eC Z(W5 arg0) {
            long v14;
            long v15;
            long v19;
            long v23;
            long v27;
            long v28;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v44;
            long v47;
            long v49;
            long v56;
            long v61;
            long v70;
            long v72;
            long v78;
            long v81;
            long v87;
            long v100;
            long v105;
            long v108;
            long v110;
            long v115;
            long v120;
            long v125;
            long v133;
            long v139;
            long v144;
            long v146;
            long v149;
            long v155;
            long v157;
            long v160;
            long v164;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;

        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
        }
        if (eC.class == 0) {
            // goto LABEL_34;
        }
        if (self.i == 0) {
            // goto LABEL_34;
        }
        self.i = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
        }
        if (self.p == 0) {
            // goto LABEL_34;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (((int)(NativeSupport.raw(54137, v166))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_34;
            }
            if (lookup == 0) {
                // goto LABEL_34;
            }
            v81 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (Boolean.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            v170 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v87 = NativeSupport.raw(a1, 1, Class.class, 0);
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v87, 0, Object.class);
            if (MethodType.class == 0) {
                // goto LABEL_34;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_34;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (eC.class == 0) {
                // goto LABEL_34;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_144;
            }
            v168 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v100 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (W5.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v100, 0, W5.class);
            if (Long.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            v105 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v100[1] = v105;
            v14 = env;
            if (SI.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v100, 2, SI.class);
            if (MethodType.class == 0) {
                // goto LABEL_34;
            }
            v108 = MethodType.methodType();
            v110 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_103:
                v28 = NativeSupport.raw(a1);
                // goto LABEL_35;
            }
            v160 = NativeSupport.raw(a1, "lambda$within$0");
            v115 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (Boolean.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v120 = NativeSupport.raw(a1, 1, Class.class, 0);
            v120[0] = SI.class;
            if (MethodType.class == 0) {
                // goto LABEL_34;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (CallSite.class == 0) {
                // goto LABEL_34;
            }
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v125 = NativeSupport.raw(a1, 6, Class.class, 0, v120, eC.class, v160, v108);
            v14 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            v14 = env;
            if (String.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 1, String.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 2, MethodType.class);
            v125[3] = MethodType.class;
            v14 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 4, MethodHandle.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 5, MethodType.class);
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_34;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_34;
            }
            v110 = env;
            if (self.findStatic == 0) {
                // goto LABEL_103;
            }
            v157 = NativeSupport.raw(a1, "metafactory");
            v167 = v81.findStatic();
            // goto LABEL_34;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v139 = NativeSupport.raw(a1, 2, Class.class, 0, v157, v133);
            v14 = env;
            if (W5.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v139, 0, W5.class);
            if (Long.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v139[1] = v144;
            if (MethodType.class == 0) {
                // goto LABEL_34;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            v149 = NativeSupport.raw(a1, 6, Object.class, 0, v139);
            v149[0] = v81;
            v149[1] = "test";
            v149[2] = v146;
            v149[3] = v170;
            v149[4] = v115;
            v149[5] = v169;
            if (InternalUtil.class == 0) {
                // goto LABEL_34;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_34;
            }
            v166 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_34;
            }
            v166 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            v155 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 54137, v155);
            // goto LABEL_14;
            // label LABEL_143:
            // label LABEL_144:
            v28 = NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        // label LABEL_14:
        v14 = env;
        v15 = NativeSupport.raw(a1, 2, Object.class, 0);
        v15[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_34;
        }
        if (Long.class == 0) {
            // goto LABEL_34;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_34;
        }
        v19 = Long.valueOf();
        v15[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_34;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_34;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_34;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (Predicate.class == 0) {
            // goto LABEL_34;
        }
        if (self.and == 0) {
            // goto LABEL_34;
        }
        if (self.p != 0) {
            v164 = self.p.and(v23);
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            // goto LABEL_29;
            v27 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_29:
            self.p = v164;
            return null;
            // label LABEL_34:
            v28 = NativeSupport.exceptionOccurred();
            // goto LABEL_35;
        } else {
            v27 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_34;
        }
        // goto LABEL_143;
        // label LABEL_145:
        v28 = NativeSupport.raw(a1);
        // label LABEL_35:
        v31 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_50;
        }
        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
            // label LABEL_50:
            v44 = env;
            // goto LABEL_51;
        }
        if (((int)(NativeSupport.raw(54140, v166))) == 0) {
            v47 = Object.lookup();
            return null;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            return null;
            v47.findStatic();
            return null;
            v61 = new Class[3];
            v61[0] = Object.class;
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v47;
            v72[1] = "K";
            v72[2] = v70;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 54140, v78);
        }
        v33 = new Object[3];
        v33[0] = v28;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (v43 != 0) {
            v44 = env;
            // label LABEL_51:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef383b11a0  ((La/W5;)La/eC;)
    // lift confidence: low
    public eC T(W5 arg0) {
            long v14;
            long v15;
            long v19;
            long v23;
            long v27;
            long v28;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v44;
            long v47;
            long v49;
            long v56;
            long v61;
            long v70;
            long v72;
            long v78;
            long v81;
            long v87;
            long v100;
            long v105;
            long v108;
            long v110;
            long v115;
            long v120;
            long v125;
            long v133;
            long v139;
            long v144;
            long v146;
            long v149;
            long v155;
            long v157;
            long v160;
            long v164;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;

        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
        }
        if (eC.class == 0) {
            // goto LABEL_34;
        }
        if (self.i == 0) {
            // goto LABEL_34;
        }
        self.i = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
        }
        if (self.p == 0) {
            // goto LABEL_34;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (((int)(NativeSupport.raw(54138, v166))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_34;
            }
            if (lookup == 0) {
                // goto LABEL_34;
            }
            v81 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (Boolean.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            v170 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v87 = NativeSupport.raw(a1, 1, Class.class, 0);
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v87, 0, Object.class);
            if (MethodType.class == 0) {
                // goto LABEL_34;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_34;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (eC.class == 0) {
                // goto LABEL_34;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_144;
            }
            v168 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v100 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            if (W5.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v100, 0, W5.class);
            if (Long.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            v105 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v100[1] = v105;
            v14 = env;
            if (SI.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v100, 2, SI.class);
            if (MethodType.class == 0) {
                // goto LABEL_34;
            }
            v108 = MethodType.methodType();
            v110 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_103:
                v28 = NativeSupport.raw(a1);
                // goto LABEL_35;
            }
            v160 = NativeSupport.raw(a1, "lambda$intersecting$0");
            v115 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (Boolean.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v120 = NativeSupport.raw(a1, 1, Class.class, 0);
            v120[0] = SI.class;
            if (MethodType.class == 0) {
                // goto LABEL_34;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (CallSite.class == 0) {
                // goto LABEL_34;
            }
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v125 = NativeSupport.raw(a1, 6, Class.class, 0, v120, eC.class, v160, v108);
            v14 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            v14 = env;
            if (String.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 1, String.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 2, MethodType.class);
            v125[3] = MethodType.class;
            v14 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 4, MethodHandle.class);
            v14 = env;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v125, 5, MethodType.class);
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_34;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_34;
            }
            v110 = env;
            if (self.findStatic == 0) {
                // goto LABEL_103;
            }
            v157 = NativeSupport.raw(a1, "metafactory");
            v167 = v81.findStatic();
            // goto LABEL_34;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v139 = NativeSupport.raw(a1, 2, Class.class, 0, v157, v133);
            v14 = env;
            if (W5.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v139, 0, W5.class);
            if (Long.class == 0) {
                // goto LABEL_34;
            }
            v27 = env;
            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v139[1] = v144;
            if (MethodType.class == 0) {
                // goto LABEL_34;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            v14 = env;
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            v149 = NativeSupport.raw(a1, 6, Object.class, 0, v139);
            v149[0] = v81;
            v149[1] = "test";
            v149[2] = v146;
            v149[3] = v170;
            v149[4] = v115;
            v149[5] = v169;
            if (InternalUtil.class == 0) {
                // goto LABEL_34;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_34;
            }
            v166 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_34;
            }
            v166 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            v155 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 54138, v155);
            // goto LABEL_14;
            // label LABEL_143:
            // label LABEL_144:
            v28 = NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        // label LABEL_14:
        v14 = env;
        v15 = NativeSupport.raw(a1, 2, Object.class, 0);
        v15[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_34;
        }
        if (Long.class == 0) {
            // goto LABEL_34;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_34;
        }
        v19 = Long.valueOf();
        v15[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_34;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_34;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_34;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (Predicate.class == 0) {
            // goto LABEL_34;
        }
        if (self.and == 0) {
            // goto LABEL_34;
        }
        if (self.p != 0) {
            v164 = self.p.and(v23);
            if (NativeSupport.hasException()) {
                // goto LABEL_34;
            }
            // goto LABEL_29;
            v27 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_29:
            self.p = v164;
            return null;
            // label LABEL_34:
            v28 = NativeSupport.exceptionOccurred();
            // goto LABEL_35;
        } else {
            v27 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_34;
        }
        // goto LABEL_143;
        // label LABEL_145:
        v28 = NativeSupport.raw(a1);
        // label LABEL_35:
        v31 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_50;
        }
        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
            // label LABEL_50:
            v44 = env;
            // goto LABEL_51;
        }
        if (((int)(NativeSupport.raw(54139, v166))) == 0) {
            v47 = Object.lookup();
            return null;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            return null;
            v47.findStatic();
            return null;
            v61 = new Class[3];
            v61[0] = Object.class;
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v47;
            v72[1] = "K";
            v72[2] = v70;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 54139, v78);
        }
        v33 = new Object[3];
        v33[0] = v28;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (v43 != 0) {
            v44 = env;
            // label LABEL_51:
            NativeSupport.raw(a1);
            return null;
        }
    }

    public eC D(CND arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef383b2e40  ((Z)La/eC;)
    // lift confidence: high
    public eC c(boolean arg0) {
            return self.F = arg0;
    }

    // native EA: 0x46ef383b2f40  ((Z)La/eC;)
    // lift confidence: high
    public eC K(boolean arg0) {
            return self.v = arg0;
    }

    // native EA: 0x46ef383b3040  ((Z)La/eC;)
    // lift confidence: high
    public eC m(boolean arg0) {
            return self.g = arg0;
    }

    // native EA: 0x46ef383b3140  ((Z)La/eC;)
    // lift confidence: high
    public eC a(boolean arg0) {
            return self.c = arg0;
    }

    // native EA: 0x46ef383b3240  ((Z)La/eC;)
    // lift confidence: high
    public eC I(boolean arg0) {
            return self.Z = arg0;
    }

    // native EA: 0x46ef383b3340  ((Z)La/eC;)
    // lift confidence: high
    public eC P(boolean arg0) {
            return self.w = arg0;
    }

    // native EA: 0x46ef383b3440  ((Ljava/util/Comparator;)La/eC;)
    // lift confidence: medium
    public eC a(Comparator arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v27;
            long v30;
            long v38;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v67;
            long v77;
            long v80;
            long v82;
            long v84;
            long v86;
            long v89;
            long v91;
            long v99;
            long v105;
            long v109;
            long v115;
            long v119;
            long v122;
            long v125;
            long v128;

        if (((int)(NativeSupport.raw(54141, v125))) == 0) {
            v27 = Object.lookup();
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v38 = MethodType.methodType();
            v128 = v27.findStatic();
            return null;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v27;
            v53[1] = "K";
            v53[2] = v51;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 54141, v59);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if ((arg0 | v20) == 0) {
            if (((int)(NativeSupport.raw(54143, v125))) == 0) {
                v61 = Object.lookup();
                v67 = new Class[2];
                v67[0] = Object.class;
                v67[1] = Object.class;
                v128 = MethodType.methodType();
                v77 = new Class[2];
                v77[0] = SI.class;
                v80 = env;
                NativeSupport.raw(a1, v77, 1, SI.class);
                v119 = (int)(((int)(v77 >>> 32)) >>> 32);
                v82 = MethodType.methodType();
                v119 = 6;
                v84 = MethodHandleNatives.linkMethodHandleConstant();
                v86 = new Class[2];
                v86[0] = SI.class;
                v86[1] = SI.class;
                v89 = MethodType.methodType();
                return null;
                v91 = new Class[6];
                v91[0] = MethodHandles.Lookup.class;
                v91[1] = String.class;
                v91[2] = MethodType.class;
                v91[3] = MethodType.class;
                v91[4] = MethodHandle.class;
                v91[5] = MethodType.class;
                v99 = MethodType.methodType();
                v61.findStatic();
                return null;
                v122 = new Class[0];
                v105 = MethodType.methodType();
                v109 = new Object[6];
                v109[0] = v61;
                v109[1] = "compare";
                v109[2] = v105;
                v109[3] = v128;
                v109[4] = v84;
                v109[5] = v89;
                v125 = InternalUtil.invokeMethodHandle();
                v125 = InternalUtil.spreadOf();
                v115 = NewGlobalRef(v125);
                v125 = sub_46EF4360ED20(a1, 54143, v115);
            }
            new Object[0];
            a3 = InternalUtil.invokeSpread();
        }
        self.a = a3;
    }

    // native EA: 0x46ef383b4970  ((La/Wg;)La/eC;)
    // lift confidence: low
    public eC L(Wg arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v33;
            long v34;
            long v38;
            long v42;
            long v44;
            long v46;
            long v48;
            long v51;
            long v59;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v84;
            long v86;
            long v88;
            long v94;
            long v99;
            long v105;
            long v108;
            long v110;
            long v116;
            long v117;
            long v119;
            long v121;
            long v127;
            long v128;
            long v132;
            long v133;
            long v137;
            long v139;
            long v146;
            long v151;
            long v154;
            long v162;
            long v164;
            long v170;
            long v174;
            long v176;
            long v177;
            long v188;
            long v193;
            long v196;
            long v198;
            long v200;
            long v203;
            long v209;
            long v210;
            long v214;
            byte v216;
            long v217;
            long v221;
            long v227;
            long v228;
            long v236;
            long v238;
            long v245;
            long v253;
            long v259;
            long v262;
            long v264;
            long v270;
            long v277;
            long v281;
            long v289;
            long v296;
            long v300;
            long v302;
            long v305;
            long v311;
            long v313;
            long v315;
            long v321;
            long v329;
            long v335;
            long v338;
            long v340;
            long v346;
            long v352;
            long v357;
            long v360;
            long v361;
            long v362;
            long v363;
            long v365;
            long v367;

        if (((int)(NativeSupport.raw(54144, v360))) == 0) {
            v48 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v362 = v48.findStatic();
            return null;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v48;
            v74[1] = "K";
            v74[2] = v72;
            v360 = InternalUtil.invokeMethodHandle();
            v360 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v360);
            v360 = sub_46EF4360ED20(a1, 54144, v80);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if ((arg0 | v20) == 0) {
            if (((int)(NativeSupport.raw(54146, v360))) == 0) {
                v86 = Object.lookup();
                return null;
                v88 = new Class[3];
                v88[0] = MethodHandles.Lookup.class;
                v88[1] = String.class;
                v88[2] = MethodType.class;
                v94 = MethodType.methodType();
                return null;
                v362 = v86.findStatic();
                return null;
                v99 = new Class[2];
                v105 = GetStaticObjectField(Long.class);
                v99[0] = v105;
                v99[1] = Long.TYPE;
                v108 = MethodType.methodType();
                v110 = new Object[3];
                v110[0] = v86;
                v110[1] = "\u00d4";
                v110[2] = v108;
                v360 = InternalUtil.invokeMethodHandle();
                v360 = InternalUtil.spreadOf();
                v116 = NewGlobalRef(v360);
                v360 = sub_46EF4360ED20(a1, 54146, v116);
            }
            v22 = new Object[2];
            v27 = Long.valueOf();
            v22[0] = v27;
            v28 = Long.valueOf();
            v22[1] = v28;
            a3 = InternalUtil.invokeSpread();
        }
        if (((int)(NativeSupport.raw(54147, v360))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_66;
            }
            if (lookup == 0) {
                // goto LABEL_66;
            }
            v361 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (Integer.class == 0) {
                // goto LABEL_66;
            }
            v174 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_201;
            }
            v362 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v177 = NativeSupport.raw(a1, 2, Class.class, 0);
            v176 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v177, 0, Object.class);
            v177[1] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_66;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_66;
            }
            v367 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (eC.class == 0) {
                // goto LABEL_66;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_66;
            }
            v174 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_201;
            }
            v363 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v188 = NativeSupport.raw(a1, 4, Class.class, 0);
            v176 = env;
            if (Wg.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v188, 0, Wg.class);
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            v174 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_201;
            }
            v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v188[1] = v193;
            v176 = env;
            if (SI.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v188, 2, SI.class);
            v196 = env;
            NativeSupport.raw(a1, v188, 3, SI.class);
            if (MethodType.class == 0) {
                // goto LABEL_66;
            }
            v198 = MethodType.methodType();
            v200 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            v357 = NativeSupport.raw(a1, "lambda$sortBy$1");
            v363 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (Integer.class == 0) {
                // goto LABEL_66;
            }
            v174 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v277 = NativeSupport.raw(a1, 2, Class.class, 0);
            v277[0] = SI.class;
            v277[1] = SI.class;
            if (MethodType.class == 0) {
                // goto LABEL_66;
            }
            v365 = MethodType.methodType();
            // goto LABEL_66;
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v281 = NativeSupport.raw(a1, 6, Class.class, 0, v277, eC.class, v357, v198);
            v176 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v281, 0, MethodHandles.Lookup.class);
            v176 = env;
            if (String.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v281, 1, String.class);
            v176 = env;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v281, 2, MethodType.class);
            v281[3] = MethodType.class;
            v176 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v281, 4, MethodHandle.class);
            v176 = env;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v281, 5, MethodType.class);
            v289 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_66;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_66;
            }
            v200 = env;
            if (self.findStatic == 0) {
                // goto LABEL_163;
            }
            v352 = NativeSupport.raw(a1, "metafactory");
            v361 = v361.findStatic();
            // goto LABEL_66;
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v296 = NativeSupport.raw(a1, 2, Class.class, 0, v352, v289);
            v176 = env;
            if (Wg.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v296, 0, Wg.class);
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            v174 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_201;
            }
            v300 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v296[1] = v300;
            if (MethodType.class == 0) {
                // goto LABEL_66;
            }
            v302 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            v176 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            v305 = NativeSupport.raw(a1, 6, Object.class, 0, v296);
            v305[0] = v361;
            v305[1] = "compare";
            v305[2] = v302;
            v305[3] = v367;
            v305[4] = v363;
            v305[5] = v365;
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_66;
            }
            v360 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_66;
            }
            v360 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            v311 = NewGlobalRef(v360);
            v360 = sub_46EF4360ED20(a1, 54147, v311);
        }
        v33 = env;
        if (Object.class != 0) {
            v34 = NativeSupport.raw(a1, 2, Object.class, 0);
            v34[0] = a3;
            v38 = Long.valueOf();
            v34[1] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_66;
            }
            v42 = InternalUtil.invokeSpread();
            v44 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_36:
                v46 = NativeSupport.raw(a1);
                // label LABEL_67:
                v84 = env;
                if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                    // goto LABEL_99;
                }
                // goto LABEL_103;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // label LABEL_66:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_67;
            }
            if (self == 0) {
                v174 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_66;
                }
            }
            if (eC.class == 0) {
                // goto LABEL_66;
            }
            v176 = env;
            if (self.a == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, self, self.a, v42);
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (((int)(NativeSupport.raw(54148, v360))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_66;
                }
                if (lookup == 0) {
                    // goto LABEL_66;
                }
                v236 = Object.lookup();
                // goto LABEL_66;
                v176 = env;
                if (Class.class == 0) {
                    // goto LABEL_294;
                }
                v238 = NativeSupport.raw(a1, 3, Class.class, 0);
                v176 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_294;
                }
                NativeSupport.raw(a1, v238, 0, MethodHandles.Lookup.class);
                v176 = env;
                if (String.class == 0) {
                    // goto LABEL_294;
                }
                NativeSupport.raw(a1, v238, 1, String.class);
                v176 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_294;
                }
                NativeSupport.raw(a1, v238, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_66;
                }
                v245 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_66;
                }
                // goto LABEL_66;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_66;
                }
                v200 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, "a");
                v236.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_66;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_66;
                }
                v174 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_201;
                }
                v361 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v176 = env;
                if (Class.class == 0) {
                    // goto LABEL_294;
                }
                v253 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_66;
                }
                v174 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_201;
                }
                v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v253[0] = v259;
                v253[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_66;
                }
                v262 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_66;
                }
                v176 = env;
                if (Object.class == 0) {
                    // goto LABEL_294;
                }
                v264 = NativeSupport.raw(a1, 3, Object.class, 0, v253, v245);
                v264[0] = v236;
                v264[1] = "K";
                v264[2] = v262;
                if (InternalUtil.class == 0) {
                    // goto LABEL_66;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_66;
                }
                v360 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_66;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_66;
                }
                v360 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_66;
                }
                v270 = NewGlobalRef(v360);
                v360 = sub_46EF4360ED20(a1, 54148, v270);
            }
            v176 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            v203 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_66;
            }
            v209 = Long.valueOf();
            v203[0] = v209;
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            v210 = Long.valueOf();
            v203[1] = v210;
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_66;
            }
            v214 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (Boolean.class == 0) {
                // goto LABEL_66;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_66;
            }
            v216 = v214.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (v216 == 0) {
                return null;
            }
            v217 = new int[2];
            if (v217 == 0) {
                // goto LABEL_66;
            }
            if (((int)(NativeSupport.raw(54149, v360))) != 0) {
                // label LABEL_186:
                v176 = env;
                v221 = NativeSupport.raw(a1, 3, Object.class, 0);
                v221[0] = v217;
                v227 = Long.valueOf();
                v221[1] = v227;
                v228 = Long.valueOf();
                v221[2] = v228;
                InternalUtil.invokeSpread();
                v44 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_36;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // goto LABEL_66;
                // label LABEL_294:
                v46 = NativeSupport.raw(a1);
                // goto LABEL_67;
            }
            if (Object.class == 0) {
                // goto LABEL_66;
            }
            if (lookup == 0) {
                // goto LABEL_66;
            }
            v313 = Object.lookup();
            // goto LABEL_66;
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v315 = NativeSupport.raw(a1, 3, Class.class, 0);
            v176 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
            v176 = env;
            if (String.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v315, 1, String.class);
            v176 = env;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v315, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_66;
            }
            v321 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            // goto LABEL_66;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_66;
            }
            v200 = env;
            NativeSupport.raw(a1, "a");
            v362 = v313.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (Void.class == 0) {
                // goto LABEL_66;
            }
            v174 = env;
            v363 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v329 = NativeSupport.raw(a1, 3, Class.class, 0);
            v176 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v329, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            v174 = env;
            v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v329[1] = v335;
            v329[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_66;
            }
            v338 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            v176 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            v340 = NativeSupport.raw(a1, 3, Object.class, 0, v329, v321);
            v340[0] = v313;
            v340[1] = "K";
            v340[2] = v338;
            if (InternalUtil.class == 0) {
                // goto LABEL_66;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_66;
            }
            v360 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_66;
            }
            v360 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            v346 = NewGlobalRef(v360);
            v360 = sub_46EF4360ED20(a1, 54149, v346);
            // goto LABEL_186;
            // label LABEL_201:
            v46 = NativeSupport.raw(a1);
            // goto LABEL_67;
            // label LABEL_163:
            v46 = NativeSupport.raw(a1);
            // goto LABEL_67;
            v117 = NativeSupport.exceptionOccurred();
        } else {
            v117 = NativeSupport.raw(a1);
        }
        v119 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v117, Pl.class)) != 0) {
                // label LABEL_103:
                if (((int)(NativeSupport.raw(54150, v360))) == 0) {
                    v137 = Object.lookup();
                    return null;
                    v139 = new Class[3];
                    v139[0] = MethodHandles.Lookup.class;
                    v139[1] = String.class;
                    v139[2] = MethodType.class;
                    v146 = MethodType.methodType();
                    return null;
                    v137.findStatic();
                    return null;
                    v151 = new Class[3];
                    v154 = env;
                    NativeSupport.raw(a1, v151, 0, Object.class);
                    v151[1] = Long.TYPE;
                    v151[2] = Long.TYPE;
                    v162 = MethodType.methodType();
                    v164 = new Object[3];
                    v164[0] = v137;
                    v164[1] = "K";
                    v164[2] = v162;
                    v360 = InternalUtil.invokeMethodHandle();
                    v360 = InternalUtil.spreadOf();
                    v170 = NewGlobalRef(v360);
                    v360 = sub_46EF4360ED20(a1, 54150, v170);
                }
                v121 = new Object[3];
                v121[0] = v117;
                v127 = Long.valueOf();
                v121[1] = v127;
                v128 = Long.valueOf();
                v121[2] = v128;
                v132 = InternalUtil.invokeSpread();
                if (v132 == 0) {
                    return null;
                }
                v133 = env;
                // label LABEL_145:
                NativeSupport.raw(a1, v132);
                return null;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v133 = env;
        // goto LABEL_145;
    }

    // native EA: 0x46ef383b87d0  ((Ljava/util/function/Predicate;)La/eC;)
    // lift confidence: low
    public eC O(Predicate arg0) {
            long v10;
            long v11;
            long v14;
            long v18;
            long v23;
            long v24;

        if (self == 0) {
            v10 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_35;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
        }
        if (eC.class == 0) {
            // goto LABEL_16;
        }
        if (self.p == 0) {
            // goto LABEL_16;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if (Predicate.class == 0) {
            // goto LABEL_16;
        }
        if (self.and == 0) {
            // goto LABEL_16;
        }
        if (self.p != 0) {
            v24 = self.p.and(arg0);
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            // goto LABEL_11;
            v10 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_11:
            self.p = v24;
            return null;
            // label LABEL_16:
            v11 = NativeSupport.exceptionOccurred();
            // goto LABEL_17;
        } else {
            v10 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_16;
        }
        // label LABEL_35:
        v11 = NativeSupport.raw(a1);
        // label LABEL_17:
        v14 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_25;
        }
        if ((NativeSupport.raw(a1, v11, Pl.class)) == 0) {
            // label LABEL_25:
            v18 = env;
            // goto LABEL_26;
        }
        v23 = eC.a(v11);
        if (v23 != 0) {
            v18 = env;
            // label LABEL_26:
            NativeSupport.raw(a1);
            return null;
        }
    }

    public List j() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public Stream j() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef383b8bc0  (()La/SI;)
    // lift confidence: medium
    public SI N() {
            long v5;
            long v7;
            long v15;

        if (self == 0) {
            // goto LABEL_16;
        }
        v5 = self.j();
        if (v5 == 0) {
            // goto LABEL_16;
        }
        v7 = v5.findFirst();
        if (v7 != 0) {
            v15 = v7.orElse(0);
            if ((SI.class == 0) || ((v15 instanceof SI) != 0)) {
                return null;
            }
            // label LABEL_17:
            return null;
        }
        // label LABEL_16:
        // goto LABEL_17;
    }

    // native EA: 0x46ef383b8e20  (()Z)
    // lift confidence: low
    public boolean x() {
            long v8;
            long v14;
            long v16;
            long v19;
            long v20;
            long v24;
            long v26;
            long v30;
            long v34;
            long v37;
            long v39;
            long v42;
            long v47;
            long v53;
            long v56;
            long v63;
            long v65;
            long v71;
            long v78;
            long v89;
            long v96;
            long v98;
            long v101;
            long v106;
            long v111;
            long v114;
            long v121;
            long v127;
            long v133;
            long v138;
            long v142;
            long v153;
            long v154;
            long v155;
            long v157;
            long v158;
            long v160;

        v8 = eC.b ^ 0x74522A633471;
        v14 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(54151, v153))) == 0) {
            v37 = Object.lookup();
            return false;
            v39 = new Class[3];
            v42 = env;
            NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v47 = MethodType.methodType();
            v155 = v37.findStatic();
            v53 = new Class[4];
            v53[0] = Object.class;
            v56 = env;
            NativeSupport.raw(a1, v53, 1, Object.class);
            v53[2] = Long.TYPE;
            v53[3] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v37;
            v65[1] = "J";
            v65[2] = v63;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 54151, v71);
        }
        v16 = new Object[4];
        v16[0] = self;
        v16[1] = v8;
        v19 = Long.valueOf();
        v16[2] = v19;
        v20 = Long.valueOf();
        v16[3] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(54152, v153))) == 0) {
            v160 = Object.lookup();
            v78 = new Class[1];
            v78[0] = Object.class;
            v157 = MethodType.methodType();
            v89 = new Class[2];
            v89[0] = Long.TYPE;
            v96 = env;
            NativeSupport.raw(a1, v89, 1);
            v98 = MethodType.methodType();
            v101 = MethodHandleNatives.linkMethodHandleConstant();
            v106 = new Class[1];
            v106[0] = SI.class;
            v155 = MethodType.methodType();
            v111 = new Class[6];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v111[3] = MethodType.class;
            v111[4] = MethodHandle.class;
            v111[5] = MethodType.class;
            v121 = MethodType.methodType();
            v154 = v160.findStatic();
            return false;
            v127 = new Class[2];
            v127[0] = eC.class;
            v127[1] = Long.TYPE;
            v133 = MethodType.methodType();
            v138 = new Object[6];
            v138[0] = v160;
            v138[1] = "test";
            v138[2] = v133;
            v138[3] = v157;
            v138[4] = v101;
            v138[5] = v155;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 54152, v142);
        }
        v26 = new Object[2];
        v26[0] = self;
        v30 = Long.valueOf();
        v26[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v24 != 0) {
            v158 = v24.anyMatch(v34);
        }
    }

    public boolean f(Predicate arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private Stream Q(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private boolean t(long arg0, SI arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef383ba790  ((JLa/SI;)Z)
    // lift confidence: low
    private boolean X(long arg0, SI arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticBooleanMethodA x1, ExceptionCheck x167, ExceptionClear x26, ExceptionOccurred x70, GetBooleanField x3, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x30, NewGlobalRef x17, NewObjectArray x65, NewStringUTF x34, SetObjectArrayElement x193, Throw x7, ThrowNew x11
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    private boolean lambda$baseStream$3(long arg0, SI arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean lambda$baseStream$2(long arg0, SI arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean lambda$baseStream$1(long arg0, SI arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static boolean lambda$baseStream$0(SI arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef383c4a60  ((La/Wg;JLa/SI;La/SI;)I)
    // lift confidence: low
    private static int lambda$sortBy$1(Wg arg0, long arg1, SI arg2, SI arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            byte v27;
            byte v29;
            long v34;
            long v40;
            long v41;
            long v45;
            long v48;
            long v51;
            long v59;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v81;
            long v83;
            long v85;
            long v91;
            long v92;
            long v94;
            long v96;
            long v102;
            long v107;
            long v110;
            long v118;
            long v120;
            long v126;
            long v133;
            long v139;
            long v140;
            long v144;
            long v145;
            long v149;
            long v151;
            long v157;
            long v162;
            long v165;
            long v173;
            long v175;
            long v181;
            long v184;
            long v187;
            long v192;
            long v195;
            long v198;
            long v206;
            long v208;
            long v214;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;

        v13 = arg1 ^ eC.b;
        if (((int)(NativeSupport.raw(54153, v227))) == 0) {
            v48 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v228 = v48.findStatic();
            return 0;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v48;
            v74[1] = "K";
            v74[2] = v72;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 54153, v80);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (zr.class != 0) {
            v27 = arg2 instanceof zr;
            if (v25 != 0) {
                return 0;
            }
            if (v27 == 0) {
                return 0;
            }
            v29 = arg2 instanceof zr;
            if (v29 == 0) {
                // goto LABEL_104;
            }
            if ((arg3 instanceof zr) == 0) {
                return 0;
            }
            if ((arg3 instanceof zr) != 0) {
                if (((int)(NativeSupport.raw(54156, v227))) == 0) {
                    v229 = Object.lookup();
                    return 0;
                    v184 = new Class[3];
                    v187 = env;
                    NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
                    v184[1] = String.class;
                    v184[2] = MethodType.class;
                    v192 = MethodType.methodType();
                    return 0;
                    v230 = v229.findStatic();
                    return 0;
                    v195 = new Class[3];
                    v198 = env;
                    NativeSupport.raw(a1, v195, 0, Object.class);
                    v195[1] = Long.TYPE;
                    v195[2] = Long.TYPE;
                    v206 = MethodType.methodType();
                    v208 = new Object[3];
                    v208[0] = v229;
                    v208[1] = "J";
                    v208[2] = v206;
                    v227 = InternalUtil.invokeMethodHandle();
                    v227 = InternalUtil.spreadOf();
                    v214 = NewGlobalRef(v227);
                    v227 = sub_46EF4360ED20(a1, 54156, v214);
                }
                v34 = new Object[3];
                v34[0] = arg0;
                v40 = Long.valueOf();
                v34[1] = v40;
                v41 = Long.valueOf();
                v34[2] = v41;
                v45 = InternalUtil.invokeSpread();
                if (v45 != 0) {
                    v231 = v45.compare(arg2);
                    return 0;
                }
                // label LABEL_120:
                // label LABEL_105:
                // label LABEL_106:
                return 0;
            }
            // label LABEL_104:
            // goto LABEL_105;
            v81 = NativeSupport.exceptionOccurred();
            v83 = env;
            if ((NativeSupport.raw(a1, v81, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(54155, v227))) == 0) {
                    v149 = Object.lookup();
                    return 0;
                    v151 = new Class[3];
                    v151[0] = MethodHandles.Lookup.class;
                    v151[1] = String.class;
                    v151[2] = MethodType.class;
                    v157 = MethodType.methodType();
                    return 0;
                    v149.findStatic();
                    return 0;
                    v162 = new Class[3];
                    v165 = env;
                    NativeSupport.raw(a1, v162, 0, Object.class);
                    v162[1] = Long.TYPE;
                    v162[2] = Long.TYPE;
                    v173 = MethodType.methodType();
                    v175 = new Object[3];
                    v175[0] = v149;
                    v175[1] = "K";
                    v175[2] = v173;
                    v227 = InternalUtil.invokeMethodHandle();
                    v227 = InternalUtil.spreadOf();
                    v181 = NewGlobalRef(v227);
                    v227 = sub_46EF4360ED20(a1, 54155, v181);
                }
                v133 = new Object[3];
                v133[0] = v81;
                v139 = Long.valueOf();
                v133[1] = v139;
                v140 = Long.valueOf();
                v133[2] = v140;
                v144 = InternalUtil.invokeSpread();
                if (v144 == 0) {
                    // goto LABEL_120;
                }
                // goto LABEL_186;
            }
            // goto LABEL_122;
        } else {
            v81 = NativeSupport.exceptionOccurred();
            v83 = env;
            if ((NativeSupport.raw(a1, v81, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(54154, v227))) == 0) {
                    v94 = Object.lookup();
                    return 0;
                    v96 = new Class[3];
                    v96[0] = MethodHandles.Lookup.class;
                    v96[1] = String.class;
                    v96[2] = MethodType.class;
                    v102 = MethodType.methodType();
                    return 0;
                    v94.findStatic();
                    return 0;
                    v107 = new Class[3];
                    v110 = env;
                    NativeSupport.raw(a1, v107, 0, Object.class);
                    v107[1] = Long.TYPE;
                    v107[2] = Long.TYPE;
                    v118 = MethodType.methodType();
                    v120 = new Object[3];
                    v120[0] = v94;
                    v120[1] = "K";
                    v120[2] = v118;
                    v227 = InternalUtil.invokeMethodHandle();
                    v227 = InternalUtil.spreadOf();
                    v126 = NewGlobalRef(v227);
                    v227 = sub_46EF4360ED20(a1, 54154, v126);
                }
                v85 = new Object[3];
                v85[0] = v81;
                v91 = Long.valueOf();
                v85[1] = v91;
                v92 = Long.valueOf();
                v85[2] = v92;
                v144 = InternalUtil.invokeSpread();
                if (v144 == 0) {
                    // goto LABEL_106;
                }
                // label LABEL_186:
                v145 = env;
                // goto LABEL_123;
            }
            // label LABEL_122:
            v145 = env;
            // label LABEL_123:
            NativeSupport.raw(a1, v81);
            return 0;
        }
        NativeSupport.raw(a1);
        // goto LABEL_122;
    }

    // native EA: 0x46ef383c70a0  ((La/SI;La/SI;)I)
    // lift confidence: medium
    private static int lambda$sortBy$0(SI arg0, SI arg1) {
        return 0;
    }

    // native EA: 0x46ef383c70b0  ((La/CND;JLa/SI;)Z)
    // lift confidence: low
    private static boolean lambda$ofType$0(CND arg0, long arg1, SI arg2) {
            long v11;
            long v12;
            long v18;
            long v19;
            long v23;
            long v25;
            long v26;
            long v28;
            long v30;
            long v37;
            long v39;
            long v43;
            long v48;
            long v49;
            long v53;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v73;
            long v77;
            long v78;
            long v82;
            long v84;
            long v91;
            long v96;
            long v99;
            long v107;
            long v109;
            long v115;
            byte v116;
            long v118;
            long v123;

        if (((int)(NativeSupport.raw(54159, v123))) != 0) {
            // goto LABEL_5;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (lookup == 0) {
            // goto LABEL_19;
        }
        v28 = Object.lookup();
        // goto LABEL_19;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_45;
        }
        v30 = NativeSupport.raw(a1, 3, Class.class, 0);
        v11 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
        v11 = env;
        if (String.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v30, 1, String.class);
        v11 = env;
        if (MethodType.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v30, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v37 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        // goto LABEL_19;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v39 = env;
        v118 = NativeSupport.raw(a1, "a");
        v28.findStatic();
        // goto LABEL_19;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_45;
        }
        v43 = NativeSupport.raw(a1, 3, Class.class, 0, v118, v37);
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v43, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v48 = env;
        if (Long.TYPE == 0) {
            // label LABEL_93:
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        v49 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v43[1] = v49;
        v43[2] = Long.TYPE;
        // label LABEL_19:
        // goto LABEL_46;
        v11 = env;
        if (Object.class == 0) {
            // label LABEL_45:
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        v55 = NativeSupport.raw(a1, 3, Object.class, 0, v43);
        v55[0] = v28;
        v55[1] = "J";
        v55[2] = v53;
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_19;
        }
        v123 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_19;
        }
        v123 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v61 = NewGlobalRef(v123);
        v123 = sub_46EF4360ED20(a1, 54159, v61);
        // label LABEL_5:
        v11 = env;
        v12 = NativeSupport.raw(a1, 3, Object.class, 0);
        v12[0] = arg2;
        v18 = Long.valueOf();
        v12[1] = v18;
        v19 = Long.valueOf();
        v12[2] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = env;
        if (NativeSupport.hasException()) {
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        v116 = NativeSupport.raw(a1);
        v48 = env;
        if (v116 == 0) {
            NativeSupport.raw(a1, v23, arg0);
            return false;
        }
        // goto LABEL_93;
        // goto LABEL_19;
        // goto LABEL_45;
        v26 = NativeSupport.raw(a1);
        // label LABEL_46:
        v64 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
            // label LABEL_61:
            v78 = env;
            // goto LABEL_62;
        }
        if (((int)(NativeSupport.raw(54160, v123))) == 0) {
            v82 = Object.lookup();
            return false;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            return false;
            v82.findStatic();
            return false;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, Object.class);
            v96[1] = Long.TYPE;
            v96[2] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v82;
            v109[1] = "K";
            v109[2] = v107;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 54160, v115);
        }
        v66 = new Object[3];
        v66[0] = v26;
        v72 = Long.valueOf();
        v66[1] = v72;
        v73 = Long.valueOf();
        v66[2] = v73;
        v77 = InternalUtil.invokeSpread();
        if (v77 != 0) {
            v78 = env;
            // label LABEL_62:
            NativeSupport.raw(a1, v77);
            return false;
        }
    }

    // native EA: 0x46ef383c8370  ((La/W5;JLa/SI;)Z)
    // lift confidence: medium
    private static boolean lambda$intersecting$0(W5 arg0, long arg1, SI arg2) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v30;
            long v31;
            long v35;
            long v38;
            long v41;
            long v49;
            long v53;
            long v56;
            long v64;
            long v66;
            long v72;
            long v74;
            long v76;
            long v79;
            long v84;
            long v94;
            long v97;
            long v106;
            long v108;
            long v112;
            long v119;
            long v121;

        if (((int)(NativeSupport.raw(54161, v119))) == 0) {
            v38 = Object.lookup();
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            v38.findStatic();
            return false;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, Object.class);
            v53[1] = Long.TYPE;
            v53[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "J";
            v66[2] = v64;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 54161, v72);
        }
        v11 = new Object[3];
        v11[0] = arg2;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(54162, v119))) == 0) {
            v74 = Object.lookup();
            return false;
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v84 = MethodType.methodType();
            v121 = v74.findStatic();
            v94 = new Class[4];
            v94[0] = Object.class;
            v97 = env;
            NativeSupport.raw(a1, v94, 1, Object.class);
            v94[2] = Long.TYPE;
            v94[3] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v74;
            v108[1] = "J";
            v108[2] = v106;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 54162, v112);
        }
        v24 = new Object[4];
        v24[0] = v21;
        v24[1] = arg0;
        v30 = Long.valueOf();
        v24[2] = v30;
        v31 = Long.valueOf();
        v24[3] = v31;
        v35 = InternalUtil.invokeSpread();
        v35.booleanValue();
    }

    // native EA: 0x46ef383c95c0  ((La/W5;JLa/SI;)Z)
    // lift confidence: medium
    private static boolean lambda$within$0(W5 arg0, long arg1, SI arg2) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v30;
            long v31;
            long v35;
            long v38;
            long v41;
            long v49;
            long v53;
            long v56;
            long v64;
            long v66;
            long v72;
            long v74;
            long v76;
            long v79;
            long v84;
            long v94;
            long v97;
            long v106;
            long v108;
            long v112;
            long v119;
            long v121;

        if (((int)(NativeSupport.raw(54163, v119))) == 0) {
            v38 = Object.lookup();
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            v38.findStatic();
            return false;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, Object.class);
            v53[1] = Long.TYPE;
            v53[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "J";
            v66[2] = v64;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 54163, v72);
        }
        v11 = new Object[3];
        v11[0] = arg2;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(54164, v119))) == 0) {
            v74 = Object.lookup();
            return false;
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v84 = MethodType.methodType();
            v121 = v74.findStatic();
            v94 = new Class[4];
            v94[0] = Object.class;
            v97 = env;
            NativeSupport.raw(a1, v94, 1, Object.class);
            v94[2] = Long.TYPE;
            v94[3] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v74;
            v108[1] = "J";
            v108[2] = v106;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 54164, v112);
        }
        v24 = new Object[4];
        v24[0] = arg0;
        v24[1] = v21;
        v30 = Long.valueOf();
        v24[2] = v30;
        v31 = Long.valueOf();
        v24[3] = v31;
        v35 = InternalUtil.invokeSpread();
        v35.booleanValue();
    }

    // native EA: 0x46ef383ca810  ((La/SI;La/SI;)I)
    // lift confidence: medium
    private static int lambda$new$1(SI arg0, SI arg1) {
        return 0;
    }

    // native EA: 0x46ef383ca820  ((La/SI;)Z)
    // lift confidence: medium
    private static boolean lambda$new$0(SI arg0) {
        return true;
    }

    public static void B(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] G() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef383ca830  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef383ca840  ((JJ)I)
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
        if (eC.class == 0) {
            // goto LABEL_138;
        }
        if (eC.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (eC.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= eC.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (eC.f[0] != 0) {
            // goto LABEL_7;
        }
        if (eC.class == 0) {
            // goto LABEL_138;
        }
        if (eC.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (eC.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= eC.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((eC.e[0] != 0) && ((eC.e[0] instanceof String) != 0)) {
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
                    v62 = ((-49) + ((v5 >> 35) & 0x7F)) + ((((-49) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = eC.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (eC.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = eC.e[0].toCharArray();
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
                        if (eC.class == 0) {
                            break;
                        }
                        if (eC.f == 0) {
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
                        if (eC.f == 0) {
                            // goto LABEL_135;
                        }
                        eC.f[(int)v6] = v50;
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

    // native EA: 0x46ef383cb700  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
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
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v68;
            long v70;
            long v71;
            long v73;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v83;
            long v85;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v109;
            long v111;
            long v113;
            long v115;
            long v124;
            long v126;
            long v128;
            long v130;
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
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            Object[] v433 = new Object[3];
            Object[] v436 = new Object[3];
            Object[] v439 = new Object[4];
            Object[] v442 = new Object[3];
            Object[] v444 = new Object[3];
            Object[] v446 = new Object[4];
            Object[] v448 = new Object[4];
            Object[] v450 = new Object[5];
            Object[] v453 = new Object[5];
            Object[] v456 = new Object[4];
            Object[] v458 = new Object[5];
            Object[] v460 = new Object[8];
            Object[] v463 = new Object[8];
            Object[] v466 = new Object[8];
            Object[] v469 = new Object[8];
            Object[] v472 = new Object[8];
            Object[] v475 = new Object[8];
            Object[] v478 = new Object[8];
            Object[] v481 = new Object[8];
            Object[] v484 = new Object[4];
            Object[] v485 = new Object[4];
            Object[] v486 = new Object[6];
            Object[] v487 = new Object[6];
            Object[] v488 = new Object[6];
            Object[] v489 = new Object[6];
            Object[] v490 = new Object[6];
            Object[] v491 = new Object[6];
            Object[] v492 = new Object[6];
            Object[] v493 = new Object[6];
            Object[] v494 = new Object[6];
            Object[] v495 = new Object[6];
            Object[] v496 = new Object[6];
            Object[] v497 = new Object[6];
            Object[] v498 = new Object[6];
            Object[] v499 = new Object[6];
            Object[] v500 = new Object[6];
            Object[] v501 = new Object[8];
            Object[] v502 = new Object[11];
            Object[] v504 = new Object[11];
            Object[] v506 = new Object[14];

        if (((int)(NativeSupport.raw(54169, v346))) != 0) {
            if (eC.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x71002D00410041);
            v346 = v31.intern();
            v33 = NewGlobalRef(v346);
            v346 = sub_46EF4360ED20(env, 54169, v33);
            if (eC.e != 0) {
                // label LABEL_7:
                eC.e[0] = v346;
                if (((int)(NativeSupport.raw(54170, v345))) != 0) {
                } else {
                    __rdtsc();
                    v35 = NativeSupport.newString(&0x75002C004D0067);
                    v345 = v35.intern();
                    v37 = NewGlobalRef(v345);
                    v345 = sub_46EF4360ED20(env, 54170, v37);
                }
                eC.e[1] = v345;
                if (((int)(NativeSupport.raw(54172, v344))) != 0) {
                } else {
                    __rdtsc();
                    v38 = NativeSupport.newString(&0x39002000110056);
                    v344 = v38.intern();
                    v40 = NewGlobalRef(v344);
                    v344 = sub_46EF4360ED20(env, 54172, v40);
                }
                eC.e[2] = v344;
                if (((int)(NativeSupport.raw(54173, v343))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&0x5003400050001);
                    v343 = v41.intern();
                    v43 = NewGlobalRef(v343);
                    v343 = sub_46EF4360ED20(env, 54173, v43);
                }
                eC.e[3] = v343;
                if (((int)(NativeSupport.raw(54174, v342))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v44 = NativeSupport.newString(&0xE003000010065);
                    v342 = v44.intern();
                    v46 = NewGlobalRef(v342);
                    v342 = sub_46EF4360ED20(env, 54174, v46);
                }
                eC.e[4] = v342;
                if (((int)(NativeSupport.raw(54175, v341))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v341 = v47.intern();
                    v49 = NewGlobalRef(v341);
                    v341 = sub_46EF4360ED20(env, 54175, v49);
                }
                eC.e[5] = v341;
                if (((int)(NativeSupport.raw(54176, v340))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v340 = v50.intern();
                    v52 = NewGlobalRef(v340);
                    v340 = sub_46EF4360ED20(env, 54176, v52);
                }
                eC.e[6] = v340;
                if (((int)(NativeSupport.raw(54178, v339))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x39001D0001004B);
                    v339 = v53.intern();
                    v55 = NewGlobalRef(v339);
                    v339 = sub_46EF4360ED20(env, 54178, v55);
                }
                eC.e[7] = v339;
                if (((int)(NativeSupport.raw(54179, v338))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v338 = v56.intern();
                    v58 = NewGlobalRef(v338);
                    v338 = sub_46EF4360ED20(env, 54179, v58);
                }
                eC.e[8] = v338;
                if (((int)(NativeSupport.raw(54181, v337))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v337 = v59.intern();
                    v61 = NewGlobalRef(v337);
                    v337 = sub_46EF4360ED20(env, 54181, v61);
                }
                eC.e[9] = v337;
                if (((int)(NativeSupport.raw(54182, v336))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0xB0071007E0021);
                    v336 = v62.intern();
                    v64 = NewGlobalRef(v336);
                    v336 = sub_46EF4360ED20(env, 54182, v64);
                }
                eC.e[10] = v336;
                if (((int)(NativeSupport.raw(54183, v335))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x3E001800380002);
                    v335 = v65.intern();
                    v67 = NewGlobalRef(v335);
                    v335 = sub_46EF4360ED20(env, 54183, v67);
                }
                eC.e[11] = v335;
                if (((int)(NativeSupport.raw(54185, v334))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(&0x30002800060065);
                    v334 = v68.intern();
                    v70 = NewGlobalRef(v334);
                    v334 = sub_46EF4360ED20(env, 54185, v70);
                }
                eC.e[12] = v334;
                eC.e[13] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(54186, v333))) != 0) {
                    if (eC.f != 0) {
                        // label LABEL_53:
                        eC.f[13] = v333;
                        if (((int)(NativeSupport.raw(54187, v332))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x53004000280001);
                            v332 = v74.intern();
                            v76 = NewGlobalRef(v332);
                            v332 = sub_46EF4360ED20(env, 54187, v76);
                        }
                        eC.e[14] = v332;
                        if (((int)(NativeSupport.raw(54188, v331))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0x74003700220032);
                            v331 = v77.intern();
                            v79 = NewGlobalRef(v331);
                            v331 = sub_46EF4360ED20(env, 54188, v79);
                        }
                        eC.e[15] = v331;
                        if (((int)(NativeSupport.raw(54189, v330))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&4849741);
                            v330 = v80.intern();
                            v82 = NewGlobalRef(v330);
                            v330 = sub_46EF4360ED20(env, 54189, v82);
                        }
                        eC.e[16] = v330;
                        if (((int)(NativeSupport.raw(54190, v329))) != 0) {
                        } else {
                            __rdtsc();
                            v83 = NativeSupport.newString(&0xF004B00540037);
                            v329 = v83.intern();
                            v85 = NewGlobalRef(v329);
                            v329 = sub_46EF4360ED20(env, 54190, v85);
                        }
                        eC.e[17] = v329;
                        if (((int)(NativeSupport.raw(54191, v328))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(stack);
                            v328 = v86.intern();
                            v88 = NewGlobalRef(v328);
                            v328 = sub_46EF4360ED20(env, 54191, v88);
                        }
                        eC.e[18] = v328;
                        if (((int)(NativeSupport.raw(54193, v327))) != 0) {
                        } else {
                            __rdtsc();
                            v90 = NativeSupport.newString(&0x2B0038005F0074);
                            v327 = v90.intern();
                            v92 = NewGlobalRef(v327);
                            v327 = sub_46EF4360ED20(env, 54193, v92);
                        }
                        eC.e[19] = v327;
                        if (((int)(NativeSupport.raw(54194, v326))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v94 = NativeSupport.newString(&0x5400180070000C);
                            v326 = v94.intern();
                            v96 = NewGlobalRef(v326);
                            v326 = sub_46EF4360ED20(env, 54194, v96);
                        }
                        eC.e[20] = v326;
                        if (((int)(NativeSupport.raw(54195, v325))) != 0) {
                        } else {
                            __rdtsc();
                            v98 = NativeSupport.newString(&7340119);
                            v325 = v98.intern();
                            v100 = NewGlobalRef(v325);
                            v325 = sub_46EF4360ED20(env, 54195, v100);
                        }
                        eC.e[21] = v325;
                        eC.e[22] = Void.TYPE;
                        if (((int)(NativeSupport.raw(54196, v324))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v109 = NativeSupport.newString(stack);
                            v324 = v109.intern();
                            v111 = NewGlobalRef(v324);
                            v324 = sub_46EF4360ED20(env, 54196, v111);
                        }
                        if (eC.f != 0) {
                            eC.f[22] = v324;
                            if (((int)(NativeSupport.raw(54197, v323))) != 0) {
                            } else {
                                __rdtsc();
                                v113 = NativeSupport.newString(&0x3E005300380074);
                                v323 = v113.intern();
                                v115 = NewGlobalRef(v323);
                                v323 = sub_46EF4360ED20(env, 54197, v115);
                            }
                            eC.e[23] = v323;
                            eC.e[24] = Float.TYPE;
                            if (((int)(NativeSupport.raw(54199, v322))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v124 = NativeSupport.newString(stack);
                                v322 = v124.intern();
                                v126 = NewGlobalRef(v322);
                                v322 = sub_46EF4360ED20(env, 54199, v126);
                            }
                            if (eC.f != 0) {
                                eC.f[24] = v322;
                                if (((int)(NativeSupport.raw(54200, v321))) != 0) {
                                } else {
                                    __rdtsc();
                                    v128 = NativeSupport.newString(&0x1D00500036001C);
                                    v321 = v128.intern();
                                    v130 = NewGlobalRef(v321);
                                    v321 = sub_46EF4360ED20(env, 54200, v130);
                                }
                                eC.e[25] = v321;
                                eC.e[26] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(54201, v320))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v139 = NativeSupport.newString(stack);
                                    v320 = v139.intern();
                                    v141 = NewGlobalRef(v320);
                                    v320 = sub_46EF4360ED20(env, 54201, v141);
                                }
                                if (eC.f != 0) {
                                    eC.f[26] = v320;
                                    if (((int)(NativeSupport.raw(54203, v319))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v143 = NativeSupport.newString(&0x49001300360049);
                                        v319 = v143.intern();
                                        v145 = NewGlobalRef(v319);
                                        v319 = sub_46EF4360ED20(env, 54203, v145);
                                    }
                                    eC.e[27] = v319;
                                    if (((int)(NativeSupport.raw(54204, v318))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v147 = NativeSupport.newString(stack);
                                        v318 = v147.intern();
                                        v149 = NewGlobalRef(v318);
                                        v318 = sub_46EF4360ED20(env, 54204, v149);
                                    }
                                    eC.e[28] = v318;
                                    if (((int)(NativeSupport.raw(54205, v317))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v151 = NativeSupport.newString(stack);
                                        v317 = v151.intern();
                                        v153 = NewGlobalRef(v317);
                                        v317 = sub_46EF4360ED20(env, 54205, v153);
                                    }
                                    eC.e[29] = v317;
                                    if (((int)(NativeSupport.raw(54207, v316))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v155 = NativeSupport.newString(&5832724);
                                        v316 = v155.intern();
                                        v157 = NewGlobalRef(v316);
                                        v316 = sub_46EF4360ED20(env, 54207, v157);
                                    }
                                    eC.e[30] = v316;
                                    eC.e[31] = Double.TYPE;
                                    if (((int)(NativeSupport.raw(54208, v315))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v166 = NativeSupport.newString(stack);
                                        v315 = v166.intern();
                                        v168 = NewGlobalRef(v315);
                                        v315 = sub_46EF4360ED20(env, 54208, v168);
                                    }
                                    if (eC.f != 0) {
                                        eC.f[31] = v315;
                                        if (((int)(NativeSupport.raw(54209, v314))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v170 = NativeSupport.newString(&0x15006C00300067);
                                            v314 = v170.intern();
                                            v172 = NewGlobalRef(v314);
                                            v314 = sub_46EF4360ED20(env, 54209, v172);
                                        }
                                        eC.e[32] = v314;
                                        if (((int)(NativeSupport.raw(54210, v313))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v174 = NativeSupport.newString(stack);
                                            v313 = v174.intern();
                                            v176 = NewGlobalRef(v313);
                                            v313 = sub_46EF4360ED20(env, 54210, v176);
                                        }
                                        eC.e[33] = v313;
                                        if (((int)(NativeSupport.raw(54211, v312))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v178 = NativeSupport.newString(stack);
                                            v312 = v178.intern();
                                            v180 = NewGlobalRef(v312);
                                            v312 = sub_46EF4360ED20(env, 54211, v180);
                                        }
                                        eC.e[34] = v312;
                                        if (((int)(NativeSupport.raw(54212, v311))) != 0) {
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
                                            v182 = NativeSupport.newString(stack);
                                            v311 = v182.intern();
                                            v184 = NewGlobalRef(v311);
                                            v311 = sub_46EF4360ED20(env, 54212, v184);
                                        }
                                        eC.e[35] = v311;
                                        if (((int)(NativeSupport.raw(54213, v310))) != 0) {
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
                                            v186 = NativeSupport.newString(stack);
                                            v310 = v186.intern();
                                            v188 = NewGlobalRef(v310);
                                            v310 = sub_46EF4360ED20(env, 54213, v188);
                                        }
                                        eC.e[36] = v310;
                                        if (((int)(NativeSupport.raw(54214, v309))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v190 = NativeSupport.newString(stack);
                                            v309 = v190.intern();
                                            v192 = NewGlobalRef(v309);
                                            v309 = sub_46EF4360ED20(env, 54214, v192);
                                        }
                                        eC.e[37] = v309;
                                        if (((int)(NativeSupport.raw(54215, v308))) != 0) {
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
                                            v194 = NativeSupport.newString(stack);
                                            v308 = v194.intern();
                                            v196 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 54215, v196);
                                        }
                                        eC.e[38] = v308;
                                        if (((int)(NativeSupport.raw(54216, v307))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v198 = NativeSupport.newString(stack);
                                            v307 = v198.intern();
                                            v200 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 54216, v200);
                                        }
                                        eC.e[39] = v307;
                                        if (((int)(NativeSupport.raw(54217, v306))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v202 = NativeSupport.newString(stack);
                                            v306 = v202.intern();
                                            v204 = NewGlobalRef(v306);
                                            v306 = sub_46EF4360ED20(env, 54217, v204);
                                        }
                                        eC.e[40] = v306;
                                        if (((int)(NativeSupport.raw(54218, v305))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v206 = NativeSupport.newString(stack);
                                            v305 = v206.intern();
                                            v208 = NewGlobalRef(v305);
                                            v305 = sub_46EF4360ED20(env, 54218, v208);
                                        }
                                        eC.e[41] = v305;
                                        if (((int)(NativeSupport.raw(54220, v304))) != 0) {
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
                                            v210 = NativeSupport.newString(stack);
                                            v304 = v210.intern();
                                            v212 = NewGlobalRef(v304);
                                            v304 = sub_46EF4360ED20(env, 54220, v212);
                                        }
                                        eC.e[42] = v304;
                                        if (((int)(NativeSupport.raw(54221, v303))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v214 = NativeSupport.newString(stack);
                                            v303 = v214.intern();
                                            v216 = NewGlobalRef(v303);
                                            v303 = sub_46EF4360ED20(env, 54221, v216);
                                        }
                                        eC.e[43] = v303;
                                        if (((int)(NativeSupport.raw(54222, v302))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v218 = NativeSupport.newString(stack);
                                            v302 = v218.intern();
                                            v220 = NewGlobalRef(v302);
                                            v302 = sub_46EF4360ED20(env, 54222, v220);
                                        }
                                        eC.e[44] = v302;
                                        if (((int)(NativeSupport.raw(54223, v301))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v222 = NativeSupport.newString(stack);
                                            v301 = v222.intern();
                                            v224 = NewGlobalRef(v301);
                                            v301 = sub_46EF4360ED20(env, 54223, v224);
                                        }
                                        eC.e[45] = v301;
                                        if (((int)(NativeSupport.raw(54224, v300))) != 0) {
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
                                            v226 = NativeSupport.newString(stack);
                                            v300 = v226.intern();
                                            v228 = NewGlobalRef(v300);
                                            v300 = sub_46EF4360ED20(env, 54224, v228);
                                        }
                                        eC.e[46] = v300;
                                        if (((int)(NativeSupport.raw(54225, v299))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v230 = NativeSupport.newString(stack);
                                            v299 = v230.intern();
                                            v232 = NewGlobalRef(v299);
                                            v299 = sub_46EF4360ED20(env, 54225, v232);
                                        }
                                        eC.e[47] = v299;
                                        if (((int)(NativeSupport.raw(54226, v298))) != 0) {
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
                                            v234 = NativeSupport.newString(stack);
                                            v298 = v234.intern();
                                            v236 = NewGlobalRef(v298);
                                            v298 = sub_46EF4360ED20(env, 54226, v236);
                                        }
                                        eC.e[48] = v298;
                                        if (((int)(NativeSupport.raw(54227, v297))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v238 = NativeSupport.newString(stack);
                                            v297 = v238.intern();
                                            v240 = NewGlobalRef(v297);
                                            v297 = sub_46EF4360ED20(env, 54227, v240);
                                        }
                                        eC.e[49] = v297;
                                        if (((int)(NativeSupport.raw(54228, v296))) != 0) {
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
                                            v242 = NativeSupport.newString(stack);
                                            v296 = v242.intern();
                                            v244 = NewGlobalRef(v296);
                                            v296 = sub_46EF4360ED20(env, 54228, v244);
                                        }
                                        eC.e[50] = v296;
                                        if (((int)(NativeSupport.raw(54229, v295))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v246 = NativeSupport.newString(stack);
                                            v295 = v246.intern();
                                            v248 = NewGlobalRef(v295);
                                            v295 = sub_46EF4360ED20(env, 54229, v248);
                                        }
                                        eC.e[51] = v295;
                                        if (((int)(NativeSupport.raw(54230, v294))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v250 = NativeSupport.newString(stack);
                                            v294 = v250.intern();
                                            v252 = NewGlobalRef(v294);
                                            v294 = sub_46EF4360ED20(env, 54230, v252);
                                        }
                                        eC.e[52] = v294;
                                        if (((int)(NativeSupport.raw(54231, v293))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v254 = NativeSupport.newString(stack);
                                            v293 = v254.intern();
                                            v256 = NewGlobalRef(v293);
                                            v293 = sub_46EF4360ED20(env, 54231, v256);
                                        }
                                        eC.e[53] = v293;
                                        if (((int)(NativeSupport.raw(54232, v292))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v258 = NativeSupport.newString(stack);
                                            v292 = v258.intern();
                                            v260 = NewGlobalRef(v292);
                                            v292 = sub_46EF4360ED20(env, 54232, v260);
                                        }
                                        eC.e[54] = v292;
                                        if (((int)(NativeSupport.raw(54233, v291))) != 0) {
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
                                            v262 = NativeSupport.newString(stack);
                                            v291 = v262.intern();
                                            v264 = NewGlobalRef(v291);
                                            v291 = sub_46EF4360ED20(env, 54233, v264);
                                        }
                                        eC.e[55] = v291;
                                        if (((int)(NativeSupport.raw(54234, v290))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v266 = NativeSupport.newString(stack);
                                            v290 = v266.intern();
                                            v268 = NewGlobalRef(v290);
                                            v290 = sub_46EF4360ED20(env, 54234, v268);
                                        }
                                        eC.e[56] = v290;
                                        if (((int)(NativeSupport.raw(54235, v289))) != 0) {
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
                                            v270 = NativeSupport.newString(stack);
                                            v289 = v270.intern();
                                            v272 = NewGlobalRef(v289);
                                            v289 = sub_46EF4360ED20(env, 54235, v272);
                                        }
                                        eC.e[57] = v289;
                                        if (((int)(NativeSupport.raw(54236, v288))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v274 = NativeSupport.newString(stack);
                                            v288 = v274.intern();
                                            v276 = NewGlobalRef(v288);
                                            v288 = sub_46EF4360ED20(env, 54236, v276);
                                        }
                                        eC.e[58] = v288;
                                        if (((int)(NativeSupport.raw(54237, v287))) != 0) {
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
                                            v278 = NativeSupport.newString(stack);
                                            v287 = v278.intern();
                                            v280 = NewGlobalRef(v287);
                                            v287 = sub_46EF4360ED20(env, 54237, v280);
                                        }
                                        eC.e[59] = v287;
                                        if (((int)(NativeSupport.raw(54238, v286))) != 0) {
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
                                            v282 = NativeSupport.newString(stack);
                                            v286 = v282.intern();
                                            v284 = NewGlobalRef(v286);
                                            v286 = sub_46EF4360ED20(env, 54238, v284);
                                        }
                                        eC.e[60] = v286;
                                        return;
                                    }
        }
        }
        }
                        // label LABEL_277:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v333 = v71.intern();
                    v73 = NewGlobalRef(v333);
                    v333 = sub_46EF4360ED20(env, 54186, v73);
                    if (eC.f != 0) {
                        // goto LABEL_53;
                    }
                }
                // goto LABEL_277;
            }
        }
        // goto LABEL_277;
    }

    // native EA: 0x46ef383d1de0  ((JJ)Ljava/lang/Class;)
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

        v53 = eC.a(arg0);
        v54 = v53;
        if (eC.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= eC.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((eC.e[0] == 0) || (v15 = eC.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((eC.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (eC.class == 0) {
            // goto LABEL_41;
        }
        if (eC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (eC.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, eC.class, eC.f);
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
        if (eC.class == 0) {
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
        if (eC.class == 0) {
            // goto LABEL_41;
        }
        if (eC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, eC.class, eC.e);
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

    // native EA: 0x46ef383d25c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef383d2a40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (eC.class == 0) {
            // goto LABEL_4;
        }
        if (eC.a == 0) {
            // goto LABEL_4;
        }
        v30 = eC.a(arg0);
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
                if (eC.class == 0) {
                    // goto LABEL_4;
                }
                if (eC.b == 0) {
                    // goto LABEL_4;
                }
                v30 = eC.b(v30);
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

    // native EA: 0x46ef383d2e20  ((JJ)Ljava/lang/reflect/Field;)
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

        if (eC.class == 0) {
            // goto LABEL_4;
        }
        if (eC.a == 0) {
            // goto LABEL_4;
        }
        v150 = eC.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eC.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (eC.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= eC.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (eC.e[0] != 0) {
            v16 = eC.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (eC.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (eC.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < eC.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (eC.f[0] != 0) {
                        v150 = eC.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (eC.f[0] != 0) {
                            v150 = eC.f[0].substring(v151);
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
                            if (eC.class == 0) {
                                // goto LABEL_4;
                            }
                            if (eC.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = eC.b(v150);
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
                            if (eC.f[0] != 0) {
                                v150 = eC.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (eC.f[0] != 0) {
                                    v150 = eC.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (eC.f[0] != 0) {
                                        v150 = eC.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = eC.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (eC.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = eC.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (eC.e == 0) {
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
                                                if (eC.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                eC.e[(int)v151] = v124;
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
                                                        if (eC.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (eC.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = eC.b(v150);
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
                                            if (eC.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = eC.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(54242, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 54242, v94);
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
                                                if (((int)(NativeSupport.raw(54243, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 54243, v148);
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
                                            if (eC.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = eC.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = eC.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (eC.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (eC.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = eC.b(&0x84F42DA4FACF3);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = eC.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (eC.class == 0) {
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
        v108 = eC.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (eC.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = eC.e[0].getKey();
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

    // native EA: 0x46ef383d4e30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef383d55b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (eC.class == 0) {
            // goto LABEL_4;
        }
        if (eC.a == 0) {
            // goto LABEL_4;
        }
        v37 = eC.a(arg0);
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
                if (eC.class == 0) {
                    // goto LABEL_4;
                }
                if (eC.b == 0) {
                    // goto LABEL_4;
                }
                v37 = eC.b(v37);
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

    // native EA: 0x46ef383d5a10  ((JJ)Ljava/lang/reflect/Method;)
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

        if (eC.class == 0) {
            // goto LABEL_4;
        }
        if (eC.a == 0) {
            // goto LABEL_4;
        }
        v315 = eC.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eC.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (eC.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= eC.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((eC.e[0] == 0) || (v16 = eC.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = eC.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (eC.e[0] != 0) {
                v315 = eC.e[0].getKey();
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
        if (eC.class == 0) {
            // goto LABEL_4;
        }
        if (eC.b == 0) {
            // goto LABEL_4;
        }
        v315 = eC.b(v315);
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
                if (eC.class == 0) {
                    // goto LABEL_4;
                }
                if (eC.b == 0) {
                    // goto LABEL_4;
                }
                v315 = eC.b(v315);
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
        if (eC.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (eC.a == 0) {
                // goto LABEL_4;
            }
            v315 = eC.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(54244, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 54244, v105);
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
                v315 = eC.b(&0x84F42DA4FACF3);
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
                            if (eC.class == 0) {
                                // goto LABEL_4;
                            }
                            if (eC.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = eC.b(v315);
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
                        if (eC.e == 0) {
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
                        if (eC.e == 0) {
                            // goto LABEL_289;
                        }
                        eC.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(54245, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 54245, v172);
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
                        if (((int)(NativeSupport.raw(54246, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 54246, v197);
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
                        if (eC.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = eC.e[0].getName();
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
                        if (eC.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = eC.e[0].getName();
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
                                if (((int)(NativeSupport.raw(54247, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 54247, v223);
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
                        if (eC.class == 0) {
                            // goto LABEL_4;
                        }
                        if (eC.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = eC.b(&0x84F42DA4FACF3);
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
            if (eC.class == 0) {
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

    // native EA: 0x46ef383d8f30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 211) {
            if ((((int)v138) != 66) && (((int)v138) != 113)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 242) || (((int)v138) == 212)) {
            // label LABEL_11:
            if (eC.class == 0) {
                // goto LABEL_22;
            }
            if (eC.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (eC.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, eC.class, eC.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (eC.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, eC.class, eC.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (eC.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, eC.class, eC.a, arg4);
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
                        case 242:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 212:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 113:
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
        if (eC.class == 0) {
            // goto LABEL_22;
        }
        if (eC.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, eC.class, eC.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (eC.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, eC.class, eC.e);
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
        if (eC.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, eC.class, eC.a, arg4);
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
                                if (v138 == 75) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 74) {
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
        if (((int)(NativeSupport.raw(54248, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 54248, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(54250, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 54250, v110);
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
        if (((int)(NativeSupport.raw(54252, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 54252, v113);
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

    // native EA: 0x46ef383dad80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = eC.a(arg0);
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

    // native EA: 0x46ef383db430  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (eC.class == 0) {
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
        if (eC.class == 0) {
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
        if (((int)(NativeSupport.raw(54249, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 54249, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(54251, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 54251, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(54253, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 54253, v79);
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
            super.<init>(v86, eC.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef383dc5e0  (()V)
    // lift confidence: low
    private static void _ae63fcb943613b1f64e476542c39eb5f() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v50;
            long v51;
            long v55;
            long v57;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v107;
            long v115;
            long v118;
            long v127;
            long v129;
            long v135;
            long v136;
            long v138;
            long v139;
            long v141;
            int v143;
            long v153;
            long v159;
            long v167;
            long v170;
            long v173;
            long v176;
            long v182;
            int v183;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v212;
            byte v220;
            byte v221;
            byte v222;
            long v225;
            long v227;
            long v228;
            long v229;
            long v236;
            int v237;
            Object[] v239 = new Object[4];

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
            // goto LABEL_197;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ml == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eC.class == 0) {
            // goto LABEL_4;
        }
        if (eC.b == 0) {
            // goto LABEL_4;
        }
        eC.b = odd.Ml(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = eC.b ^ 0x5BB0CAB4D659;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (eC.e == 0) {
            // goto LABEL_4;
        }
        eC.e = new Object[(int)61];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (eC.f == 0) {
            // goto LABEL_4;
        }
        eC.f = new String[(int)61];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eC.a == 0) {
            // goto LABEL_4;
        }
        eC.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(54254, v225))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v65 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v67 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v67[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v67[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v67[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v229 = v65.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v79 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v88 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "K";
            v90[2] = v88;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v225 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v225 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v96 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 54254, v96);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 == 0) {
            // goto LABEL_50;
        }
        if (((int)(NativeSupport.raw(54255, v225))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v98 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v100 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v100[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v100[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v100[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v107 = MethodType.methodType();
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
            v98.findStatic();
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
            v115 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v118 = env;
            NativeSupport.raw(a1, v115, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v115[1] = Long.TYPE;
            v115[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v129 = new Object[3];
            v129[0] = v98;
            v129[1] = "K";
            v129[2] = v127;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v225 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v225 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v135 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 54255, v135);
        }
        v36 = new Object[3];
        v36[0] = new int[2];
        v41 = Long.valueOf();
        v36[1] = v41;
        v42 = Long.valueOf();
        v36[2] = v42;
        InternalUtil.invokeSpread();
        // label LABEL_50:
        if (((int)(NativeSupport.raw(54256, v228))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v228 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v138 = NewGlobalRef(v228);
            v46 = sub_46EF4360ED20(a1, 54256, v138);
        }
        v50 = Cipher.getInstance(v46);
        if (((int)(NativeSupport.raw(54257, v227))) != 0) {
        } else {
            __rdtsc();
            v139 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v227 = v139.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v141 = NewGlobalRef(v227);
            v51 = sub_46EF4360ED20(a1, 54257, v141);
        }
        v55 = new byte[8];
        if (v55 != 0) {
            v57 = HIBYTE(eC.b);
            v212 = (int)(((int)(v57 >>> 32)) >>> 32);
            v212 = (byte)v57;
            if ((((int)0) >= v55.length) || (((int)0) < 0)) {
                // label LABEL_200:
                // label LABEL_198:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v55, (int)0, 1, v212);
            while (1) {
                v212 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v55 == 0) {
                    break;
                }
                if ((((int)1) >= v55.length) || (((int)1) < 0)) {
                    // goto LABEL_200;
                }
                NativeSupport.setByteArrayRegion(v55, (int)1, 1, v212);
                if (0 >= 0xFF) {
                    v236 = Cipher.getInstance(v46);
                    v237 = SecretKeyFactory.getInstance(v51);
                    SecretKeyFactory.getInstance(v51) = v237;
                } else {
                    v143 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v55 == 0) {
                        break;
                    }
                    super.<init>(v55);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v51)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v153 = new IvParameterSpec();
                    if (v153 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v153 == 0) {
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
                    if (v236 == 0) {
                        break;
                    }
                    v236.init(2, SecretKeyFactory.getInstance(v51).generateSecret(v55), v153);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v159 = new byte[8];
                    if (v159 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v159.length) {
                        // goto LABEL_200;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_200;
                    }
                    v222 = (int)(SHIBYTE(0xB275F0D7FFF0B315));
                    NativeSupport.setByteArrayRegion(v159, (int)0, 1, v222);
                    if (((int)1) >= v159.length) {
                        // goto LABEL_200;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_200;
                    }
                    v221 = (int)(SBYTE6(0xB275F0D7FFF0B315));
                    NativeSupport.setByteArrayRegion(v159, (int)1, 1, v221);
                    if (((int)2) >= v159.length) {
                        // goto LABEL_200;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_200;
                    }
                    v220 = (int)(SBYTE5(0xB275F0D7FFF0B315));
                    NativeSupport.setByteArrayRegion(v159, (int)2, 1, v220);
                    v167 = (int)(0xB275F0D7FFF0B315 >>> 32);
                    v167 = SBYTE4(0xB275F0D7FFF0B315);
                    if (((int)3) >= v159.length) {
                        // goto LABEL_200;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v159, (int)3, 1, v167);
                    v170 = 0xB275F0D7FFF0B315 >> 24;
                    v170 = SBYTE3(0xB275F0D7FFF0B315);
                    if (((int)4) >= v159.length) {
                        // goto LABEL_200;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v159, (int)4, 1, v170);
                    v173 = 0xB275F0D7FFF0B315 >> 16;
                    v173 = SBYTE2(0xB275F0D7FFF0B315);
                    if (((int)5) >= v159.length) {
                        // goto LABEL_200;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v159, (int)5, 1, v173);
                    v176 = 0xB275F0D7FFF0B315 >> 8;
                    v176 = SBYTE1(0xB275F0D7FFF0B315);
                    if (((int)6) >= v159.length) {
                        // goto LABEL_200;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v159, (int)6, 1, v176);
                    if ((((int)7) >= v159.length) || (((int)7) < 0)) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v159, (int)7, 1, &0xB275F0D7FFF0B315);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v50 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v182 = v50.doFinal(v159);
                    if ((v50.doFinal(v159)) == 0) {
                        break;
                    }
                    v183 = v50.doFinal(v159).length;
                    if ((((int)0) < v183) && (((int)0) >= 0)) {
                        v184 = GetPrimitiveArrayCritical(v182, 0);
                        ReleasePrimitiveArrayCritical(v182, v184, 2);
                        if ((((int)1) < v182.length) && (((int)1) >= 0)) {
                            v186 = GetPrimitiveArrayCritical(v182, 0);
                            ReleasePrimitiveArrayCritical(v182, v186, 2);
                            if ((((int)2) < v182.length) && (((int)2) >= 0)) {
                                v188 = GetPrimitiveArrayCritical(v182, 0);
                                ReleasePrimitiveArrayCritical(v182, v188, 2);
                                if ((((int)3) < v182.length) && (((int)3) >= 0)) {
                                    v190 = GetPrimitiveArrayCritical(v182, 0);
                                    ReleasePrimitiveArrayCritical(v182, v190, 2);
                                    if ((((int)4) < v182.length) && (((int)4) >= 0)) {
                                        v192 = GetPrimitiveArrayCritical(v182, 0);
                                        ReleasePrimitiveArrayCritical(v182, v192, 2);
                                        if ((((int)5) < v182.length) && (((int)5) >= 0)) {
                                            v194 = GetPrimitiveArrayCritical(v182, 0);
                                            ReleasePrimitiveArrayCritical(v182, v194, 2);
                                            if ((((int)6) < v182.length) && (((int)6) >= 0)) {
                                                v196 = GetPrimitiveArrayCritical(v182, 0);
                                                ReleasePrimitiveArrayCritical(v182, v196, 2);
                                                if ((((int)7) < v182.length) && (((int)7) >= 0)) {
                                                    v198 = GetPrimitiveArrayCritical(v182, 0);
                                                    ReleasePrimitiveArrayCritical(v182, v198, 2);
                                                    if ((v143 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    eC.d = 0xB275F0D7FFF0B315;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_200;
                }
            }
            // label LABEL_197:
            // goto LABEL_198;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
