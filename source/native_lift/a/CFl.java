package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFl
public class CFl extends Record {

    private double vm; // D
    private double vI; // D
    public static CFl O; // La/CFl;
    public static CFl f; // La/CFl;

    public CFl(double arg0, double arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37428490  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v26;
            long v37;
            long v43;
            long v45;
            long v51;
            long v57;
            long v63;
            long v64;

        if (((int)(NativeSupport.raw(89673, v63))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v26 = new Class[6];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = TypeDescriptor.class;
            v26[3] = Class.class;
            v26[4] = String.class;
            v26[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            v64 = v10.findStatic();
            return null;
            v43 = new Class[1];
            v43[0] = CFl.class;
            v45 = MethodType.methodType();
            v51 = new Object[7];
            v51[0] = v10;
            v51[1] = "toString";
            v51[2] = v45;
            v51[3] = CFl.class;
            v51[4] = "vm;vI";
            v51[5] = v22;
            v51[6] = v23;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 89673, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37428ed0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v28;
            long v37;
            long v44;
            long v46;
            long v49;
            long v55;
            long v60;
            long v62;

        if (((int)(NativeSupport.raw(89674, v60))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            return 0;
            v62 = v12.findStatic();
            v44 = new Class[1];
            v44[0] = CFl.class;
            v46 = MethodType.methodType();
            v49 = new Object[7];
            v49[0] = v12;
            v49[1] = "hashCode";
            v49[2] = v46;
            v49[3] = CFl.class;
            v49[4] = "vm;vI";
            v49[5] = v24;
            v49[6] = v25;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 89674, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef374299a0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v27;
            long v28;
            long v31;
            long v32;
            long v41;
            long v48;
            long v51;
            long v53;
            long v56;
            long v62;
            long v68;

        if (((int)(NativeSupport.raw(89675, v68))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Double.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CFl.class, "vI", Double.TYPE);
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v41 = MethodType.methodType();
            return false;
            v14.findStatic();
            v48 = new Class[2];
            v48[0] = CFl.class;
            v51 = env;
            NativeSupport.raw(a1, v48, 1);
            v53 = MethodType.methodType();
            v56 = new Object[7];
            v56[0] = v14;
            v56[1] = "equals";
            v56[2] = v53;
            v56[3] = CFl.class;
            v56[4] = "vm;vI";
            v56[5] = v27;
            v56[6] = v28;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 89675, v62);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3742a4b0  (()D)
    // lift confidence: high
    public double vm() {
            return self.vm;
    }

    // native EA: 0x46ef3742a5c0  (()D)
    // lift confidence: high
    public double vI() {
            return self.vI;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3742a6d0  (()V)
    // lift confidence: low
    private static void _a196c4f9378150dba4c595d5e422c82b() {
        Object[] stack = new Object[256];
            long v4;
            long v11;
            Object[] v16 = new Object[8];

        v4 = new CFl();
        if (v4 != 0) {
            v16[0] = 0;
            super.<init>(stack[0], stack[1]);
            CFl.O = v4;
            v11 = new CFl();
            if (v11 != 0) {
                super.<init>(0x4014000000000000, 0x4014000000000000);
                CFl.f = v11;
            }
        }
    }

}
