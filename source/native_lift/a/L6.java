package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/L6
public class L6 extends Record {

    private boolean aZ; // Z
    private Object TV; // Ljava/lang/Object;
    private int Uq; // I
    private int U0; // I

    public L6(boolean arg0, Object arg1, int arg2, int arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bd7ce10  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v22;
            long v27;
            long v28;
            long v31;
            long v41;
            long v47;
            long v49;
            long v54;
            long v60;
            long v66;
            long v67;
            long v68;

        if (((int)(NativeSupport.raw(78532, v66))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = env;
            NativeSupport.raw(a1, Integer.class);
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v68 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v41 = MethodType.methodType();
            v67 = v10.findStatic();
            return null;
            v47 = new Class[1];
            v47[0] = L6.class;
            v49 = MethodType.methodType();
            v54 = new Object[9];
            v54[0] = v10;
            v54[1] = "toString";
            v54[2] = v49;
            v54[3] = L6.class;
            v54[4] = "aZ;TV;Uq;U0";
            v54[5] = v21;
            v54[6] = v22;
            v54[7] = v28;
            v54[8] = v68;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 78532, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3bd7d9e0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v24;
            long v29;
            long v30;
            long v31;
            long v34;
            long v44;
            long v50;
            long v52;
            long v57;
            long v63;
            long v67;
            long v69;
            long v70;
            long v74;

        if (((int)(NativeSupport.raw(78533, v69))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = env;
            NativeSupport.raw(a1, Integer.class);
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            v67 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v34 = new Class[6];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = TypeDescriptor.class;
            v34[3] = Class.class;
            v34[4] = String.class;
            v34[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            v70 = v12.findStatic();
            v50 = new Class[1];
            v50[0] = L6.class;
            v52 = MethodType.methodType();
            v57 = new Object[9];
            v57[0] = v12;
            v57[1] = "hashCode";
            v57[2] = v52;
            v57[3] = L6.class;
            v57[4] = "aZ;TV;Uq;U0";
            v57[5] = v23;
            v57[6] = v24;
            v57[7] = v30;
            v57[8] = v74;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 78533, v63);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3bd7e600  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v26;
            long v31;
            long v32;
            long v35;
            long v38;
            long v47;
            long v54;
            long v58;
            long v60;
            long v66;
            long v73;
            long v74;
            long v77;

        if (((int)(NativeSupport.raw(78534, v73))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            NativeSupport.raw(a1, Integer.class);
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v35 = new Class[6];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v47 = MethodType.methodType();
            return false;
            v77 = v14.findStatic();
            v54 = new Class[2];
            v54[0] = L6.class;
            v54[1] = Object.class;
            v58 = MethodType.methodType();
            v60 = new Object[9];
            v60[0] = v14;
            v60[1] = "equals";
            v60[2] = v58;
            v60[3] = L6.class;
            v60[4] = "aZ;TV;Uq;U0";
            v60[5] = v25;
            v60[6] = v26;
            v60[7] = v32;
            v60[8] = v74;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 78534, v66);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3bd7f2a0  (()Z)
    // lift confidence: high
    public boolean aZ() {
            return (self.aZ != 0);
    }

    // native EA: 0x46ef3bd7f3a0  (()Ljava/lang/Object;)
    // lift confidence: high
    public Object TV() {
            return self.TV;
    }

    // native EA: 0x46ef3bd7f4a0  (()I)
    // lift confidence: high
    public int Uq() {
            return self.Uq;
    }

    // native EA: 0x46ef3bd7f5a0  (()I)
    // lift confidence: high
    public int U0() {
            return self.U0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
