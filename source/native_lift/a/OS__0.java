package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/OS
public class OS extends Record {

    private Hl yg; // La/Hl;
    private SK BI; // La/SK;
    private double co; // D

    public OS(Hl arg0, SK arg1, double arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e54b1c0  ((La/Hl;)La/OS;)
    // lift confidence: low
    public static OS R(Hl arg0) {
            long v6;

        v6 = new OS();
        if (v6 != 0) {
            super.<init>(arg0, SK.T, 0);
        }
            return v6 = new OS();
    }

    // native EA: 0x46ef3e54b350  ((La/Hl;)La/OS;)
    // lift confidence: low
    public static OS N(Hl arg0) {
            long v6;

        v6 = new OS();
        if (v6 != 0) {
            super.<init>(arg0, SK.V, 0);
        }
            return v6 = new OS();
    }

    // native EA: 0x46ef3e54b4e0  ((D)La/OS;)
    // lift confidence: low
    public OS B(double arg0) {
        Object[] stack = new Object[256];
            long v7;
            Object[] v16 = new Object[4];

        v7 = new OS();
        if (v7 != 0) {
            v16 = arg0;
            super.<init>(self.yg, self.BI, stack[2]);
        }
            return v16 = arg0;
    }

    // native EA: 0x46ef3e54b760  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v24;
            long v27;
            long v37;
            long v43;
            long v45;
            long v49;
            long v55;
            long v60;
            long v61;

        if (((int)(NativeSupport.raw(71412, v60))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            v61 = v10.findStatic();
            return null;
            v43 = new Class[1];
            v43[0] = OS.class;
            v45 = MethodType.methodType();
            v49 = new Object[8];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v45;
            v49[3] = OS.class;
            v49[4] = "yg;BI;co";
            v49[5] = v18;
            v49[6] = v20;
            v49[7] = v24;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 71412, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3e54c260  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v26;
            long v29;
            long v38;
            long v45;
            long v47;
            long v49;
            long v55;
            long v60;

        if (((int)(NativeSupport.raw(71414, v60))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = OS.class;
            v47 = MethodType.methodType();
            v49 = new Object[8];
            v49[0] = v12;
            v49[1] = "hashCode";
            v49[2] = v47;
            v49[3] = OS.class;
            v49[4] = "yg;BI;co";
            v49[5] = v20;
            v49[6] = v22;
            v49[7] = v26;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 71414, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3e54cde0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v25;
            long v29;
            long v33;
            long v42;
            long v49;
            long v52;
            long v54;
            long v56;
            long v62;
            long v69;

        if (((int)(NativeSupport.raw(71415, v69))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return false;
            v14.findStatic();
            v49 = new Class[2];
            v49[0] = OS.class;
            v52 = env;
            NativeSupport.raw(a1, v49, 1);
            v54 = MethodType.methodType();
            v56 = new Object[8];
            v56[0] = v14;
            v56[1] = "equals";
            v56[2] = v54;
            v56[3] = OS.class;
            v56[4] = "yg;BI;co";
            v56[5] = v22;
            v56[6] = v25;
            v56[7] = v29;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 71415, v62);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3e54d9b0  (()La/Hl;)
    // lift confidence: high
    public Hl yg() {
            return self.yg;
    }

    // native EA: 0x46ef3e54dab0  (()La/SK;)
    // lift confidence: high
    public SK BI() {
            return self.BI;
    }

    // native EA: 0x46ef3e54dbb0  (()D)
    // lift confidence: high
    public double co() {
            return self.co;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
