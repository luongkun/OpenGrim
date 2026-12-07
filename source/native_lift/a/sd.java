package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sd
public class sd extends Record {

    private String By; // Ljava/lang/String;
    private String Bm; // Ljava/lang/String;
    private String B9; // Ljava/lang/String;
    private boolean CN; // Z

    public sd(String arg0, String arg1, String arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40063f20  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v21;
            long v22;
            long v27;
            long v30;
            long v39;
            long v43;
            long v45;
            long v49;
            long v55;
            long v61;

        if (((int)(NativeSupport.raw(19952, v61))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v43 = new Class[1];
            v43[0] = sd.class;
            v45 = MethodType.methodType();
            v49 = new Object[9];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v45;
            v49[3] = sd.class;
            v49[4] = "By;Bm;B9;CN";
            v49[5] = v18;
            v49[6] = v21;
            v49[7] = v22;
            v49[8] = v27;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(env, 19952, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef40064a70  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v22;
            long v24;
            long v25;
            long v30;
            long v33;
            long v42;
            long v50;
            long v52;
            long v55;
            long v61;
            long v67;

        if (((int)(NativeSupport.raw(19953, v67))) == 0) {
            v12 = Object.lookup();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v50 = new Class[1];
            v50[0] = sd.class;
            v52 = MethodType.methodType();
            v55 = new Object[9];
            v55[0] = v12;
            v55[1] = "hashCode";
            v55[2] = v52;
            v55[3] = sd.class;
            v55[4] = "By;Bm;B9;CN";
            v55[5] = v22;
            v55[6] = v24;
            v55[7] = v25;
            v55[8] = v30;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(env, 19953, v61);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef40065660  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v30;
            long v31;
            long v34;
            long v44;
            long v51;
            long v54;
            long v56;
            long v58;
            long v64;
            long v68;
            long v70;
            long v72;

        if (((int)(NativeSupport.raw(19955, v70))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = env;
            v68 = NativeSupport.raw(a1, Boolean.class);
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
            v72 = v14.findStatic();
            v51 = new Class[2];
            v51[0] = sd.class;
            v54 = env;
            NativeSupport.raw(a1, v51, 1);
            v56 = MethodType.methodType();
            v58 = new Object[9];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v56;
            v58[3] = sd.class;
            v58[4] = "By;Bm;B9;CN";
            v58[5] = v22;
            v58[6] = v24;
            v58[7] = v25;
            v58[8] = v31;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 19955, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef40066230  (()Ljava/lang/String;)
    // lift confidence: high
    public String By() {
            return self.By;
    }

    // native EA: 0x46ef40066330  (()Ljava/lang/String;)
    // lift confidence: high
    public String Bm() {
            return self.Bm;
    }

    // native EA: 0x46ef40066430  (()Ljava/lang/String;)
    // lift confidence: high
    public String B9() {
            return self.B9;
    }

    // native EA: 0x46ef40066530  (()Z)
    // lift confidence: high
    public boolean CN() {
            return (self.CN != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
