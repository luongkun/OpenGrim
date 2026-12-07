package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CPa
public class CPa extends Record {

    private boolean iB; // Z
    private String fl; // Ljava/lang/String;
    private CEm bj; // La/CEm;
    private long Hw; // J

    public CPa(boolean arg0, String arg1, CEm arg2, long arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37ac0100  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v22;
            long v23;
            long v29;
            long v30;
            long v33;
            long v42;
            long v46;
            long v48;
            long v52;
            long v58;
            long v65;
            long v68;

        if (((int)(NativeSupport.raw(86619, v65))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v68 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = env;
            v30 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CPa.class, "Hw", Long.TYPE);
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v46 = new Class[1];
            v46[0] = CPa.class;
            v48 = MethodType.methodType();
            v52 = new Object[9];
            v52[0] = v10;
            v52[1] = "toString";
            v52[2] = v48;
            v52[3] = CPa.class;
            v52[4] = "iB;fl;bj;Hw";
            v52[5] = v21;
            v52[6] = v22;
            v52[7] = v23;
            v52[8] = v68;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 86619, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37ac0cf0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v24;
            long v25;
            long v31;
            long v32;
            long v35;
            long v44;
            long v51;
            long v53;
            long v55;
            long v61;
            long v66;
            long v71;

        if (((int)(NativeSupport.raw(86623, v66))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v71 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CPa.class, "Hw", Long.TYPE);
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v51 = new Class[1];
            v51[0] = CPa.class;
            v53 = MethodType.methodType();
            v55 = new Object[9];
            v55[0] = v12;
            v55[1] = "hashCode";
            v55[2] = v53;
            v55[3] = CPa.class;
            v55[4] = "iB;fl;bj;Hw";
            v55[5] = v23;
            v55[6] = v24;
            v55[7] = v25;
            v55[8] = v71;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 86623, v61);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37ac1990  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v26;
            long v27;
            long v33;
            long v36;
            long v45;
            long v52;
            long v56;
            long v58;
            long v64;
            long v71;
            long v74;
            long v75;

        if (((int)(NativeSupport.raw(86624, v71))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v33 = new Class[6];
            v36 = env;
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v45 = MethodType.methodType();
            return false;
            v74 = v14.findStatic();
            v52 = new Class[2];
            v52[0] = CPa.class;
            v52[1] = Object.class;
            v56 = MethodType.methodType();
            v58 = new Object[9];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v56;
            v58[3] = CPa.class;
            v58[4] = "iB;fl;bj;Hw";
            v58[5] = v25;
            v58[6] = v26;
            v58[7] = v27;
            v58[8] = v75;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 86624, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37ac2640  (()Z)
    // lift confidence: high
    public boolean iB() {
            return (self.iB != 0);
    }

    // native EA: 0x46ef37ac2740  (()Ljava/lang/String;)
    // lift confidence: high
    public String fl() {
            return self.fl;
    }

    // native EA: 0x46ef37ac2840  (()La/CEm;)
    // lift confidence: high
    public CEm bj() {
            return self.bj;
    }

    // native EA: 0x46ef37ac2940  (()J)
    // lift confidence: high
    public long Hw() {
            return self.Hw;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
