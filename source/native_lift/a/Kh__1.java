package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Kh
public class Kh extends Record {

    private int xy; // I
    private int xW; // I
    private List Yp; // Ljava/util/List;
    public static Kh p; // La/Kh;

    public Kh(int arg0, int arg1, List arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ba95860  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v25;
            long v28;
            long v38;
            long v42;
            long v44;
            long v48;
            long v54;
            long v59;

        if (((int)(NativeSupport.raw(78794, v59))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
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
            return null;
            v10.findStatic();
            return null;
            v42 = new Class[1];
            v42[0] = Kh.class;
            v44 = MethodType.methodType();
            v48 = new Object[8];
            v48[0] = v10;
            v48[1] = "toString";
            v48[2] = v44;
            v48[3] = Kh.class;
            v48[4] = "xy;xW;Yp";
            v48[5] = v22;
            v48[6] = v23;
            v48[7] = v25;
            v59 = InternalUtil.invokeMethodHandle();
            v59 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v59);
            v59 = sub_46EF4360ED20(env, 78794, v54);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ba96340  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v26;
            long v28;
            long v31;
            long v41;
            long v47;
            long v49;
            long v54;
            long v60;
            long v66;
            long v67;

        if (((int)(NativeSupport.raw(78795, v66))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v41 = MethodType.methodType();
            v67 = v12.findStatic();
            v47 = new Class[1];
            v47[0] = Kh.class;
            v49 = MethodType.methodType();
            v54 = new Object[8];
            v54[0] = v12;
            v54[1] = "hashCode";
            v54[2] = v49;
            v54[3] = Kh.class;
            v54[4] = "xy;xW;Yp";
            v54[5] = v24;
            v54[6] = v26;
            v54[7] = v28;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 78795, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3ba96e70  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v27;
            long v28;
            long v30;
            long v35;
            long v44;
            long v53;
            long v56;
            long v58;
            long v60;
            long v66;
            long v73;

        if (((int)(NativeSupport.raw(78796, v73))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            v14.findStatic();
            v53 = new Class[2];
            v53[0] = Kh.class;
            v56 = env;
            NativeSupport.raw(a1, v53, 1);
            v58 = MethodType.methodType();
            v60 = new Object[8];
            v60[0] = v14;
            v60[1] = "equals";
            v60[2] = v58;
            v60[3] = Kh.class;
            v60[4] = "xy;xW;Yp";
            v60[5] = v27;
            v60[6] = v28;
            v60[7] = v30;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 78796, v66);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
            return (v11.booleanValue() != 0);
    }

    // native EA: 0x46ef3ba97a30  (()I)
    // lift confidence: high
    public int xy() {
            return self.xy;
    }

    // native EA: 0x46ef3ba97b30  (()I)
    // lift confidence: high
    public int xW() {
            return self.xW;
    }

    // native EA: 0x46ef3ba97c30  (()Ljava/util/List;)
    // lift confidence: high
    public List Yp() {
            return self.Yp;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ba97d30  (()V)
    // lift confidence: low
    private static void _49dcf2c71d3b13d4a6c1e81e6fbcc627() {
        Object[] stack = new Object[256];
            long v3;
            long v17;

        v3 = new Kh();
        if (v3 != 0) {
            v17 = List.of();
            super.<init>(0, stack[1], 0);
            Kh.p = v3;
        }
    }

}
