package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/wk
public class wk extends Record {

    private String Sg; // Ljava/lang/String;
    private String Su; // Ljava/lang/String;
    private UUID Ef; // Ljava/util/UUID;
    private UUID Eo; // Ljava/util/UUID;

    public wk(String arg0, String arg1, UUID arg2, UUID arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef422987e0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v21;
            long v25;
            long v27;
            long v31;
            long v40;
            long v46;
            long v48;
            long v51;
            long v57;
            long v65;

        if (((int)(NativeSupport.raw(7478, v65))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v10.findStatic();
            return null;
            v46 = new Class[1];
            v46[0] = wk.class;
            v48 = MethodType.methodType();
            v51 = new Object[9];
            v51[0] = v10;
            v51[1] = "toString";
            v51[2] = v48;
            v51[3] = wk.class;
            v51[4] = "Sg;Su;Ef;Eo";
            v51[5] = v18;
            v51[6] = v21;
            v51[7] = v25;
            v51[8] = v27;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 7478, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef422992f0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v23;
            long v27;
            long v29;
            long v33;
            long v42;
            long v51;
            long v53;
            long v56;
            long v62;
            long v70;

        if (((int)(NativeSupport.raw(7479, v70))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            v12.findStatic();
            v51 = new Class[1];
            v51[0] = wk.class;
            v53 = MethodType.methodType();
            v56 = new Object[9];
            v56[0] = v12;
            v56[1] = "hashCode";
            v56[2] = v53;
            v56[3] = wk.class;
            v56[4] = "Sg;Su;Ef;Eo";
            v56[5] = v20;
            v56[6] = v23;
            v56[7] = v27;
            v56[8] = v29;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 7479, v62);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef42299ea0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v27;
            long v29;
            long v33;
            long v42;
            long v51;
            long v54;
            long v56;
            long v58;
            long v64;
            long v71;

        if (((int)(NativeSupport.raw(7480, v71))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            v14.findStatic();
            v51 = new Class[2];
            v51[0] = wk.class;
            v54 = env;
            NativeSupport.raw(a1, v51, 1);
            v56 = MethodType.methodType();
            v58 = new Object[9];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v56;
            v58[3] = wk.class;
            v58[4] = "Sg;Su;Ef;Eo";
            v58[5] = v22;
            v58[6] = v24;
            v58[7] = v27;
            v58[8] = v29;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 7480, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef4229aa80  (()Ljava/lang/String;)
    // lift confidence: high
    public String Sg() {
            return self.Sg;
    }

    // native EA: 0x46ef4229ab80  (()Ljava/lang/String;)
    // lift confidence: high
    public String Su() {
            return self.Su;
    }

    // native EA: 0x46ef4229ac80  (()Ljava/util/UUID;)
    // lift confidence: high
    public UUID Ef() {
            return self.Ef;
    }

    // native EA: 0x46ef4229ad80  (()Ljava/util/UUID;)
    // lift confidence: high
    public UUID Eo() {
            return self.Eo;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
