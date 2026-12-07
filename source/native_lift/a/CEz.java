package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CEz
public class CEz extends Record {

    private SI nt; // La/SI;
    private TU kH; // La/TU;
    private mz _q; // La/mz;
    private CNO mx; // La/CNO;
    private float R7; // F
    private float RR; // F
    private boolean uz; // Z
    private float Rg; // F
    private float RG; // F
    private boolean u5; // Z

    public CEz(SI arg0, TU arg1, mz arg2, CNO arg3, float arg4, float arg5, boolean arg6, float arg7, float arg8, boolean arg9) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3719e8d0  ((La/SI;)La/J2;)
    // lift confidence: low
    public static J2 S(SI arg0) {
            long v7;

        v7 = new J2();
        if (v7 != 0) {
            super.<init>(arg0);
        }
            return v7 = new J2();
    }

    // native EA: 0x46ef3719e9b0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v22;
            long v41;
            long v42;
            long v45;
            long v54;
            long v58;
            long v60;
            long v64;
            long v70;
            long v77;
            long v79;
            long v80;
            long v88;
            long v89;
            long v90;
            long v91;

        if (((int)(NativeSupport.raw(91257, v77))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = GetStaticObjectField(Float.class);
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            v91 = MethodHandleNatives.linkMethodHandleConstant();
            v90 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = GetStaticObjectField(Float.class);
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v89 = MethodHandleNatives.linkMethodHandleConstant();
            v88 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v41 = env;
            v42 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CEz.class, "u5", Boolean.TYPE);
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            v42[1] = String.class;
            v42[2] = TypeDescriptor.class;
            v42[3] = Class.class;
            v42[4] = String.class;
            v42[5] = MethodHandle[].class;
            v54 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v58 = new Class[1];
            v58[0] = CEz.class;
            v60 = MethodType.methodType();
            v64 = new Object[15];
            v64[0] = v10;
            v64[1] = "toString";
            v64[2] = v60;
            v64[3] = CEz.class;
            v64[4] = "nt;kH;_q;mx;R7;RR;uz;Rg;RG;u5";
            v64[5] = v18;
            v64[6] = v20;
            v64[7] = v21;
            v64[8] = v22;
            v64[9] = v80;
            v64[10] = v91;
            v64[11] = v90;
            v64[12] = v79;
            v64[13] = v89;
            v64[14] = v88;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(a1, 91257, v70);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3719fa40  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v24;
            long v43;
            long v44;
            long v47;
            long v56;
            long v63;
            long v65;
            long v69;
            long v75;
            long v82;
            long v84;
            long v85;
            long v93;
            long v94;
            long v95;
            long v96;

        if (((int)(NativeSupport.raw(91261, v82))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v85 = GetStaticObjectField(Float.class);
            v85 = MethodHandleNatives.linkMethodHandleConstant();
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v84 = GetStaticObjectField(Float.class);
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            v94 = MethodHandleNatives.linkMethodHandleConstant();
            v93 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v43 = env;
            v44 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CEz.class, "u5", Boolean.TYPE);
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = TypeDescriptor.class;
            v44[3] = Class.class;
            v44[4] = String.class;
            v44[5] = MethodHandle[].class;
            v56 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v63 = new Class[1];
            v63[0] = CEz.class;
            v65 = MethodType.methodType();
            v69 = new Object[15];
            v69[0] = v12;
            v69[1] = "hashCode";
            v69[2] = v65;
            v69[3] = CEz.class;
            v69[4] = "nt;kH;_q;mx;R7;RR;uz;Rg;RG;u5";
            v69[5] = v20;
            v69[6] = v22;
            v69[7] = v23;
            v69[8] = v24;
            v69[9] = v85;
            v69[10] = v96;
            v69[11] = v95;
            v69[12] = v84;
            v69[13] = v94;
            v69[14] = v93;
            v82 = InternalUtil.invokeMethodHandle();
            v82 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(a1, 91261, v75);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef371a0b70  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v26;
            long v43;
            long v46;
            long v47;
            long v50;
            long v59;
            long v64;
            long v67;
            long v69;
            long v72;
            long v78;
            long v84;
            long v88;
            long v90;
            long v92;
            long v93;
            long v100;
            long v101;
            long v102;
            long v103;

        if (((int)(NativeSupport.raw(91263, v88))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v93 = GetStaticObjectField(Float.class);
            v93 = MethodHandleNatives.linkMethodHandleConstant();
            v103 = MethodHandleNatives.linkMethodHandleConstant();
            v102 = MethodHandleNatives.linkMethodHandleConstant();
            v92 = GetStaticObjectField(Float.class);
            v92 = MethodHandleNatives.linkMethodHandleConstant();
            v101 = MethodHandleNatives.linkMethodHandleConstant();
            v43 = env;
            v84 = NativeSupport.raw(a1, Boolean.class);
            v100 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v46 = env;
            v47 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CEz.class, "u5", v84);
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = TypeDescriptor.class;
            v47[3] = Class.class;
            v47[4] = String.class;
            v47[5] = MethodHandle[].class;
            v59 = MethodType.methodType();
            return false;
            v90 = v14.findStatic();
            v64 = new Class[2];
            v64[0] = CEz.class;
            v67 = env;
            NativeSupport.raw(a1, v64, 1);
            v69 = MethodType.methodType();
            v72 = new Object[15];
            v72[0] = v14;
            v72[1] = "equals";
            v72[2] = v69;
            v72[3] = CEz.class;
            v72[4] = "nt;kH;_q;mx;R7;RR;uz;Rg;RG;u5";
            v72[5] = v22;
            v72[6] = v24;
            v72[7] = v25;
            v72[8] = v26;
            v72[9] = v93;
            v72[10] = v103;
            v72[11] = v102;
            v72[12] = v92;
            v72[13] = v101;
            v72[14] = v100;
            v88 = InternalUtil.invokeMethodHandle();
            v88 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(a1, 91263, v78);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef371a1ca0  (()La/SI;)
    // lift confidence: high
    public SI nt() {
            return self.nt;
    }

    // native EA: 0x46ef371a1da0  (()La/TU;)
    // lift confidence: high
    public TU kH() {
            return self.kH;
    }

    // native EA: 0x46ef371a1ea0  (()La/mz;)
    // lift confidence: high
    public mz _q() {
            return self._q;
    }

    // native EA: 0x46ef371a1fa0  (()La/CNO;)
    // lift confidence: high
    public CNO mx() {
            return self.mx;
    }

    // native EA: 0x46ef371a20a0  (()F)
    // lift confidence: high
    public float R7() {
            return self.R7;
    }

    // native EA: 0x46ef371a21b0  (()F)
    // lift confidence: high
    public float RR() {
            return self.RR;
    }

    // native EA: 0x46ef371a22c0  (()Z)
    // lift confidence: high
    public boolean uz() {
            return (self.uz != 0);
    }

    // native EA: 0x46ef371a23c0  (()F)
    // lift confidence: high
    public float Rg() {
            return self.Rg;
    }

    // native EA: 0x46ef371a24d0  (()F)
    // lift confidence: high
    public float RG() {
            return self.RG;
    }

    // native EA: 0x46ef371a25e0  (()Z)
    // lift confidence: high
    public boolean u5() {
            return (self.u5 != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
