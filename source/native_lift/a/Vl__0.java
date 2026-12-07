package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Vl
public class Vl extends Record {

    private wX GT; // La/wX;
    private i9 HR; // La/i9;
    private i9 HX; // La/i9;

    public Vl(wX arg0, i9 arg1, i9 arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41d62b50  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v22;
            long v24;
            long v27;
            long v31;
            long v39;
            long v43;
            long v45;
            long v50;
            long v56;
            long v64;

        if (((int)(NativeSupport.raw(61751, v64))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v31 = env;
            NativeSupport.raw(a1, v27, 1, String.class);
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v43 = new Class[1];
            v43[0] = Vl.class;
            v45 = MethodType.methodType();
            v50 = new Object[8];
            v50[0] = v10;
            v50[1] = "toString";
            v50[2] = v45;
            v50[3] = Vl.class;
            v50[4] = "GT;HR;HX";
            v50[5] = v18;
            v50[6] = v22;
            v50[7] = v24;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 61751, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef41d635d0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v25;
            long v26;
            long v29;
            long v38;
            long v45;
            long v47;
            long v52;
            long v58;
            long v64;

        if (((int)(NativeSupport.raw(61752, v64))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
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
            v45[0] = Vl.class;
            v47 = MethodType.methodType();
            v52 = new Object[8];
            v52[0] = v12;
            v52[1] = "hashCode";
            v52[2] = v47;
            v52[3] = Vl.class;
            v52[4] = "GT;HR;HX";
            v52[5] = v20;
            v52[6] = v25;
            v52[7] = v26;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 61752, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef41d643f0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v23;
            long v28;
            long v29;
            long v32;
            long v36;
            long v44;
            long v52;
            long v56;
            long v58;
            long v64;
            long v71;
            long v75;

        if (((int)(NativeSupport.raw(61753, v71))) == 0) {
            v14 = Object.lookup();
            return false;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v36 = env;
            NativeSupport.raw(a1, v32, 1, String.class);
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return false;
            v75 = v14.findStatic();
            v52 = new Class[2];
            v52[0] = Vl.class;
            v52[0] = /*value unresolved*/ null;
            v56 = MethodType.methodType();
            v58 = new Object[8];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v56;
            v58[3] = Vl.class;
            v58[4] = "GT;HR;HX";
            v58[5] = v23;
            v58[6] = v28;
            v58[7] = v29;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 61753, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef41d640f0  (()La/wX;)
    // lift confidence: high
    public wX GT() {
            return self.GT;
    }

    // native EA: 0x46ef41d641f0  (()La/i9;)
    // lift confidence: high
    public i9 HR() {
            return self.HR;
    }

    // native EA: 0x46ef41d642f0  (()La/i9;)
    // lift confidence: high
    public i9 HX() {
            return self.HX;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
