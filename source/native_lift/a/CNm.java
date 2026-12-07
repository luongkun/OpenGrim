package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNm
public class CNm extends Record implements Sl {

    private D7 E2; // La/D7;
    private String LF; // Ljava/lang/String;

    public CNm(D7 arg0, String arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef378dfdd0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v22;
            long v25;
            long v33;
            long v38;
            long v44;
            long v46;
            long v49;
            long v55;
            long v60;

        if (((int)(NativeSupport.raw(87685, v60))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v25 = new Class[6];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = TypeDescriptor.class;
            v25[3] = Class.class;
            v25[4] = String.class;
            v33 = env;
            NativeSupport.raw(a1, v25, 5, MethodHandle[].class);
            v38 = MethodType.methodType();
            v10.findStatic();
            v44 = new Class[1];
            v44[0] = CNm.class;
            v46 = MethodType.methodType();
            v49 = new Object[7];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v46;
            v49[3] = CNm.class;
            v49[4] = "E2;LF";
            v49[5] = v18;
            v49[6] = v22;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(a1, 87685, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef378e0780  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v24;
            long v28;
            long v35;
            long v42;
            long v44;
            long v48;
            long v54;
            long v60;
            long v63;

        if (((int)(NativeSupport.raw(87686, v60))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v35 = MethodType.methodType();
            return 0;
            v63 = v12.findStatic();
            v42 = new Class[1];
            v42[0] = CNm.class;
            v44 = MethodType.methodType();
            v48 = new Object[7];
            v48[0] = v12;
            v48[1] = "hashCode";
            v48[2] = v44;
            v48[3] = CNm.class;
            v48[4] = "E2;LF";
            v48[5] = v20;
            v48[6] = v24;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 87686, v54);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef378e11d0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v26;
            long v31;
            long v32;
            long v40;
            long v49;
            long v52;
            long v54;
            long v56;
            long v62;
            long v68;

        if (((int)(NativeSupport.raw(87687, v68))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CNm.class, "LF", String.class);
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v14.findStatic();
            v49 = new Class[2];
            v49[0] = CNm.class;
            v52 = env;
            NativeSupport.raw(a1, v49, 1);
            v54 = MethodType.methodType();
            v56 = new Object[7];
            v56[0] = v14;
            v56[1] = "equals";
            v56[2] = v54;
            v56[3] = CNm.class;
            v56[4] = "E2;LF";
            v56[5] = v22;
            v56[6] = v26;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 87687, v62);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef378e1c70  (()La/D7;)
    // lift confidence: high
    public D7 E2() {
            return self.E2;
    }

    // native EA: 0x46ef378e1d70  (()Ljava/lang/String;)
    // lift confidence: high
    public String LF() {
            return self.LF;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
