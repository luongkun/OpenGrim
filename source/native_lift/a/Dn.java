package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Dn
public class Dn extends Record {

    private Hj Rj; // La/Hj;
    private boolean vr; // Z

    public Dn(Hj arg0, boolean arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38121cc0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v23;
            long v27;
            long v36;
            long v39;
            long v41;
            long v44;
            long v50;
            long v56;

        if (((int)(NativeSupport.raw(85237, v56))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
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
            v39 = new Class[1];
            v39[0] = Dn.class;
            v41 = MethodType.methodType();
            v44 = new Object[7];
            v44[0] = v10;
            v44[1] = "toString";
            v44[2] = v41;
            v44[3] = Dn.class;
            v44[4] = "Rj;vr";
            v44[5] = v18;
            v44[6] = v23;
            v56 = InternalUtil.invokeMethodHandle();
            v56 = InternalUtil.spreadOf();
            v50 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 85237, v50);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38122710  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v25;
            long v29;
            long v38;
            long v47;
            long v49;
            long v52;
            long v58;
            long v64;

        if (((int)(NativeSupport.raw(85238, v64))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            v12.findStatic();
            v47 = new Class[1];
            v47[0] = Dn.class;
            v49 = MethodType.methodType();
            v52 = new Object[7];
            v52[0] = v12;
            v52[1] = "hashCode";
            v52[2] = v49;
            v52[3] = Dn.class;
            v52[4] = "Rj;vr";
            v52[5] = v20;
            v52[6] = v25;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 85238, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef38123200  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v28;
            long v29;
            long v30;
            long v33;
            long v43;
            long v47;
            long v51;
            long v53;
            long v59;
            long v66;

        if (((int)(NativeSupport.raw(85239, v66))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            v29 = NativeSupport.raw(a1, Boolean.class);
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v43 = MethodType.methodType();
            return false;
            v14.findStatic();
            v47 = new Class[2];
            v47[0] = Dn.class;
            v47[0] = /*value unresolved*/ null;
            v51 = MethodType.methodType();
            v53 = new Object[7];
            v53[0] = v14;
            v53[1] = "equals";
            v53[2] = v51;
            v53[3] = Dn.class;
            v53[4] = "Rj;vr";
            v53[5] = v22;
            v53[6] = v30;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 85239, v59);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef38123cd0  (()La/Hj;)
    // lift confidence: high
    public Hj Rj() {
            return self.Rj;
    }

    // native EA: 0x46ef38123dd0  (()Z)
    // lift confidence: high
    public boolean vr() {
            return (self.vr != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
