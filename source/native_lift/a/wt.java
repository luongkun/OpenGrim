package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/wt
public class wt {

    private static int h; // I
    private static long V; // J
    private boolean C; // Z
    private int F; // I
    private long P; // J
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public wt() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4235f5c0  (()Z)
    // lift confidence: high
    public boolean p() {
            return (self.C != 0);
    }

    // native EA: 0x46ef4235f6c0  ((ZJ)V)
    // lift confidence: high
    public void P(boolean arg0, long arg1) {
            long v13;
            long v17;
            long v21;
            long v25;
            int v27;
            long v32;
            long v34;
            long v40;
            long v49;
            long v57;
            long v59;
            long v65;
            Object[] v71 = new Object[2];

        self.C = arg0;
        if (((int)(NativeSupport.raw(7415, stack))) == 0) {
            v32 = Object.lookup();
            return;
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v40 = MethodType.methodType();
            return;
            v32.findStatic();
            v49 = new Class[2];
            v49[0] = Integer.TYPE;
            v49[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v32;
            v59[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v59[2] = v57;
            v65 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v13 = new Object[2];
        v17 = Integer.valueOf();
        v13[0] = v17;
        v21 = Long.valueOf();
        v13[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        self.F = v27;
        self.P = arg1;
    }

    // native EA: 0x46ef42360380  ((IZ)V)
    // lift confidence: low
    public void x(int arg0, boolean arg1) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            int v25;
            int v26;
            long v30;
            long v36;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v62;
            long v64;
            long v70;
            long v71;
            long v75;
            long v76;
            long v80;
            long v82;
            long v89;
            long v94;
            long v97;
            long v105;
            long v107;
            long v113;
            long v121;
            long v122;

        if (((int)(NativeSupport.raw(7416, v121))) == 0) {
            v122 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v36 = MethodType.methodType();
            v122 = v122.findStatic();
            return;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v122;
            v51[1] = "\u00f2";
            v51[2] = v49;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 7416, v57);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (self == 0) {
            v24 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_54;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_53;
            }
        }
        if (wt.class == 0) {
            // label LABEL_53:
            v59 = NativeSupport.exceptionOccurred();
            // goto LABEL_55;
        }
        v24 = env;
        v25 = NativeSupport.raw(a1, self, self.C);
        v26 = v25 == 0 ? -1 : arg1 == 0 ? -1 : arg0;
        if (v22 != 0) {
        }
        self.F = v25;
        return;
        // goto LABEL_53;
        // label LABEL_54:
        v59 = NativeSupport.raw(a1);
        // label LABEL_55:
        v62 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_70;
        }
        if ((NativeSupport.raw(a1, v59, Pl.class)) == 0) {
            // label LABEL_70:
            v76 = env;
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(7417, v121))) == 0) {
            v80 = Object.lookup();
            return;
            v82 = new Class[3];
            v82[0] = MethodHandles.Lookup.class;
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v89 = MethodType.methodType();
            return;
            v80.findStatic();
            return;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v80;
            v107[1] = "\u00f2";
            v107[2] = v105;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 7417, v113);
        }
        v64 = new Object[3];
        v64[0] = v59;
        v70 = Long.valueOf();
        v64[1] = v70;
        v71 = Long.valueOf();
        v64[2] = v71;
        v75 = InternalUtil.invokeSpread();
        if (v75 != 0) {
            v76 = env;
            // label LABEL_71:
            NativeSupport.raw(a1, v75);
            return;
        }
    }

    // native EA: 0x46ef42361750  ((I)V)
    // lift confidence: low
    public void N(int arg0) {
            long v10;
            int v11;
            long v13;
            long v14;
            long v18;
            long v22;
            long v26;
            int v28;
            long v31;
            long v35;
            long v39;
            long v43;
            int v45;
            long v48;
            long v50;
            long v52;
            long v59;
            long v61;
            long v69;
            long v74;
            long v76;
            long v78;
            long v84;
            long v87;
            long v89;
            long v96;
            long v105;
            long v110;
            long v112;
            long v114;
            long v120;
            long v124;
            long v126;
            long v132;
            long v133;
            long v137;
            long v138;
            long v142;
            long v144;
            long v151;
            long v156;
            long v159;
            long v167;
            long v169;
            long v175;
            long v182;
            long v183;

        if (self == 0) {
            v10 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
        }
        if (wt.class == 0) {
            // goto LABEL_54;
        }
        v10 = env;
        if (self.F == 0) {
            // goto LABEL_119;
        }
        v11 = NativeSupport.raw(a1, self, self.F);
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (v11 != arg0) {
            return;
        }
        if (((int)(NativeSupport.raw(7419, v182))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_54;
            }
            if (lookup == 0) {
                // goto LABEL_54;
            }
            v50 = Object.lookup();
            // goto LABEL_54;
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_114;
            }
            v52 = NativeSupport.raw(a1, 3, Class.class, 0);
            v13 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v13 = env;
            if (String.class == 0) {
                // goto LABEL_114;
            }
            NativeSupport.raw(a1, v52, 1, String.class);
            v13 = env;
            if (MethodType.class == 0) {
                // goto LABEL_114;
            }
            NativeSupport.raw(a1, v52, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_54;
            }
            v59 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            // goto LABEL_54;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_54;
            }
            v61 = env;
            if (self.findStatic == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, "a");
            v50.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            if (Integer.class == 0) {
                // goto LABEL_54;
            }
            v10 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_119;
            }
            v183 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_114;
            }
            v69 = NativeSupport.raw(a1, 2, Class.class, 0);
            v69[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_54;
            }
            v10 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_119;
            }
            v74 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v69[1] = v74;
            if (MethodType.class == 0) {
                // goto LABEL_54;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            v13 = env;
            if (Object.class == 0) {
                // goto LABEL_114;
            }
            v78 = NativeSupport.raw(a1, 3, Object.class, 0, v69, v59);
            v78[0] = v50;
            v78[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v78[2] = v76;
            if (InternalUtil.class == 0) {
                // goto LABEL_54;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_54;
            }
            v182 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_54;
            }
            v182 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            v84 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 7419, v84);
        }
        v13 = env;
        if (Object.class == 0) {
            // goto LABEL_114;
        }
        v14 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_54;
        }
        if (Integer.class == 0) {
            // goto LABEL_54;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_54;
        }
        v18 = Integer.valueOf();
        v14[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (Long.class == 0) {
            // goto LABEL_54;
        }
        if (Long.class == 0) {
            // goto LABEL_54;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_54;
        }
        v22 = Long.valueOf();
        v14[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_54;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_54;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_54;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (Integer.class == 0) {
            // goto LABEL_54;
        }
        if (self.intValue == 0) {
            // goto LABEL_54;
        }
        v28 = v26.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (self == 0) {
            v10 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
        }
        if (wt.class == 0) {
            // goto LABEL_54;
        }
        if (self.C == 0) {
            // goto LABEL_54;
        }
        self.C = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (((int)(NativeSupport.raw(7420, v182))) != 0) {
            // goto LABEL_31;
        }
        if (Object.class == 0) {
            // goto LABEL_54;
        }
        if (lookup == 0) {
            // goto LABEL_54;
        }
        v87 = Object.lookup();
        // goto LABEL_54;
        v13 = env;
        if (Class.class == 0) {
            // goto LABEL_114;
        }
        v89 = NativeSupport.raw(a1, 3, Class.class, 0);
        v13 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
        v13 = env;
        if (String.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v89, 1, String.class);
        v13 = env;
        if (MethodType.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v89, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_54;
        }
        v96 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        // goto LABEL_54;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_54;
        }
        v61 = env;
        if (self.findStatic == 0) {
            // label LABEL_115:
            v48 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, "a");
        v87.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (Integer.class == 0) {
            // goto LABEL_54;
        }
        v10 = env;
        v183 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v13 = env;
        if (Class.class == 0) {
            // goto LABEL_114;
        }
        v105 = NativeSupport.raw(a1, 2, Class.class, 0);
        v105[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_54;
        }
        v10 = env;
        v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v105[1] = v110;
        if (MethodType.class == 0) {
            // goto LABEL_54;
        }
        v112 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        v13 = env;
        if (Object.class == 0) {
            // goto LABEL_114;
        }
        v114 = NativeSupport.raw(a1, 3, Object.class, 0, v105, v96);
        v114[0] = v87;
        v114[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
        v114[2] = v112;
        if (InternalUtil.class == 0) {
            // goto LABEL_54;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_54;
        }
        v182 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_54;
        }
        v182 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        v120 = NewGlobalRef(v182);
        v182 = sub_46EF4360ED20(a1, 7420, v120);
        // label LABEL_31:
        v13 = env;
        v31 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_54;
        }
        if (Integer.class == 0) {
            // goto LABEL_54;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_54;
        }
        v35 = Integer.valueOf();
        v31[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (Long.class == 0) {
            // goto LABEL_54;
        }
        if (Long.class == 0) {
            // goto LABEL_54;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_54;
        }
        v39 = Long.valueOf();
        v31[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_54;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_54;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_54;
        }
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (Integer.class == 0) {
            // goto LABEL_54;
        }
        if (self.intValue == 0) {
            // goto LABEL_54;
        }
        v45 = v43.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        // label LABEL_48:
        v13 = env;
        NativeSupport.raw(a1, self, self.F, v45);
        return;
        // goto LABEL_54;
        // goto LABEL_114;
        // label LABEL_54:
        v48 = NativeSupport.exceptionOccurred();
        // goto LABEL_120;
        v10 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        // goto LABEL_48;
        // goto LABEL_119;
        // label LABEL_114:
        v48 = NativeSupport.raw(a1);
        // goto LABEL_120;
        // label LABEL_119:
        v48 = NativeSupport.raw(a1);
        // label LABEL_120:
        v124 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        if ((NativeSupport.raw(a1, v48, Pl.class)) == 0) {
            // label LABEL_135:
            v138 = env;
            // goto LABEL_136;
        }
        if (((int)(NativeSupport.raw(7421, v182))) == 0) {
            v142 = Object.lookup();
            return;
            v144 = new Class[3];
            v144[0] = MethodHandles.Lookup.class;
            v144[1] = String.class;
            v144[2] = MethodType.class;
            v151 = MethodType.methodType();
            return;
            v142.findStatic();
            return;
            v156 = new Class[3];
            v159 = env;
            NativeSupport.raw(a1, v156, 0, Object.class);
            v156[1] = Long.TYPE;
            v156[2] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v142;
            v169[1] = "\u00f2";
            v169[2] = v167;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 7421, v175);
        }
        v126 = new Object[3];
        v126[0] = v48;
        v132 = Long.valueOf();
        v126[1] = v132;
        v133 = Long.valueOf();
        v126[2] = v133;
        v137 = InternalUtil.invokeSpread();
        if (v137 != 0) {
            v138 = env;
            // label LABEL_136:
            NativeSupport.raw(a1, v137);
            return;
        }
    }

    // native EA: 0x46ef42363730  ((ZJJ)V)
    // lift confidence: low
    public void D(boolean arg0, long arg1, long arg2) {
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v27;
            long v28;
            long v32;
            long v36;
            long v40;
            long v43;
            long v47;
            long v48;
            long v52;
            long v56;
            long v58;
            long v60;
            long v64;
            long v68;
            long v72;
            long v74;
            long v75;
            long v76;
            long v77;
            long v79;
            long v81;
            long v84;
            long v89;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v112;
            long v113;
            long v115;
            long v116;
            long v118;
            long v131;
            long v132;
            long v171;
            long v173;
            long v174;
            long v180;
            long v182;
            long v186;
            long v188;
            long v192;
            long v193;
            long v197;
            long v199;
            long v201;
            long v207;
            long v210;
            long v212;
            long v218;
            long v224;
            long v228;
            long v229;
            long v233;
            long v235;
            long v237;
            long v243;
            long v246;
            long v259;
            long v263;
            long v264;
            long v268;
            long v270;
            long v272;
            long v278;
            long v280;
            long v282;
            long v284;
            long v287;
            long v289;
            long v296;
            long v300;
            long v309;
            long v311;
            long v317;
            long v319;
            long v324;
            long v325;
            long v330;
            long v332;
            long v339;
            long v348;
            long v355;
            long v357;
            long v363;
            long v365;
            long v369;
            long v373;
            long v377;
            int v379;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v402;

        if (((int)(NativeSupport.raw(7422, v393))) == 0) {
            v79 = Object.lookup();
            return;
            v81 = new Class[3];
            v84 = env;
            NativeSupport.raw(a1, v81, 0, MethodHandles.Lookup.class);
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v89 = MethodType.methodType();
            v399 = v79.findStatic();
            return;
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v79;
            v104[1] = "\u00f2";
            v104[2] = v102;
            v393 = InternalUtil.invokeMethodHandle();
            v393 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v393);
            v393 = sub_46EF4360ED20(a1, 7422, v110);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (self == 0) {
            v25 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_107;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
        }
        if (wt.class == 0) {
            // label LABEL_108:
            v116 = NativeSupport.exceptionOccurred();
            // goto LABEL_109;
        }
        v25 = env;
        v398 = NativeSupport.raw(a1, self, self.P);
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (((int)(NativeSupport.raw(7424, v393))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_103;
            }
            if (lookup == 0) {
                // goto LABEL_103;
            }
            v171 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (CallSite.class == 0) {
                // goto LABEL_103;
            }
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v174 = NativeSupport.raw(a1, 3, Class.class, 0);
            v173 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
            v173 = env;
            if (String.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v174, 1, String.class);
            v173 = env;
            if (MethodType.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v174, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_103;
            }
            v180 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (wt.class == 0) {
                // goto LABEL_103;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_103;
            }
            v182 = env;
            if (self.findStatic == 0) {
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, aBxes);
            v394 = v171.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            v186 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_246;
            }
            v395 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v188 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_103;
            }
            v186 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_246;
            }
            v192 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v193 = env;
            NativeSupport.raw(a1, v188, 0, v192);
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            v186 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_246;
            }
            v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v188[1] = v197;
            if (MethodType.class == 0) {
                // goto LABEL_103;
            }
            v199 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            v173 = env;
            if (Object.class == 0) {
                // goto LABEL_244;
            }
            v201 = NativeSupport.raw(a1, 3, Object.class, 0, v188, v180);
            v201[0] = v171;
            v201[1] = "r";
            v201[2] = v199;
            if (InternalUtil.class == 0) {
                // goto LABEL_103;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_103;
            }
            v393 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_103;
            }
            v393 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            v207 = NewGlobalRef(v393);
            v393 = sub_46EF4360ED20(a1, 7424, v207);
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_181;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_108;
        }
        if (Integer.class == 0) {
            // goto LABEL_108;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_108;
        }
        v32 = Integer.valueOf();
        v28[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_108;
        }
        v36 = Long.valueOf();
        v28[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_108;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (self.longValue == 0) {
            // goto LABEL_108;
        }
        v399 = v40.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (((int)(NativeSupport.raw(7427, v393))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_103;
            }
            if (lookup == 0) {
                // goto LABEL_103;
            }
            v210 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (CallSite.class == 0) {
                // goto LABEL_103;
            }
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v212 = NativeSupport.raw(a1, 3, Class.class, 0);
            v173 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v212, 0, MethodHandles.Lookup.class);
            v173 = env;
            if (String.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v212, 1, String.class);
            v173 = env;
            if (MethodType.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v212, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_103;
            }
            v218 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (wt.class == 0) {
                // goto LABEL_103;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_103;
            }
            v182 = env;
            if (self.findStatic == 0) {
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, aBxes);
            v395 = v210.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            v186 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_246;
            }
            v396 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v224 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_103;
            }
            v186 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_246;
            }
            v228 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v229 = env;
            NativeSupport.raw(a1, v224, 0, v228);
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            v186 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_246;
            }
            v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v224[1] = v233;
            if (MethodType.class == 0) {
                // goto LABEL_103;
            }
            v235 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            v173 = env;
            if (Object.class == 0) {
                // goto LABEL_244;
            }
            v237 = NativeSupport.raw(a1, 3, Object.class, 0, v224, v218);
            v237[0] = v210;
            v237[1] = "r";
            v237[2] = v235;
            if (InternalUtil.class == 0) {
                // goto LABEL_103;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_103;
            }
            v393 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_103;
            }
            v393 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            v243 = NewGlobalRef(v393);
            v393 = sub_46EF4360ED20(a1, 7427, v243);
        }
        v27 = env;
        if (Object.class == 0) {
            // label LABEL_181:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        v43 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_108;
        }
        if (Integer.class == 0) {
            // goto LABEL_108;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_108;
        }
        v47 = Integer.valueOf();
        v48 = env;
        NativeSupport.raw(a1, v43, 0, v47);
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_108;
        }
        v395 = wt.a ^ 0x70F437B12B9BC806;
        v52 = Long.valueOf();
        v43[1] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_108;
        }
        v56 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (self.longValue == 0) {
            // goto LABEL_108;
        }
        v58 = v56.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v394 = NativeSupport.raw(a1, arg2, v58);
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (((int)(NativeSupport.raw(7429, v393))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_103;
            }
            if (lookup == 0) {
                // goto LABEL_103;
            }
            v396 = Object.lookup();
            // goto LABEL_103;
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v246 = NativeSupport.raw(a1, 3, Class.class, 0);
            v173 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v246, 0, MethodHandles.Lookup.class);
            v173 = env;
            if (String.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v246, 1, String.class);
            v173 = env;
            if (MethodType.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v246, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_103;
            }
            v397 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            // goto LABEL_103;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_103;
            }
            v182 = env;
            NativeSupport.raw(a1, aBxes);
            v397 = v396.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            v186 = env;
            v402 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v259 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_103;
            }
            v186 = env;
            v263 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v264 = env;
            NativeSupport.raw(a1, v259, 0, v263);
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            v186 = env;
            v268 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v259[1] = v268;
            if (MethodType.class == 0) {
                // goto LABEL_103;
            }
            v270 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            v173 = env;
            v272 = NativeSupport.raw(a1, 3, Object.class, 0, v259, v397);
            v272[0] = v396;
            v272[1] = "r";
            v272[2] = v270;
            if (InternalUtil.class == 0) {
                // goto LABEL_103;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_103;
            }
            v393 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_103;
            }
            v393 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            v278 = NewGlobalRef(v393);
            v393 = sub_46EF4360ED20(a1, 7429, v278);
            // goto LABEL_55;
            // label LABEL_244:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_104;
            // label LABEL_246:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_104;
            // label LABEL_245:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_104;
        }
        // label LABEL_55:
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_181;
        }
        v60 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_108;
        }
        if (Integer.class == 0) {
            // goto LABEL_108;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_108;
        }
        v64 = Integer.valueOf();
        v60[0] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_108;
        }
        v68 = Long.valueOf();
        v60[1] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_108;
        }
        v72 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_103:
            v112 = NativeSupport.exceptionOccurred();
            // label LABEL_104:
            v115 = env;
            if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                // goto LABEL_258;
            }
            // goto LABEL_111;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (self.longValue == 0) {
            // goto LABEL_108;
        }
        v74 = v72.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v75 = arg1 - v398;
        v76 = (v399 * v394) + v74;
        v77 = 1;
        if (v75 <= v76) {
            v77 = -((__int64)(v75 < v76));
        }
        if (v23 == 0) {
            if (((int)v77) <= 0) {
                return;
            }
            if (self == 0) {
                v280 = env;
                if (NullPointerException.class == 0) {
                    v284 = NativeSupport.raw(a1);
                    // goto LABEL_262;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
            }
            if (wt.class != 0) {
                v282 = env;
                NativeSupport.raw(a1, self, self.C, arg0);
                v77 = (int)arg0;
                // goto LABEL_309;
                // label LABEL_254:
                v113 = NativeSupport.exceptionOccurred();
                v115 = env;
                if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                    // goto LABEL_258;
                }
                // label LABEL_264:
                if (((int)(NativeSupport.raw(7432, v393))) == 0) {
                    v287 = Object.lookup();
                    return;
                    v289 = new Class[3];
                    v289[0] = MethodHandles.Lookup.class;
                    v289[1] = String.class;
                    v289[2] = MethodType.class;
                    v296 = MethodType.methodType();
                    return;
                    v398 = v287.findStatic();
                    return;
                    v300 = new Class[3];
                    v300[0] = Object.class;
                    v300[1] = Long.TYPE;
                    v300[2] = Long.TYPE;
                    v309 = MethodType.methodType();
                    v311 = new Object[3];
                    v311[0] = v287;
                    v311[1] = "\u00f2";
                    v311[2] = v309;
                    v393 = InternalUtil.invokeMethodHandle();
                    v393 = InternalUtil.spreadOf();
                    v317 = NewGlobalRef(v393);
                    v393 = sub_46EF4360ED20(a1, 7432, v317);
                }
                v319 = new Object[3];
                v319[0] = v113;
                v324 = Long.valueOf();
                v319[1] = v324;
                v325 = Long.valueOf();
                v319[2] = v325;
                v131 = InternalUtil.invokeSpread();
                if (v131 == 0) {
                    // label LABEL_183:
                    return;
                }
                // label LABEL_122:
                v132 = env;
                // label LABEL_307:
                NativeSupport.raw(a1, v131);
                return;
                // goto LABEL_257;
                v284 = NativeSupport.raw(a1);
            } else {
                v284 = NativeSupport.exceptionOccurred();
            }
            // label LABEL_262:
            v118 = env;
            if ((NativeSupport.raw(a1, v284, Pl.class)) != 0) {
                // goto LABEL_264;
            }
            // label LABEL_306:
            v132 = env;
            // goto LABEL_307;
            // label LABEL_305:
            NativeSupport.raw(a1);
            // goto LABEL_306;
        }
        v77 = (int)v77;
        // label LABEL_309:
        if (v77 != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(7433, v393))) == 0) {
            v330 = Object.lookup();
            return;
            v332 = new Class[3];
            v332[0] = MethodHandles.Lookup.class;
            v332[1] = String.class;
            v332[2] = MethodType.class;
            v339 = MethodType.methodType();
            return;
            v330.findStatic();
            v348 = new Class[2];
            v348[0] = Integer.TYPE;
            v348[1] = Long.TYPE;
            v355 = MethodType.methodType();
            v357 = new Object[3];
            v357[0] = v330;
            v357[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v357[2] = v355;
            v393 = InternalUtil.invokeMethodHandle();
            v393 = InternalUtil.spreadOf();
            v363 = NewGlobalRef(v393);
            v393 = sub_46EF4360ED20(a1, 7433, v363);
        }
        v365 = new Object[2];
        v369 = Integer.valueOf();
        v365[0] = v369;
        v373 = Long.valueOf();
        v365[1] = v373;
        v377 = InternalUtil.invokeSpread();
        v379 = v377.intValue();
        self.F = v379;
    }

    // native EA: 0x46ef42367e70  (()V)
    // lift confidence: medium
    public void v() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v29;
            long v33;
            long v37;
            int v39;
            long v42;
            long v46;
            long v50;
            long v54;
            long v56;
            long v59;
            long v61;
            long v68;
            long v77;
            long v84;
            long v86;
            long v92;
            long v95;
            long v97;
            long v104;
            long v113;
            long v120;
            long v122;
            long v128;
            long v131;
            long v133;
            long v140;
            long v148;
            long v158;
            long v160;
            long v166;
            long v172;

        if (((int)(NativeSupport.raw(7423, v172))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            v59.findStatic();
            v77 = new Class[2];
            v77[0] = Integer.TYPE;
            v77[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v59;
            v86[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v86[2] = v84;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(env, 7423, v92);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.C = v22;
        if (((int)(NativeSupport.raw(7425, v172))) == 0) {
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            return;
            v95.findStatic();
            v113 = new Class[2];
            v113[0] = Integer.TYPE;
            v113[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v95;
            v122[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v122[2] = v120;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(env, 7425, v128);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        self.F = v39;
        if (((int)(NativeSupport.raw(7426, v172))) == 0) {
            v131 = Object.lookup();
            return;
            v133 = new Class[3];
            v133[0] = MethodHandles.Lookup.class;
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v140 = MethodType.methodType();
            return;
            v131.findStatic();
            v148 = new Class[2];
            v148[0] = Integer.TYPE;
            v148[1] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v131;
            v160[1] = "r";
            v160[2] = v158;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(env, 7426, v166);
        }
        v42 = new Object[2];
        v46 = Integer.valueOf();
        v42[0] = v46;
        v50 = Long.valueOf();
        v42[1] = v50;
        v54 = InternalUtil.invokeSpread();
        v56 = v54.longValue();
        self.P = v56;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42369d60  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42369d70  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x39EA;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (wt.c == 0) {
            // goto LABEL_206;
        }
        v158 = wt.c.get(v9);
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
        if (wt.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= wt.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(wt.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(wt.b, v40, 2);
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
        if (wt.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = wt.d.get(v158);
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
            if (((int)(NativeSupport.raw(7428, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 7428, v119);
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
            if (((int)(NativeSupport.raw(7430, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 7430, v125);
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
                        if (((int)(NativeSupport.raw(7434, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x740077002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 7434, v155);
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
            if (wt.class == 0) {
                // goto LABEL_185;
            }
            if (wt.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (wt.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, wt.class, wt.d);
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
        if (wt.c == 0) {
            // goto LABEL_206;
        }
        v158 = wt.c.putIfAbsent(v9);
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

    // native EA: 0x46ef4236c1b0  ((IJIIJ)I)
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

    // native EA: 0x46ef4236c2b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = wt.a(v73);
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

    // native EA: 0x46ef4236ceb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (wt.class == 0) {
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
        if (((int)(NativeSupport.raw(7435, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 7435, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(7436, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 7436, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(7437, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 7437, v86);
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

    // native EA: 0x46ef4236e120  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5268;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (wt.f == 0) {
            // goto LABEL_214;
        }
        v166 = wt.f.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (wt.e == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= wt.e.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(wt.e, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(wt.e, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (wt.g == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = wt.g.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(7438, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 7438, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(7439, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 7439, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(7440, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x740077002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 7440, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (wt.class == 0) {
                // goto LABEL_193;
            }
            if (wt.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (wt.g == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, wt.class, wt.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (wt.f == 0) {
            // goto LABEL_214;
        }
        v166 = wt.f.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef42370600  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef423706d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = wt.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef423712d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (wt.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(7441, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 7441, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(7442, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 7442, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(7443, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 7443, v86);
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

    // native EA: 0x46ef42372540  ((JJ)I)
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
        if (wt.class == 0) {
            // goto LABEL_138;
        }
        if (wt.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (wt.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= wt.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (wt.j[0] != 0) {
            // goto LABEL_7;
        }
        if (wt.class == 0) {
            // goto LABEL_138;
        }
        if (wt.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (wt.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= wt.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((wt.i[0] != 0) && ((wt.i[0] instanceof String) != 0)) {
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
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = wt.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (wt.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = wt.i[0].toCharArray();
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
                        if (wt.class == 0) {
                            break;
                        }
                        if (wt.j == 0) {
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
                        if (wt.j == 0) {
                            // goto LABEL_135;
                        }
                        wt.j[(int)v6] = v50;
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

    // native EA: 0x46ef42373400  (()V)
    // lift confidence: low
    private static void a() {
            long v12;
            long v14;
            long v16;
            long v18;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v35;
            long v36;
            long v37;
            long v38;
            long v39;
            long v40;
            long v41;
            Object[] v52 = new Object[4];
            Object[] v55 = new Object[5];
            Object[] v58 = new Object[8];
            Object[] v61 = new Object[7];

        if (((int)(NativeSupport.raw(7444, v41))) != 0) {
            if (wt.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x79006300440055);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 7444, v14);
            if (wt.i != 0) {
                // label LABEL_7:
                wt.i[0] = v41;
                if (((int)(NativeSupport.raw(7445, v40))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v16 = NativeSupport.newString(stack);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 7445, v18);
                }
                wt.i[1] = v40;
                if (((int)(NativeSupport.raw(7446, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x6C004C001A0014);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 7446, v21);
                }
                wt.i[2] = v39;
                if (((int)(NativeSupport.raw(7447, v38))) != 0) {
                } else {
                    __rdtsc();
                    v22 = NativeSupport.newString(&0x5D00120062002D);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 7447, v24);
                }
                wt.i[3] = v38;
                if (((int)(NativeSupport.raw(7448, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 7448, v27);
                }
                wt.i[4] = v37;
                if (((int)(NativeSupport.raw(7449, v36))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 7449, v30);
                }
                wt.i[5] = v36;
                if (((int)(NativeSupport.raw(7450, v35))) != 0) {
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
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 7450, v33);
                }
                wt.i[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef42373ee0  ((JJ)Ljava/lang/Class;)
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

        v53 = wt.a(arg0);
        v54 = v53;
        if (wt.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= wt.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((wt.i[0] == 0) || (v15 = wt.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((wt.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (wt.class == 0) {
            // goto LABEL_41;
        }
        if (wt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (wt.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, wt.class, wt.j);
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
        if (wt.class == 0) {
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
        if (wt.class == 0) {
            // goto LABEL_41;
        }
        if (wt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, wt.class, wt.i);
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

    // native EA: 0x46ef423746c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42374b40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (wt.class == 0) {
            // goto LABEL_4;
        }
        if (wt.a == 0) {
            // goto LABEL_4;
        }
        v30 = wt.a(arg0);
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
                if (wt.class == 0) {
                    // goto LABEL_4;
                }
                if (wt.b == 0) {
                    // goto LABEL_4;
                }
                v30 = wt.b(v30);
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

    // native EA: 0x46ef42374f20  ((JJ)Ljava/lang/reflect/Field;)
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

        if (wt.class == 0) {
            // goto LABEL_4;
        }
        if (wt.a == 0) {
            // goto LABEL_4;
        }
        v150 = wt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wt.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (wt.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= wt.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (wt.i[0] != 0) {
            v16 = wt.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (wt.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (wt.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < wt.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (wt.j[0] != 0) {
                        v150 = wt.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (wt.j[0] != 0) {
                            v150 = wt.j[0].substring(v151);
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
                            if (wt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (wt.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = wt.b(v150);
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
                            if (wt.j[0] != 0) {
                                v150 = wt.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (wt.j[0] != 0) {
                                    v150 = wt.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (wt.j[0] != 0) {
                                        v150 = wt.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = wt.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (wt.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = wt.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (wt.i == 0) {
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
                                                if (wt.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                wt.i[(int)v151] = v124;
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
                                                        if (wt.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (wt.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = wt.b(v150);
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
                                            if (wt.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = wt.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(7451, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 7451, v94);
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
                                                if (((int)(NativeSupport.raw(7452, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 7452, v148);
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
                                            if (wt.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = wt.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = wt.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (wt.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (wt.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = wt.b(&0x1163EF45805AC);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = wt.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (wt.class == 0) {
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
        v108 = wt.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (wt.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = wt.i[0].getKey();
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

    // native EA: 0x46ef42376f00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42377680  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (wt.class == 0) {
            // goto LABEL_4;
        }
        if (wt.a == 0) {
            // goto LABEL_4;
        }
        v37 = wt.a(arg0);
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
                if (wt.class == 0) {
                    // goto LABEL_4;
                }
                if (wt.b == 0) {
                    // goto LABEL_4;
                }
                v37 = wt.b(v37);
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

    // native EA: 0x46ef42377ae0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (wt.class == 0) {
            // goto LABEL_4;
        }
        if (wt.a == 0) {
            // goto LABEL_4;
        }
        v315 = wt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wt.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (wt.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= wt.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((wt.i[0] == 0) || (v16 = wt.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = wt.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (wt.i[0] != 0) {
                v315 = wt.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (wt.class == 0) {
            // goto LABEL_4;
        }
        if (wt.b == 0) {
            // goto LABEL_4;
        }
        v315 = wt.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (wt.class == 0) {
                    // goto LABEL_4;
                }
                if (wt.b == 0) {
                    // goto LABEL_4;
                }
                v315 = wt.b(v315);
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
        if (wt.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (wt.a == 0) {
                // goto LABEL_4;
            }
            v315 = wt.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(7453, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 7453, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = wt.b(&0x1163EF45805AC);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (wt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (wt.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = wt.b(v315);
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
                        if (wt.i == 0) {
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
                        if (wt.i == 0) {
                            // goto LABEL_289;
                        }
                        wt.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(7454, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 7454, v172);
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
                        if (((int)(NativeSupport.raw(7455, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 7455, v197);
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
                        if (wt.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = wt.i[0].getName();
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
                        if (wt.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = wt.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(7456, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 7456, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (wt.class == 0) {
                            // goto LABEL_4;
                        }
                        if (wt.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = wt.b(&0x1163EF45805AC);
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
            if (wt.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef4237b000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 69)) > 0x13) || (, !(_bittest(&655361, (int)(v139 - 69))))) {
            if (((int)v139) != 199) {
                if (wt.class == 0) {
                    // goto LABEL_19;
                }
                if (wt.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (wt.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, wt.class, wt.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (wt.i == 0) {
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
                v139 = NativeSupport.raw(a1, wt.class, wt.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (wt.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, wt.class, wt.a, arg4);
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
                                    if (v139 == 242) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 165) {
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
        if (wt.class == 0) {
            // goto LABEL_19;
        }
        if (wt.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, wt.class, wt.c, arg4);
        v20 = env;
        if (wt.i == 0) {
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
        v139 = NativeSupport.raw(a1, wt.class, wt.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (wt.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, wt.class, wt.a, arg4);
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
                            case 199:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 88:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 86:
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
        if (((int)(NativeSupport.raw(7460, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 7460, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(7465, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 7465, v111);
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
        if (((int)(NativeSupport.raw(7467, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 7467, v114);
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

    // native EA: 0x46ef4237ce10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = wt.a(arg0);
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

    // native EA: 0x46ef4237d490  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (wt.class == 0) {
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
        if (wt.class == 0) {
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
        if (((int)(NativeSupport.raw(7457, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 7457, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(7458, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 7458, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(7459, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 7459, v79);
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
            super.<init>(v86, wt.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4237e640  (()V)
    // lift confidence: low
    private static void _4cfe343f3dbe57c57ba5800fe13ba158() {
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
            int v76;
            long v80;
            long v81;
            long v83;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            int v107;
            int v109;
            long v111;
            int v112;
            long v114;
            int v115;
            long v117;
            int v118;
            long v120;
            int v121;
            int v123;
            int v127;
            long v128;
            int v129;
            long v130;
            int v131;
            long v132;
            int v133;
            long v134;
            int v135;
            long v136;
            int v137;
            long v138;
            int v139;
            long v140;
            int v141;
            long v142;
            int v143;
            int v153;
            long v159;
            long v165;
            long v167;
            long v173;
            long v181;
            long v188;
            long v190;
            long v196;
            long v198;
            long v202;
            long v206;
            long v210;
            long v217;
            long v222;
            long v223;
            long v225;
            long v230;
            long v231;
            long v233;
            long v237;
            long v240;
            int v241;
            int v242;
            int v251;
            long v262;
            long v267;
            long v269;
            long v270;
            long v272;
            int v280;
            long v284;
            long v285;
            long v287;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            int v321;
            int v323;
            long v325;
            int v326;
            long v328;
            int v329;
            long v331;
            int v332;
            long v334;
            int v335;
            int v337;
            int v341;
            long v342;
            int v343;
            long v344;
            int v345;
            long v346;
            int v347;
            long v348;
            int v349;
            long v350;
            int v351;
            long v352;
            int v353;
            long v354;
            int v355;
            long v356;
            int v357;
            long v370;
            int v379;
            long v380;
            long v382;
            int v383;
            long v385;
            long v386;
            long v388;
            long v391;
            long v393;
            long v395;
            long v397;
            long v399;
            long v401;
            long v403;
            long v405;
            int v412;
            long v424;
            long v430;
            long v432;
            long v439;
            long v447;
            long v457;
            long v459;
            long v465;
            long v467;
            long v471;
            long v475;
            long v479;
            long v489;
            long v490;
            long v491;
            long v492;
            long v497;
            long v499;
            long v500;
            long v501;
            long v502;
            long v523;
            long v524;
            long v525;
            long v526;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            long v536;
            long v537;
            int v600;
            int v608;
            Object[] v609 = new Object[2];
            Object[] v611 = new Object[2];
            Object[] v613 = new Object[2];
            Object[] v615 = new Object[4];
            Object[] v617 = new Object[4];
            Object[] v619 = new Object[4];
            Object[] v620 = new Object[4];
            Object[] v621 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v489 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v489 == 0) {
            // goto LABEL_480;
        }
        v489 = v489.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Si == 0) {
            // goto LABEL_4;
        }
        v489 = odd.Si(v489);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wt.class == 0) {
            // goto LABEL_4;
        }
        if (wt.a == 0) {
            // goto LABEL_4;
        }
        wt.a = v489;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v489 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v489 = new Object[(int)v489];
        if (v489 == 0) {
            // goto LABEL_4;
        }
        if (wt.i == 0) {
            // goto LABEL_4;
        }
        wt.i = v489;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v489 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v489 = new String[(int)v489];
        if (v489 == 0) {
            // goto LABEL_4;
        }
        if (wt.j == 0) {
            // goto LABEL_4;
        }
        wt.j = v489;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wt.a == 0) {
            // goto LABEL_4;
        }
        wt.a();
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
        v491.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_480;
        }
        super.<init>(v491);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wt.class == 0) {
            // goto LABEL_4;
        }
        if (wt.d == 0) {
            // goto LABEL_4;
        }
        wt.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = wt.a ^ 0x14BE4D400B40;
        if (((int)(NativeSupport.raw(7461, v537))) != 0) {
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
            v537 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v537);
            v30 = sub_46EF4360ED20(env, 7461, v49);
        }
        v489 = Cipher.getInstance(v30);
        v490 = (int)(((int)(v489 >>> 32)) >>> 32);
        v490 = 2;
        if (((int)(NativeSupport.raw(7462, v536))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v536 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v536);
            v35 = sub_46EF4360ED20(env, 7462, v52);
        }
        v491.m256i_i64[0] = v35;
        v491.m256i_i64[0] = SecretKeyFactory.getInstance(v491);
        v491.m256i_i32[2] = 8;
        v39 = new byte[8];
        v491.m256i_i64[1] = v39;
        if (v39 != 0) {
            v491.m256i_i64[2] = v39;
            v491.m256i_i32[6] = 0;
            v501 = HIBYTE(wt.a);
            v500 = SHIBYTE(wt.a);
            v492 = (int)(SHIBYTE(wt.a));
            if ((v491.m256i_i32[6] >= v39.length) || (v491.m256i_i32[6] < 0)) {
                // label LABEL_422:
                // goto LABEL_481;
            }
            NativeSupport.setByteArrayRegion(v39, v491.m256i_u32[6], 1, v492);
            while (1) {
                v491.m256i_i64[2] = v491.m256i_i64[1];
                v491.m256i_i32[6] = 1;
                v492 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v491.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v491.m256i_i64[1].length;
                if ((v491.m256i_i32[6] >= v57) || (v491.m256i_i32[6] < 0)) {
                    // goto LABEL_422;
                }
                NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v492);
                if (0 >= 0xFF) {
                    v608 = *v491.m256i_i8;
                    *v491.m256i_i8 = v608;
                } else {
                    v54 = 0 + 1;
                }
                v491.m256i_i32[4] = ++v44;
                v491.m256i_i32[6] = 8;
                if (8 == 64) {
                    v491.m256i_i64[2] = new DESKeySpec();
                    if (v491.m256i_i64[2] != 0) {
                        *(v491.m256i_u64[2]) = *(v491.m256i_u64[1]);
                        v491.m256i_i64[1] = v491.m256i_i64[3];
                        v491.m256i_i64[2] = v491.m256i_i64[3];
                        v491.m256i_i64[3] = v491.m256i_i64[2];
                        if (v491.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v491.m256i_u64[3]);
                        if (v491.m256i_i64[0] == 0) {
                            break;
                        }
                        v491.m256i_i64[0] = v491.m256i_i64[0].generateSecret(v491.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v491.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v491.m256i_i64[2] = v64;
                            v491.m256i_i32[6] = 8;
                            v491.m256i_i64[3] = new byte[8];
                            if (v491.m256i_i64[3] != 0) {
                                if (v491.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v491.m256i_u64[3]);
                                if (v489 == 0) {
                                    break;
                                }
                                v489.init(v490);
                                v489 = 3;
                                v69 = new long[3];
                                if (v69 != 0) {
                                    v489 = 0;
                                    if (((int)(NativeSupport.raw(7463, v535))) != 0) {
                                    } else {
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
                                        v535 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v535);
                                        v71 = sub_46EF4360ED20(env, 7463, v74);
                                    }
                                    v489 = sub_46EF4360F510(env, v71);
                                    v526 = v489;
                                    v490 = 0;
                                    v491.m256i_i32[0] = 8;
                                    while (1) {
                                        v525 = 0;
                                        v497 = v54;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_480;
                                        }
                                        v489 = v71.substring(v490);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(7464, v534))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v81 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v534 = v81.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v83 = NewGlobalRef(v534);
                                            v80 = sub_46EF4360ED20(env, 7464, v83);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v489 == 0) {
                                            // goto LABEL_480;
                                        }
                                        v489 = v489.getBytes(v80);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v490 = v525;
                                        v491.m256i_i64[0] = v489;
                                        v491.m256i_i32[2] = 0;
                                        if (v489 == 0) {
                                            // goto LABEL_480;
                                        }
                                        if (v491.m256i_i32[2] >= v489.length) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[2] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v87 = GetPrimitiveArrayCritical(v489, 0);
                                        v491.m256i_i32[0] = *(v87 + v491.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v489, v87, 2);
                                        v491.m256i_i64[0] = ((long)v491.m256i_u32[0]) << 56;
                                        v491.m256i_i64[1] = v489;
                                        v491.m256i_i32[4] = 1;
                                        if (v491.m256i_i32[4] >= v489.length) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[4] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v89 = GetPrimitiveArrayCritical(v489, 0);
                                        v491.m256i_i32[2] = *(v89 + v491.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v489, v89, 2);
                                        v491.m256i_i64[2] = 2;
                                        v491.m256i_i64[0] = ((long)v491.m256i_u8[8]) << 48;
                                        v491.m256i_i64[1] = v489;
                                        if (v491.m256i_i32[4] >= v489.length) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[4] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v91 = GetPrimitiveArrayCritical(v489, 0);
                                        v491.m256i_i32[2] = *(v91 + v491.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v489, v91, 2);
                                        v491.m256i_i64[2] = 3;
                                        v491.m256i_i64[0] = ((long)v491.m256i_u8[8]) << 40;
                                        v491.m256i_i64[1] = v489;
                                        if (v491.m256i_i32[4] >= v489.length) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[4] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v93 = GetPrimitiveArrayCritical(v489, 0);
                                        v491.m256i_i32[2] = *(v93 + v491.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v489, v93, 2);
                                        v491.m256i_i64[2] = 4;
                                        v491.m256i_i64[0] = ((long)v491.m256i_u8[8]) << 32;
                                        v491.m256i_i64[1] = v489;
                                        if (v491.m256i_i32[4] >= v489.length) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[4] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v95 = GetPrimitiveArrayCritical(v489, 0);
                                        v491.m256i_i32[2] = *(v95 + v491.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v489, v95, 2);
                                        v491.m256i_i64[2] = 5;
                                        v491.m256i_i64[0] = (int)(v491.m256i_i32[2] << 24);
                                        v491.m256i_i64[1] = v489;
                                        if (v491.m256i_i32[4] >= v489.length) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[4] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v97 = GetPrimitiveArrayCritical(v489, 0);
                                        v491.m256i_i32[2] = *(v97 + v491.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v489, v97, 2);
                                        v491.m256i_i64[2] = 6;
                                        v491.m256i_i64[0] = v491.m256i_u8[8] << 16;
                                        v491.m256i_i64[1] = v489;
                                        if (v491.m256i_i32[4] >= v489.length) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[4] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v99 = GetPrimitiveArrayCritical(v489, 0);
                                        v491.m256i_i32[2] = *(v99 + v491.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v489, v99, 2);
                                        v491.m256i_i64[2] = 7;
                                        v491.m256i_i64[0] = (int)(v491.m256i_i16[4] << 8);
                                        v491.m256i_i64[1] = v489;
                                        if ((v491.m256i_i32[4] >= v489.length) || (v491.m256i_i32[4] < 0)) {
                                            // goto LABEL_422;
                                        }
                                        v101 = GetPrimitiveArrayCritical(v489, 0);
                                        v491.m256i_i32[2] = *(v101 + v491.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v489, v101, 2);
                                        v491.m256i_i64[0] = v491.m256i_u8[8];
                                        v491.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v491.m256i_u64[1]) = *v491.m256i_i8;
                                        v491.m256i_i64[0] = v491.m256i_i64[2];
                                        v491.m256i_i32[2] = 8;
                                        v103 = new byte[8];
                                        v491.m256i_i64[1] = v103;
                                        if (v103 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v491.m256i_i64[2] = v103;
                                        v491.m256i_i32[6] = 0;
                                        v492 = (int)(SHIBYTE(v491.m256i_u64[1]));
                                        if (v491.m256i_i32[6] >= v103.length) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        NativeSupport.setByteArrayRegion(v103, v491.m256i_u32[6], 1, v492);
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v491.m256i_i32[6] = 1;
                                        v492 = (int)(SBYTE6(v491.m256i_u64[1]));
                                        v107 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v107) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v492);
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v491.m256i_i32[6] = 2;
                                        v492 = (int)(SBYTE5(v491.m256i_u64[1]));
                                        v109 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v109) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v492);
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v491.m256i_i32[6] = 3;
                                        v111 = (int)(v491.m256i_u64[1] >>> 32);
                                        v111 = SBYTE4(v491.m256i_u64[1]);
                                        v112 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v112) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v111);
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v491.m256i_i32[6] = 4;
                                        v114 = v491.m256i_u64[1] >> 24;
                                        v114 = SBYTE3(v491.m256i_u64[1]);
                                        v115 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v115) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v114);
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v491.m256i_i32[6] = 5;
                                        v117 = v491.m256i_u64[1] >> 16;
                                        v117 = SBYTE2(v491.m256i_u64[1]);
                                        v118 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v118) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v117);
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v491.m256i_i32[6] = 6;
                                        v120 = v491.m256i_u64[1] >> 8;
                                        v120 = SBYTE1(v491.m256i_u64[1]);
                                        v121 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v121) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v120);
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v491.m256i_i32[6] = 7;
                                        v492 = (int)(((int)(v491.m256i_u64[1] >>> 32)) >>> 32);
                                        v492 = (byte)v491.m256i_u64[1];
                                        v123 = v491.m256i_i64[1].length;
                                        if ((v491.m256i_i32[6] >= v123) || (v491.m256i_i32[6] < 0)) {
                                            // goto LABEL_422;
                                        }
                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v492);
                                        v491.m256i_i64[1] = v489;
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v491.m256i_i64[1] == 0) {
                                            // goto LABEL_480;
                                        }
                                        v491.m256i_i64[1] = v491.m256i_i64[1].doFinal(v491.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v491.m256i_i32[4] = 0;
                                        if (v491.m256i_i64[1] == 0) {
                                            // goto LABEL_480;
                                        }
                                        v127 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[4] >= v127) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[4] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v128 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                        v491.m256i_i32[2] = *(v128 + v491.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v128, 2);
                                        v491.m256i_i64[1] = ((long)v491.m256i_u32[2]) << 56;
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v491.m256i_i32[6] = 1;
                                        v129 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v129) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v130 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                        v491.m256i_i32[4] = *(v130 + v491.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v130, 2);
                                        v491.m256i_i64[3] = 2;
                                        v491.m256i_i64[1] = ((long)v491.m256i_u8[16]) << 48;
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v131 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v131) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v132 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                        v491.m256i_i32[4] = *(v132 + v491.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v132, 2);
                                        v491.m256i_i64[3] = 3;
                                        v491.m256i_i64[1] = ((long)v491.m256i_u8[16]) << 40;
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v133 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v133) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v134 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                        v491.m256i_i32[4] = *(v134 + v491.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v134, 2);
                                        v491.m256i_i64[3] = 4;
                                        v491.m256i_i64[1] = ((long)v491.m256i_u8[16]) << 32;
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v135 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v135) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v136 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                        v491.m256i_i32[4] = *(v136 + v491.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v136, 2);
                                        v491.m256i_i64[3] = 5;
                                        v491.m256i_i64[1] = (int)(v491.m256i_i32[4] << 24);
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v137 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v137) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v138 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                        v491.m256i_i32[4] = *(v138 + v491.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v138, 2);
                                        v491.m256i_i64[3] = 6;
                                        v491.m256i_i64[1] = v491.m256i_u8[16] << 16;
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v139 = v491.m256i_i64[1].length;
                                        if (v491.m256i_i32[6] >= v139) {
                                            // goto LABEL_422;
                                        }
                                        if (v491.m256i_i32[6] < 0) {
                                            // goto LABEL_422;
                                        }
                                        v140 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                        v491.m256i_i32[4] = *(v140 + v491.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v140, 2);
                                        v491.m256i_i64[3] = 7;
                                        v491.m256i_i64[1] = (int)(v491.m256i_i16[8] << 8);
                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                        v141 = v491.m256i_i64[1].length;
                                        if ((v491.m256i_i32[6] >= v141) || (v491.m256i_i32[6] < 0)) {
                                            // goto LABEL_422;
                                        }
                                        v142 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                        v491.m256i_i32[4] = *(v142 + v491.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v142, 2);
                                        v491.m256i_i64[3] = 255;
                                        v491.m256i_i64[1] = v491.m256i_u8[16];
                                        *(v491.m256i_u64[1]) = *v491.m256i_i8;
                                        v491.m256i_i64[0] = v491.m256i_i64[2];
                                        v143 = v497 + 1;
                                        if (((int)(v497 + 1)) < 0x100) {
        }
                                        v499 = 0;
                                        if (v69 == 0) {
                                            // goto LABEL_480;
                                        }
                                        if ((((int)v490) >= v69.length) || (((int)v490) < 0)) {
                                            // goto LABEL_422;
                                        }
                                        SetLongArrayRegion(v69, (int)v490, 1, v491.m256i_i64[0]);
                                        v489 = 8;
                                        v490 = v526;
                                        if (8 >= ((int)v526)) {
                                            wt.b = v69;
                                            v159 = new ConcurrentHashMap();
                                            if (v159 != 0) {
                                                if (v159 == 0) {
                                                    // goto LABEL_480;
                                                }
                                                super.<init>();
                                                wt.c = v159;
                                                v489 = 26997;
                                                v491.m256i_i64[0] = 0x1E4366596B2DF375;
                                                v490 = wt.a ^ 0x1E4372E7266DF835;
                                                if (((int)(NativeSupport.raw(7466, v524))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v165 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v173 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v165.findStatic();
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
                                                    v181 = new Class[2];
                                                    v181[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v181[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v188 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v190 = new Object[3];
                                                    v190[0] = v165;
                                                    v190[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                                                    v190[2] = v188;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v524 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v524 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v196 = NewGlobalRef(v524);
                                                    v524 = sub_46EF4360ED20(env, 7466, v196);
                                                }
                                                v198 = new Object[2];
                                                v202 = Integer.valueOf();
                                                v198[0] = v202;
                                                v206 = Long.valueOf();
                                                v198[1] = v206;
                                                v210 = InternalUtil.invokeSpread();
                                                v489 = v210.intValue();
                                                wt.h = (int)v489;
                                                v217 = new HashMap();
                                                if (v217 != 0) {
                                                    v491.m256i_i32[0] = 13;
                                                    if (v217 == 0) {
                                                        // goto LABEL_480;
                                                    }
                                                    super.<init>(v491);
                                                    wt.g = v217;
                                                    if (((int)(NativeSupport.raw(7468, v533))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v223 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v533 = v223.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v225 = NewGlobalRef(v533);
                                                        v222 = sub_46EF4360ED20(env, 7468, v225);
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v489 = Cipher.getInstance(v222);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v490 = (int)(((int)(v489 >>> 32)) >>> 32);
                                                    v490 = 2;
                                                    if (((int)(NativeSupport.raw(7469, v532))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v231 = NativeSupport.newString(&4522052);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v532 = v231.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v233 = NewGlobalRef(v532);
                                                        v230 = sub_46EF4360ED20(env, 7469, v233);
                                                    }
                                                    v491.m256i_i64[0] = v230;
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v491.m256i_i64[0] = SecretKeyFactory.getInstance(v491);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v491.m256i_i32[2] = 8;
                                                    v237 = new byte[8];
                                                    v491.m256i_i64[1] = v237;
                                                    if (v237 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v491.m256i_i64[2] = v237;
                                                    v491.m256i_i32[6] = 0;
                                                    v492 = __PAIR64__((int)(v501 >>> 32), v500);
                                                    if ((v491.m256i_i32[6] >= v237.length) || (v491.m256i_i32[6] < 0)) {
                                                        // goto LABEL_422;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v237, v491.m256i_u32[6], 1, v492);
                                                    while (1) {
                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                        v497 = 1;
                                                        v491.m256i_i32[6] = 1;
                                                        v492 = (int)((byte)(((long)(v29 << 8)) >> 56));
                                                        if (v491.m256i_i64[1] == 0) {
                                                            // goto LABEL_480;
                                                        }
                                                        v251 = v491.m256i_i64[1].length;
                                                        if ((v491.m256i_i32[6] >= v251) || (v491.m256i_i32[6] < 0)) {
                                                            // goto LABEL_422;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v492);
                                                        if (((int)(++v242)) >= 0x100) {
                                                            v600 = *v491.m256i_i8;
                                                            *v491.m256i_i8 = v600;
        }
                                                        v241 = v497 + 1;
                                                        v491.m256i_i32[4] = v497 + 1;
                                                        v491.m256i_i32[6] = 8;
                                                        v240 = 8 + 8;
                                                        v497 = 0;
                                                        if (v240 == 64) {
                                                            if (DESKeySpec.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v491.m256i_i64[2] = new DESKeySpec();
                                                            if (v491.m256i_i64[2] == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            *(v491.m256i_u64[2]) = *(v491.m256i_u64[1]);
                                                            v491.m256i_i64[1] = v491.m256i_i64[3];
                                                            v491.m256i_i64[2] = v491.m256i_i64[3];
                                                            v491.m256i_i64[3] = v491.m256i_i64[2];
                                                            if (self. >= init>) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v491.m256i_i64[2] == 0) {
                                                                // goto LABEL_480;
                                                            }
                                                            super.<init>(v491.m256i_u64[3]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (SecretKeyFactory.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.generateSecret == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v491.m256i_i64[0] == 0) {
                                                                // goto LABEL_480;
                                                            }
                                                            v491.m256i_i64[0] = v491.m256i_i64[0].generateSecret(v491.m256i_u64[1]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (IvParameterSpec.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v262 = new IvParameterSpec();
                                                            v491.m256i_i64[1] = v262;
                                                            if (v262 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v491.m256i_i64[2] = v262;
                                                            v491.m256i_i32[6] = 8;
                                                            v491.m256i_i64[3] = new byte[8];
                                                            if (v491.m256i_i64[3] == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (IvParameterSpec.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self. >= init>) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v491.m256i_i64[2] == 0) {
                                                                // goto LABEL_480;
                                                            }
                                                            super.<init>(v491.m256i_u64[3]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.init == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v489 == 0) {
                                                                // goto LABEL_480;
                                                            }
                                                            v489.init(v490);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v489 = 4;
                                                            v267 = new long[4];
                                                            if (v267 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v489 = 0;
                                                            if (((int)(NativeSupport.raw(7471, v531))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v270 = NativeSupport.newString(stack);
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v531 = v270.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v272 = NewGlobalRef(v531);
                                                                v269 = sub_46EF4360ED20(env, 7471, v272);
                                                            }
                                                            v489 = sub_46EF4360F510(env, v269);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v490 = 0;
                                                            v491.m256i_i32[0] = 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // label LABEL_296:
                                                            v501 = v489;
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v269 == 0) {
                                                                // goto LABEL_480;
                                                            }
                                                            v489 = v269.substring(v490);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(7472, v530))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v285 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v530 = v285.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v287 = NewGlobalRef(v530);
                                                                v284 = sub_46EF4360ED20(env, 7472, v287);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v489 != 0) {
                                                                v489 = v489.getBytes(v284);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v490 = 0;
                                                                v491.m256i_i64[0] = v489;
                                                                v491.m256i_i32[2] = 0;
                                                                if (v489 != 0) {
                                                                    if ((v491.m256i_i32[2] < v489.length) && (v491.m256i_i32[2] >= 0)) {
                                                                        v291 = GetPrimitiveArrayCritical(v489, 0);
                                                                        v491.m256i_i32[0] = *(v291 + v491.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v489, v291, 2);
                                                                        v491.m256i_i64[0] = ((long)v491.m256i_u32[0]) << 56;
                                                                        v491.m256i_i64[1] = v489;
                                                                        v491.m256i_i32[4] = 1;
                                                                        if ((v491.m256i_i32[4] < v489.length) && (v491.m256i_i32[4] >= 0)) {
                                                                            v293 = GetPrimitiveArrayCritical(v489, 0);
                                                                            v491.m256i_i32[2] = *(v293 + v491.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v489, v293, 2);
                                                                            v491.m256i_i64[2] = 2;
                                                                            v491.m256i_i64[0] = ((long)v491.m256i_u8[8]) << 48;
                                                                            v491.m256i_i64[1] = v489;
                                                                            if ((v491.m256i_i32[4] < v489.length) && (v491.m256i_i32[4] >= 0)) {
                                                                                v295 = GetPrimitiveArrayCritical(v489, 0);
                                                                                v491.m256i_i32[2] = *(v295 + v491.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v489, v295, 2);
                                                                                v491.m256i_i64[2] = 3;
                                                                                v491.m256i_i64[0] = ((long)v491.m256i_u8[8]) << 40;
                                                                                v491.m256i_i64[1] = v489;
                                                                                if ((v491.m256i_i32[4] < v489.length) && (v491.m256i_i32[4] >= 0)) {
                                                                                    v297 = GetPrimitiveArrayCritical(v489, 0);
                                                                                    v491.m256i_i32[2] = *(v297 + v491.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v489, v297, 2);
                                                                                    v491.m256i_i64[2] = 4;
                                                                                    v491.m256i_i64[0] = ((long)v491.m256i_u8[8]) << 32;
                                                                                    v491.m256i_i64[1] = v489;
                                                                                    if ((v491.m256i_i32[4] < v489.length) && (v491.m256i_i32[4] >= 0)) {
                                                                                        v299 = GetPrimitiveArrayCritical(v489, 0);
                                                                                        v491.m256i_i32[2] = *(v299 + v491.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v489, v299, 2);
                                                                                        v491.m256i_i64[2] = 5;
                                                                                        v491.m256i_i64[0] = (int)(v491.m256i_i32[2] << 24);
                                                                                        v491.m256i_i64[1] = v489;
                                                                                        if ((v491.m256i_i32[4] < v489.length) && (v491.m256i_i32[4] >= 0)) {
                                                                                            v301 = GetPrimitiveArrayCritical(v489, 0);
                                                                                            v491.m256i_i32[2] = *(v301 + v491.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v489, v301, 2);
                                                                                            v491.m256i_i64[2] = 6;
                                                                                            v491.m256i_i64[0] = v491.m256i_u8[8] << 16;
                                                                                            v491.m256i_i64[1] = v489;
                                                                                            if ((v491.m256i_i32[4] < v489.length) && (v491.m256i_i32[4] >= 0)) {
                                                                                                v303 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                v491.m256i_i32[2] = *(v303 + v491.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v489, v303, 2);
                                                                                                v491.m256i_i64[2] = 7;
                                                                                                v491.m256i_i64[0] = (int)(v491.m256i_i16[4] << 8);
                                                                                                v491.m256i_i64[1] = v489;
                                                                                                if ((v491.m256i_i32[4] < v489.length) && (v491.m256i_i32[4] >= 0)) {
                                                                                                    v305 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                    v491.m256i_i32[2] = *(v305 + v491.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v489, v305, 2);
                                                                                                    v491.m256i_i64[0] = v491.m256i_u8[8];
                                                                                                    v491.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                    *(v491.m256i_u64[1]) = *v491.m256i_i8;
                                                                                                    v491.m256i_i64[0] = v491.m256i_i64[2];
                                                                                                    v491.m256i_i32[2] = 8;
                                                                                                    v307 = new byte[8];
                                                                                                    v491.m256i_i64[1] = v307;
                                                                                                    if (v307 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v525 = 0 + 1;
                                                                                                    while (1) {
                                                                                                        v491.m256i_i64[2] = v307;
                                                                                                        v491.m256i_i32[6] = 0;
                                                                                                        v492 = (int)(SHIBYTE(v491.m256i_u64[1]));
                                                                                                        v500 = 8;
                                                                                                        v501 = v501;
                                                                                                        if (v491.m256i_i32[6] >= v307.length) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v307, v491.m256i_u32[6], 1, v492);
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v491.m256i_i32[6] = 1;
                                                                                                        v492 = (int)(SBYTE6(v491.m256i_u64[1]));
                                                                                                        v321 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v321) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v492);
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v491.m256i_i32[6] = 2;
                                                                                                        v492 = (int)(SBYTE5(v491.m256i_u64[1]));
                                                                                                        v323 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v323) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v492);
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v491.m256i_i32[6] = 3;
                                                                                                        v325 = (int)(v491.m256i_u64[1] >>> 32);
                                                                                                        v325 = SBYTE4(v491.m256i_u64[1]);
                                                                                                        v326 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v326) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v325);
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v491.m256i_i32[6] = 4;
                                                                                                        v328 = v491.m256i_u64[1] >> 24;
                                                                                                        v328 = SBYTE3(v491.m256i_u64[1]);
                                                                                                        v329 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v329) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v328);
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v491.m256i_i32[6] = 5;
                                                                                                        v331 = v491.m256i_u64[1] >> 16;
                                                                                                        v331 = SBYTE2(v491.m256i_u64[1]);
                                                                                                        v332 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v332) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v331);
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v491.m256i_i32[6] = 6;
                                                                                                        v334 = v491.m256i_u64[1] >> 8;
                                                                                                        v334 = SBYTE1(v491.m256i_u64[1]);
                                                                                                        v335 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v335) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v334);
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v491.m256i_i32[6] = 7;
                                                                                                        v492 = (int)(((int)(v491.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                        v492 = (byte)v491.m256i_u64[1];
                                                                                                        v337 = v491.m256i_i64[1].length;
                                                                                                        if ((v491.m256i_i32[6] >= v337) || (v491.m256i_i32[6] < 0)) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v491.m256i_i64[1], v491.m256i_u32[6], 1, v492);
                                                                                                        v491.m256i_i64[1] = v489;
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        if (Cipher.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.doFinal == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v491.m256i_i64[1] == 0) {
                                                                                                            // goto LABEL_480;
                                                                                                        }
                                                                                                        v491.m256i_i64[1] = v491.m256i_i64[1].doFinal(v491.m256i_u64[2]);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v491.m256i_i32[4] = 0;
                                                                                                        if (v491.m256i_i64[1] == 0) {
                                                                                                            // goto LABEL_480;
                                                                                                        }
                                                                                                        v341 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[4] >= v341) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[4] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v342 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                                                                                        v491.m256i_i32[2] = *(v342 + v491.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v342, 2);
                                                                                                        v491.m256i_i64[1] = ((long)v491.m256i_u32[2]) << 56;
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v491.m256i_i32[6] = 1;
                                                                                                        v343 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v343) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v344 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                                                                                        v491.m256i_i32[4] = *(v344 + v491.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v344, 2);
                                                                                                        v491.m256i_i64[3] = 2;
                                                                                                        v491.m256i_i64[1] = ((long)v491.m256i_u8[16]) << 48;
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v345 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v345) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v346 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                                                                                        v491.m256i_i32[4] = *(v346 + v491.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v346, 2);
                                                                                                        v491.m256i_i64[3] = 3;
                                                                                                        v491.m256i_i64[1] = ((long)v491.m256i_u8[16]) << 40;
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v347 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v347) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v348 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                                                                                        v491.m256i_i32[4] = *(v348 + v491.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v348, 2);
                                                                                                        v491.m256i_i64[3] = 4;
                                                                                                        v491.m256i_i64[1] = ((long)v491.m256i_u8[16]) << 32;
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v349 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v349) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v350 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                                                                                        v491.m256i_i32[4] = *(v350 + v491.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v350, 2);
                                                                                                        v491.m256i_i64[3] = 5;
                                                                                                        v491.m256i_i64[1] = (int)(v491.m256i_i32[4] << 24);
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v351 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v351) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v352 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                                                                                        v491.m256i_i32[4] = *(v352 + v491.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v352, 2);
                                                                                                        v491.m256i_i64[3] = 6;
                                                                                                        v491.m256i_i64[1] = v491.m256i_u8[16] << 16;
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v353 = v491.m256i_i64[1].length;
                                                                                                        if (v491.m256i_i32[6] >= v353) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v354 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                                                                                        v491.m256i_i32[4] = *(v354 + v491.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v354, 2);
                                                                                                        v491.m256i_i64[3] = 7;
                                                                                                        v491.m256i_i64[1] = (int)(v491.m256i_i16[8] << 8);
                                                                                                        v491.m256i_i64[2] = v491.m256i_i64[1];
                                                                                                        v355 = v491.m256i_i64[1].length;
                                                                                                        if ((v491.m256i_i32[6] >= v355) || (v491.m256i_i32[6] < 0)) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v356 = GetPrimitiveArrayCritical(v491.m256i_i64[1], 0);
                                                                                                        v491.m256i_i32[4] = *(v356 + v491.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v491.m256i_i64[1], v356, 2);
                                                                                                        v491.m256i_i64[3] = 255;
                                                                                                        v491.m256i_i64[1] = v491.m256i_u8[16];
                                                                                                        *(v491.m256i_u64[1]) = *v491.m256i_i8;
                                                                                                        v491.m256i_i64[0] = v491.m256i_i64[2];
                                                                                                        if (v497 >= 0xFF) {
                                                                                                        } else {
                                                                                                            v357 = v497 + 1;
                                                                                                        }
                                                                                                        v523 = v357;
                                                                                                        if (v491.m256i_i32[2] != 0) {
                                                                                                            if (v267 == 0) {
                                                                                                                // goto LABEL_480;
                                                                                                            }
                                                                                                            if ((((int)v490) >= v267.length) || (((int)v490) < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            SetLongArrayRegion(v267, (int)v490, 1, v491.m256i_i64[0]);
                                                                                                            v489 = v500;
                                                                                                            v490 = v501;
                                                                                                            if (((int)v500) < ((int)v501)) {
                                                                                                                if (((int)v523) == 255) {
                                                                                                                } else {
                                                                                                                    v412 = v523 + 1;
                                                                                                                }
                                                                                                                v490 = v500;
                                                                                                                v280 = v500 + 8;
                                                                                                                v491.m256i_i32[0] = v500 + 8;
                                                                                                                // goto LABEL_296;
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)(NativeSupport.raw(7473, v529))) != 0) {
                                                                                                            } else {
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                v380 = NativeSupport.newString(stack);
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (self.intern == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v529 = v380.intern();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v382 = NewGlobalRef(v529);
                                                                                                                v370 = sub_46EF4360ED20(env, 7473, v382);
                                                                                                            }
                                                                                                            v489 = sub_46EF4360F510(env, v370);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                        } else {
                                                                                                            if (v489 == 0) {
                                                                                                                // goto LABEL_480;
                                                                                                            }
                                                                                                            if ((((int)v370) >= v489.length) || (((int)v370) < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            SetLongArrayRegion(v267, (int)v370, 1, v491.m256i_i64[0]);
                                                                                                            v489 = v500;
                                                                                                            v490 = v501;
                                                                                                            if (((int)v500) >= ((int)v501)) {
                                                                                                                wt.e = v267;
                                                                                                                v424 = new ConcurrentHashMap();
                                                                                                                if (v424 != 0) {
                                                                                                                    if (v424 == 0) {
                                                                                                                        // goto LABEL_480;
                                                                                                                    }
                                                                                                                    super.<init>();
                                                                                                                    wt.f = v424;
                                                                                                                    v489 = 3708;
                                                                                                                    v491.m256i_i64[0] = 0x58D208888B66FFFF;
                                                                                                                    v490 = wt.a ^ 0x58D21C36C626F4BF;
                                                                                                                    if (((int)(NativeSupport.raw(7477, v524))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v430 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v432 = new Class[3];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v432[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v432[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v432[2] = MethodType.class;
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v439 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (self.findStatic == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v430.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v447 = new Class[2];
                                                                                                                        if (Integer.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Integer.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v447[0] = Integer.TYPE;
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v447[1] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v457 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v459 = new Object[3];
                                                                                                                        v459[0] = v430;
                                                                                                                        v459[1] = "r";
                                                                                                                        v459[2] = v457;
                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v524 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v524 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v465 = NewGlobalRef(v524);
                                                                                                                        v524 = sub_46EF4360ED20(env, 7477, v465);
                                                                                                                    }
                                                                                                                    v467 = new Object[2];
                                                                                                                    v471 = Integer.valueOf();
                                                                                                                    v467[0] = v471;
                                                                                                                    v475 = Long.valueOf();
                                                                                                                    v467[1] = v475;
                                                                                                                    v479 = InternalUtil.invokeSpread();
                                                                                                                    v489 = v479.longValue();
                                                                                                                    wt.V = v489;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)v523) == 255) {
                                                                                                            } else {
                                                                                                                v379 = v523 + 1;
                                                                                                            }
                                                                                                        }
                                                                                                        v499 = v379;
                                                                                                        v502 = v501;
                                                                                                        v490 = v500;
                                                                                                        v383 = v500 + 8;
                                                                                                        v491.m256i_i32[0] = v500 + 8;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.substring == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v370 == 0) {
                                                                                                            // goto LABEL_480;
                                                                                                        }
                                                                                                        v489 = v370.substring(v490);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)(NativeSupport.raw(7476, v528))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v386 = NativeSupport.newString(stack);
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v528 = v386.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v388 = NewGlobalRef(v528);
                                                                                                            v385 = sub_46EF4360ED20(env, 7476, v388);
                                                                                                        }
                                                                                                        if (self.getBytes == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v489 == 0) {
                                                                                                            // goto LABEL_480;
                                                                                                        }
                                                                                                        v489 = v489.getBytes(v385);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v490 = v525;
                                                                                                        v491.m256i_i64[0] = v489;
                                                                                                        v491.m256i_i32[2] = 0;
                                                                                                        if (v489 == 0) {
                                                                                                            // goto LABEL_480;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[2] >= v489.length) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[2] < 0) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        v391 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                        v491.m256i_i32[0] = *(v391 + v491.m256i_i32[2]);
                                                                                                        ReleasePrimitiveArrayCritical(v489, v391, 2);
                                                                                                        v491.m256i_i64[0] = ((long)v491.m256i_u32[0]) << 56;
                                                                                                        v491.m256i_i64[1] = v489;
                                                                                                        v491.m256i_i32[4] = 1;
                                                                                                        if (v491.m256i_i32[4] >= v489.length) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        v393 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                        v491.m256i_i32[2] = *(v393 + v491.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v489, v393, 2);
                                                                                                        v491.m256i_i64[2] = 2;
                                                                                                        v491.m256i_i64[0] = ((long)v491.m256i_u8[8]) << 48;
                                                                                                        v491.m256i_i64[1] = v489;
                                                                                                        if (v491.m256i_i32[4] >= v489.length) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        v395 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                        v491.m256i_i32[2] = *(v395 + v491.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v489, v395, 2);
                                                                                                        v491.m256i_i64[2] = 3;
                                                                                                        v491.m256i_i64[0] = ((long)v491.m256i_u8[8]) << 40;
                                                                                                        v491.m256i_i64[1] = v489;
                                                                                                        if (v491.m256i_i32[4] >= v489.length) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        v397 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                        v491.m256i_i32[2] = *(v397 + v491.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v489, v397, 2);
                                                                                                        v491.m256i_i64[2] = 4;
                                                                                                        v491.m256i_i64[0] = ((long)v491.m256i_u8[8]) << 32;
                                                                                                        v491.m256i_i64[1] = v489;
                                                                                                        if (v491.m256i_i32[4] >= v489.length) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        v399 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                        v491.m256i_i32[2] = *(v399 + v491.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v489, v399, 2);
                                                                                                        v491.m256i_i64[2] = 5;
                                                                                                        v491.m256i_i64[0] = (int)(v491.m256i_i32[2] << 24);
                                                                                                        v491.m256i_i64[1] = v489;
                                                                                                        if (v491.m256i_i32[4] >= v489.length) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        v401 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                        v491.m256i_i32[2] = *(v401 + v491.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v489, v401, 2);
                                                                                                        v491.m256i_i64[2] = 6;
                                                                                                        v491.m256i_i64[0] = v491.m256i_u8[8] << 16;
                                                                                                        v491.m256i_i64[1] = v489;
                                                                                                        if (v491.m256i_i32[4] >= v489.length) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        if (v491.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        v403 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                        v491.m256i_i32[2] = *(v403 + v491.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v489, v403, 2);
                                                                                                        v491.m256i_i64[2] = 7;
                                                                                                        v491.m256i_i64[0] = (int)(v491.m256i_i16[4] << 8);
                                                                                                        v491.m256i_i64[1] = v489;
                                                                                                        if ((v491.m256i_i32[4] >= v489.length) || (v491.m256i_i32[4] < 0)) {
                                                                                                            // goto LABEL_422;
                                                                                                        }
                                                                                                        v405 = GetPrimitiveArrayCritical(v489, 0);
                                                                                                        v491.m256i_i32[2] = *(v405 + v491.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v489, v405, 2);
                                                                                                        *v491.m256i_i8 = v491.m256i_u8[8] | ((int)v491.m256i_u64[0]);
                                                                                                        *(v491.m256i_u64[1]) = *v491.m256i_i8;
                                                                                                        v491.m256i_i64[0] = v491.m256i_i64[2];
                                                                                                        v491.m256i_i32[2] = 8;
                                                                                                        v307 = new byte[8];
                                                                                                        v491.m256i_i64[1] = v307;
                                                                                                        v525 = v525 + 1;
                                                                                                        if (v307 == 0) {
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
                                                                    // goto LABEL_422;
                                                                }
                                                            }
                                                            // goto LABEL_480;
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (((int)v499) == 255) {
                                        } else {
                                            v54 = v499 + 1;
                                        }
                                        v490 = 8;
                                        v153 = 8 + 8;
                                        v491.m256i_i32[0] = v153;
                                        v76 = v525 + 1;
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
            // label LABEL_480:
            // label LABEL_481:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
