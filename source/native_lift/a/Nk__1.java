package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Nk
public class Nk extends Record {

    private int GL; // I
    private int Go; // I
    private CharSequence Fe; // Ljava/lang/CharSequence;
    private String mG; // Ljava/lang/String;
    private Bt RF; // La/Bt;
    private boolean R1; // Z
    private int GX; // I
    private boolean RY; // Z
    private boolean RM; // Z
    private int G3; // I
    private boolean RZ; // Z

    public Nk(int arg0, int arg1, CharSequence arg2, String arg3, Bt arg4, boolean arg5, int arg6, boolean arg7, boolean arg8, int arg9, boolean arg10) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d2b8120  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v24;
            long v25;
            long v36;
            long v45;
            long v48;
            long v58;
            long v64;
            long v66;
            long v70;
            long v76;
            long v82;
            long v83;
            long v84;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;

        if (((int)(NativeSupport.raw(73086, v82))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            v97 = MethodHandleNatives.linkMethodHandleConstant();
            v36 = env;
            NativeSupport.raw(a1, Boolean.class);
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v94 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v45 = new Class[6];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = TypeDescriptor.class;
            v45[3] = Class.class;
            v45[4] = String.class;
            v45[5] = MethodHandle[].class;
            v58 = MethodType.methodType();
            v10.findStatic();
            return null;
            v64 = new Class[1];
            v64[0] = Nk.class;
            v66 = MethodType.methodType();
            v70 = new Object[16];
            v70[0] = v10;
            v70[1] = "toString";
            v70[2] = v66;
            v70[3] = Nk.class;
            v70[4] = "GL;Go;Fe;mG;RF;R1;GX;RY;RM;G3;RZ";
            v70[5] = v22;
            v70[6] = v23;
            v70[7] = v24;
            v70[8] = v25;
            v70[9] = v84;
            v70[10] = v98;
            v70[11] = v97;
            v70[12] = v96;
            v70[13] = v83;
            v70[14] = v95;
            v70[15] = v94;
            v82 = InternalUtil.invokeMethodHandle();
            v82 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(a1, 73086, v76);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d2b92f0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v26;
            long v27;
            long v38;
            long v47;
            long v50;
            long v60;
            long v69;
            long v71;
            long v75;
            long v81;
            long v87;
            long v88;
            long v89;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;

        if (((int)(NativeSupport.raw(73091, v87))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v89 = MethodHandleNatives.linkMethodHandleConstant();
            v102 = MethodHandleNatives.linkMethodHandleConstant();
            v101 = MethodHandleNatives.linkMethodHandleConstant();
            v38 = env;
            NativeSupport.raw(a1, Boolean.class);
            v100 = MethodHandleNatives.linkMethodHandleConstant();
            v88 = MethodHandleNatives.linkMethodHandleConstant();
            v99 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v47 = new Class[6];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = TypeDescriptor.class;
            v47[3] = Class.class;
            v47[4] = String.class;
            v47[5] = MethodHandle[].class;
            v60 = MethodType.methodType();
            v12.findStatic();
            v69 = new Class[1];
            v69[0] = Nk.class;
            v71 = MethodType.methodType();
            v75 = new Object[16];
            v75[0] = v12;
            v75[1] = "hashCode";
            v75[2] = v71;
            v75[3] = Nk.class;
            v75[4] = "GL;Go;Fe;mG;RF;R1;GX;RY;RM;G3;RZ";
            v75[5] = v24;
            v75[6] = v25;
            v75[7] = v26;
            v75[8] = v27;
            v75[9] = v89;
            v75[10] = v102;
            v75[11] = v101;
            v75[12] = v100;
            v75[13] = v88;
            v75[14] = v99;
            v75[15] = v98;
            v87 = InternalUtil.invokeMethodHandle();
            v87 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(a1, 73091, v81);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3d2ba560  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v28;
            long v29;
            long v30;
            long v31;
            long v49;
            long v52;
            long v53;
            long v56;
            long v65;
            long v68;
            long v71;
            long v73;
            long v76;
            long v82;
            long v85;
            long v88;
            long v89;
            long v90;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;

        if (((int)(NativeSupport.raw(73092, v90))) == 0) {
            v14 = Object.lookup();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v106 = MethodHandleNatives.linkMethodHandleConstant();
            v105 = MethodHandleNatives.linkMethodHandleConstant();
            v104 = MethodHandleNatives.linkMethodHandleConstant();
            v103 = MethodHandleNatives.linkMethodHandleConstant();
            v102 = MethodHandleNatives.linkMethodHandleConstant();
            v101 = MethodHandleNatives.linkMethodHandleConstant();
            v49 = env;
            v85 = NativeSupport.raw(a1, Boolean.class);
            v88 = MethodHandleNatives.linkMethodHandleConstant();
            v52 = env;
            v53 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Nk.class, "RZ", v85);
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = TypeDescriptor.class;
            v53[3] = Class.class;
            v53[4] = String.class;
            v53[5] = MethodHandle[].class;
            v65 = MethodType.methodType();
            return false;
            v89 = v14.findStatic();
            v68 = new Class[2];
            v68[0] = Nk.class;
            v71 = env;
            NativeSupport.raw(a1, v68, 1);
            v73 = MethodType.methodType();
            v76 = new Object[16];
            v76[0] = v14;
            v76[1] = "equals";
            v76[2] = v73;
            v76[3] = Nk.class;
            v76[4] = "GL;Go;Fe;mG;RF;R1;GX;RY;RM;G3;RZ";
            v76[5] = v28;
            v76[6] = v29;
            v76[7] = v30;
            v76[8] = v31;
            v76[9] = v106;
            v76[10] = v105;
            v76[11] = v104;
            v76[12] = v103;
            v76[13] = v102;
            v76[14] = v101;
            v76[15] = v88;
            v90 = InternalUtil.invokeMethodHandle();
            v90 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(a1, 73092, v82);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3d2bb7d0  (()I)
    // lift confidence: high
    public int GL() {
            return self.G;
    }

    // native EA: 0x46ef3d2bb8d0  (()I)
    // lift confidence: high
    public int Go() {
            return self.Go;
    }

    // native EA: 0x46ef3d2bb9d0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence Fe() {
            return self.Fe;
    }

    // native EA: 0x46ef3d2bbad0  (()Ljava/lang/String;)
    // lift confidence: high
    public String mG() {
            return self.mG;
    }

    // native EA: 0x46ef3d2bbbd0  (()La/Bt;)
    // lift confidence: high
    public Bt RF() {
            return self.RF;
    }

    // native EA: 0x46ef3d2bbcd0  (()Z)
    // lift confidence: high
    public boolean R1() {
            return (self.R1 != 0);
    }

    // native EA: 0x46ef3d2bbdd0  (()I)
    // lift confidence: high
    public int GX() {
            return self.GX;
    }

    // native EA: 0x46ef3d2bbed0  (()Z)
    // lift confidence: high
    public boolean RY() {
            return (self.RY != 0);
    }

    // native EA: 0x46ef3d2bbfd0  (()Z)
    // lift confidence: high
    public boolean RM() {
            return (self.RM != 0);
    }

    // native EA: 0x46ef3d2bc0d0  (()I)
    // lift confidence: high
    public int G3() {
            return self.G3;
    }

    // native EA: 0x46ef3d2bc1d0  (()Z)
    // lift confidence: high
    public boolean RZ() {
            return (self.RZ != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
