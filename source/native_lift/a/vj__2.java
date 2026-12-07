package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/vj
public class vj extends Record {

    private int mm; // I
    private CharSequence hG; // Ljava/lang/CharSequence;
    private String LW; // Ljava/lang/String;
    private boolean gX; // Z

    public vj(int arg0, CharSequence arg1, String arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41d4cbe0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v22;
            long v23;
            long v29;
            long v30;
            long v33;
            long v42;
            long v46;
            long v48;
            long v52;
            long v58;
            long v65;
            long v68;

        if (((int)(NativeSupport.raw(9096, v65))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v68 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = env;
            v30 = NativeSupport.raw(a1, 6, Class.class, 0, 1, vj.class, "gX", Boolean.TYPE);
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v46 = new Class[1];
            v46[0] = vj.class;
            v48 = MethodType.methodType();
            v52 = new Object[9];
            v52[0] = v10;
            v52[1] = "toString";
            v52[2] = v48;
            v52[3] = vj.class;
            v52[4] = "mm;hG;LW;gX";
            v52[5] = v21;
            v52[6] = v22;
            v52[7] = v23;
            v52[8] = v68;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 9096, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef41d4d7d0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v24;
            long v25;
            long v31;
            long v32;
            long v35;
            long v44;
            long v51;
            long v53;
            long v55;
            long v61;
            long v66;
            long v71;

        if (((int)(NativeSupport.raw(9097, v66))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v71 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, vj.class, "gX", Boolean.TYPE);
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v51 = new Class[1];
            v51[0] = vj.class;
            v53 = MethodType.methodType();
            v55 = new Object[9];
            v55[0] = v12;
            v55[1] = "hashCode";
            v55[2] = v53;
            v55[3] = vj.class;
            v55[4] = "mm;hG;LW;gX";
            v55[5] = v23;
            v55[6] = v24;
            v55[7] = v25;
            v55[8] = v71;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 9097, v61);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef41d4e470  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v26;
            long v27;
            long v32;
            long v35;
            long v38;
            long v48;
            long v55;
            long v58;
            long v60;
            long v62;
            long v68;
            long v73;
            long v75;
            long v76;
            long v81;

        if (((int)(NativeSupport.raw(9098, v76))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = env;
            v73 = NativeSupport.raw(a1, Boolean.class);
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v35 = new Class[6];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v48 = MethodType.methodType();
            v75 = v14.findStatic();
            v55 = new Class[2];
            v55[0] = vj.class;
            v58 = env;
            NativeSupport.raw(a1, v55, 1);
            v60 = MethodType.methodType();
            v62 = new Object[9];
            v62[0] = v14;
            v62[1] = "equals";
            v62[2] = v60;
            v62[3] = vj.class;
            v62[4] = "mm;hG;LW;gX";
            v62[5] = v25;
            v62[6] = v26;
            v62[7] = v27;
            v62[8] = v81;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 9098, v68);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef41d4f0e0  (()I)
    // lift confidence: high
    public int mm() {
            return self.mm;
    }

    // native EA: 0x46ef41d4f1e0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence hG() {
            return self.hG;
    }

    // native EA: 0x46ef41d4f2e0  (()Ljava/lang/String;)
    // lift confidence: high
    public String LW() {
            return self.LW;
    }

    // native EA: 0x46ef41d4f3e0  (()Z)
    // lift confidence: high
    public boolean gX() {
            return (self.gX != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
