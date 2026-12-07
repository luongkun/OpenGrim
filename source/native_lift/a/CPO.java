package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CPO
public class CPO extends Record {

    private int Zk; // I
    private int ZC; // I

    public CPO(int arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37b4e5c0  (()Ljava/lang/String;)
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

        if (((int)(NativeSupport.raw(87067, v63))) == 0) {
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
            v43[0] = CPO.class;
            v45 = MethodType.methodType();
            v51 = new Object[7];
            v51[0] = v10;
            v51[1] = "toString";
            v51[2] = v45;
            v51[3] = CPO.class;
            v51[4] = "Zk;ZC";
            v51[5] = v22;
            v51[6] = v23;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 87067, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37b4f000  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v26;
            long v29;
            long v39;
            long v45;
            long v47;
            long v52;
            long v58;
            long v62;
            long v64;

        if (((int)(NativeSupport.raw(87068, v64))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = env;
            v62 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = CPO.class;
            v47 = MethodType.methodType();
            v52 = new Object[7];
            v52[0] = v12;
            v52[1] = "hashCode";
            v52[2] = v47;
            v52[3] = CPO.class;
            v52[4] = "Zk;ZC";
            v52[5] = v24;
            v52[6] = v26;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 87068, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37b4fa90  ((Ljava/lang/Object;)Z)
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

        if (((int)(NativeSupport.raw(87069, v68))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CPO.class, "ZC", Integer.TYPE);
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
            v48[0] = CPO.class;
            v51 = env;
            NativeSupport.raw(a1, v48, 1);
            v53 = MethodType.methodType();
            v56 = new Object[7];
            v56[0] = v14;
            v56[1] = "equals";
            v56[2] = v53;
            v56[3] = CPO.class;
            v56[4] = "Zk;ZC";
            v56[5] = v27;
            v56[6] = v28;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 87069, v62);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37b505a0  (()I)
    // lift confidence: high
    public int Zk() {
            return self.Zk;
    }

    // native EA: 0x46ef37b506a0  (()I)
    // lift confidence: high
    public int ZC() {
            return self.ZC;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
