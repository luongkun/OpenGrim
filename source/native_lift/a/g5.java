package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/g5
public class g5 extends Record {

    private dB lM; // La/dB;
    private va xb; // La/va;
    private int yQ; // I

    public g5(dB arg0, va arg1, int arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38ff75f0  ((La/dB;I)La/g5;)
    // lift confidence: low
    static g5 P(dB arg0, int arg1) {
        Object[] stack = new Object[256];
            long v8;

        v8 = new g5();
        if (v8 != 0) {
            super.<init>(arg0, va.l(), stack[2]);
        }
            return v8 = new g5();
    }

    // native EA: 0x46ef38ff77b0  (()Z)
    // lift confidence: high
    public boolean h() {
            return self.lM == dB.H;
    }

    // native EA: 0x46ef38ff7950  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v24;
            long v27;
            long v37;
            long v43;
            long v45;
            long v49;
            long v55;
            long v60;
            long v61;

        if (((int)(NativeSupport.raw(50821, v60))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            v61 = v10.findStatic();
            return null;
            v43 = new Class[1];
            v43[0] = g5.class;
            v45 = MethodType.methodType();
            v49 = new Object[8];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v45;
            v49[3] = g5.class;
            v49[4] = "lM;xb;yQ";
            v49[5] = v18;
            v49[6] = v20;
            v49[7] = v24;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 50821, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38ff8420  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v26;
            long v27;
            long v31;
            long v40;
            long v46;
            long v48;
            long v51;
            long v57;
            long v61;
            long v63;

        if (((int)(NativeSupport.raw(50822, v63))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = env;
            v61 = NativeSupport.raw(a1, Integer.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v12.findStatic();
            v46 = new Class[1];
            v46[0] = g5.class;
            v48 = MethodType.methodType();
            v51 = new Object[8];
            v51[0] = v12;
            v51[1] = "hashCode";
            v51[2] = v48;
            v51[3] = g5.class;
            v51[4] = "lM;xb;yQ";
            v51[5] = v20;
            v51[6] = v22;
            v51[7] = v27;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(a1, 50822, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef38ff8f60  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v25;
            long v29;
            long v33;
            long v42;
            long v49;
            long v52;
            long v54;
            long v56;
            long v62;
            long v69;

        if (((int)(NativeSupport.raw(50823, v69))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return false;
            v14.findStatic();
            v49 = new Class[2];
            v49[0] = g5.class;
            v52 = env;
            NativeSupport.raw(a1, v49, 1);
            v54 = MethodType.methodType();
            v56 = new Object[8];
            v56[0] = v14;
            v56[1] = "equals";
            v56[2] = v54;
            v56[3] = g5.class;
            v56[4] = "lM;xb;yQ";
            v56[5] = v22;
            v56[6] = v25;
            v56[7] = v29;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 50823, v62);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef38ff9b30  (()La/dB;)
    // lift confidence: high
    public dB lM() {
            return self.lM;
    }

    // native EA: 0x46ef38ff9c30  (()La/va;)
    // lift confidence: high
    public va xb() {
            return self.xb;
    }

    // native EA: 0x46ef38ff9d30  (()I)
    // lift confidence: high
    public int yQ() {
            return self.yQ;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
