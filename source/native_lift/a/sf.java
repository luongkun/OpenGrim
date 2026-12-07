package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sf
public class sf extends Record {

    private int[] R9; // [I
    private int[] R6; // [I
    private C0E wG; // La/C0E;
    private boolean EG; // Z

    public sf(int[] arg0, int[] arg1, C0E arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40069010  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v25;
            long v28;
            long v38;
            long v44;
            long v46;
            long v49;
            long v55;
            long v61;

        if (((int)(NativeSupport.raw(19945, v61))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            v10.findStatic();
            return null;
            v44 = new Class[1];
            v44[0] = sf.class;
            v46 = MethodType.methodType();
            v49 = new Object[9];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v46;
            v49[3] = sf.class;
            v49[4] = "R9;R6;wG;EG";
            v49[5] = v18;
            v49[6] = v20;
            v49[7] = v21;
            v49[8] = v25;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(env, 19945, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef40069b90  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v27;
            long v30;
            long v39;
            long v47;
            long v49;
            long v52;
            long v58;
            long v64;

        if (((int)(NativeSupport.raw(19948, v64))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v47 = new Class[1];
            v47[0] = sf.class;
            v49 = MethodType.methodType();
            v52 = new Object[9];
            v52[0] = v12;
            v52[1] = "hashCode";
            v52[2] = v49;
            v52[3] = sf.class;
            v52[4] = "R9;R6;wG;EG";
            v52[5] = v20;
            v52[6] = v22;
            v52[7] = v23;
            v52[8] = v27;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 19948, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef4006a7b0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v26;
            long v31;
            long v35;
            long v38;
            long v48;
            long v54;
            long v57;
            long v59;
            long v61;
            long v67;
            long v74;
            long v77;

        if (((int)(NativeSupport.raw(19950, v74))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            v77 = NativeSupport.raw(a1, Boolean.class);
            v35 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v38 = new Class[6];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = TypeDescriptor.class;
            v38[3] = Class.class;
            v38[4] = String.class;
            v38[5] = MethodHandle[].class;
            v48 = MethodType.methodType();
            v14.findStatic();
            v54 = new Class[2];
            v54[0] = sf.class;
            v57 = env;
            NativeSupport.raw(a1, v54, 1);
            v59 = MethodType.methodType();
            v61 = new Object[9];
            v61[0] = v14;
            v61[1] = "equals";
            v61[2] = v59;
            v61[3] = sf.class;
            v61[4] = "R9;R6;wG;EG";
            v61[5] = v22;
            v61[6] = v24;
            v61[7] = v26;
            v61[8] = v35;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(a1, 19950, v67);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef4006b3b0  (()[I)
    // lift confidence: high
    public int[] R9() {
            return self.R9;
    }

    // native EA: 0x46ef4006b4b0  (()[I)
    // lift confidence: high
    public int[] R6() {
            return self.R6;
    }

    // native EA: 0x46ef4006b5b0  (()La/C0E;)
    // lift confidence: high
    public C0E wG() {
            return self.wG;
    }

    // native EA: 0x46ef4006b6b0  (()Z)
    // lift confidence: high
    public boolean EG() {
            return (self.EG != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
