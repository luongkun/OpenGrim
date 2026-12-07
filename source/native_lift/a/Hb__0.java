package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Hb
public class Hb extends Record {

    private le nM; // La/le;
    private int VD; // I

    public Hb(le arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39bb48e0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v23;
            long v27;
            long v36;
            long v39;
            long v41;
            long v44;
            long v50;
            long v56;

        if (((int)(NativeSupport.raw(81048, v56))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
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
            v39[0] = Hb.class;
            v41 = MethodType.methodType();
            v44 = new Object[7];
            v44[0] = v10;
            v44[1] = "toString";
            v44[2] = v41;
            v44[3] = Hb.class;
            v44[4] = "nM;VD";
            v44[5] = v18;
            v44[6] = v23;
            v56 = InternalUtil.invokeMethodHandle();
            v56 = InternalUtil.spreadOf();
            v50 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 81048, v50);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef39bb5330  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v26;
            long v27;
            long v30;
            long v40;
            long v46;
            long v48;
            long v51;
            long v57;
            long v62;
            long v64;

        if (((int)(NativeSupport.raw(81052, v64))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = env;
            v62 = NativeSupport.raw(a1, Integer.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v12.findStatic();
            v46 = new Class[1];
            v46[0] = Hb.class;
            v48 = MethodType.methodType();
            v51 = new Object[7];
            v51[0] = v12;
            v51[1] = "hashCode";
            v51[2] = v48;
            v51[3] = Hb.class;
            v51[4] = "nM;VD";
            v51[5] = v20;
            v51[6] = v27;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 81052, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef39bb5dd0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v27;
            long v30;
            long v31;
            long v40;
            long v47;
            long v51;
            long v53;
            long v59;
            long v66;

        if (((int)(NativeSupport.raw(81053, v66))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v30 = env;
            v31 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Hb.class, "VD", Integer.TYPE);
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
            v47[0] = Hb.class;
            v47[0] = /*value unresolved*/ null;
            v51 = MethodType.methodType();
            v53 = new Object[7];
            v53[0] = v14;
            v53[1] = "equals";
            v53[2] = v51;
            v53[3] = Hb.class;
            v53[4] = "nM;VD";
            v53[5] = v22;
            v53[6] = v27;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 81053, v59);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef39bb68e0  (()La/le;)
    // lift confidence: high
    public le nM() {
            return self.nM;
    }

    // native EA: 0x46ef39bb69e0  (()I)
    // lift confidence: high
    public int VD() {
            return self.VD;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
