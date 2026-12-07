package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/yW
public class yW extends Record {

    private C0c DV; // La/C0c;
    private IntPredicate nu; // Ljava/util/function/IntPredicate;
    private IntFunction BT; // Ljava/util/function/IntFunction;

    public yW(C0c arg0, IntPredicate arg1, IntFunction arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef430401b0  ((La/C0c;ILjava/util/function/IntPredicate;)La/yW;)
    // lift confidence: low
    public static yW x(C0c arg0, int arg1, IntPredicate arg2) {
        Object[] stack = new Object[256];
            long v10;
            long v13;
            long v17;
            long v21;
            long v26;
            long v28;
            long v33;
            long v34;
            long v40;
            long v45;
            long v51;
            long v54;
            long v58;
            long v66;
            long v71;
            long v74;
            long v78;
            long v84;
            long v85;
            long v90;
            long v93;
            long v94;
            long v95;
            long v101;

        v10 = new yW();
        if (v10 != 0) {
            v101 = arg1;
            if (((int)(NativeSupport.raw(2492, v90))) == 0) {
                v26 = Object.lookup();
                return null;
                v28 = new Class[1];
                v33 = env;
                v34 = NativeSupport.raw(a1, Integer.class);
                v28[0] = v34;
                v40 = MethodType.methodType();
                v45 = new Class[2];
                v45[0] = Integer.TYPE;
                v45[1] = Integer.TYPE;
                v85 = (int)(((int)(v45 >>> 32)) >>> 32);
                v51 = MethodType.methodType();
                v85 = 6;
                v95 = MethodHandleNatives.linkMethodHandleConstant();
                v54 = new Class[1];
                v54[0] = Integer.TYPE;
                v94 = MethodType.methodType();
                return null;
                v58 = new Class[6];
                v58[0] = MethodHandles.Lookup.class;
                v58[1] = String.class;
                v58[2] = MethodType.class;
                v58[3] = MethodType.class;
                v58[4] = MethodHandle.class;
                v58[5] = MethodType.class;
                v66 = MethodType.methodType();
                return null;
                v93 = v26.findStatic();
                return null;
                v71 = new Class[1];
                v71[0] = Integer.TYPE;
                v74 = MethodType.methodType();
                v78 = new Object[6];
                v78[0] = v26;
                v78[1] = "apply";
                v78[2] = v74;
                v78[3] = v40;
                v78[4] = v95;
                v78[5] = v94;
                v90 = InternalUtil.invokeMethodHandle();
                v90 = InternalUtil.spreadOf();
                v84 = NewGlobalRef(v90);
                v90 = sub_46EF4360ED20(a1, 2492, v84);
            }
            v13 = new Object[1];
            v17 = Integer.valueOf();
            v13[0] = v17;
            v21 = InternalUtil.invokeSpread();
            super.<init>(arg0, arg2, stack[2]);
        }
    }

    // native EA: 0x46ef43040fc0  ((La/C0c;Ljava/util/function/IntPredicate;)La/yW;)
    // lift confidence: low
    public static yW Y(C0c arg0, IntPredicate arg1) {
            long v8;
            long v14;
            long v19;
            long v21;
            long v31;
            long v36;
            long v40;
            long v42;
            long v44;
            long v47;
            long v49;
            long v57;
            long v61;
            long v64;
            long v70;
            long v71;
            long v73;
            long v76;
            long v79;

        v8 = new yW();
        if (v8 != 0) {
            if (((int)(NativeSupport.raw(2496, v76))) == 0) {
                v19 = Object.lookup();
                return null;
                v21 = new Class[1];
                v21[0] = Integer.TYPE;
                v31 = MethodType.methodType();
                v36 = new Class[1];
                v36[0] = Integer.TYPE;
                v71 = (int)(((int)(v36 >>> 32)) >>> 32);
                v40 = MethodType.methodType();
                v71 = 6;
                v42 = MethodHandleNatives.linkMethodHandleConstant();
                v44 = new Class[1];
                v44[0] = Integer.TYPE;
                v47 = MethodType.methodType();
                return null;
                v49 = new Class[6];
                v49[0] = MethodHandles.Lookup.class;
                v49[1] = String.class;
                v49[2] = MethodType.class;
                v49[3] = MethodType.class;
                v49[4] = MethodHandle.class;
                v49[5] = MethodType.class;
                v57 = MethodType.methodType();
                return null;
                v79 = v19.findStatic();
                return null;
                v73 = new Class[0];
                v61 = MethodType.methodType();
                v64 = new Object[6];
                v64[0] = v19;
                v64[1] = "apply";
                v64[2] = v61;
                v64[3] = v31;
                v64[4] = v42;
                v64[5] = v47;
                v76 = InternalUtil.invokeMethodHandle();
                v76 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v76);
                v76 = sub_46EF4360ED20(env, 2496, v70);
            }
            new Object[0];
            v14 = InternalUtil.invokeSpread();
            super.<init>(arg0, arg1, v14);
        }
    }

