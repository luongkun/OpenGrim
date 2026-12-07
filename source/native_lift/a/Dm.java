package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Dm
public class Dm extends Record {

    private String sP; // Ljava/lang/String;
    private List Vf; // Ljava/util/List;
    private Map I3; // Ljava/util/Map;

    public Dm(String arg0, List arg1, Map arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3811f800  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v22;
            long v25;
            long v26;
            long v35;
            long v39;
            long v41;
            long v44;
            long v50;
            long v55;

        if (((int)(NativeSupport.raw(85240, v55))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v25 = env;
            v26 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Dm.class, "I3", Map.class);
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = TypeDescriptor.class;
            v26[3] = Class.class;
            v26[4] = String.class;
            v26[5] = MethodHandle[].class;
            v35 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v39 = new Class[1];
            v39[0] = Dm.class;
            v41 = MethodType.methodType();
            v44 = new Object[8];
            v44[0] = v10;
            v44[1] = "toString";
            v44[2] = v41;
            v44[3] = Dm.class;
            v44[4] = "sP;Vf;I3";
            v44[5] = v18;
            v44[6] = v20;
            v44[7] = v22;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v50 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(a1, 85240, v50);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef381202a0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v24;
            long v27;
            long v28;
            long v37;
            long v44;
            long v46;
            long v49;
            long v55;
            long v60;

        if (((int)(NativeSupport.raw(85241, v60))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v27 = env;
            v28 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Dm.class, "I3", Map.class);
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v44 = new Class[1];
            v44[0] = Dm.class;
            v46 = MethodType.methodType();
            v49 = new Object[8];
            v49[0] = v12;
            v49[1] = "hashCode";
            v49[2] = v46;
            v49[3] = Dm.class;
            v49[4] = "sP;Vf;I3";
            v49[5] = v20;
            v49[6] = v22;
            v49[7] = v24;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(a1, 85241, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef38120df0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v26;
            long v30;
            long v39;
            long v46;
            long v50;
            long v52;
            long v58;
            long v65;

        if (((int)(NativeSupport.raw(85242, v65))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v14.findStatic();
            v46 = new Class[2];
            v46[0] = Dm.class;
            v46[0] = /*value unresolved*/ null;
            v50 = MethodType.methodType();
            v52 = new Object[8];
            v52[0] = v14;
            v52[1] = "equals";
            v52[2] = v50;
            v52[3] = Dm.class;
            v52[4] = "sP;Vf;I3";
            v52[5] = v22;
            v52[6] = v24;
            v52[7] = v26;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 85242, v58);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef38121970  (()Ljava/lang/String;)
    // lift confidence: high
    public String sP() {
            return self.sP;
    }

    // native EA: 0x46ef38121a70  (()Ljava/util/List;)
    // lift confidence: high
    public List Vf() {
            return self.Vf;
    }

    // native EA: 0x46ef38121b70  (()Ljava/util/Map;)
    // lift confidence: high
    public Map I3() {
            return self.I3;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
