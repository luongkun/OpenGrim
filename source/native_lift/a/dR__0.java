package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/dR
public class dR extends Record implements Oo {

    private String Wa; // Ljava/lang/String;

    public dR(String arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef381d2cc0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v20;
            long v24;
            long v31;
            long v37;
            long v39;
            long v43;
            long v49;
            long v55;

        if (((int)(NativeSupport.raw(55694, v55))) == 0) {
            v10 = Object.lookup();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = new Class[6];
            v24[0] = MethodHandles.Lookup.class;
            v24[1] = String.class;
            v24[2] = TypeDescriptor.class;
            v24[3] = Class.class;
            v24[4] = String.class;
            v24[5] = MethodHandle[].class;
            v31 = MethodType.methodType();
            v10.findStatic();
            v37 = new Class[1];
            v37[0] = dR.class;
            v39 = MethodType.methodType();
            v43 = new Object[6];
            v43[0] = v10;
            v43[1] = "toString";
            v43[2] = v39;
            v43[3] = dR.class;
            v43[4] = "Wa";
            v43[5] = v20;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v49 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 55694, v49);
        }
        v5 = new Object[1];
        v5[0] = self;
            return InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef381d17f0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v22;
            long v26;
            long v34;
            long v43;
            long v45;
            long v49;
            long v55;
            long v61;

        if (((int)(NativeSupport.raw(55692, v61))) == 0) {
            v12 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = new Class[6];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = TypeDescriptor.class;
            v26[3] = Class.class;
            v26[4] = String.class;
            v26[5] = MethodHandle[].class;
            v34 = MethodType.methodType();
            v12.findStatic();
            v43 = new Class[1];
            v43[0] = dR.class;
            v45 = MethodType.methodType();
            v49 = new Object[6];
            v49[0] = v12;
            v49[1] = "hashCode";
            v49[2] = v45;
            v49[3] = dR.class;
            v49[4] = "Wa";
            v49[5] = v22;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(env, 55692, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef381d21f0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v30;
            long v38;
            long v45;
            long v49;
            long v51;
            long v57;
            long v64;
            long v68;

        if (((int)(NativeSupport.raw(55693, v64))) == 0) {
            v14 = Object.lookup();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return false;
            v68 = v14.findStatic();
            v45 = new Class[2];
            v45[0] = dR.class;
            v45[0] = /*value unresolved*/ null;
            v49 = MethodType.methodType();
            v51 = new Object[6];
            v51[0] = v14;
            v51[1] = "equals";
            v51[2] = v49;
            v51[3] = dR.class;
            v51[4] = "Wa";
            v51[5] = v26;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 55693, v57);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef381d2bc0  (()Ljava/lang/String;)
    // lift confidence: high
    public String Wa() {
            return self.Wa;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