    // native EA: 0x46ef43041c10  ((La/C0c;ILjava/util/function/IntPredicate;)La/yW;)
    // lift confidence: low
    public static yW P(C0c arg0, int arg1, IntPredicate arg2) {
        Object[] stack = new Object[256];
            long v10;
            long v13;
            long v17;
            long v21;
            long v26;
            long v28;
            long v33;
            long v34;
            long v40;
            long v45;
            long v51;
            long v54;
            long v58;
            long v66;
            long v71;
            long v74;
            long v78;
            long v84;
            long v85;
            long v90;
            long v93;
            long v94;
            long v95;
            long v101;

        v10 = new yW();
        if (v10 != 0) {
            v101 = arg1;
            if (((int)(NativeSupport.raw(2497, v90))) == 0) {
                v26 = Object.lookup();
                return null;
                v28 = new Class[1];
                v33 = env;
                v34 = NativeSupport.raw(a1, Integer.class);
                v28[0] = v34;
                v40 = MethodType.methodType();
                v45 = new Class[2];
                v45[0] = Integer.TYPE;
                v45[1] = Integer.TYPE;
                v85 = (int)(((int)(v45 >>> 32)) >>> 32);
                v51 = MethodType.methodType();
                v85 = 6;
                v95 = MethodHandleNatives.linkMethodHandleConstant();
                v54 = new Class[1];
                v54[0] = Integer.TYPE;
                v94 = MethodType.methodType();
                return null;
                v58 = new Class[6];
                v58[0] = MethodHandles.Lookup.class;
                v58[1] = String.class;
                v58[2] = MethodType.class;
                v58[3] = MethodType.class;
                v58[4] = MethodHandle.class;
                v58[5] = MethodType.class;
                v66 = MethodType.methodType();
                return null;
                v93 = v26.findStatic();
                return null;
                v71 = new Class[1];
                v71[0] = Integer.TYPE;
                v74 = MethodType.methodType();
                v78 = new Object[6];
                v78[0] = v26;
                v78[1] = "apply";
                v78[2] = v74;
                v78[3] = v40;
                v78[4] = v95;
                v78[5] = v94;
                v90 = InternalUtil.invokeMethodHandle();
                v90 = InternalUtil.spreadOf();
                v84 = NewGlobalRef(v90);
                v90 = sub_46EF4360ED20(a1, 2497, v84);
            }
            v13 = new Object[1];
            v17 = Integer.valueOf();
            v13[0] = v17;
            v21 = InternalUtil.invokeSpread();
            super.<init>(arg0, arg2, stack[2]);
        }
    }

    // native EA: 0x46ef430429c0  ((La/C0c;ILjava/util/function/IntPredicate;)La/yW;)
    // lift confidence: low
    public static yW c(C0c arg0, int arg1, IntPredicate arg2) {
        Object[] stack = new Object[256];
            long v10;
            long v13;
            long v17;
            long v21;
            long v26;
            long v28;
            long v33;
            long v34;
            long v40;
            long v45;
            long v51;
            long v54;
            long v58;
            long v66;
            long v71;
            long v74;
            long v78;
            long v84;
            long v85;
            long v90;
            long v93;
            long v94;
            long v95;
            long v101;

        v10 = new yW();
        if (v10 != 0) {
            v101 = arg1;
            if (((int)(NativeSupport.raw(2498, v90))) == 0) {
                v26 = Object.lookup();
                return null;
                v28 = new Class[1];
                v33 = env;
                v34 = NativeSupport.raw(a1, Integer.class);
                v28[0] = v34;
                v40 = MethodType.methodType();
                v45 = new Class[2];
                v45[0] = Integer.TYPE;
                v45[1] = Integer.TYPE;
                v85 = (int)(((int)(v45 >>> 32)) >>> 32);
                v51 = MethodType.methodType();
                v85 = 6;
                v95 = MethodHandleNatives.linkMethodHandleConstant();
                v54 = new Class[1];
                v54[0] = Integer.TYPE;
                v94 = MethodType.methodType();
                return null;
                v58 = new Class[6];
                v58[0] = MethodHandles.Lookup.class;
                v58[1] = String.class;
                v58[2] = MethodType.class;
                v58[3] = MethodType.class;
                v58[4] = MethodHandle.class;
                v58[5] = MethodType.class;
                v66 = MethodType.methodType();
                return null;
                v93 = v26.findStatic();
                return null;
                v71 = new Class[1];
                v71[0] = Integer.TYPE;
                v74 = MethodType.methodType();
                v78 = new Object[6];
                v78[0] = v26;
                v78[1] = "apply";
                v78[2] = v74;
                v78[3] = v40;
                v78[4] = v95;
                v78[5] = v94;
                v90 = InternalUtil.invokeMethodHandle();
                v90 = InternalUtil.spreadOf();
                v84 = NewGlobalRef(v90);
                v90 = sub_46EF4360ED20(a1, 2498, v84);
            }
            v13 = new Object[1];
            v17 = Integer.valueOf();
            v13[0] = v17;
            v21 = InternalUtil.invokeSpread();
            super.<init>(arg0, arg2, stack[2]);
        }
    }

