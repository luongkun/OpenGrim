package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/P0
public class P0 extends Record {

    private pd Xr; // La/pd;
    private int aI; // I
    private CJl nO; // La/CJl;
    private boolean vQ; // Z

    public P0(pd arg0, int arg1, CJl arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e7387f0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v23;
            long v24;
            long v30;
            long v40;
            long v46;
            long v48;
            long v53;
            long v59;
            long v65;
            long v66;
            long v69;

        if (((int)(NativeSupport.raw(70586, v65))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v69 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v66 = v10.findStatic();
            return null;
            v46 = new Class[1];
            v46[0] = P0.class;
            v48 = MethodType.methodType();
            v53 = new Object[9];
            v53[0] = v10;
            v53[1] = "toString";
            v53[2] = v48;
            v53[3] = P0.class;
            v53[4] = "Xr;aI;nO;vQ";
            v53[5] = v18;
            v53[6] = v23;
            v53[7] = v24;
            v53[8] = v69;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 70586, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3e7393d0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v25;
            long v26;
            long v32;
            long v41;
            long v48;
            long v50;
            long v54;
            long v60;
            long v66;
            long v70;
            long v71;

        if (((int)(NativeSupport.raw(70587, v66))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v71 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v41 = MethodType.methodType();
            return 0;
            v70 = v12.findStatic();
            v48 = new Class[1];
            v48[0] = P0.class;
            v50 = MethodType.methodType();
            v54 = new Object[9];
            v54[0] = v12;
            v54[1] = "hashCode";
            v54[2] = v50;
            v54[3] = P0.class;
            v54[4] = "Xr;aI;nO;vQ";
            v54[5] = v20;
            v54[6] = v25;
            v54[7] = v26;
            v54[8] = v71;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 70587, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3e73a050  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v27;
            long v33;
            long v36;
            long v46;
            long v51;
            long v55;
            long v58;
            long v64;
            long v69;
            long v71;
            long v76;
            long v77;
            long v80;

        if (((int)(NativeSupport.raw(70590, v71))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = env;
            v69 = NativeSupport.raw(a1, Boolean.class);
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v36 = new Class[6];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v46 = MethodType.methodType();
            return false;
            v76 = v14.findStatic();
            v51 = new Class[2];
            v51[0] = P0.class;
            v51[1] = Object.class;
            v55 = MethodType.methodType();
            v58 = new Object[9];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v55;
            v58[3] = P0.class;
            v58[4] = "Xr;aI;nO;vQ";
            v58[5] = v22;
            v58[6] = v27;
            v58[7] = v80;
            v58[8] = v77;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 70590, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3e73acc0  (()La/pd;)
    // lift confidence: high
    public pd Xr() {
            return self.Xr;
    }

    // native EA: 0x46ef3e73adc0  (()I)
    // lift confidence: high
    public int aI() {
            return self.aI;
    }

    // native EA: 0x46ef3e73aec0  (()La/CJl;)
    // lift confidence: high
    public CJl nO() {
            return self.nO;
    }

    // native EA: 0x46ef3e73afc0  (()Z)
    // lift confidence: high
    public boolean vQ() {
            return (self.vQ != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
