package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sT
public class sT extends Record {

    private int sO; // I
    private CharSequence Y4; // Ljava/lang/CharSequence;
    private String AZ; // Ljava/lang/String;

    public sT(int arg0, CharSequence arg1, String arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef401dd320  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v22;
            long v26;
            long v29;
            long v31;
            long v38;
            long v42;
            long v44;
            long v47;
            long v53;
            long v60;

        if (((int)(NativeSupport.raw(20207, v60))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v31 = env;
            NativeSupport.raw(a1, v29, 1, String.class);
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return null;
            v10.findStatic();
            v42 = new Class[1];
            v42[0] = sT.class;
            v44 = MethodType.methodType();
            v47 = new Object[8];
            v47[0] = v10;
            v47[1] = "toString";
            v47[2] = v44;
            v47[3] = sT.class;
            v47[4] = "sO;Y4;AZ";
            v47[5] = v21;
            v47[6] = v22;
            v47[7] = v26;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v53 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(a1, 20207, v53);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef401dddc0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v26;
            long v27;
            long v30;
            long v33;
            long v36;
            long v43;
            long v47;
            long v49;
            long v53;
            long v59;
            long v66;

        if (((int)(NativeSupport.raw(20209, v66))) == 0) {
            v12 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v36 = new Class[6];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v43 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v47 = new Class[1];
            v47[0] = sT.class;
            v49 = MethodType.methodType();
            v53 = new Object[8];
            v53[0] = v12;
            v53[1] = "hashCode";
            v53[2] = v49;
            v53[3] = sT.class;
            v53[4] = "sO;Y4;AZ";
            v53[5] = v27;
            v53[6] = v30;
            v53[7] = v33;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 20209, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef401de8e0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v26;
            long v30;
            long v33;
            long v35;
            long v42;
            long v49;
            long v53;
            long v55;
            long v61;
            long v67;
            long v68;

        if (((int)(NativeSupport.raw(20211, v67))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v35 = env;
            NativeSupport.raw(a1, v33, 1, String.class);
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return false;
            v68 = v14.findStatic();
            v49 = new Class[2];
            v49[0] = sT.class;
            v49[1] = Object.class;
            v53 = MethodType.methodType();
            v55 = new Object[8];
            v55[0] = v14;
            v55[1] = "equals";
            v55[2] = v53;
            v55[3] = sT.class;
            v55[4] = "sO;Y4;AZ";
            v55[5] = v25;
            v55[6] = v26;
            v55[7] = v30;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(a1, 20211, v61);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef401df460  (()I)
    // lift confidence: high
    public int sO() {
            return self.sO;
    }

    // native EA: 0x46ef401df560  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence Y4() {
            return self.Y4;
    }

    // native EA: 0x46ef401df660  (()Ljava/lang/String;)
    // lift confidence: high
    public String AZ() {
            return self.AZ;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
