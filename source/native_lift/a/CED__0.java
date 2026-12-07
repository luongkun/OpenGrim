package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CED
public class CED extends Record {

    private int Me; // I
    private String n4; // Ljava/lang/String;
    private String nc; // Ljava/lang/String;

    public CED(int arg0, String arg1, String arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37017d50  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v24;
            long v26;
            long v29;
            long v37;
            long v43;
            long v45;
            long v48;
            long v54;
            long v61;

        if (((int)(NativeSupport.raw(92262, v61))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            v10.findStatic();
            v43 = new Class[1];
            v43[0] = CED.class;
            v45 = MethodType.methodType();
            v48 = new Object[8];
            v48[0] = v10;
            v48[1] = "toString";
            v48[2] = v45;
            v48[3] = CED.class;
            v48[4] = "Me;n4;nc";
            v48[5] = v21;
            v48[6] = v24;
            v48[7] = v26;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(env, 92262, v54);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef370187b0  (()I)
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
            long v44;
            long v48;
            long v50;
            long v53;
            long v59;
            long v65;

        if (((int)(NativeSupport.raw(92265, v65))) == 0) {
            v12 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            v36 = new Class[6];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v48 = new Class[1];
            v48[0] = CED.class;
            v50 = MethodType.methodType();
            v53 = new Object[8];
            v53[0] = v12;
            v53[1] = "hashCode";
            v53[2] = v50;
            v53[3] = CED.class;
            v53[4] = "Me;n4;nc";
            v53[5] = v27;
            v53[6] = v30;
            v53[7] = v33;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 92265, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef370192a0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v29;
            long v31;
            long v35;
            long v42;
            long v49;
            long v53;
            long v56;
            long v62;
            long v70;
            long v71;

        if (((int)(NativeSupport.raw(92267, v70))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return false;
            v71 = v14.findStatic();
            v49 = new Class[2];
            v49[0] = CED.class;
            v49[1] = Object.class;
            v53 = MethodType.methodType();
            v56 = new Object[8];
            v56[0] = v14;
            v56[1] = "equals";
            v56[2] = v53;
            v56[3] = CED.class;
            v56[4] = "Me;n4;nc";
            v56[5] = v25;
            v56[6] = v29;
            v56[7] = v31;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 92267, v62);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37019df0  (()I)
    // lift confidence: high
    public int Me() {
            return self.Me;
    }

    // native EA: 0x46ef37019ef0  (()Ljava/lang/String;)
    // lift confidence: high
    public String n4() {
            return self.n4;
    }

    // native EA: 0x46ef37019ff0  (()Ljava/lang/String;)
    // lift confidence: high
    public String nc() {
            return self.nc;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
