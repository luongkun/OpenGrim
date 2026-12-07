package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/MT
public class MT extends Record {

    private int Wk; // I
    private int WS; // I
    private CharSequence JK; // Ljava/lang/CharSequence;
    private CharSequence JX; // Ljava/lang/CharSequence;
    private boolean ri; // Z
    private boolean rQ; // Z
    private boolean rF; // Z
    private boolean r_; // Z
    private int Wd; // I

    public MT(int arg0, int arg1, CharSequence arg2, CharSequence arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7, int arg8) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ce2cd00  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v26;
            long v27;
            long v32;
            long v38;
            long v41;
            long v51;
            long v55;
            long v57;
            long v61;
            long v67;
            long v73;
            long v75;
            long v83;
            long v84;
            long v85;
            long v86;

        if (((int)(NativeSupport.raw(74905, v73))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            GetStaticObjectField(Boolean.class);
            v86 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v85 = MethodHandleNatives.linkMethodHandleConstant();
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v38 = new Class[6];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = TypeDescriptor.class;
            v38[3] = Class.class;
            v38[4] = String.class;
            v38[5] = MethodHandle[].class;
            v51 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v55 = new Class[1];
            v55[0] = MT.class;
            v57 = MethodType.methodType();
            v61 = new Object[14];
            v61[0] = v10;
            v61[1] = "toString";
            v61[2] = v57;
            v61[3] = MT.class;
            v61[4] = "Wk;WS;JK;JX;ri;rQ;rF;r_;Wd";
            v61[5] = v22;
            v61[6] = v23;
            v61[7] = v26;
            v61[8] = v27;
            v61[9] = v86;
            v61[10] = v85;
            v61[11] = v84;
            v61[12] = v75;
            v61[13] = v83;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 74905, v67);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ce2dc50  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v28;
            long v29;
            long v34;
            long v38;
            long v41;
            long v44;
            long v54;
            long v58;
            long v60;
            long v64;
            long v70;
            long v73;
            long v76;
            long v79;
            long v86;
            long v87;
            long v88;
            long v89;

        if (((int)(NativeSupport.raw(74906, v76))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            GetStaticObjectField(Boolean.class);
            v89 = MethodHandleNatives.linkMethodHandleConstant();
            v34 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v88 = MethodHandleNatives.linkMethodHandleConstant();
            v87 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v38 = env;
            v73 = NativeSupport.raw(a1, Integer.class);
            v86 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v41 = new Class[6];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = TypeDescriptor.class;
            v41[3] = Class.class;
            v41[4] = String.class;
            v41[5] = MethodHandle[].class;
            v54 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v58 = new Class[1];
            v58[0] = MT.class;
            v60 = MethodType.methodType();
            v64 = new Object[14];
            v64[0] = v12;
            v64[1] = "hashCode";
            v64[2] = v60;
            v64[3] = MT.class;
            v64[4] = "Wk;WS;JK;JX;ri;rQ;rF;r_;Wd";
            v64[5] = v24;
            v64[6] = v25;
            v64[7] = v28;
            v64[8] = v29;
            v64[9] = v89;
            v64[10] = v88;
            v64[11] = v87;
            v64[12] = v79;
            v64[13] = v86;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 74906, v70);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3ce2ebf0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v28;
            long v29;
            long v31;
            long v33;
            long v45;
            long v46;
            long v49;
            long v58;
            long v66;
            long v69;
            long v71;
            long v72;
            long v78;
            long v83;
            long v84;
            long v95;
            long v96;
            long v97;
            long v98;

        if (((int)(NativeSupport.raw(74907, v84))) == 0) {
            v14 = Object.lookup();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            v97 = MethodHandleNatives.linkMethodHandleConstant();
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v45 = env;
            v46 = NativeSupport.raw(a1, 6, Class.class, 0, 1, MT.class, "Wd", Integer.TYPE);
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = TypeDescriptor.class;
            v46[3] = Class.class;
            v46[4] = String.class;
            v46[5] = MethodHandle[].class;
            v58 = MethodType.methodType();
            return false;
            v14.findStatic();
            v66 = new Class[2];
            v66[0] = MT.class;
            v69 = env;
            NativeSupport.raw(a1, v66, 1);
            v71 = MethodType.methodType();
            v72 = new Object[14];
            v72[0] = v14;
            v72[1] = "equals";
            v72[2] = v71;
            v72[3] = MT.class;
            v72[4] = "Wk;WS;JK;JX;ri;rQ;rF;r_;Wd";
            v72[5] = v28;
            v72[6] = v29;
            v72[7] = v31;
            v72[8] = v33;
            v72[9] = v98;
            v72[10] = v97;
            v72[11] = v96;
            v72[12] = v95;
            v72[13] = v83;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 74907, v78);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3ce2fc50  (()I)
    // lift confidence: high
    public int Wk() {
            return self.Wk;
    }

    // native EA: 0x46ef3ce2fd50  (()I)
    // lift confidence: high
    public int WS() {
            return self.WS;
    }

    // native EA: 0x46ef3ce2fe50  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence JK() {
            return self.JK;
    }

    // native EA: 0x46ef3ce2ff50  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence JX() {
            return self.JX;
    }

    // native EA: 0x46ef3ce30050  (()Z)
    // lift confidence: high
    public boolean ri() {
            return (self.ri != 0);
    }

    // native EA: 0x46ef3ce30150  (()Z)
    // lift confidence: high
    public boolean rQ() {
            return (self.rQ != 0);
    }

    // native EA: 0x46ef3ce30250  (()Z)
    // lift confidence: high
    public boolean rF() {
            return (self.rF != 0);
    }

    // native EA: 0x46ef3ce30350  (()Z)
    // lift confidence: high
    public boolean r_() {
            return (self.r_ != 0);
    }

    // native EA: 0x46ef3ce30450  (()I)
    // lift confidence: high
    public int Wd() {
            return self.Wd;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
