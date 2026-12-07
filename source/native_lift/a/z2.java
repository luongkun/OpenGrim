package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/z2
public class z2 extends Record {

    private int N8; // I
    private CharSequence kc; // Ljava/lang/CharSequence;
    private CharSequence kt; // Ljava/lang/CharSequence;
    private CharSequence ku; // Ljava/lang/CharSequence;
    private Bt wU; // La/Bt;
    private boolean L6; // Z

    public z2(int arg0, CharSequence arg1, CharSequence arg2, CharSequence arg3, Bt arg4, boolean arg5) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef43064480  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v25;
            long v26;
            long v27;
            long v33;
            long v34;
            long v44;
            long v50;
            long v52;
            long v58;
            long v64;
            long v72;
            long v73;
            long v78;
            long v79;

        if (((int)(NativeSupport.raw(1723, v72))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v33 = env;
            v34 = NativeSupport.raw(a1, 6, Class.class, 0, 1, z2.class, "L6", Boolean.TYPE);
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = TypeDescriptor.class;
            v34[3] = Class.class;
            v34[4] = String.class;
            v34[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            v73 = v10.findStatic();
            return null;
            v50 = new Class[1];
            v50[0] = z2.class;
            v52 = MethodType.methodType();
            v58 = new Object[11];
            v58[0] = v10;
            v58[1] = "toString";
            v58[2] = v52;
            v58[3] = z2.class;
            v58[4] = "N8;kc;kt;ku;wU;L6";
            v58[5] = v21;
            v58[6] = v25;
            v58[7] = v26;
            v58[8] = v27;
            v58[9] = v79;
            v58[10] = v78;
            v72 = InternalUtil.invokeMethodHandle();
            v72 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(a1, 1723, v64);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef43065180  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v27;
            long v28;
            long v29;
            long v35;
            long v36;
            long v45;
            long v53;
            long v55;
            long v58;
            long v64;
            long v71;
            long v78;
            long v79;

        if (((int)(NativeSupport.raw(1726, v71))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v35 = env;
            v36 = NativeSupport.raw(a1, 6, Class.class, 0, 1, z2.class, "L6", Boolean.TYPE);
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v45 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v53 = new Class[1];
            v53[0] = z2.class;
            v55 = MethodType.methodType();
            v58 = new Object[11];
            v58[0] = v12;
            v58[1] = "hashCode";
            v58[2] = v55;
            v58[3] = z2.class;
            v58[4] = "N8;kc;kt;ku;wU;L6";
            v58[5] = v23;
            v58[6] = v27;
            v58[7] = v28;
            v58[8] = v29;
            v58[9] = v79;
            v58[10] = v78;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 1726, v64);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef43065f20  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v29;
            long v30;
            long v31;
            long v35;
            long v38;
            long v41;
            long v51;
            long v58;
            long v61;
            long v63;
            long v67;
            long v73;
            long v79;
            long v81;
            long v83;
            long v90;
            long v91;

        if (((int)(NativeSupport.raw(1728, v83))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v91 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = env;
            v79 = NativeSupport.raw(a1, Boolean.class);
            v90 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v38 = new Class[6];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = TypeDescriptor.class;
            v38[3] = Class.class;
            v38[4] = String.class;
            v38[5] = MethodHandle[].class;
            v51 = MethodType.methodType();
            v81 = v14.findStatic();
            v58 = new Class[2];
            v58[0] = z2.class;
            v61 = env;
            NativeSupport.raw(a1, v58, 1);
            v63 = MethodType.methodType();
            v67 = new Object[11];
            v67[0] = v14;
            v67[1] = "equals";
            v67[2] = v63;
            v67[3] = z2.class;
            v67[4] = "N8;kc;kt;ku;wU;L6";
            v67[5] = v25;
            v67[6] = v29;
            v67[7] = v30;
            v67[8] = v31;
            v67[9] = v91;
            v67[10] = v90;
            v83 = InternalUtil.invokeMethodHandle();
            v83 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(a1, 1728, v73);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef43066cb0  (()I)
    // lift confidence: high
    public int N8() {
            return self.N8;
    }

    // native EA: 0x46ef43066db0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence kc() {
            return self.kc;
    }

    // native EA: 0x46ef43066eb0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence kt() {
            return self.kt;
    }

    // native EA: 0x46ef43066fb0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence ku() {
            return self.ku;
    }

    // native EA: 0x46ef430670b0  (()La/Bt;)
    // lift confidence: high
    public Bt wU() {
            return self.wU;
    }

    // native EA: 0x46ef430671b0  (()Z)
    // lift confidence: high
    public boolean L6() {
            return (self.L6 != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
