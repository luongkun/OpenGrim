package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/lw
public class lw extends Record {

    private int HP; // I
    private int H1; // I
    private boolean DS; // Z
    private LM xF; // La/LM;

    public lw(int arg0, int arg1, boolean arg2, LM arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3be5acd0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v27;
            long v31;
            long v34;
            long v44;
            long v50;
            long v52;
            long v56;
            long v62;
            long v68;
            long v72;

        if (((int)(NativeSupport.raw(31001, v68))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v72 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v31 = new Class[6];
            v34 = env;
            NativeSupport.raw(a1, v31, 0, MethodHandles.Lookup.class);
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            v10.findStatic();
            return null;
            v50 = new Class[1];
            v50[0] = lw.class;
            v52 = MethodType.methodType();
            v56 = new Object[9];
            v56[0] = v10;
            v56[1] = "toString";
            v56[2] = v52;
            v56[3] = lw.class;
            v56[4] = "HP;H1;DS;xF";
            v56[5] = v22;
            v56[6] = v23;
            v56[7] = v27;
            v56[8] = v72;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 31001, v62);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3be5b8c0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v29;
            long v33;
            long v36;
            long v46;
            long v55;
            long v57;
            long v60;
            long v66;
            long v71;
            long v75;

        if (((int)(NativeSupport.raw(31002, v71))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v33 = new Class[6];
            v36 = env;
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v46 = MethodType.methodType();
            v12.findStatic();
            v55 = new Class[1];
            v55[0] = lw.class;
            v57 = MethodType.methodType();
            v60 = new Object[9];
            v60[0] = v12;
            v60[1] = "hashCode";
            v60[2] = v57;
            v60[3] = lw.class;
            v60[4] = "HP;H1;DS;xF";
            v60[5] = v24;
            v60[6] = v25;
            v60[7] = v29;
            v60[8] = v75;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 31002, v66);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3be5c550  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v27;
            long v28;
            long v33;
            long v34;
            long v39;
            long v49;
            long v53;
            long v56;
            long v58;
            long v61;
            long v67;
            long v73;
            long v78;
            long v79;

        if (((int)(NativeSupport.raw(31003, v73))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = env;
            NativeSupport.raw(a1, Boolean.class);
            v34 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v39 = new Class[6];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = TypeDescriptor.class;
            v39[3] = Class.class;
            v39[4] = String.class;
            v39[5] = MethodHandle[].class;
            v49 = MethodType.methodType();
            return false;
            v78 = v14.findStatic();
            v53 = new Class[2];
            v53[0] = lw.class;
            v56 = env;
            NativeSupport.raw(a1, v53, 1);
            v58 = MethodType.methodType();
            v61 = new Object[9];
            v61[0] = v14;
            v61[1] = "equals";
            v61[2] = v58;
            v61[3] = lw.class;
            v61[4] = "HP;H1;DS;xF";
            v61[5] = v27;
            v61[6] = v28;
            v61[7] = v34;
            v61[8] = v79;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 31003, v67);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3be5d1b0  (()I)
    // lift confidence: high
    public int HP() {
            return self.HP;
    }

    // native EA: 0x46ef3be5d2b0  (()I)
    // lift confidence: high
    public int H1() {
            return self.H1;
    }

    // native EA: 0x46ef3be5d3b0  (()Z)
    // lift confidence: high
    public boolean DS() {
            return (self.DS != 0);
    }

    // native EA: 0x46ef3be5d4b0  (()La/LM;)
    // lift confidence: high
    public LM xF() {
            return self.xF;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
