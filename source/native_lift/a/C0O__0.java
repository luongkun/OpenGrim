package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0O
public class C0O extends Record {

    private String MQ; // Ljava/lang/String;
    private String Mc; // Ljava/lang/String;

    public C0O(String arg0, String arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36c20840  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v20;
            long v22;
            long v27;
            long v28;
            long v35;
            long v38;
            long v40;
            long v43;
            long v49;
            long v54;

        if (((int)(NativeSupport.raw(94122, v54))) == 0) {
            v10 = Object.lookup();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = env;
            v28 = NativeSupport.raw(a1, 6, Class.class, 0, 1, C0O.class, "Mc", String.class);
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v35 = MethodType.methodType();
            return null;
            v10.findStatic();
            v38 = new Class[1];
            v38[0] = C0O.class;
            v40 = MethodType.methodType();
            v43 = new Object[7];
            v43[0] = v10;
            v43[1] = "toString";
            v43[2] = v40;
            v43[3] = C0O.class;
            v43[4] = "MQ;Mc";
            v43[5] = v20;
            v43[6] = v22;
            v54 = InternalUtil.invokeMethodHandle();
            v54 = InternalUtil.spreadOf();
            v49 = NewGlobalRef(v54);
            v54 = sub_46EF4360ED20(a1, 94122, v49);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36c211b0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v22;
            long v24;
            long v28;
            long v29;
            long v36;
            long v45;
            long v47;
            long v50;
            long v56;
            long v61;

        if (((int)(NativeSupport.raw(94123, v61))) == 0) {
            v12 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            v29 = NativeSupport.raw(a1, 6, Class.class, 0, 1, C0O.class, "Mc", String.class);
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = C0O.class;
            v47 = MethodType.methodType();
            v50 = new Object[7];
            v50[0] = v12;
            v50[1] = "hashCode";
            v50[2] = v47;
            v50[3] = C0O.class;
            v50[4] = "MQ;Mc";
            v50[5] = v22;
            v50[6] = v24;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(a1, 94123, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef36c21be0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v24;
            long v26;
            long v31;
            long v38;
            long v45;
            long v49;
            long v50;
            long v56;
            long v60;

        if (((int)(NativeSupport.raw(94124, v60))) == 0) {
            v14 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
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
            v45[0] = C0O.class;
            v45[0] = /*value unresolved*/ null;
            v49 = MethodType.methodType();
            v50 = new Object[7];
            v50[0] = v14;
            v50[1] = "equals";
            v50[2] = v49;
            v50[3] = C0O.class;
            v50[4] = "MQ;Mc";
            v50[5] = v24;
            v50[6] = v26;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 94124, v56);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef36c22640  (()Ljava/lang/String;)
    // lift confidence: high
    public String MQ() {
            return self.MQ;
    }

    // native EA: 0x46ef36c22740  (()Ljava/lang/String;)
    // lift confidence: high
    public String Mc() {
            return self.Mc;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
