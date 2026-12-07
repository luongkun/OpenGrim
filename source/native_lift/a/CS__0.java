package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CS
public class CS extends Record {

    private UUID kp; // Ljava/util/UUID;
    private UUID k2; // Ljava/util/UUID;
    private String gQ; // Ljava/lang/String;

    public CS(UUID arg0, UUID arg1, String arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37cc8a80  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v24;
            long v28;
            long v29;
            long v37;
            long v41;
            long v43;
            long v47;
            long v53;
            long v59;

        if (((int)(NativeSupport.raw(86376, v59))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            v29 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CS.class, "gQ", String.class);
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            return null;
            v10.findStatic();
            v41 = new Class[1];
            v41[0] = CS.class;
            v43 = MethodType.methodType();
            v47 = new Object[8];
            v47[0] = v10;
            v47[1] = "toString";
            v47[2] = v43;
            v47[3] = CS.class;
            v47[4] = "kp;k2;gQ";
            v47[5] = v18;
            v47[6] = v20;
            v47[7] = v24;
            v59 = InternalUtil.invokeMethodHandle();
            v59 = InternalUtil.spreadOf();
            v53 = NewGlobalRef(v59);
            v59 = sub_46EF4360ED20(a1, 86376, v53);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37cc94a0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v26;
            long v31;
            long v32;
            long v39;
            long v46;
            long v48;
            long v51;
            long v57;
            long v63;

        if (((int)(NativeSupport.raw(86377, v63))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CS.class, "gQ", String.class);
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v46 = new Class[1];
            v46[0] = CS.class;
            v48 = MethodType.methodType();
            v51 = new Object[8];
            v51[0] = v12;
            v51[1] = "hashCode";
            v51[2] = v48;
            v51[3] = CS.class;
            v51[4] = "kp;k2;gQ";
            v51[5] = v20;
            v51[6] = v22;
            v51[7] = v26;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(a1, 86377, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37cc9f70  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v27;
            long v31;
            long v38;
            long v45;
            long v49;
            long v51;
            long v57;
            long v63;

        if (((int)(NativeSupport.raw(86378, v63))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return false;
            v14.findStatic();
            v45 = new Class[2];
            v45[0] = CS.class;
            v45[1] = Object.class;
            v49 = MethodType.methodType();
            v51 = new Object[8];
            v51[0] = v14;
            v51[1] = "equals";
            v51[2] = v49;
            v51[3] = CS.class;
            v51[4] = "kp;k2;gQ";
            v51[5] = v22;
            v51[6] = v24;
            v51[7] = v27;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 86378, v57);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37ccaa60  (()Ljava/util/UUID;)
    // lift confidence: high
    public UUID kp() {
            return self.kp;
    }

    // native EA: 0x46ef37ccab60  (()Ljava/util/UUID;)
    // lift confidence: high
    public UUID k2() {
            return self.k2;
    }

    // native EA: 0x46ef37ccac60  (()Ljava/lang/String;)
    // lift confidence: high
    public String gQ() {
            return self.gQ;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
