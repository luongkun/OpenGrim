package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/jQ
public class jQ extends Record {

    private Map Hq; // Ljava/util/Map;
    private Map Hc; // Ljava/util/Map;
    private Map HB; // Ljava/util/Map;

    public jQ(Map arg0, Map arg1, Map arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b822bb0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v20;
            long v23;
            long v24;
            long v27;
            long v36;
            long v40;
            long v42;
            long v47;
            long v53;
            long v60;

        if (((int)(NativeSupport.raw(33181, v60))) == 0) {
            v10 = Object.lookup();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v40 = new Class[1];
            v40[0] = jQ.class;
            v42 = MethodType.methodType();
            v47 = new Object[8];
            v47[0] = v10;
            v47[1] = "toString";
            v47[2] = v42;
            v47[3] = jQ.class;
            v47[4] = "Hq;Hc;HB";
            v47[5] = v20;
            v47[6] = v23;
            v47[7] = v24;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v53 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 33181, v53);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b823600  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v22;
            long v25;
            long v26;
            long v29;
            long v38;
            long v45;
            long v47;
            long v51;
            long v57;
            long v63;

        if (((int)(NativeSupport.raw(33182, v63))) == 0) {
            v12 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = jQ.class;
            v47 = MethodType.methodType();
            v51 = new Object[8];
            v51[0] = v12;
            v51[1] = "hashCode";
            v51[2] = v47;
            v51[3] = jQ.class;
            v51[4] = "Hq;Hc;HB";
            v51[5] = v22;
            v51[6] = v25;
            v51[7] = v26;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 33182, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3b8240e0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v24;
            long v26;
            long v27;
            long v31;
            long v40;
            long v47;
            long v50;
            long v52;
            long v54;
            long v60;
            long v66;

        if (((int)(NativeSupport.raw(33184, v66))) == 0) {
            v14 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            return false;
            v14.findStatic();
            v47 = new Class[2];
            v47[0] = jQ.class;
            v50 = env;
            NativeSupport.raw(a1, v47, 1);
            v52 = MethodType.methodType();
            v54 = new Object[8];
            v54[0] = v14;
            v54[1] = "equals";
            v54[2] = v52;
            v54[3] = jQ.class;
            v54[4] = "Hq;Hc;HB";
            v54[5] = v24;
            v54[6] = v26;
            v54[7] = v27;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 33184, v60);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3b824c10  (()Ljava/util/Map;)
    // lift confidence: high
    public Map Hq() {
            return self.Hq;
    }

    // native EA: 0x46ef3b824d10  (()Ljava/util/Map;)
    // lift confidence: high
    public Map Hc() {
            return self.Hc;
    }

    // native EA: 0x46ef3b824e10  (()Ljava/util/Map;)
    // lift confidence: high
    public Map HB() {
            return self.HB;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
