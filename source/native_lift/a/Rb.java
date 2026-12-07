package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Rb
public class Rb extends Record {

    private CEs ms; // La/CEs;
    private il oH; // La/il;
    private mz zt; // La/mz;
    private boolean w8; // Z
    private wX LC; // La/wX;
    private i9 ZV; // La/i9;
    private Pg Ok; // La/Pg;
    private double Kg; // D

    public Rb(CEs arg0, il arg1, mz arg2, boolean arg3, wX arg4, i9 arg5, Pg arg6, double arg7) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3faacfb0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v29;
            long v30;
            long v40;
            long v46;
            long v48;
            long v53;
            long v59;
            long v65;
            long v66;
            long v67;
            long v74;
            long v75;
            long v76;
            long v77;

        if (((int)(NativeSupport.raw(65053, v65))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v67 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v76 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = env;
            v30 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Rb.class, "Kg", Double.TYPE);
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            v66 = v10.findStatic();
            return null;
            v46 = new Class[1];
            v46[0] = Rb.class;
            v48 = MethodType.methodType();
            v53 = new Object[13];
            v53[0] = v10;
            v53[1] = "toString";
            v53[2] = v48;
            v53[3] = Rb.class;
            v53[4] = "ms;oH;zt;w8;LC;ZV;Ok;Kg";
            v53[5] = v18;
            v53[6] = v20;
            v53[7] = v21;
            v53[8] = v67;
            v53[9] = v77;
            v53[10] = v76;
            v53[11] = v75;
            v53[12] = v74;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 65053, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3faade50  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v31;
            long v32;
            long v41;
            long v49;
            long v51;
            long v53;
            long v59;
            long v64;
            long v66;
            long v74;
            long v75;
            long v76;
            long v77;

        if (((int)(NativeSupport.raw(65055, v64))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v66 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v76 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Rb.class, "Kg", Double.TYPE);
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
            v49[0] = Rb.class;
            v51 = MethodType.methodType();
            v53 = new Object[13];
            v53[0] = v12;
            v53[1] = "hashCode";
            v53[2] = v51;
            v53[3] = Rb.class;
            v53[4] = "ms;oH;zt;w8;LC;ZV;Ok;Kg";
            v53[5] = v20;
            v53[6] = v22;
            v53[7] = v23;
            v53[8] = v66;
            v53[9] = v77;
            v53[10] = v76;
            v53[11] = v75;
            v53[12] = v74;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 65055, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3faaed90  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v34;
            long v35;
            long v44;
            long v52;
            long v55;
            long v57;
            long v59;
            long v65;
            long v73;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;

        if (((int)(NativeSupport.raw(65057, v73))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v87 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v86 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v85 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v34 = env;
            v35 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Rb.class, "Kg", Double.TYPE);
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return false;
            v14.findStatic();
            v52 = new Class[2];
            v52[0] = Rb.class;
            v55 = env;
            NativeSupport.raw(a1, v52, 1);
            v57 = MethodType.methodType();
            v59 = new Object[13];
            v59[0] = v14;
            v59[1] = "equals";
            v59[2] = v57;
            v59[3] = Rb.class;
            v59[4] = "ms;oH;zt;w8;LC;ZV;Ok;Kg";
            v59[5] = v22;
            v59[6] = v24;
            v59[7] = v25;
            v59[8] = v87;
            v59[9] = v86;
            v59[10] = v85;
            v59[11] = v84;
            v59[12] = v83;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 65057, v65);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3faafd10  (()La/CEs;)
    // lift confidence: high
    public CEs ms() {
            return self.ms;
    }

    // native EA: 0x46ef3faafe10  (()La/il;)
    // lift confidence: high
    public il oH() {
            return self.oH;
    }

    // native EA: 0x46ef3faaff10  (()La/mz;)
    // lift confidence: high
    public mz zt() {
            return self.zt;
    }

    // native EA: 0x46ef3fab0010  (()Z)
    // lift confidence: high
    public boolean w8() {
            return (self.w8 != 0);
    }

    // native EA: 0x46ef3fab0110  (()La/wX;)
    // lift confidence: high
    public wX LC() {
            return self.LC;
    }

    // native EA: 0x46ef3fab0210  (()La/i9;)
    // lift confidence: high
    public i9 ZV() {
            return self.ZV;
    }

    // native EA: 0x46ef3fab0310  (()La/Pg;)
    // lift confidence: high
    public Pg Ok() {
            return self.Ok;
    }

    // native EA: 0x46ef3fab0410  (()D)
    // lift confidence: high
    public double Kg() {
            return self.Kg;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
