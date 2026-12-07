package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/dU
public class dU extends Record {

    private int IO; // I
    private String mX; // Ljava/lang/String;

    public dU(int arg0, String arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef381e77b0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v24;
            long v27;
            long v28;
            long v34;
            long v39;
            long v45;
            long v47;
            long v49;
            long v55;
            long v61;

        if (((int)(NativeSupport.raw(55687, v61))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v27 = env;
            v28 = NativeSupport.raw(a1, 6, Class.class, 0, 1, dU.class, "mX", String.class);
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v34 = env;
            NativeSupport.raw(a1, v28, 5, MethodHandle[].class);
            v39 = MethodType.methodType();
            v10.findStatic();
            v45 = new Class[1];
            v45[0] = dU.class;
            v47 = MethodType.methodType();
            v49 = new Object[7];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v47;
            v49[3] = dU.class;
            v49[4] = "IO;mX";
            v49[5] = v21;
            v49[6] = v24;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(a1, 55687, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef381e81a0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v26;
            long v27;
            long v30;
            long v35;
            long v42;
            long v46;
            long v48;
            long v51;
            long v57;
            long v63;

        if (((int)(NativeSupport.raw(55689, v63))) == 0) {
            v12 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v46 = new Class[1];
            v46[0] = dU.class;
            v48 = MethodType.methodType();
            v51 = new Object[7];
            v51[0] = v12;
            v51[1] = "hashCode";
            v51[2] = v48;
            v51[3] = dU.class;
            v51[4] = "IO;mX";
            v51[5] = v27;
            v51[6] = v30;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(a1, 55689, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef381e8c00  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v28;
            long v32;
            long v39;
            long v46;
            long v50;
            long v51;
            long v57;
            long v62;

        if (((int)(NativeSupport.raw(55690, v62))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v14.findStatic();
            v46 = new Class[2];
            v46[0] = dU.class;
            v46[0] = /*value unresolved*/ null;
            v50 = MethodType.methodType();
            v51 = new Object[7];
            v51[0] = v14;
            v51[1] = "equals";
            v51[2] = v50;
            v51[3] = dU.class;
            v51[4] = "IO;mX";
            v51[5] = v25;
            v51[6] = v28;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 55690, v57);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef381e96d0  (()I)
    // lift confidence: high
    public int IO() {
            return self.IO;
    }

    // native EA: 0x46ef381e97d0  (()Ljava/lang/String;)
    // lift confidence: high
    public String mX() {
            return self.mX;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
