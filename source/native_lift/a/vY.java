package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/vY
public class vY extends Record {

    private AQ Za; // La/AQ;
    private AQ Z3; // La/AQ;
    private AQ Zd; // La/AQ;
    private bN JQ; // La/bN;

    public vY(AQ arg0, AQ arg1, AQ arg2, bN arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41e4f9d0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v21;
            long v22;
            long v25;
            long v29;
            long v38;
            long v44;
            long v46;
            long v49;
            long v55;
            long v62;

        if (((int)(NativeSupport.raw(9185, v62))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            v10.findStatic();
            return null;
            v44 = new Class[1];
            v44[0] = vY.class;
            v46 = MethodType.methodType();
            v49 = new Object[9];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v46;
            v49[3] = vY.class;
            v49[4] = "Za;Z3;Zd;JQ";
            v49[5] = v18;
            v49[6] = v21;
            v49[7] = v22;
            v49[8] = v25;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 9185, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef41e504d0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v23;
            long v24;
            long v27;
            long v31;
            long v40;
            long v49;
            long v51;
            long v54;
            long v60;
            long v67;

        if (((int)(NativeSupport.raw(9186, v67))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v12.findStatic();
            v49 = new Class[1];
            v49[0] = vY.class;
            v51 = MethodType.methodType();
            v54 = new Object[9];
            v54[0] = v12;
            v54[1] = "hashCode";
            v54[2] = v51;
            v54[3] = vY.class;
            v54[4] = "Za;Z3;Zd;JQ";
            v54[5] = v20;
            v54[6] = v23;
            v54[7] = v24;
            v54[8] = v27;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(env, 9186, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef41e51060  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v26;
            long v28;
            long v32;
            long v41;
            long v48;
            long v52;
            long v54;
            long v60;
            long v68;

        if (((int)(NativeSupport.raw(9187, v68))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v41 = MethodType.methodType();
            return false;
            v14.findStatic();
            v48 = new Class[2];
            v48[0] = vY.class;
            v48[0] = /*value unresolved*/ null;
            v52 = MethodType.methodType();
            v54 = new Object[9];
            v54[0] = v14;
            v54[1] = "equals";
            v54[2] = v52;
            v54[3] = vY.class;
            v54[4] = "Za;Z3;Zd;JQ";
            v54[5] = v22;
            v54[6] = v24;
            v54[7] = v26;
            v54[8] = v28;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(env, 9187, v60);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef41e51c30  (()La/AQ;)
    // lift confidence: high
    public AQ Za() {
            return self.Za;
    }

    // native EA: 0x46ef41e51d30  (()La/AQ;)
    // lift confidence: high
    public AQ Z3() {
            return self.Z3;
    }

    // native EA: 0x46ef41e51e30  (()La/AQ;)
    // lift confidence: high
    public AQ Zd() {
            return self.Zd;
    }

    // native EA: 0x46ef41e51f30  (()La/bN;)
    // lift confidence: high
    public bN JQ() {
            return self.JQ;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