    // native EA: 0x46ef43043770  ((I)Z)
    // lift confidence: high
    public boolean S(int arg0) {
            long v12;

        if (self.nu != 0) {
            v12 = self.nu.test(arg0);
        }
            return (v12 = self.nu.test(arg0) != 0);
    }

    // native EA: 0x46ef43043950  (()La/CPu;)
    // lift confidence: medium
    public CPu I() {
            long v11;

        if (self.DV == 0) {
            // label LABEL_16:
            return null;
        }
        v11 = self.c(self.DV.Q());
        return null;
        // goto LABEL_16;
    }

    // native EA: 0x46ef43043bf0  ((I)La/CPu;)
    // lift confidence: high
    public CPu c(int arg0) {
            long v16;

        if (self.BT != 0) {
            v16 = self.BT.apply(arg0);
            if ((CPu.class == 0) || ((v16 instanceof CPu) != 0)) {
                return null;
            }
        }
    }

    // native EA: 0x46ef43043e20  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v22;
            long v25;
            long v26;
            long v35;
            long v39;
            long v41;
            long v44;
            long v50;
            long v55;

        if (((int)(NativeSupport.raw(2499, v55))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v25 = env;
            v26 = NativeSupport.raw(a1, 6, Class.class, 0, 1, yW.class, "BT", IntFunction.class);
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = TypeDescriptor.class;
            v26[3] = Class.class;
            v26[4] = String.class;
            v26[5] = MethodHandle[].class;
            v35 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v39 = new Class[1];
            v39[0] = yW.class;
            v41 = MethodType.methodType();
            v44 = new Object[8];
            v44[0] = v10;
            v44[1] = "toString";
            v44[2] = v41;
            v44[3] = yW.class;
            v44[4] = "DV;nu;BT";
            v44[5] = v18;
            v44[6] = v20;
            v44[7] = v22;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v50 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(a1, 2499, v50);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef43044860  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v24;
            long v27;
            long v28;
            long v37;
            long v44;
            long v46;
            long v49;
            long v55;
            long v60;

        if (((int)(NativeSupport.raw(2500, v60))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v27 = env;
            v28 = NativeSupport.raw(a1, 6, Class.class, 0, 1, yW.class, "BT", IntFunction.class);
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v44 = new Class[1];
            v44[0] = yW.class;
            v46 = MethodType.methodType();
            v49 = new Object[8];
            v49[0] = v12;
            v49[1] = "hashCode";
            v49[2] = v46;
            v49[3] = yW.class;
            v49[4] = "DV;nu;BT";
            v49[5] = v20;
            v49[6] = v22;
            v49[7] = v24;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(a1, 2500, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef43045380  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v26;
            long v30;
            long v39;
            long v46;
            long v50;
            long v52;
            long v58;
            long v65;

        if (((int)(NativeSupport.raw(2501, v65))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v14.findStatic();
            v46 = new Class[2];
            v46[0] = yW.class;
            v46[0] = /*value unresolved*/ null;
            v50 = MethodType.methodType();
            v52 = new Object[8];
            v52[0] = v14;
            v52[1] = "equals";
            v52[2] = v50;
            v52[3] = yW.class;
            v52[4] = "DV;nu;BT";
            v52[5] = v22;
            v52[6] = v24;
            v52[7] = v26;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 2501, v58);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef43045f00  (()La/C0c;)
    // lift confidence: high
    public C0c DV() {
            return self.DV;
    }

    // native EA: 0x46ef43046000  (()Ljava/util/function/IntPredicate;)
    // lift confidence: high
    public IntPredicate nu() {
            return self.nu;
    }

    // native EA: 0x46ef43046100  (()Ljava/util/function/IntFunction;)
    // lift confidence: high
    public IntFunction BT() {
            return self.BT;
    }

    // native EA: 0x46ef43046200  ((II)La/CPu;)
    // lift confidence: high
    private static CPu lambda$hotbarKeySwap$0(int arg0, int arg1) {
            long v8;

        v8 = arg1;
            return v8 = CPu.W(v8);
    }

    // native EA: 0x46ef430462b0  ((II)La/CPu;)
    // lift confidence: high
    private static CPu lambda$hotbarSwap$0(int arg0, int arg1) {
            long v8;

        v8 = arg1;
            return v8 = CPu.V(v8);
    }

    // native EA: 0x46ef43046360  ((II)La/CPu;)
    // lift confidence: high
    private static CPu lambda$swap$0(int arg0, int arg1) {
            long v8;

        v8 = arg1;
            return v8 = CPu.H(v8);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
