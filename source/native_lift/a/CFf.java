package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFf
public class CFf extends Record {

    private List aS; // Ljava/util/List;
    public static CFf N; // La/CFf;

    public CFf(List arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37348e90  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v19;
            long v23;
            long v32;
            long v38;
            long v40;
            long v43;
            long v49;
            long v55;

        if (((int)(NativeSupport.raw(90037, v55))) == 0) {
            v10 = Object.lookup();
            v19 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = new Class[6];
            v23[0] = MethodHandles.Lookup.class;
            v23[1] = String.class;
            v23[2] = TypeDescriptor.class;
            v23[3] = Class.class;
            v23[4] = String.class;
            v23[5] = MethodHandle[].class;
            v32 = MethodType.methodType();
            v10.findStatic();
            return null;
            v38 = new Class[1];
            v38[0] = CFf.class;
            v40 = MethodType.methodType();
            v43 = new Object[6];
            v43[0] = v10;
            v43[1] = "toString";
            v43[2] = v40;
            v43[3] = CFf.class;
            v43[4] = "aS";
            v43[5] = v19;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v49 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 90037, v49);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef373497e0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v21;
            long v25;
            long v34;
            long v43;
            long v45;
            long v47;
            long v53;
            long v58;

        if (((int)(NativeSupport.raw(90048, v58))) == 0) {
            v12 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = new Class[6];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = TypeDescriptor.class;
            v25[3] = Class.class;
            v25[4] = String.class;
            v25[5] = MethodHandle[].class;
            v34 = MethodType.methodType();
            v12.findStatic();
            v43 = new Class[1];
            v43[0] = CFf.class;
            v45 = MethodType.methodType();
            v47 = new Object[6];
            v47[0] = v12;
            v47[1] = "hashCode";
            v47[2] = v45;
            v47[3] = CFf.class;
            v47[4] = "aS";
            v47[5] = v21;
            v58 = InternalUtil.invokeMethodHandle();
            v58 = InternalUtil.spreadOf();
            v53 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(env, 90048, v53);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef3734a1d0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v23;
            long v27;
            long v34;
            long v38;
            long v46;
            long v49;
            long v51;
            long v52;
            long v58;
            long v63;

        if (((int)(NativeSupport.raw(90051, v63))) == 0) {
            v14 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v34 = env;
            NativeSupport.raw(a1, v27, 5, MethodHandle[].class);
            v38 = MethodType.methodType();
            return false;
            v14.findStatic();
            v46 = new Class[2];
            v46[0] = CFf.class;
            v49 = env;
            NativeSupport.raw(a1, v46, 1);
            v51 = MethodType.methodType();
            v52 = new Object[6];
            v52[0] = v14;
            v52[1] = "equals";
            v52[2] = v51;
            v52[3] = CFf.class;
            v52[4] = "aS";
            v52[5] = v23;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(a1, 90051, v58);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3734ac00  (()Ljava/util/List;)
    // lift confidence: high
    public List aS() {
            return self.aS;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3734ad00  (()V)
    // lift confidence: low
    private static void _ef919bac3751b897ef6ee8e346b6f29c() {
            long v3;

        v3 = new CFf();
        if (v3 != 0) {
            super.<init>(List.of());
            CFf.N = v3;
        }
    }

}
