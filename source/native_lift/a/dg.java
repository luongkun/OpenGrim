package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/dg
public class dg extends Record {

    private p cf; // La/p;
    private List VN; // Ljava/util/List;
    private Set r3; // Ljava/util/Set;
    public static dg O; // La/dg;

    public dg(p arg0, List arg1, Set arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38029340  (()Ljava/lang/String;)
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

        if (((int)(NativeSupport.raw(55256, v55))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v25 = env;
            v26 = NativeSupport.raw(a1, 6, Class.class, 0, 1, dg.class, "r3", Set.class);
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
            v39[0] = dg.class;
            v41 = MethodType.methodType();
            v44 = new Object[8];
            v44[0] = v10;
            v44[1] = "toString";
            v44[2] = v41;
            v44[3] = dg.class;
            v44[4] = "cf;VN;r3";
            v44[5] = v18;
            v44[6] = v20;
            v44[7] = v22;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v50 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(a1, 55256, v50);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38029de0  (()I)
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

        if (((int)(NativeSupport.raw(55257, v60))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v27 = env;
            v28 = NativeSupport.raw(a1, 6, Class.class, 0, 1, dg.class, "r3", Set.class);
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
            v44[0] = dg.class;
            v46 = MethodType.methodType();
            v49 = new Object[8];
            v49[0] = v12;
            v49[1] = "hashCode";
            v49[2] = v46;
            v49[3] = dg.class;
            v49[4] = "cf;VN;r3";
            v49[5] = v20;
            v49[6] = v22;
            v49[7] = v24;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(a1, 55257, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3802a930  ((Ljava/lang/Object;)Z)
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

        if (((int)(NativeSupport.raw(55258, v65))) == 0) {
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
            v46[0] = dg.class;
            v46[0] = /*value unresolved*/ null;
            v50 = MethodType.methodType();
            v52 = new Object[8];
            v52[0] = v14;
            v52[1] = "equals";
            v52[2] = v50;
            v52[3] = dg.class;
            v52[4] = "cf;VN;r3";
            v52[5] = v22;
            v52[6] = v24;
            v52[7] = v26;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 55258, v58);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3802b5b0  (()La/p;)
    // lift confidence: high
    public p cf() {
            return self.cf;
    }

    // native EA: 0x46ef3802b4b0  (()Ljava/util/List;)
    // lift confidence: high
    public List VN() {
            return self.VN;
    }

    // native EA: 0x46ef3802b6b0  (()Ljava/util/Set;)
    // lift confidence: high
    public Set r3() {
            return self.r3;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3802b7b0  (()V)
    // lift confidence: low
    private static void _86e9e082931c49a8a3fd1f3019d000e7() {
            long v3;

        v3 = new dg();
        if (v3 != 0) {
            super.<init>(0, List.of(), Set.of());
            dg.O = v3;
        }
    }

}
