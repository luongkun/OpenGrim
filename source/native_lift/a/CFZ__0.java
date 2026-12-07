package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFZ
public class CFZ extends Record {

    private int zB; // I
    private M3 Wq; // La/M3;

    public CFZ(int arg0, M3 arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37542c70  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v23;
            long v27;
            long v36;
            long v39;
            long v41;
            long v43;
            long v49;
            long v55;

        if (((int)(NativeSupport.raw(90153, v55))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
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
            v39[0] = CFZ.class;
            v41 = MethodType.methodType();
            v43 = new Object[7];
            v43[0] = v10;
            v43[1] = "toString";
            v43[2] = v41;
            v43[3] = CFZ.class;
            v43[4] = "zB;Wq";
            v43[5] = v21;
            v43[6] = v23;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v49 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 90153, v49);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef375436b0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v26;
            long v27;
            long v30;
            long v33;
            long v43;
            long v49;
            long v51;
            long v57;
            long v63;
            long v69;
            long v70;

        if (((int)(NativeSupport.raw(90152, v69))) == 0) {
            v12 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v33 = new Class[6];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = TypeDescriptor.class;
            v33[3] = Class.class;
            v33[4] = String.class;
            v33[5] = MethodHandle[].class;
            v43 = MethodType.methodType();
            v70 = v12.findStatic();
            v49 = new Class[1];
            v49[0] = CFZ.class;
            v51 = MethodType.methodType();
            v57 = new Object[7];
            v57[0] = v12;
            v57[1] = "hashCode";
            v57[2] = v51;
            v57[3] = CFZ.class;
            v57[4] = "zB;Wq";
            v57[5] = v27;
            v57[6] = v30;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 90152, v63);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37544160  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v27;
            long v30;
            long v31;
            long v40;
            long v47;
            long v51;
            long v53;
            long v59;
            long v65;

        if (((int)(NativeSupport.raw(90155, v65))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v30 = env;
            v31 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CFZ.class, "Wq", M3.class);
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            return false;
            v14.findStatic();
            v47 = new Class[2];
            v47[0] = CFZ.class;
            v47[0] = /*value unresolved*/ null;
            v51 = MethodType.methodType();
            v53 = new Object[7];
            v53[0] = v14;
            v53[1] = "equals";
            v53[2] = v51;
            v53[3] = CFZ.class;
            v53[4] = "zB;Wq";
            v53[5] = v25;
            v53[6] = v27;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 90155, v59);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37544c60  (()I)
    // lift confidence: high
    public int zB() {
            return self.zB;
    }

    // native EA: 0x46ef37544d60  (()La/M3;)
    // lift confidence: high
    public M3 Wq() {
            return self.Wq;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
