package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/NZ
public class NZ extends Record {

    private String Ku; // Ljava/lang/String;
    private int[] nG; // [I
    private String KS; // Ljava/lang/String;

    public NZ(String arg0, int[] arg1, String arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d7530a0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v23;
            long v26;
            long v34;
            long v40;
            long v42;
            long v45;
            long v51;
            long v57;

        if (((int)(NativeSupport.raw(73242, v57))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v26 = new Class[6];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = TypeDescriptor.class;
            v26[3] = Class.class;
            v26[4] = String.class;
            v26[5] = MethodHandle[].class;
            v34 = MethodType.methodType();
            v10.findStatic();
            v40 = new Class[1];
            v40[0] = NZ.class;
            v42 = MethodType.methodType();
            v45 = new Object[8];
            v45[0] = v10;
            v45[1] = "toString";
            v45[2] = v42;
            v45[3] = NZ.class;
            v45[4] = "Ku;nG;KS";
            v45[5] = v18;
            v45[6] = v20;
            v45[7] = v23;
            v57 = InternalUtil.invokeMethodHandle();
            v57 = InternalUtil.spreadOf();
            v51 = NewGlobalRef(v57);
            v57 = sub_46EF4360ED20(env, 73242, v51);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d753ae0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v25;
            long v28;
            long v36;
            long v45;
            long v47;
            long v50;
            long v56;
            long v63;

        if (((int)(NativeSupport.raw(73245, v63))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = NZ.class;
            v47 = MethodType.methodType();
            v50 = new Object[8];
            v50[0] = v12;
            v50[1] = "hashCode";
            v50[2] = v47;
            v50[3] = NZ.class;
            v50[4] = "Ku;nG;KS";
            v50[5] = v20;
            v50[6] = v22;
            v50[7] = v25;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 73245, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3d7545f0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v25;
            long v28;
            long v32;
            long v39;
            long v46;
            long v50;
            long v53;
            long v59;
            long v66;

        if (((int)(NativeSupport.raw(73246, v66))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v14.findStatic();
            v46 = new Class[2];
            v46[0] = NZ.class;
            v46[1] = Object.class;
            v50 = MethodType.methodType();
            v53 = new Object[8];
            v53[0] = v14;
            v53[1] = "equals";
            v53[2] = v50;
            v53[3] = NZ.class;
            v53[4] = "Ku;nG;KS";
            v53[5] = v22;
            v53[6] = v25;
            v53[7] = v28;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 73246, v59);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3d755120  (()Ljava/lang/String;)
    // lift confidence: high
    public String Ku() {
            return self.Ku;
    }

    // native EA: 0x46ef3d755220  (()[I)
    // lift confidence: high
    public int[] nG() {
            return self.nG;
    }

    // native EA: 0x46ef3d755320  (()Ljava/lang/String;)
    // lift confidence: high
    public String KS() {
            return self.KS;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
