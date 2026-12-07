package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/FA
public class FA extends Record {

    private zr gg; // La/zr;
    private mz uW; // La/mz;
    private W5 B0; // La/W5;
    private mz u_; // La/mz;
    private float Rd; // F
    private CEK uG; // La/CEK;
    private Function wt; // Ljava/util/function/Function;

    public FA(zr arg0, mz arg1, W5 arg2, mz arg3, float arg4, CEK arg5, Function arg6) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38913570  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v22;
            long v29;
            long v30;
            long v40;
            long v46;
            long v48;
            long v53;
            long v59;
            long v65;
            long v66;
            long v73;
            long v74;
            long v75;

        if (((int)(NativeSupport.raw(83003, v65))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            v73 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = env;
            v30 = NativeSupport.raw(a1, 6, Class.class, 0, 1, FA.class, "wt", Function.class);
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
            v46[0] = FA.class;
            v48 = MethodType.methodType();
            v53 = new Object[12];
            v53[0] = v10;
            v53[1] = "toString";
            v53[2] = v48;
            v53[3] = FA.class;
            v53[4] = "gg;uW;B0;u_;Rd;uG;wt";
            v53[5] = v18;
            v53[6] = v20;
            v53[7] = v21;
            v53[8] = v22;
            v53[9] = v75;
            v53[10] = v74;
            v53[11] = v73;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 83003, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38914310  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v24;
            long v31;
            long v32;
            long v41;
            long v49;
            long v51;
            long v53;
            long v59;
            long v64;
            long v72;
            long v73;
            long v74;

        if (((int)(NativeSupport.raw(83004, v64))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v73 = MethodHandleNatives.linkMethodHandleConstant();
            v72 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, FA.class, "wt", Function.class);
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
            v49[0] = FA.class;
            v51 = MethodType.methodType();
            v53 = new Object[12];
            v53[0] = v12;
            v53[1] = "hashCode";
            v53[2] = v51;
            v53[3] = FA.class;
            v53[4] = "gg;uW;B0;u_;Rd;uG;wt";
            v53[5] = v20;
            v53[6] = v22;
            v53[7] = v23;
            v53[8] = v24;
            v53[9] = v74;
            v53[10] = v73;
            v53[11] = v72;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 83004, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef38915140  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v26;
            long v33;
            long v34;
            long v43;
            long v51;
            long v54;
            long v56;
            long v58;
            long v64;
            long v72;
            long v81;
            long v82;
            long v83;

        if (((int)(NativeSupport.raw(83005, v72))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v33 = env;
            v34 = NativeSupport.raw(a1, 6, Class.class, 0, 1, FA.class, "wt", Function.class);
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = TypeDescriptor.class;
            v34[3] = Class.class;
            v34[4] = String.class;
            v34[5] = MethodHandle[].class;
            v43 = MethodType.methodType();
            return false;
            v14.findStatic();
            v51 = new Class[2];
            v51[0] = FA.class;
            v54 = env;
            NativeSupport.raw(a1, v51, 1);
            v56 = MethodType.methodType();
            v58 = new Object[12];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v56;
            v58[3] = FA.class;
            v58[4] = "gg;uW;B0;u_;Rd;uG;wt";
            v58[5] = v22;
            v58[6] = v24;
            v58[7] = v25;
            v58[8] = v26;
            v58[9] = v83;
            v58[10] = v82;
            v58[11] = v81;
            v72 = InternalUtil.invokeMethodHandle();
            v72 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(a1, 83005, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef38915fc0  (()La/zr;)
    // lift confidence: high
    public zr gg() {
            return self.gg;
    }

    // native EA: 0x46ef389160c0  (()La/mz;)
    // lift confidence: high
    public mz uW() {
            return self.uW;
    }

    // native EA: 0x46ef389161c0  (()La/W5;)
    // lift confidence: high
    public W5 B0() {
            return self.B0;
    }

    // native EA: 0x46ef389162c0  (()La/mz;)
    // lift confidence: high
    public mz u_() {
            return self.u_;
    }

    // native EA: 0x46ef389163c0  (()F)
    // lift confidence: high
    public float Rd() {
            return self.Rd;
    }

    // native EA: 0x46ef389164d0  (()La/CEK;)
    // lift confidence: high
    public CEK uG() {
            return self.uG;
    }

    // native EA: 0x46ef389165d0  (()Ljava/util/function/Function;)
    // lift confidence: high
    public Function wt() {
            return self.wt;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
