package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/I3
public class I3 extends Record {

    private int kA; // I
    private String V9; // Ljava/lang/String;
    private CharSequence vJ; // Ljava/lang/CharSequence;
    private String Vi; // Ljava/lang/String;
    private boolean h_; // Z
    private CharSequence va; // Ljava/lang/CharSequence;
    private CharSequence vd; // Ljava/lang/CharSequence;
    private LM L9; // La/LM;
    private boolean hg; // Z
    private float XV; // F
    private float XS; // F
    private float X1; // F
    private float X0; // F

    public I3(int arg0, String arg1, CharSequence arg2, String arg3, boolean arg4, CharSequence arg5, CharSequence arg6, LM arg7, boolean arg8, float arg9, float arg10, float arg11, float arg12) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b19e2d0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v22;
            long v23;
            long v28;
            long v36;
            long v39;
            long v40;
            long v50;
            long v56;
            long v58;
            long v63;
            long v69;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v93;
            long v94;

        if (((int)(NativeSupport.raw(80682, v75))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            NativeSupport.raw(a1, Boolean.class);
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v94 = MethodHandleNatives.linkMethodHandleConstant();
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v93 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = GetStaticObjectField(Float.class);
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            v36 = env;
            v79 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v39 = env;
            v40 = NativeSupport.raw(a1, 6, Class.class, 0, 1, I3.class, "X0", Float.TYPE);
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = TypeDescriptor.class;
            v40[3] = Class.class;
            v40[4] = String.class;
            v40[5] = MethodHandle[].class;
            v50 = MethodType.methodType();
            v76 = v10.findStatic();
            return null;
            v56 = new Class[1];
            v56[0] = I3.class;
            v58 = MethodType.methodType();
            v63 = new Object[18];
            v63[0] = v10;
            v63[1] = "toString";
            v63[2] = v58;
            v63[3] = I3.class;
            v63[4] = "kA;V9;vJ;Vi;h_;va;vd;L9;hg;XV;XS;X1;X0";
            v63[5] = v21;
            v63[6] = v22;
            v63[7] = v23;
            v63[8] = v84;
            v63[9] = v82;
            v63[10] = v94;
            v63[11] = v81;
            v63[12] = v93;
            v63[13] = v83;
            v63[14] = v80;
            v63[15] = v79;
            v63[16] = v78;
            v63[17] = v77;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 80682, v69);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b19f4d0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v24;
            long v25;
            long v30;
            long v38;
            long v41;
            long v42;
            long v51;
            long v59;
            long v61;
            long v65;
            long v71;
            long v77;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v93;
            long v94;
            long v95;

        if (((int)(NativeSupport.raw(80683, v77))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v86 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = env;
            NativeSupport.raw(a1, Boolean.class);
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v94 = MethodHandleNatives.linkMethodHandleConstant();
            v85 = MethodHandleNatives.linkMethodHandleConstant();
            v82 = GetStaticObjectField(Float.class);
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v38 = env;
            v81 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v41 = env;
            v42 = NativeSupport.raw(a1, 6, Class.class, 0, 1, I3.class, "X0", Float.TYPE);
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = TypeDescriptor.class;
            v42[3] = Class.class;
            v42[4] = String.class;
            v42[5] = MethodHandle[].class;
            v51 = MethodType.methodType();
            return 0;
            v93 = v12.findStatic();
            v59 = new Class[1];
            v59[0] = I3.class;
            v61 = MethodType.methodType();
            v65 = new Object[18];
            v65[0] = v12;
            v65[1] = "hashCode";
            v65[2] = v61;
            v65[3] = I3.class;
            v65[4] = "kA;V9;vJ;Vi;h_;va;vd;L9;hg;XV;XS;X1;X0";
            v65[5] = v23;
            v65[6] = v24;
            v65[7] = v25;
            v65[8] = v86;
            v65[9] = v84;
            v65[10] = v95;
            v65[11] = v83;
            v65[12] = v94;
            v65[13] = v85;
            v65[14] = v82;
            v65[15] = v81;
            v65[16] = v80;
            v65[17] = v79;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(a1, 80683, v71);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3b1a0760  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v26;
            long v27;
            long v32;
            long v37;
            long v38;
            long v41;
            long v44;
            long v53;
            long v60;
            long v64;
            long v66;
            long v72;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;

        if (((int)(NativeSupport.raw(80684, v79))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = env;
            NativeSupport.raw(a1, Boolean.class);
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            v99 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            v37 = env;
            NativeSupport.raw(a1, Float.class);
            v97 = MethodHandleNatives.linkMethodHandleConstant();
            v38 = env;
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v41 = new Class[6];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = TypeDescriptor.class;
            v41[3] = Class.class;
            v41[4] = String.class;
            v41[5] = MethodHandle[].class;
            v53 = MethodType.methodType();
            return false;
            v94 = v14.findStatic();
            v60 = new Class[2];
            v60[0] = I3.class;
            v60[1] = Object.class;
            v64 = MethodType.methodType();
            v66 = new Object[18];
            v66[0] = v14;
            v66[1] = "equals";
            v66[2] = v64;
            v66[3] = I3.class;
            v66[4] = "kA;V9;vJ;Vi;h_;va;vd;L9;hg;XV;XS;X1;X0";
            v66[5] = v25;
            v66[6] = v26;
            v66[7] = v27;
            v66[8] = v84;
            v66[9] = v82;
            v66[10] = v81;
            v66[11] = v99;
            v66[12] = v98;
            v66[13] = v83;
            v66[14] = v97;
            v66[15] = v96;
            v66[16] = v95;
            v66[17] = v80;
            v79 = InternalUtil.invokeMethodHandle();
            v79 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(a1, 80684, v72);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3b1a1a20  (()I)
    // lift confidence: high
    public int kA() {
            return self.kA;
    }

    // native EA: 0x46ef3b1a1b20  (()Ljava/lang/String;)
    // lift confidence: high
    public String V9() {
            return self.V9;
    }

    // native EA: 0x46ef3b1a1c20  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence vJ() {
            return self.vJ;
    }

    // native EA: 0x46ef3b1a1d20  (()Ljava/lang/String;)
    // lift confidence: high
    public String Vi() {
            return self.Vi;
    }

    // native EA: 0x46ef3b1a1e20  (()Z)
    // lift confidence: high
    public boolean h_() {
            return (self.h_ != 0);
    }

    // native EA: 0x46ef3b1a1f20  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence va() {
            return self.va;
    }

    // native EA: 0x46ef3b1a2020  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence vd() {
            return self.vd;
    }

    // native EA: 0x46ef3b1a2120  (()La/LM;)
    // lift confidence: high
    public LM L9() {
            return self.L9;
    }

    // native EA: 0x46ef3b1a2220  (()Z)
    // lift confidence: high
    public boolean hg() {
            return (self.hg != 0);
    }

    // native EA: 0x46ef3b1a2320  (()F)
    // lift confidence: high
    public float XV() {
            return self.XV;
    }

    // native EA: 0x46ef3b1a2430  (()F)
    // lift confidence: high
    public float XS() {
            return self.XS;
    }

    // native EA: 0x46ef3b1a2540  (()F)
    // lift confidence: high
    public float X1() {
            return self.X1;
    }

    // native EA: 0x46ef3b1a2650  (()F)
    // lift confidence: high
    public float X0() {
            return self.X0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
