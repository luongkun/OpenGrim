package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CPw
public class CPw extends Record {

    private float W7; // F
    private float Wf; // F
    private float W4; // F
    private float WG; // F

    public CPw(float arg0, float arg1, float arg2, float arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37b7b890  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v24;
            long v25;
            long v26;
            long v29;
            long v39;
            long v43;
            long v45;
            long v51;
            long v57;
            long v63;

        if (((int)(NativeSupport.raw(86461, v63))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = env;
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v43 = new Class[1];
            v43[0] = CPw.class;
            v45 = MethodType.methodType();
            v51 = new Object[9];
            v51[0] = v10;
            v51[1] = "toString";
            v51[2] = v45;
            v51[3] = CPw.class;
            v51[4] = "W7;Wf;W4;WG";
            v51[5] = v22;
            v51[6] = v24;
            v51[7] = v25;
            v51[8] = v26;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(a1, 86461, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37b7c400  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v26;
            long v27;
            long v28;
            long v32;
            long v42;
            long v49;
            long v51;
            long v55;
            long v61;
            long v66;

        if (((int)(NativeSupport.raw(86462, v66))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = env;
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v49 = new Class[1];
            v49[0] = CPw.class;
            v51 = MethodType.methodType();
            v55 = new Object[9];
            v55[0] = v12;
            v55[1] = "hashCode";
            v55[2] = v51;
            v55[3] = CPw.class;
            v55[4] = "W7;Wf;W4;WG";
            v55[5] = v24;
            v55[6] = v26;
            v55[7] = v27;
            v55[8] = v28;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 86462, v61);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37b7d010  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v27;
            long v28;
            long v30;
            long v31;
            long v32;
            long v35;
            long v44;
            long v51;
            long v55;
            long v56;
            long v62;
            long v69;

        if (((int)(NativeSupport.raw(86463, v69))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Float.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return false;
            v14.findStatic();
            v51 = new Class[2];
            v51[0] = CPw.class;
            v51[0] = /*value unresolved*/ null;
            v55 = MethodType.methodType();
            v56 = new Object[9];
            v56[0] = v14;
            v56[1] = "equals";
            v56[2] = v55;
            v56[3] = CPw.class;
            v56[4] = "W7;Wf;W4;WG";
            v56[5] = v27;
            v56[6] = v30;
            v56[7] = v31;
            v56[8] = v32;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 86463, v62);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37b7dc60  (()F)
    // lift confidence: high
    public float W7() {
            return self.W7;
    }

    // native EA: 0x46ef37b7dd70  (()F)
    // lift confidence: high
    public float Wf() {
            return self.Wf;
    }

    // native EA: 0x46ef37b7de80  (()F)
    // lift confidence: high
    public float W4() {
            return self.W4;
    }

    // native EA: 0x46ef37b7df90  (()F)
    // lift confidence: high
    public float WG() {
            return self.WG;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
