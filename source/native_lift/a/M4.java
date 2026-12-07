package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/M4
public class M4 extends Record {

    private long Mr; // J
    private int aQ; // I
    private int aA; // I
    private boolean Ly; // Z
    private int aR; // I

    public M4(long arg0, int arg1, int arg2, boolean arg3, int arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3be76130  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v23;
            long v28;
            long v29;
            long v30;
            long v39;
            long v49;
            long v53;
            long v55;
            long v59;
            long v65;
            long v72;
            long v78;
            long v79;

        if (((int)(NativeSupport.raw(78423, v72))) == 0) {
            v10 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            NativeSupport.raw(a1, Integer.class);
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v39 = new Class[6];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = TypeDescriptor.class;
            v39[3] = Class.class;
            v39[4] = String.class;
            v39[5] = MethodHandle[].class;
            v49 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v53 = new Class[1];
            v53[0] = M4.class;
            v55 = MethodType.methodType();
            v59 = new Object[10];
            v59[0] = v10;
            v59[1] = "toString";
            v59[2] = v55;
            v59[3] = M4.class;
            v59[4] = "Mr;aQ;aA;Ly;aR";
            v59[5] = v23;
            v59[6] = v29;
            v59[7] = v30;
            v59[8] = v79;
            v59[9] = v78;
            v72 = InternalUtil.invokeMethodHandle();
            v72 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(a1, 78423, v65);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3be76e50  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v25;
            long v30;
            long v31;
            long v32;
            long v40;
            long v43;
            long v46;
            long v56;
            long v62;
            long v64;
            long v69;
            long v75;
            long v80;
            long v83;
            long v88;
            long v90;

        if (((int)(NativeSupport.raw(78426, v83))) == 0) {
            v12 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = env;
            NativeSupport.raw(a1, Integer.class);
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            v90 = MethodHandleNatives.linkMethodHandleConstant();
            v40 = env;
            v80 = NativeSupport.raw(a1, Integer.class);
            v88 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v43 = new Class[6];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = TypeDescriptor.class;
            v43[3] = Class.class;
            v43[4] = String.class;
            v43[5] = MethodHandle[].class;
            v56 = MethodType.methodType();
            v12.findStatic();
            v62 = new Class[1];
            v62[0] = M4.class;
            v64 = MethodType.methodType();
            v69 = new Object[10];
            v69[0] = v12;
            v69[1] = "hashCode";
            v69[2] = v64;
            v69[3] = M4.class;
            v69[4] = "Mr;aQ;aA;Ly;aR";
            v69[5] = v25;
            v69[6] = v31;
            v69[7] = v32;
            v69[8] = v90;
            v69[9] = v88;
            v83 = InternalUtil.invokeMethodHandle();
            v83 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(a1, 78426, v75);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3be77bc0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v30;
            long v31;
            long v32;
            long v41;
            long v51;
            long v58;
            long v61;
            long v63;
            long v65;
            long v71;
            long v76;
            long v83;
            long v84;

        if (((int)(NativeSupport.raw(78428, v76))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = env;
            NativeSupport.raw(a1, Integer.class);
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v41 = new Class[6];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = TypeDescriptor.class;
            v41[3] = Class.class;
            v41[4] = String.class;
            v41[5] = MethodHandle[].class;
            v51 = MethodType.methodType();
            return false;
            v14.findStatic();
            v58 = new Class[2];
            v58[0] = M4.class;
            v61 = env;
            NativeSupport.raw(a1, v58, 1);
            v63 = MethodType.methodType();
            v65 = new Object[10];
            v65[0] = v14;
            v65[1] = "equals";
            v65[2] = v63;
            v65[3] = M4.class;
            v65[4] = "Mr;aQ;aA;Ly;aR";
            v65[5] = v25;
            v65[6] = v31;
            v65[7] = v32;
            v65[8] = v84;
            v65[9] = v83;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 78428, v71);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3be789a0  (()J)
    // lift confidence: high
    public long Mr() {
            return self.Mr;
    }

    // native EA: 0x46ef3be78aa0  (()I)
    // lift confidence: high
    public int aQ() {
            return self.aQ;
    }

    // native EA: 0x46ef3be78ba0  (()I)
    // lift confidence: high
    public int aA() {
            return self.aA;
    }

    // native EA: 0x46ef3be78ca0  (()Z)
    // lift confidence: high
    public boolean Ly() {
            return (self.Ly != 0);
    }

    // native EA: 0x46ef3be78da0  (()I)
    // lift confidence: high
    public int aR() {
            return self.aR;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
