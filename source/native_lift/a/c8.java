package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/c8
public class c8 extends Record {

    private km U_; // La/km;
    private int hL; // I
    private CFl UQ; // La/CFl;
    private wb N7; // La/wb;

    public c8(km arg0, int arg1, CFl arg2, wb arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36dd1790  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v23;
            long v24;
            long v28;
            long v38;
            long v44;
            long v46;
            long v51;
            long v57;
            long v63;
            long v64;
            long v67;

        if (((int)(NativeSupport.raw(56674, v63))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v67 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            v64 = v10.findStatic();
            return null;
            v44 = new Class[1];
            v44[0] = c8.class;
            v46 = MethodType.methodType();
            v51 = new Object[9];
            v51[0] = v10;
            v51[1] = "toString";
            v51[2] = v46;
            v51[3] = c8.class;
            v51[4] = "U_;hL;UQ;N7";
            v51[5] = v18;
            v51[6] = v23;
            v51[7] = v24;
            v51[8] = v67;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 56674, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36dd2320  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v26;
            long v27;
            long v30;
            long v32;
            long v35;
            long v45;
            long v51;
            long v53;
            long v58;
            long v64;
            long v71;
            long v72;

        if (((int)(NativeSupport.raw(56676, v72))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = env;
            NativeSupport.raw(a1, Integer.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v45 = MethodType.methodType();
            v71 = v12.findStatic();
            v51 = new Class[1];
            v51[0] = c8.class;
            v53 = MethodType.methodType();
            v58 = new Object[9];
            v58[0] = v12;
            v58[1] = "hashCode";
            v58[2] = v53;
            v58[3] = c8.class;
            v58[4] = "U_;hL;UQ;N7";
            v58[5] = v20;
            v58[6] = v27;
            v58[7] = v30;
            v58[8] = v32;
            v72 = InternalUtil.invokeMethodHandle();
            v72 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(a1, 56676, v64);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef36dd2f10  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v27;
            long v29;
            long v33;
            long v42;
            long v51;
            long v54;
            long v56;
            long v58;
            long v64;
            long v70;
            long v72;

        if (((int)(NativeSupport.raw(56677, v70))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v72 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            v14.findStatic();
            v51 = new Class[2];
            v51[0] = c8.class;
            v54 = env;
            NativeSupport.raw(a1, v51, 1);
            v56 = MethodType.methodType();
            v58 = new Object[9];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v56;
            v58[3] = c8.class;
            v58[4] = "U_;hL;UQ;N7";
            v58[5] = v22;
            v58[6] = v27;
            v58[7] = v29;
            v58[8] = v72;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 56677, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef36dd3b90  (()La/km;)
    // lift confidence: high
    public km U_() {
            return self.U_;
    }

    // native EA: 0x46ef36dd3c90  (()I)
    // lift confidence: high
    public int hL() {
            return self.h;
    }

    // native EA: 0x46ef36dd3d90  (()La/CFl;)
    // lift confidence: high
    public CFl UQ() {
            return self.UQ;
    }

    // native EA: 0x46ef36dd3e90  (()La/wb;)
    // lift confidence: high
    public wb N7() {
            return self.N7;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
