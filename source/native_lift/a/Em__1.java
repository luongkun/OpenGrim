package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Em
public class Em extends Record {

    private MK yZ; // La/MK;
    private int XB; // I
    static Em j; // La/Em;

    public Em(MK arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3857aa00  ((La/MK;I)Z)
    // lift confidence: high
     boolean S(MK arg0, int arg1) {
            return (self.XB != 0);
    }

    // native EA: 0x46ef3857ac60  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v23;
            long v27;
            long v36;
            long v39;
            long v41;
            long v44;
            long v50;
            long v56;

        if (((int)(NativeSupport.raw(83530, v56))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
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
            v39[0] = Em.class;
            v41 = MethodType.methodType();
            v44 = new Object[7];
            v44[0] = v10;
            v44[1] = "toString";
            v44[2] = v41;
            v44[3] = Em.class;
            v44[4] = "yZ;XB";
            v44[5] = v18;
            v44[6] = v23;
            v56 = InternalUtil.invokeMethodHandle();
            v56 = InternalUtil.spreadOf();
            v50 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 83530, v50);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3857b6b0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v26;
            long v27;
            long v30;
            long v40;
            long v46;
            long v48;
            long v51;
            long v57;
            long v62;
            long v64;

        if (((int)(NativeSupport.raw(83531, v64))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = env;
            v62 = NativeSupport.raw(a1, Integer.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v12.findStatic();
            v46 = new Class[1];
            v46[0] = Em.class;
            v48 = MethodType.methodType();
            v51 = new Object[7];
            v51[0] = v12;
            v51[1] = "hashCode";
            v51[2] = v48;
            v51[3] = Em.class;
            v51[4] = "yZ;XB";
            v51[5] = v20;
            v51[6] = v27;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 83531, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3857c150  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v27;
            long v30;
            long v31;
            long v40;
            long v47;
            long v51;
            long v53;
            long v59;
            long v66;

        if (((int)(NativeSupport.raw(83532, v66))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v30 = env;
            v31 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Em.class, "XB", Integer.TYPE);
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            return false;
            v14.findStatic();
            v47 = new Class[2];
            v47[0] = Em.class;
            v47[0] = /*value unresolved*/ null;
            v51 = MethodType.methodType();
            v53 = new Object[7];
            v53[0] = v14;
            v53[1] = "equals";
            v53[2] = v51;
            v53[3] = Em.class;
            v53[4] = "yZ;XB";
            v53[5] = v22;
            v53[6] = v27;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 83532, v59);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3857cc60  (()La/MK;)
    // lift confidence: high
    public MK yZ() {
            return self.yZ;
    }

    // native EA: 0x46ef3857cd60  (()I)
    // lift confidence: high
    public int XB() {
            return self.XB;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3857ce60  (()V)
    // lift confidence: low
    private static void _530d3dcc8dabdce040f898f3c3a61df0() {
            long v4;

        v4 = new Em();
        if (v4 != 0) {
            super.<init>(&0);
            Em.j = v4;
        }
    }

}
