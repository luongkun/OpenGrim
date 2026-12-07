package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Tq
public class Tq extends Record {

    private kj h5; // La/kj;
    private boolean qB; // Z
    private int ik; // I
    private boolean qy; // Z
    private boolean q_; // Z

    public Tq(kj arg0, boolean arg1, int arg2, boolean arg3, boolean arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4095e940  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v23;
            long v27;
            long v32;
            long v35;
            long v45;
            long v51;
            long v53;
            long v58;
            long v64;
            long v70;
            long v71;
            long v72;
            long v77;

        if (((int)(NativeSupport.raw(62483, v70))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = env;
            NativeSupport.raw(a1, Boolean.class);
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            v72 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v45 = MethodType.methodType();
            v71 = v10.findStatic();
            return null;
            v51 = new Class[1];
            v51[0] = Tq.class;
            v53 = MethodType.methodType();
            v58 = new Object[10];
            v58[0] = v10;
            v58[1] = "toString";
            v58[2] = v53;
            v58[3] = Tq.class;
            v58[4] = "h5;qB;ik;qy;q_";
            v58[5] = v18;
            v58[6] = v23;
            v58[7] = v27;
            v58[8] = v77;
            v58[9] = v72;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 62483, v64);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef4095f620  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v25;
            long v29;
            long v34;
            long v37;
            long v46;
            long v53;
            long v55;
            long v57;
            long v63;
            long v68;
            long v70;
            long v75;

        if (((int)(NativeSupport.raw(62484, v68))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v34 = env;
            NativeSupport.raw(a1, Boolean.class);
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v70 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v37 = new Class[6];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = TypeDescriptor.class;
            v37[3] = Class.class;
            v37[4] = String.class;
            v37[5] = MethodHandle[].class;
            v46 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v53 = new Class[1];
            v53[0] = Tq.class;
            v55 = MethodType.methodType();
            v57 = new Object[10];
            v57[0] = v12;
            v57[1] = "hashCode";
            v57[2] = v55;
            v57[3] = Tq.class;
            v57[4] = "h5;qB;ik;qy;q_";
            v57[5] = v20;
            v57[6] = v25;
            v57[7] = v29;
            v57[8] = v75;
            v57[9] = v70;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 62484, v63);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef40960390  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v27;
            long v31;
            long v36;
            long v37;
            long v40;
            long v41;
            long v44;
            long v53;
            long v60;
            long v63;
            long v65;
            long v67;
            long v73;
            long v78;
            long v81;
            long v82;
            long v83;
            long v88;

        if (((int)(NativeSupport.raw(62485, v82))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v36 = env;
            NativeSupport.raw(a1, Boolean.class);
            v88 = MethodHandleNatives.linkMethodHandleConstant();
            v37 = env;
            v78 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v40 = env;
            v41 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Tq.class, "q_", v78);
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = TypeDescriptor.class;
            v41[3] = Class.class;
            v41[4] = String.class;
            v41[5] = MethodHandle[].class;
            v53 = MethodType.methodType();
            v83 = v14.findStatic();
            v60 = new Class[2];
            v60[0] = Tq.class;
            v63 = env;
            NativeSupport.raw(a1, v60, 1);
            v65 = MethodType.methodType();
            v67 = new Object[10];
            v67[0] = v14;
            v67[1] = "equals";
            v67[2] = v65;
            v67[3] = Tq.class;
            v67[4] = "h5;qB;ik;qy;q_";
            v67[5] = v22;
            v67[6] = v27;
            v67[7] = v31;
            v67[8] = v88;
            v67[9] = v81;
            v82 = InternalUtil.invokeMethodHandle();
            v82 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(a1, 62485, v73);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef40961100  (()La/kj;)
    // lift confidence: high
    public kj h5() {
            return self.h5;
    }

    // native EA: 0x46ef40961200  (()Z)
    // lift confidence: high
    public boolean qB() {
            return (self.qB != 0);
    }

    // native EA: 0x46ef40961300  (()I)
    // lift confidence: high
    public int ik() {
            return self.ik;
    }

    // native EA: 0x46ef40961400  (()Z)
    // lift confidence: high
    public boolean qy() {
            return (self.qy != 0);
    }

    // native EA: 0x46ef40961500  (()Z)
    // lift confidence: high
    public boolean q_() {
            return (self.q_ != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
