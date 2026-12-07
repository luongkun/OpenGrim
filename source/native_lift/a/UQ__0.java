package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/UQ
public class UQ extends Record {

    private long KG; // J
    private int qa; // I
    private String ro; // Ljava/lang/String;

    public UQ(long arg0, int arg1, String arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef414c4230  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v25;
            long v29;
            long v32;
            long v40;
            long v46;
            long v48;
            long v50;
            long v56;
            long v60;

        if (((int)(NativeSupport.raw(62229, v60))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v10.findStatic();
            v46 = new Class[1];
            v46[0] = UQ.class;
            v48 = MethodType.methodType();
            v50 = new Object[8];
            v50[0] = v10;
            v50[1] = "toString";
            v50[2] = v48;
            v50[3] = UQ.class;
            v50[4] = "KG;qa;ro";
            v50[5] = v21;
            v50[6] = v25;
            v50[7] = v29;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 62229, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef414c4d10  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v28;
            long v29;
            long v32;
            long v35;
            long v37;
            long v46;
            long v50;
            long v52;
            long v56;
            long v62;
            long v69;

        if (((int)(NativeSupport.raw(62230, v69))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            NativeSupport.raw(a1, Integer.class);
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v37 = env;
            NativeSupport.raw(a1, v35, 1, String.class);
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v46 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v50 = new Class[1];
            v50[0] = UQ.class;
            v52 = MethodType.methodType();
            v56 = new Object[8];
            v56[0] = v12;
            v56[1] = "hashCode";
            v56[2] = v52;
            v56[3] = UQ.class;
            v56[4] = "KG;qa;ro";
            v56[5] = v23;
            v56[6] = v29;
            v56[7] = v32;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 62230, v62);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef414c5860  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v29;
            long v33;
            long v36;
            long v38;
            long v45;
            long v52;
            long v55;
            long v57;
            long v58;
            long v64;
            long v70;

        if (((int)(NativeSupport.raw(62231, v70))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v36 = new Class[6];
            v36[0] = MethodHandles.Lookup.class;
            v38 = env;
            NativeSupport.raw(a1, v36, 1, String.class);
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v45 = MethodType.methodType();
            return false;
            v14.findStatic();
            v52 = new Class[2];
            v52[0] = UQ.class;
            v55 = env;
            NativeSupport.raw(a1, v52, 1);
            v57 = MethodType.methodType();
            v58 = new Object[8];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v57;
            v58[3] = UQ.class;
            v58[4] = "KG;qa;ro";
            v58[5] = v25;
            v58[6] = v29;
            v58[7] = v33;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 62231, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef414c6440  (()J)
    // lift confidence: high
    public long KG() {
            return self.KG;
    }

    // native EA: 0x46ef414c6540  (()I)
    // lift confidence: high
    public int qa() {
            return self.qa;
    }

    // native EA: 0x46ef414c6640  (()Ljava/lang/String;)
    // lift confidence: high
    public String ro() {
            return self.ro;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
