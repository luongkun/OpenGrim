package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/lY
public class lY extends Record {

    private aS aK; // La/aS;
    private CharSequence Aw; // Ljava/lang/CharSequence;
    private LM Cv; // La/LM;
    private boolean Uc; // Z

    public lY(aS arg0, CharSequence arg1, LM arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3be738e0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v27;
            long v36;
            long v42;
            long v44;
            long v48;
            long v54;
            long v60;
            long v62;

        if (((int)(NativeSupport.raw(31278, v60))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v62 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            v10.findStatic();
            return null;
            v42 = new Class[1];
            v42[0] = lY.class;
            v44 = MethodType.methodType();
            v48 = new Object[9];
            v48[0] = v10;
            v48[1] = "toString";
            v48[2] = v44;
            v48[3] = lY.class;
            v48[4] = "aK;Aw;Cv;Uc";
            v48[5] = v18;
            v48[6] = v20;
            v48[7] = v21;
            v48[8] = v62;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 31278, v54);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3be74480  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v29;
            long v38;
            long v47;
            long v49;
            long v53;
            long v59;
            long v65;
            long v67;

        if (((int)(NativeSupport.raw(31279, v65))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v67 = MethodHandleNatives.linkMethodHandleConstant();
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
            v47[0] = lY.class;
            v49 = MethodType.methodType();
            v53 = new Object[9];
            v53[0] = v12;
            v53[1] = "hashCode";
            v53[2] = v49;
            v53[3] = lY.class;
            v53[4] = "aK;Aw;Cv;Uc";
            v53[5] = v20;
            v53[6] = v22;
            v53[7] = v23;
            v53[8] = v67;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 31279, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3be750b0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v26;
            long v31;
            long v37;
            long v47;
            long v54;
            long v58;
            long v60;
            long v66;
            long v73;
            long v75;
            long v77;

        if (((int)(NativeSupport.raw(31280, v73))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            v77 = NativeSupport.raw(a1, Boolean.class);
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v37 = new Class[6];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = TypeDescriptor.class;
            v37[3] = Class.class;
            v37[4] = String.class;
            v37[5] = MethodHandle[].class;
            v47 = MethodType.methodType();
            v75 = v14.findStatic();
            v54 = new Class[2];
            v54[0] = lY.class;
            v54[0] = /*value unresolved*/ null;
            v58 = MethodType.methodType();
            v60 = new Object[9];
            v60[0] = v14;
            v60[1] = "equals";
            v60[2] = v58;
            v60[3] = lY.class;
            v60[4] = "aK;Aw;Cv;Uc";
            v60[5] = v22;
            v60[6] = v24;
            v60[7] = v26;
            v60[8] = v77;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 31280, v66);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3be75ce0  (()La/aS;)
    // lift confidence: high
    public aS aK() {
            return self.aK;
    }

    // native EA: 0x46ef3be75de0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence Aw() {
            return self.Aw;
    }

    // native EA: 0x46ef3be75ee0  (()La/LM;)
    // lift confidence: high
    public LM Cv() {
            return self.Cv;
    }

    // native EA: 0x46ef3be75fe0  (()Z)
    // lift confidence: high
    public boolean Uc() {
            return (self.Uc != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
