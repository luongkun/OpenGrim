package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CEU
public class CEU extends Record {

    private long kO; // J
    private boolean ex; // Z

    public CEU(long arg0, boolean arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3719a0a0  ((JZ)La/CEU;)
    // lift confidence: low
    public static CEU p(long arg0, boolean arg1) {
            long v9;

        v9 = new CEU();
        if (v9 != 0) {
            super.<init>(arg0);
        }
            return v9 = new CEU();
    }

    // native EA: 0x46ef3719a190  (()La/CEU;)
    // lift confidence: low
    public static CEU f() {
            long v4;

        v4 = new CEU();
        if (v4 != 0) {
            super.<init>(&(-1));
        }
            return v4 = new CEU();
    }

    // native EA: 0x46ef3719a270  (()Z)
    // lift confidence: high
    public boolean ep() {
            return (self.kO != 0);
    }

    // native EA: 0x46ef3719a370  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v25;
            long v29;
            long v38;
            long v41;
            long v43;
            long v46;
            long v52;
            long v58;

        if (((int)(NativeSupport.raw(91827, v58))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v41 = new Class[1];
            v41[0] = CEU.class;
            v43 = MethodType.methodType();
            v46 = new Object[7];
            v46[0] = v10;
            v46[1] = "toString";
            v46[2] = v43;
            v46[3] = CEU.class;
            v46[4] = "kO;ex";
            v46[5] = v21;
            v46[6] = v25;
            v58 = InternalUtil.invokeMethodHandle();
            v58 = InternalUtil.spreadOf();
            v52 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(env, 91827, v52);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3719ae10  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v27;
            long v31;
            long v40;
            long v49;
            long v51;
            long v54;
            long v60;
            long v66;

        if (((int)(NativeSupport.raw(91828, v66))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v12.findStatic();
            v49 = new Class[1];
            v49[0] = CEU.class;
            v51 = MethodType.methodType();
            v54 = new Object[7];
            v54[0] = v12;
            v54[1] = "hashCode";
            v54[2] = v51;
            v54[3] = CEU.class;
            v54[4] = "kO;ex";
            v54[5] = v23;
            v54[6] = v27;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 91828, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef3719b940  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v30;
            long v31;
            long v34;
            long v44;
            long v48;
            long v52;
            long v55;
            long v61;
            long v66;
            long v68;
            long v70;

        if (((int)(NativeSupport.raw(91829, v68))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = env;
            v66 = NativeSupport.raw(a1, Boolean.class);
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v34 = new Class[6];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = TypeDescriptor.class;
            v34[3] = Class.class;
            v34[4] = String.class;
            v34[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return false;
            v70 = v14.findStatic();
            v48 = new Class[2];
            v48[0] = CEU.class;
            v48[1] = Object.class;
            v52 = MethodType.methodType();
            v55 = new Object[7];
            v55[0] = v14;
            v55[1] = "equals";
            v55[2] = v52;
            v55[3] = CEU.class;
            v55[4] = "kO;ex";
            v55[5] = v25;
            v55[6] = v31;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 91829, v61);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3719c440  (()J)
    // lift confidence: high
    public long kO() {
            return self.kO;
    }

    // native EA: 0x46ef3719c540  (()Z)
    // lift confidence: high
    public boolean ex() {
            return (self.ex != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
