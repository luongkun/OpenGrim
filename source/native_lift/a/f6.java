package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/f6
public class f6 extends Record {

    private int i4; // I
    private CharSequence Na; // Ljava/lang/CharSequence;
    private CharSequence NV; // Ljava/lang/CharSequence;
    private CharSequence NO; // Ljava/lang/CharSequence;
    private LM iY; // La/LM;

    public f6(int arg0, CharSequence arg1, CharSequence arg2, CharSequence arg3, LM arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38893ca0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v25;
            long v26;
            long v27;
            long v31;
            long v32;
            long v42;
            long v48;
            long v50;
            long v56;
            long v62;
            long v70;
            long v71;
            long v74;

        if (((int)(NativeSupport.raw(53428, v70))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, f6.class, "iY", LM.class);
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            v71 = v10.findStatic();
            return null;
            v48 = new Class[1];
            v48[0] = f6.class;
            v50 = MethodType.methodType();
            v56 = new Object[10];
            v56[0] = v10;
            v56[1] = "toString";
            v56[2] = v50;
            v56[3] = f6.class;
            v56[4] = "i4;Na;NV;NO;iY";
            v56[5] = v21;
            v56[6] = v25;
            v56[7] = v26;
            v56[8] = v27;
            v56[9] = v74;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 53428, v62);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38894890  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v26;
            long v27;
            long v31;
            long v32;
            long v36;
            long v46;
            long v50;
            long v52;
            long v56;
            long v62;
            long v69;
            long v70;
            long v71;

        if (((int)(NativeSupport.raw(53429, v69))) == 0) {
            v12 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            v70 = MethodHandleNatives.linkMethodHandleConstant();
            v71 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v36 = new Class[6];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v46 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v50 = new Class[1];
            v50[0] = f6.class;
            v52 = MethodType.methodType();
            v56 = new Object[10];
            v56[0] = v12;
            v56[1] = "hashCode";
            v56[2] = v52;
            v56[3] = f6.class;
            v56[4] = "i4;Na;NV;NO;iY";
            v56[5] = v27;
            v56[6] = v31;
            v56[7] = v32;
            v56[8] = v70;
            v56[9] = v71;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 53429, v62);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef388954f0  ((Ljava/lang/Object;)Z)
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
            long v47;
            long v54;
            long v58;
            long v61;
            long v67;
            long v76;
            long v79;
            long v80;

        if (((int)(NativeSupport.raw(53430, v76))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v35 = new Class[6];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v47 = MethodType.methodType();
            return false;
            v79 = v14.findStatic();
            v54 = new Class[2];
            v54[0] = f6.class;
            v54[1] = Object.class;
            v58 = MethodType.methodType();
            v61 = new Object[10];
            v61[0] = v14;
            v61[1] = "equals";
            v61[2] = v58;
            v61[3] = f6.class;
            v61[4] = "i4;Na;NV;NO;iY";
            v61[5] = v25;
            v61[6] = v29;
            v61[7] = v30;
            v61[8] = v31;
            v61[9] = v80;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 53430, v67);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef388961c0  (()I)
    // lift confidence: high
    public int i4() {
            return self.i4;
    }

    // native EA: 0x46ef388962c0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence Na() {
            return self.Na;
    }

    // native EA: 0x46ef388963c0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence NV() {
            return self.NV;
    }

    // native EA: 0x46ef388964c0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence NO() {
            return self.NO;
    }

    // native EA: 0x46ef388965c0  (()La/LM;)
    // lift confidence: high
    public LM iY() {
            return self.iY;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
