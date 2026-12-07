package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/zj
public class zj extends Record {

    private mz E4; // La/mz;
    private lz cM; // La/lz;

    public zj(mz arg0, lz arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef431d9ca0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v21;
            long v25;
            long v34;
            long v37;
            long v39;
            long v41;
            long v47;
            long v53;

        if (((int)(NativeSupport.raw(416, v53))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = new Class[6];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = TypeDescriptor.class;
            v25[3] = Class.class;
            v25[4] = String.class;
            v25[5] = MethodHandle[].class;
            v34 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v37 = new Class[1];
            v37[0] = zj.class;
            v39 = MethodType.methodType();
            v41 = new Object[7];
            v41[0] = v10;
            v41[1] = "toString";
            v41[2] = v39;
            v41[3] = zj.class;
            v41[4] = "E4;cM";
            v41[5] = v18;
            v41[6] = v21;
            v53 = InternalUtil.invokeMethodHandle();
            v53 = InternalUtil.spreadOf();
            v47 = NewGlobalRef(v53);
            v53 = sub_46EF4360ED20(env, 416, v47);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef431da690  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v23;
            long v27;
            long v36;
            long v45;
            long v47;
            long v51;
            long v57;
            long v62;

        if (((int)(NativeSupport.raw(420, v62))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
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
            v45[0] = zj.class;
            v47 = MethodType.methodType();
            v51 = new Object[7];
            v51[0] = v12;
            v51[1] = "hashCode";
            v51[2] = v47;
            v51[3] = zj.class;
            v51[4] = "E4;cM";
            v51[5] = v20;
            v51[6] = v23;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 420, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef431db130  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v25;
            long v28;
            long v29;
            long v38;
            long v45;
            long v48;
            long v50;
            long v52;
            long v58;
            long v64;

        if (((int)(NativeSupport.raw(423, v64))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v28 = env;
            v29 = NativeSupport.raw(a1, 6, Class.class, 0, 1, zj.class, "cM", lz.class);
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return false;
            v14.findStatic();
            v45 = new Class[2];
            v45[0] = zj.class;
            v48 = env;
            NativeSupport.raw(a1, v45, 1);
            v50 = MethodType.methodType();
            v52 = new Object[7];
            v52[0] = v14;
            v52[1] = "equals";
            v52[2] = v50;
            v52[3] = zj.class;
            v52[4] = "E4;cM";
            v52[5] = v22;
            v52[6] = v25;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 423, v58);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef431dbc00  (()La/mz;)
    // lift confidence: high
    public mz E4() {
            return self.E4;
    }

    // native EA: 0x46ef431dbd00  (()La/lz;)
    // lift confidence: high
    public lz cM() {
            return self.cM;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
