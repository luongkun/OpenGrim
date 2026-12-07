package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CEe
public class CEe extends Record {

    private boolean v_; // Z
    private boolean vT; // Z
    private UUID fg; // Ljava/util/UUID;

    public CEe(boolean arg0, boolean arg1, UUID arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3701a140  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v25;
            long v28;
            long v38;
            long v42;
            long v44;
            long v48;
            long v54;
            long v59;

        if (((int)(NativeSupport.raw(91648, v59))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v42 = new Class[1];
            v42[0] = CEe.class;
            v44 = MethodType.methodType();
            v48 = new Object[8];
            v48[0] = v10;
            v48[1] = "toString";
            v48[2] = v44;
            v48[3] = CEe.class;
            v48[4] = "v_;vT;fg";
            v48[5] = v22;
            v48[6] = v23;
            v48[7] = v25;
            v59 = InternalUtil.invokeMethodHandle();
            v59 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v59);
            v59 = sub_46EF4360ED20(env, 91648, v54);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3701ac20  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v27;
            long v30;
            long v40;
            long v47;
            long v49;
            long v52;
            long v58;
            long v62;

        if (((int)(NativeSupport.raw(91651, v62))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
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
            return 0;
            v12.findStatic();
            v47 = new Class[1];
            v47[0] = CEe.class;
            v49 = MethodType.methodType();
            v52 = new Object[8];
            v52[0] = v12;
            v52[1] = "hashCode";
            v52[2] = v49;
            v52[3] = CEe.class;
            v52[4] = "v_;vT;fg";
            v52[5] = v24;
            v52[6] = v25;
            v52[7] = v27;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 91651, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3701b7a0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v27;
            long v29;
            long v31;
            long v34;
            long v44;
            long v51;
            long v54;
            long v56;
            long v60;
            long v66;
            long v74;
            long v75;

        if (((int)(NativeSupport.raw(91653, v75))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Boolean.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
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
            v74 = v14.findStatic();
            v51 = new Class[2];
            v51[0] = CEe.class;
            v54 = env;
            NativeSupport.raw(a1, v51, 1);
            v56 = MethodType.methodType();
            v60 = new Object[8];
            v60[0] = v14;
            v60[1] = "equals";
            v60[2] = v56;
            v60[3] = CEe.class;
            v60[4] = "v_;vT;fg";
            v60[5] = v27;
            v60[6] = v29;
            v60[7] = v31;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 91653, v66);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3701c300  (()Z)
    // lift confidence: high
    public boolean v_() {
            return (self.v_ != 0);
    }

    // native EA: 0x46ef3701c400  (()Z)
    // lift confidence: high
    public boolean vT() {
            return (self.vT != 0);
    }

    // native EA: 0x46ef3701c500  (()Ljava/util/UUID;)
    // lift confidence: high
    public UUID fg() {
            return self.fg;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
