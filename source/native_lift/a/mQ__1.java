package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/mQ
public class mQ extends Record {

    private h s2; // La/h;
    private String dG; // Ljava/lang/String;
    private boolean kW; // Z
    private boolean ki; // Z

    public mQ(h arg0, String arg1, boolean arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3cdb3ce0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v25;
            long v26;
            long v27;
            long v30;
            long v40;
            long v46;
            long v48;
            long v52;
            long v58;
            long v64;

        if (((int)(NativeSupport.raw(29928, v64))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = env;
            NativeSupport.raw(a1, Boolean.class);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v10.findStatic();
            return null;
            v46 = new Class[1];
            v46[0] = mQ.class;
            v48 = MethodType.methodType();
            v52 = new Object[9];
            v52[0] = v10;
            v52[1] = "toString";
            v52[2] = v48;
            v52[3] = mQ.class;
            v52[4] = "s2;dG;kW;ki";
            v52[5] = v18;
            v52[6] = v20;
            v52[7] = v26;
            v52[8] = v27;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 29928, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3cdb4870  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v27;
            long v28;
            long v29;
            long v32;
            long v41;
            long v49;
            long v51;
            long v54;
            long v60;
            long v66;

        if (((int)(NativeSupport.raw(29932, v66))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = env;
            NativeSupport.raw(a1, Boolean.class);
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v41 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v49 = new Class[1];
            v49[0] = mQ.class;
            v51 = MethodType.methodType();
            v54 = new Object[9];
            v54[0] = v12;
            v54[1] = "hashCode";
            v54[2] = v51;
            v54[3] = mQ.class;
            v54[4] = "s2;dG;kW;ki";
            v54[5] = v20;
            v54[6] = v22;
            v54[7] = v28;
            v54[8] = v29;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 29932, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3cdb54a0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v25;
            long v31;
            long v32;
            long v35;
            long v45;
            long v52;
            long v55;
            long v57;
            long v61;
            long v67;
            long v73;
            long v75;
            long v76;
            long v79;

        if (((int)(NativeSupport.raw(29933, v75))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            v73 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v45 = MethodType.methodType();
            v76 = v14.findStatic();
            v52 = new Class[2];
            v52[0] = mQ.class;
            v55 = env;
            NativeSupport.raw(a1, v52, 1);
            v57 = MethodType.methodType();
            v61 = new Object[9];
            v61[0] = v14;
            v61[1] = "equals";
            v61[2] = v57;
            v61[3] = mQ.class;
            v61[4] = "s2;dG;kW;ki";
            v61[5] = v22;
            v61[6] = v25;
            v61[7] = v79;
            v61[8] = v32;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 29933, v67);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3cdb60c0  (()La/h;)
    // lift confidence: high
    public h s2() {
            return self.s2;
    }

    // native EA: 0x46ef3cdb61c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String dG() {
            return self.dG;
    }

    // native EA: 0x46ef3cdb62c0  (()Z)
    // lift confidence: high
    public boolean kW() {
            return (self.kW != 0);
    }

    // native EA: 0x46ef3cdb63c0  (()Z)
    // lift confidence: high
    public boolean ki() {
            return (self.ki != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
