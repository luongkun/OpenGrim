package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Ek
public class Ek extends Record {

    private double lw; // D
    private double lm; // D
    private double lz; // D
    private double lY; // D
    private double ls; // D
    public static Ek p; // La/Ek;

    public Ek(double arg0, double arg1, double arg2, double arg3, double arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38577790  ((D)La/Ek;)
    // lift confidence: low
    public Ek U(double arg0) {
        Object[] stack = new Object[256];
            long v7;
            Object[] v20 = new Object[10];

        v7 = new Ek();
        if (v7 != 0) {
            v20[0] = arg0;
            super.<init>(stack[0], self.lm, self.lz, self.lY, self.ls);
        }
            return v20[0] = arg0;
    }

    // native EA: 0x46ef38577b90  ((DDDD)La/Ek;)
    // lift confidence: low
    public Ek Q(double arg0, double arg1, double arg2, double arg3) {
        Object[] stack = new Object[256];
            long v11;
            Object[] v18 = new Object[10];

        v11 = new Ek();
        if (v11 != 0) {
            v18 = arg0;
            v18 = arg1;
            super.<init>(self.lw, stack[1], stack[2], arg2, arg3);
        }
            return v18 = arg1;
    }

    // native EA: 0x46ef38577da0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v24;
            long v25;
            long v26;
            long v27;
            long v31;
            long v41;
            long v47;
            long v49;
            long v53;
            long v59;
            long v66;

        if (((int)(NativeSupport.raw(83533, v66))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = env;
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v41 = MethodType.methodType();
            v10.findStatic();
            return null;
            v47 = new Class[1];
            v47[0] = Ek.class;
            v49 = MethodType.methodType();
            v53 = new Object[10];
            v53[0] = v10;
            v53[1] = "toString";
            v53[2] = v49;
            v53[3] = Ek.class;
            v53[4] = "lw;lm;lz;lY;ls";
            v53[5] = v22;
            v53[6] = v24;
            v53[7] = v25;
            v53[8] = v26;
            v53[9] = v27;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 83533, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef385789b0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v26;
            long v27;
            long v28;
            long v29;
            long v33;
            long v43;
            long v52;
            long v54;
            long v58;
            long v64;
            long v71;

        if (((int)(NativeSupport.raw(83534, v71))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = env;
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v43 = MethodType.methodType();
            v12.findStatic();
            v52 = new Class[1];
            v52[0] = Ek.class;
            v54 = MethodType.methodType();
            v58 = new Object[10];
            v58[0] = v12;
            v58[1] = "hashCode";
            v58[2] = v54;
            v58[3] = Ek.class;
            v58[4] = "lw;lm;lz;lY;ls";
            v58[5] = v24;
            v58[6] = v26;
            v58[7] = v27;
            v58[8] = v28;
            v58[9] = v29;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 83534, v64);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef38579640  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v27;
            long v28;
            long v29;
            long v31;
            long v32;
            long v33;
            long v36;
            long v46;
            long v55;
            long v58;
            long v60;
            long v62;
            long v68;
            long v75;

        if (((int)(NativeSupport.raw(83535, v75))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Double.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v36 = new Class[6];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v46 = MethodType.methodType();
            v14.findStatic();
            v55 = new Class[2];
            v55[0] = Ek.class;
            v58 = env;
            NativeSupport.raw(a1, v55, 1);
            v60 = MethodType.methodType();
            v62 = new Object[10];
            v62[0] = v14;
            v62[1] = "equals";
            v62[2] = v60;
            v62[3] = Ek.class;
            v62[4] = "lw;lm;lz;lY;ls";
            v62[5] = v27;
            v62[6] = v29;
            v62[7] = v31;
            v62[8] = v32;
            v62[9] = v33;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 83535, v68);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3857a320  (()D)
    // lift confidence: high
    public double lw() {
            return self.lw;
    }

    // native EA: 0x46ef3857a430  (()D)
    // lift confidence: high
    public double lm() {
            return self.lm;
    }

    // native EA: 0x46ef3857a540  (()D)
    // lift confidence: high
    public double lz() {
            return self.lz;
    }

    // native EA: 0x46ef3857a650  (()D)
    // lift confidence: high
    public double lY() {
            return self.lY;
    }

    // native EA: 0x46ef3857a760  (()D)
    // lift confidence: high
    public double ls() {
            return self.ls;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3857a870  (()V)
    // lift confidence: low
    private static void _86824f8d1884895dbbf8ba30f7040b2a() {
        Object[] stack = new Object[256];
            long v4;
            Object[] v12 = new Object[4];

        v4 = new Ek();
        if (v4 != 0) {
            memset(stack, 0, /* sizeof */ 0);
            super.<init>(stack[0], stack[1], stack[2], stack[3], stack[4]);
            Ek.p = v4;
        }
    }

}
