package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CPu
public class CPu extends Record {

    private int QC; // I
    private int QN; // I
    private TF LG; // La/TF;
    private static long a; // J

    public CPu(int arg0, int arg1, TF arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37b5e3a0  ((II)La/CPu;)
    // lift confidence: low
    public static CPu c(int arg0, int arg1) {
        Object[] stack = new Object[256];
            long v8;

        v8 = new CPu();
        if (v8 != 0) {
            super.<init>(arg0, stack[1], arg1);
        }
            return v8 = new CPu();
    }

    // native EA: 0x46ef37b5e530  ((La/C0c;La/C0c;)La/CPu;)
    // lift confidence: medium
    public static CPu r(C0c arg0, C0c arg1) {
            long v14;
            long v15;

        if (arg0 == 0) {
            // goto LABEL_10;
        }
        v14 = arg0.Q();
        if (arg1 != 0) {
            v15 = arg1.Q();
            v14 = CPu.c(v14);
        } else {
            // label LABEL_10:
        }
            return v14 = CPu.c(v14);
    }

    // native EA: 0x46ef37b5e710  ((La/C0c;I)La/CPu;)
    // lift confidence: high
    public static CPu Z(C0c arg0, int arg1) {
            long v13;

        if (arg0 != 0) {
            v13 = arg0.Q();
            v13 = CPu.c(v13);
        }
            return v13 = CPu.c(v13);
    }

    // native EA: 0x46ef37b5e890  ((ILa/C0c;)La/CPu;)
    // lift confidence: high
    public static CPu I(int arg0, C0c arg1) {
            long v12;
            long v13;

        v12 = arg0;
        if (arg1 != 0) {
            v13 = arg1.Q();
            v12 = CPu.c(v12);
        }
            return v12 = CPu.c(v12);
    }

    // native EA: 0x46ef37b5ea10  ((II)La/CPu;)
    // lift confidence: low
    public static CPu H(int arg0, int arg1) {
        Object[] stack = new Object[256];
            long v8;

        v8 = new CPu();
        if (v8 != 0) {
            super.<init>(arg0, stack[1], arg1);
        }
            return v8 = new CPu();
    }

    // native EA: 0x46ef37b5eba0  ((La/C0c;La/C0c;)La/CPu;)
    // lift confidence: medium
    public static CPu W(C0c arg0, C0c arg1) {
            long v14;
            long v15;

        if (arg0 == 0) {
            // goto LABEL_10;
        }
        v14 = arg0.Q();
        if (arg1 != 0) {
            v15 = arg1.Q();
            v14 = CPu.H(v14);
        } else {
            // label LABEL_10:
        }
            return v14 = CPu.H(v14);
    }

    // native EA: 0x46ef37b5ed50  ((La/C0c;I)La/CPu;)
    // lift confidence: high
    public static CPu S(C0c arg0, int arg1) {
            long v13;

        if (arg0 != 0) {
            v13 = arg0.Q();
            v13 = CPu.H(v13);
        }
            return v13 = CPu.H(v13);
    }

    // native EA: 0x46ef37b5eed0  ((ILa/C0c;)La/CPu;)
    // lift confidence: high
    public static CPu r(int arg0, C0c arg1) {
            long v12;
            long v13;

        v12 = arg0;
        if (arg1 != 0) {
            v13 = arg1.Q();
            v12 = CPu.H(v12);
        }
            return v12 = CPu.H(v12);
    }

    // native EA: 0x46ef37b5f050  ((II)La/CPu;)
    // lift confidence: low
    public static CPu w(int arg0, int arg1) {
        Object[] stack = new Object[256];
            long v8;

        v8 = new CPu();
        if (v8 != 0) {
            super.<init>(arg0, stack[1], arg1);
        }
            return v8 = new CPu();
    }

    // native EA: 0x46ef37b5f1e0  ((II)La/CPu;)
    // lift confidence: low
    public static CPu g(int arg0, int arg1) {
        Object[] stack = new Object[256];
            long v8;

        v8 = new CPu();
        if (v8 != 0) {
            super.<init>(arg0, stack[1], arg1);
        }
            return v8 = new CPu();
    }

    // native EA: 0x46ef37b5f370  ((I)La/CPu;)
    // lift confidence: low
    public static CPu q(int arg0) {
        Object[] stack = new Object[256];
            long v6;

        v6 = new CPu();
        if (v6 != 0) {
            super.<init>(arg0, stack[1], 0);
        }
            return v6 = new CPu();
    }

    // native EA: 0x46ef37b5f500  ((La/C0c;)La/CPu;)
    // lift confidence: high
    public static CPu r(C0c arg0) {
            long v10;

        if (arg0 != 0) {
            v10 = arg0.Q();
            v10 = CPu.q(v10);
        }
            return v10 = CPu.q(v10);
    }

    // native EA: 0x46ef37b5f670  ((II)La/CPu;)
    // lift confidence: low
    public static CPu V(int arg0, int arg1) {
        Object[] stack = new Object[256];
            long v8;

        v8 = new CPu();
        if (v8 != 0) {
            super.<init>(arg0, stack[1], arg1);
        }
            return v8 = new CPu();
    }

    // native EA: 0x46ef37b5f800  ((La/C0c;I)La/CPu;)
    // lift confidence: high
    public static CPu d(C0c arg0, int arg1) {
            long v13;

        if (arg0 != 0) {
            v13 = arg0.Q();
            v13 = CPu.V(v13);
        }
            return v13 = CPu.V(v13);
    }

    // native EA: 0x46ef37b5f980  ((II)La/CPu;)
    // lift confidence: low
    public static CPu W(int arg0, int arg1) {
        Object[] stack = new Object[256];
            long v8;

        v8 = new CPu();
        if (v8 != 0) {
            super.<init>(arg0, stack[1], arg1);
        }
            return v8 = new CPu();
    }

    // native EA: 0x46ef37b5fb10  ((La/C0c;I)La/CPu;)
    // lift confidence: high
    public static CPu X(C0c arg0, int arg1) {
            long v13;

        if (arg0 != 0) {
            v13 = arg0.Q();
            v13 = CPu.W(v13);
        }
            return v13 = CPu.W(v13);
    }

    // native EA: 0x46ef37b5fc90  ((I)La/CPu;)
    // lift confidence: high
    public static CPu J(int arg0) {
            long v7;

        v7 = arg0;
            return v7 = CPu.T(v7);
    }

    // native EA: 0x46ef37b5fd40  ((II)La/CPu;)
    // lift confidence: low
    public static CPu T(int arg0, int arg1) {
        Object[] stack = new Object[256];
            long v8;

        v8 = new CPu();
        if (v8 != 0) {
            super.<init>(arg0, stack[1], arg1);
        }
            return v8 = new CPu();
    }

    // native EA: 0x46ef37b5fed0  ((La/C0c;)La/CPu;)
    // lift confidence: high
    public static CPu B(C0c arg0) {
            long v10;

        if (arg0 != 0) {
            v10 = arg0.Q();
            v10 = CPu.J(v10);
        }
            return v10 = CPu.J(v10);
    }

    // native EA: 0x46ef37b60040  (()La/o9;)
    // lift confidence: low
    public o9 n() {
            long v16;
            int v25;
            long v32;
            long v34;

        v34 = 2;
        v16 = Integer.valueOf(self.QN);
        if (self.QN == 0) {
            // goto LABEL_43;
        }
        self.QN[0] = /*value unresolved*/ null;
        self.QN[0] = /*value unresolved*/ null;
        v25 = Integer.valueOf(self.QC);
        if (self.QC == 0) {
            // label LABEL_43:
            return null;
        }
        self.QC[0] = /*value unresolved*/ null;
        if (self.LG != 0) {
            v32 = self.LG.A(self.QC);
            return null;
        }
        // goto LABEL_43;
    }

    // native EA: 0x46ef37b607a0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v25;
            long v28;
            long v38;
            long v42;
            long v44;
            long v48;
            long v54;
            long v59;

        if (((int)(NativeSupport.raw(86467, v59))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v42 = new Class[1];
            v42[0] = CPu.class;
            v44 = MethodType.methodType();
            v48 = new Object[8];
            v48[0] = v10;
            v48[1] = "toString";
            v48[2] = v44;
            v48[3] = CPu.class;
            v48[4] = "QC;QN;LG";
            v48[5] = v22;
            v48[6] = v23;
            v48[7] = v25;
            v59 = InternalUtil.invokeMethodHandle();
            v59 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v59);
            v59 = sub_46EF4360ED20(env, 86467, v54);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37b61280  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v26;
            long v28;
            long v31;
            long v41;
            long v47;
            long v49;
            long v54;
            long v60;
            long v66;
            long v67;

        if (((int)(NativeSupport.raw(86468, v66))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v41 = MethodType.methodType();
            v67 = v12.findStatic();
            v47 = new Class[1];
            v47[0] = CPu.class;
            v49 = MethodType.methodType();
            v54 = new Object[8];
            v54[0] = v12;
            v54[1] = "hashCode";
            v54[2] = v49;
            v54[3] = CPu.class;
            v54[4] = "QC;QN;LG";
            v54[5] = v24;
            v54[6] = v26;
            v54[7] = v28;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 86468, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37b61d80  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v27;
            long v28;
            long v30;
            long v35;
            long v44;
            long v53;
            long v56;
            long v58;
            long v60;
            long v66;
            long v73;

        if (((int)(NativeSupport.raw(86469, v73))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            v14.findStatic();
            v53 = new Class[2];
            v53[0] = CPu.class;
            v56 = env;
            NativeSupport.raw(a1, v53, 1);
            v58 = MethodType.methodType();
            v60 = new Object[8];
            v60[0] = v14;
            v60[1] = "equals";
            v60[2] = v58;
            v60[3] = CPu.class;
            v60[4] = "QC;QN;LG";
            v60[5] = v27;
            v60[6] = v28;
            v60[7] = v30;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 86469, v66);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
            return (v11.booleanValue() != 0);
    }

    // native EA: 0x46ef37b62940  (()I)
    // lift confidence: high
    public int QC() {
            return self.QC;
    }

    // native EA: 0x46ef37b62a40  (()I)
    // lift confidence: high
    public int QN() {
            return self.QN;
    }

    // native EA: 0x46ef37b62b40  (()La/TF;)
    // lift confidence: high
    public TF LG() {
            return self.LG;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37b62c40  (()V)
    // lift confidence: high
    private static void _063eebe18a2913355442bfb6c942e677() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            CPu.a = odd.si(v5.lookupClass());
        }
    }

}
