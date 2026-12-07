package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/_N
public class _N extends Record {

    private int[] dH; // [I
    private int[] dX; // [I
    private yR x1; // La/yR;

    public _N(int[] arg0, int[] arg1, yR arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4354b870  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v22;
            long v25;
            long v26;
            long v36;
            long v42;
            long v44;
            long v49;
            long v55;
            long v62;
            long v63;

        if (((int)(NativeSupport.raw(59884, v62))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v25 = env;
            v26 = NativeSupport.raw(a1, 6, Class.class, 0, 1, _N.class, "x1", yR.class);
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = TypeDescriptor.class;
            v26[3] = Class.class;
            v26[4] = String.class;
            v26[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            v63 = v10.findStatic();
            return null;
            v42 = new Class[1];
            v42[0] = _N.class;
            v44 = MethodType.methodType();
            v49 = new Object[8];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v44;
            v49[3] = _N.class;
            v49[4] = "dH;dX;x1";
            v49[5] = v18;
            v49[6] = v20;
            v49[7] = v22;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(a1, 59884, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef4354c2e0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v24;
            long v27;
            long v36;
            long v44;
            long v46;
            long v50;
            long v56;
            long v63;

        if (((int)(NativeSupport.raw(59885, v63))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v44 = new Class[1];
            v44[0] = _N.class;
            v46 = MethodType.methodType();
            v50 = new Object[8];
            v50[0] = v12;
            v50[1] = "hashCode";
            v50[2] = v46;
            v50[3] = _N.class;
            v50[4] = "dH;dX;x1";
            v50[5] = v20;
            v50[6] = v22;
            v50[7] = v24;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 59885, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef4354cdf0  ((Ljava/lang/Object;)Z)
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

        if (((int)(NativeSupport.raw(59902, v65))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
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
            v46[0] = _N.class;
            v46[0] = /*value unresolved*/ null;
            v50 = MethodType.methodType();
            v52 = new Object[8];
            v52[0] = v14;
            v52[1] = "equals";
            v52[2] = v50;
            v52[3] = _N.class;
            v52[4] = "dH;dX;x1";
            v52[5] = v22;
            v52[6] = v24;
            v52[7] = v26;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 59902, v58);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef4354d940  (()[I)
    // lift confidence: high
    public int[] dH() {
            return self.dH;
    }

    // native EA: 0x46ef4354da40  (()[I)
    // lift confidence: high
    public int[] dX() {
            return self.dX;
    }

    // native EA: 0x46ef4354db40  (()La/yR;)
    // lift confidence: high
    public yR x1() {
            return self.x1;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
