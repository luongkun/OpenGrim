package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Hj
public class Hj extends Record {

    private JZ sI; // La/JZ;
    private kj O6; // La/kj;
    private int rj; // I
    private long lV; // J

    public Hj(JZ arg0, kj arg1, int arg2, long arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a208020  (()Z)
    // lift confidence: high
    public boolean P() {
        if (self.O6 != 0) {
            self.O6.a();
        }
            return (self.O6.a() != 0);
    }

    // native EA: 0x46ef3a2082a0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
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

        if (((int)(NativeSupport.raw(80942, v65))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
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
            v46[0] = Hj.class;
            v48 = MethodType.methodType();
            v53 = new Object[9];
            v53[0] = v10;
            v53[1] = "toString";
            v53[2] = v48;
            v53[3] = Hj.class;
            v53[4] = "sI;O6;rj;lV";
            v53[5] = v18;
            v53[6] = v20;
            v53[7] = v24;
            v53[8] = v69;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 80942, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a208e80  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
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

        if (((int)(NativeSupport.raw(80944, v66))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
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
            v48[0] = Hj.class;
            v50 = MethodType.methodType();
            v54 = new Object[9];
            v54[0] = v12;
            v54[1] = "hashCode";
            v54[2] = v50;
            v54[3] = Hj.class;
            v54[4] = "sI;O6;rj;lV";
            v54[5] = v20;
            v54[6] = v22;
            v54[7] = v26;
            v54[8] = v71;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 80944, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3a209b00  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v25;
            long v34;
            long v35;
            long v44;
            long v52;
            long v55;
            long v57;
            long v59;
            long v65;
            long v71;
            long v78;
            long v79;

        if (((int)(NativeSupport.raw(80946, v71))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v34 = env;
            v35 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Hj.class, "lV", Long.TYPE);
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return false;
            v14.findStatic();
            v52 = new Class[2];
            v52[0] = Hj.class;
            v55 = env;
            NativeSupport.raw(a1, v52, 1);
            v57 = MethodType.methodType();
            v59 = new Object[9];
            v59[0] = v14;
            v59[1] = "equals";
            v59[2] = v57;
            v59[3] = Hj.class;
            v59[4] = "sI;O6;rj;lV";
            v59[5] = v22;
            v59[6] = v25;
            v59[7] = v79;
            v59[8] = v78;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 80946, v65);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3a20a7a0  (()La/JZ;)
    // lift confidence: high
    public JZ sI() {
            return self.sI;
    }

    // native EA: 0x46ef3a20a8a0  (()La/kj;)
    // lift confidence: high
    public kj O6() {
            return self.O6;
    }

    // native EA: 0x46ef3a20a9a0  (()I)
    // lift confidence: high
    public int rj() {
            return self.rj;
    }

    // native EA: 0x46ef3a20aaa0  (()J)
    // lift confidence: high
    public long lV() {
            return self.lV;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
