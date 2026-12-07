package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFI
public class CFI extends Record {

    private int pG; // I
    private CharSequence tu; // Ljava/lang/CharSequence;
    private boolean Zq; // Z

    public CFI(int arg0, CharSequence arg1, boolean arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37425e50  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v22;
            long v26;
            long v29;
            long v39;
            long v45;
            long v47;
            long v51;
            long v57;
            long v62;
            long v63;

        if (((int)(NativeSupport.raw(90446, v62))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            v63 = v10.findStatic();
            return null;
            v45 = new Class[1];
            v45[0] = CFI.class;
            v47 = MethodType.methodType();
            v51 = new Object[8];
            v51[0] = v10;
            v51[1] = "toString";
            v51[2] = v47;
            v51[3] = CFI.class;
            v51[4] = "pG;tu;Zq";
            v51[5] = v21;
            v51[6] = v22;
            v51[7] = v26;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 90446, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef374269a0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v24;
            long v28;
            long v31;
            long v40;
            long v47;
            long v49;
            long v51;
            long v57;
            long v62;

        if (((int)(NativeSupport.raw(90448, v62))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v47 = new Class[1];
            v47[0] = CFI.class;
            v49 = MethodType.methodType();
            v51 = new Object[8];
            v51[0] = v12;
            v51[1] = "hashCode";
            v51[2] = v49;
            v51[3] = CFI.class;
            v51[4] = "pG;tu;Zq";
            v51[5] = v23;
            v51[6] = v24;
            v51[7] = v28;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 90448, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37427570  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v26;
            long v30;
            long v31;
            long v34;
            long v37;
            long v47;
            long v54;
            long v57;
            long v59;
            long v61;
            long v67;
            long v72;
            long v74;
            long v75;

        if (((int)(NativeSupport.raw(90450, v75))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = env;
            v72 = NativeSupport.raw(a1, Boolean.class);
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v34 = new Class[6];
            v37 = env;
            NativeSupport.raw(a1, v34, 0, MethodHandles.Lookup.class);
            v34[1] = String.class;
            v34[2] = TypeDescriptor.class;
            v34[3] = Class.class;
            v34[4] = String.class;
            v34[5] = MethodHandle[].class;
            v47 = MethodType.methodType();
            v74 = v14.findStatic();
            v54 = new Class[2];
            v54[0] = CFI.class;
            v57 = env;
            NativeSupport.raw(a1, v54, 1);
            v59 = MethodType.methodType();
            v61 = new Object[8];
            v61[0] = v14;
            v61[1] = "equals";
            v61[2] = v59;
            v61[3] = CFI.class;
            v61[4] = "pG;tu;Zq";
            v61[5] = v25;
            v61[6] = v26;
            v61[7] = v31;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 90450, v67);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37428140  (()I)
    // lift confidence: high
    public int pG() {
            return self.pG;
    }

    // native EA: 0x46ef37428240  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence tu() {
            return self.tu;
    }

    // native EA: 0x46ef37428340  (()Z)
    // lift confidence: high
    public boolean Zq() {
            return (self.Zq != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
