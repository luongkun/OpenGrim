package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/zz
public class zz extends Record {

    private UUID xZ; // Ljava/util/UUID;
    private UUID xM; // Ljava/util/UUID;
    private String fe; // Ljava/lang/String;
    private Integer cg; // Ljava/lang/Integer;
    private mz DA; // La/mz;

    public zz(UUID arg0, UUID arg1, String arg2, Integer arg3, mz arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4353a110  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v22;
            long v26;
            long v36;
            long v42;
            long v44;
            long v49;
            long v55;
            long v61;
            long v62;
            long v67;

        if (((int)(NativeSupport.raw(1, v61))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v67 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v26 = new Class[6];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = TypeDescriptor.class;
            v26[3] = Class.class;
            v26[4] = String.class;
            v26[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            v62 = v10.findStatic();
            return null;
            v42 = new Class[1];
            v42[0] = zz.class;
            v44 = MethodType.methodType();
            v49 = new Object[10];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v44;
            v49[3] = zz.class;
            v49[4] = "xZ;xM;fe;cg;DA";
            v49[5] = v18;
            v49[6] = v20;
            v49[7] = v21;
            v49[8] = v22;
            v49[9] = v67;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(env, 1, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef435387c0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v24;
            long v28;
            long v37;
            long v45;
            long v47;
            long v51;
            long v57;
            long v63;
            long v67;
            long v68;

        if (((int)(NativeSupport.raw(0, v63))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v68 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            return 0;
            v67 = v12.findStatic();
            v45 = new Class[1];
            v45[0] = zz.class;
            v47 = MethodType.methodType();
            v51 = new Object[10];
            v51[0] = v12;
            v51[1] = "hashCode";
            v51[2] = v47;
            v51[3] = zz.class;
            v51[4] = "xZ;xM;fe;cg;DA";
            v51[5] = v20;
            v51[6] = v22;
            v51[7] = v23;
            v51[8] = v24;
            v51[9] = v68;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 0, v57);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef43539470  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v26;
            long v30;
            long v39;
            long v47;
            long v51;
            long v53;
            long v59;
            long v66;
            long v73;
            long v74;

        if (((int)(NativeSupport.raw(2, v66))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v73 = v14.findStatic();
            v47 = new Class[2];
            v47[0] = zz.class;
            v47[0] = /*value unresolved*/ null;
            v51 = MethodType.methodType();
            v53 = new Object[10];
            v53[0] = v14;
            v53[1] = "equals";
            v53[2] = v51;
            v53[3] = zz.class;
            v53[4] = "xZ;xM;fe;cg;DA";
            v53[5] = v22;
            v53[6] = v24;
            v53[7] = v25;
            v53[8] = v26;
            v53[9] = v74;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 2, v59);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef4353ac80  (()Ljava/util/UUID;)
    // lift confidence: high
    public UUID xZ() {
            return self.xZ;
    }

    // native EA: 0x46ef4353ad80  (()Ljava/util/UUID;)
    // lift confidence: high
    public UUID xM() {
            return self.xM;
    }

    // native EA: 0x46ef4353ae80  (()Ljava/lang/String;)
    // lift confidence: high
    public String fe() {
            return self.fe;
    }

    // native EA: 0x46ef4353af80  (()Ljava/lang/Integer;)
    // lift confidence: high
    public Integer cg() {
            return self.cg;
    }

    // native EA: 0x46ef4353b080  (()La/mz;)
    // lift confidence: high
    public mz DA() {
            return self.DA;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
