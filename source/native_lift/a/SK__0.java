package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/SK
public class SK extends Record {

    private double rs; // D
    public static SK V; // La/SK;
    public static SK T; // La/SK;

    public SK(double arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef400ead80  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v25;
            long v34;
            long v40;
            long v42;
            long v45;
            long v51;
            long v57;

        if (((int)(NativeSupport.raw(64038, v57))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = new Class[6];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = TypeDescriptor.class;
            v25[3] = Class.class;
            v25[4] = String.class;
            v25[5] = MethodHandle[].class;
            v34 = MethodType.methodType();
            v10.findStatic();
            return null;
            v40 = new Class[1];
            v40[0] = SK.class;
            v42 = MethodType.methodType();
            v45 = new Object[6];
            v45[0] = v10;
            v45[1] = "toString";
            v45[2] = v42;
            v45[3] = SK.class;
            v45[4] = "rs";
            v45[5] = v21;
            v57 = InternalUtil.invokeMethodHandle();
            v57 = InternalUtil.spreadOf();
            v51 = NewGlobalRef(v57);
            v57 = sub_46EF4360ED20(env, 64038, v51);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef400eb720  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v27;
            long v36;
            long v45;
            long v47;
            long v49;
            long v55;
            long v60;

        if (((int)(NativeSupport.raw(64040, v60))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = SK.class;
            v47 = MethodType.methodType();
            v49 = new Object[6];
            v49[0] = v12;
            v49[1] = "hashCode";
            v49[2] = v47;
            v49[3] = SK.class;
            v49[4] = "rs";
            v49[5] = v23;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 64040, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef400ec160  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v29;
            long v38;
            long v47;
            long v50;
            long v52;
            long v54;
            long v60;
            long v65;

        if (((int)(NativeSupport.raw(64043, v65))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            v14.findStatic();
            v47 = new Class[2];
            v47[0] = SK.class;
            v50 = env;
            NativeSupport.raw(a1, v47, 1);
            v52 = MethodType.methodType();
            v54 = new Object[6];
            v54[0] = v14;
            v54[1] = "equals";
            v54[2] = v52;
            v54[3] = SK.class;
            v54[4] = "rs";
            v54[5] = v25;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 64043, v60);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
            return (v11.booleanValue() != 0);
    }

    // native EA: 0x46ef400ecbd0  (()D)
    // lift confidence: high
    public double rs() {
            return self.rs;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef400ecce0  (()V)
    // lift confidence: low
    private static void _e8aaff15969e60a4535c2d46368215c2() {
            long v4;
            long v11;

        v4 = new SK();
        if (v4 != 0) {
            super.<init>(0);
            SK.V = v4;
            v11 = new SK();
            if (v11 != 0) {
                super.<init>(0x4038000000000000);
                SK.T = v11;
            }
        }
    }

}
