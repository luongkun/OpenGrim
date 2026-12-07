package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CEu
public class CEu extends Record {

    private CuF _H; // La/CuF;
    private CuF _M; // La/CuF;

    public CEu(CuF arg0, CuF arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37197c10  (()La/CEu;)
    // lift confidence: low
    public static CEu x() {
            long v4;

        v4 = new CEu();
        if (v4 != 0) {
            super.<init>(&0);
        }
            return v4 = new CEu();
    }

    // native EA: 0x46ef37197ce0  ((La/CuF;La/CuF;)La/CEu;)
    // lift confidence: low
    public static CEu Z(CuF arg0, CuF arg1) {
            long v9;

        v9 = new CEu();
        if (v9 != 0) {
            super.<init>(arg0, arg1);
        }
            return v9 = new CEu();
    }

    // native EA: 0x46ef37197dc0  (()Z)
    // lift confidence: high
    public boolean D() {
            return (self._M != 0);
    }

    // native EA: 0x46ef37197f70  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v20;
            long v23;
            long v27;
            long v36;
            long v39;
            long v41;
            long v43;
            long v49;
            long v55;

        if (((int)(NativeSupport.raw(91284, v55))) == 0) {
            v10 = Object.lookup();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v39 = new Class[1];
            v39[0] = CEu.class;
            v41 = MethodType.methodType();
            v43 = new Object[7];
            v43[0] = v10;
            v43[1] = "toString";
            v43[2] = v41;
            v43[3] = CEu.class;
            v43[4] = "_H;_M";
            v43[5] = v20;
            v43[6] = v23;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v49 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 91284, v49);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37198940  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v22;
            long v25;
            long v29;
            long v38;
            long v47;
            long v49;
            long v53;
            long v59;
            long v64;

        if (((int)(NativeSupport.raw(91285, v64))) == 0) {
            v12 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            v12.findStatic();
            v47 = new Class[1];
            v47[0] = CEu.class;
            v49 = MethodType.methodType();
            v53 = new Object[7];
            v53[0] = v12;
            v53[1] = "hashCode";
            v53[2] = v49;
            v53[3] = CEu.class;
            v53[4] = "_H;_M";
            v53[5] = v22;
            v53[6] = v25;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 91285, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef371993b0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v24;
            long v26;
            long v29;
            long v30;
            long v39;
            long v47;
            long v50;
            long v52;
            long v54;
            long v60;
            long v65;

        if (((int)(NativeSupport.raw(91286, v65))) == 0) {
            v14 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v29 = env;
            v30 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CEu.class, "_M", CuF.class);
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v14.findStatic();
            v47 = new Class[2];
            v47[0] = CEu.class;
            v50 = env;
            NativeSupport.raw(a1, v47, 1);
            v52 = MethodType.methodType();
            v54 = new Object[7];
            v54[0] = v14;
            v54[1] = "equals";
            v54[2] = v52;
            v54[3] = CEu.class;
            v54[4] = "_H;_M";
            v54[5] = v24;
            v54[6] = v26;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 91286, v60);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37199e50  (()La/CuF;)
    // lift confidence: high
    public CuF _H() {
            return self._H;
    }

    // native EA: 0x46ef37199f50  (()La/CuF;)
    // lift confidence: high
    public CuF _M() {
            return self._M;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
