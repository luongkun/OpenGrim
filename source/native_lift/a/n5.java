package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/n5
public class n5 extends Record {

    private String Zt; // Ljava/lang/String;
    private mz w0; // La/mz;
    private long se; // J

    public n5(String arg0, mz arg1, long arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d127130  (()Ljava/lang/String;)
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

        if (((int)(NativeSupport.raw(28596, v60))) == 0) {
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
            v43[0] = n5.class;
            v45 = MethodType.methodType();
            v49 = new Object[8];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v45;
            v49[3] = n5.class;
            v49[4] = "Zt;w0;se";
            v49[5] = v18;
            v49[6] = v20;
            v49[7] = v24;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 28596, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d127c30  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v26;
            long v29;
            long v38;
            long v45;
            long v47;
            long v49;
            long v55;
            long v60;

        if (((int)(NativeSupport.raw(28597, v60))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = n5.class;
            v47 = MethodType.methodType();
            v49 = new Object[8];
            v49[0] = v12;
            v49[1] = "hashCode";
            v49[2] = v47;
            v49[3] = n5.class;
            v49[4] = "Zt;w0;se";
            v49[5] = v20;
            v49[6] = v22;
            v49[7] = v26;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 28597, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3d1288b0  ((Ljava/lang/Object;)Z)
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

        if (((int)(NativeSupport.raw(28599, v69))) == 0) {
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
            v49[0] = n5.class;
            v52 = env;
            NativeSupport.raw(a1, v49, 1);
            v54 = MethodType.methodType();
            v56 = new Object[8];
            v56[0] = v14;
            v56[1] = "equals";
            v56[2] = v54;
            v56[3] = n5.class;
            v56[4] = "Zt;w0;se";
            v56[5] = v22;
            v56[6] = v25;
            v56[7] = v29;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 28599, v62);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3d1287b0  (()Ljava/lang/String;)
    // lift confidence: high
    public String Zt() {
            return self.Zt;
    }

    // native EA: 0x46ef3d129480  (()La/mz;)
    // lift confidence: high
    public mz w0() {
            return self.w0;
    }

    // native EA: 0x46ef3d129580  (()J)
    // lift confidence: high
    public long se() {
            return self.se;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
