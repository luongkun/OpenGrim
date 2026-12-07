package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/R8
public class R8 extends Record implements Oo {

    private Object NF; // Ljava/lang/Object;

    public R8(Object arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3faab1e0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v20;
            long v23;
            long v32;
            long v38;
            long v40;
            long v42;
            long v48;
            long v54;

        if (((int)(NativeSupport.raw(65870, v54))) == 0) {
            v10 = Object.lookup();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = new Class[6];
            v23[0] = MethodHandles.Lookup.class;
            v23[1] = String.class;
            v23[2] = TypeDescriptor.class;
            v23[3] = Class.class;
            v23[4] = String.class;
            v23[5] = MethodHandle[].class;
            v32 = MethodType.methodType();
            v10.findStatic();
            return null;
            v38 = new Class[1];
            v38[0] = R8.class;
            v40 = MethodType.methodType();
            v42 = new Object[6];
            v42[0] = v10;
            v42[1] = "toString";
            v42[2] = v40;
            v42[3] = R8.class;
            v42[4] = "NF";
            v42[5] = v20;
            v54 = InternalUtil.invokeMethodHandle();
            v54 = InternalUtil.spreadOf();
            v48 = NewGlobalRef(v54);
            v54 = sub_46EF4360ED20(env, 65870, v48);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3faabaf0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v22;
            long v25;
            long v34;
            long v43;
            long v45;
            long v47;
            long v53;
            long v59;

        if (((int)(NativeSupport.raw(65871, v59))) == 0) {
            v12 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = new Class[6];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = TypeDescriptor.class;
            v25[3] = Class.class;
            v25[4] = String.class;
            v25[5] = MethodHandle[].class;
            v34 = MethodType.methodType();
            v12.findStatic();
            v43 = new Class[1];
            v43[0] = R8.class;
            v45 = MethodType.methodType();
            v47 = new Object[6];
            v47[0] = v12;
            v47[1] = "hashCode";
            v47[2] = v45;
            v47[3] = R8.class;
            v47[4] = "NF";
            v47[5] = v22;
            v59 = InternalUtil.invokeMethodHandle();
            v59 = InternalUtil.spreadOf();
            v53 = NewGlobalRef(v59);
            v59 = sub_46EF4360ED20(env, 65871, v53);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef3faac490  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v31;
            long v40;
            long v49;
            long v51;
            long v53;
            long v59;
            long v66;

        if (((int)(NativeSupport.raw(65872, v66))) == 0) {
            v14 = Object.lookup();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v14.findStatic();
            v49 = new Class[2];
            v49[0] = R8.class;
            v49[1] = Object.class;
            v51 = MethodType.methodType();
            v53 = new Object[6];
            v53[0] = v14;
            v53[1] = "equals";
            v53[2] = v51;
            v53[3] = R8.class;
            v53[4] = "NF";
            v53[5] = v26;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 65872, v59);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
            return (v11.booleanValue() != 0);
    }

    // native EA: 0x46ef3faace60  (()Ljava/lang/Object;)
    // lift confidence: high
    public Object NF() {
            return self.NF;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
