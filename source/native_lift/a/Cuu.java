package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Cuu
public class Cuu extends Record {

    private int m9; // I
    private String U7; // Ljava/lang/String;
    private boolean ZS; // Z
    private boolean ZR; // Z
    private Bt WW; // La/Bt;
    private String U2; // Ljava/lang/String;
    private boolean ZL; // Z
    private Bt W_; // La/Bt;
    private String UI; // Ljava/lang/String;

    public Cuu(int arg0, String arg1, boolean arg2, boolean arg3, Bt arg4, String arg5, boolean arg6, Bt arg7, String arg8) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37cf2af0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v22;
            long v27;
            long v28;
            long v29;
            long v35;
            long v43;
            long v49;
            long v51;
            long v56;
            long v62;
            long v67;
            long v69;
            long v70;
            long v71;
            long v73;
            long v79;
            long v80;
            long v81;

        if (((int)(NativeSupport.raw(86241, v67))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = env;
            NativeSupport.raw(a1, Boolean.class);
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v71 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            v69 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v73 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v43 = MethodType.methodType();
            v70 = v10.findStatic();
            v49 = new Class[1];
            v49[0] = Cuu.class;
            v51 = MethodType.methodType();
            v56 = new Object[14];
            v56[0] = v10;
            v56[1] = "toString";
            v56[2] = v51;
            v56[3] = Cuu.class;
            v56[4] = "m9;U7;ZS;ZR;WW;U2;ZL;W_;UI";
            v56[5] = v21;
            v56[6] = v22;
            v56[7] = v28;
            v56[8] = v71;
            v56[9] = v81;
            v56[10] = v80;
            v56[11] = v69;
            v56[12] = v73;
            v56[13] = v79;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(a1, 86241, v62);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37cf39c0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v24;
            long v29;
            long v30;
            long v31;
            long v37;
            long v38;
            long v45;
            long v52;
            long v54;
            long v58;
            long v64;
            long v70;
            long v71;
            long v72;
            long v73;
            long v75;
            long v80;
            long v81;
            long v82;

        if (((int)(NativeSupport.raw(86243, v70))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = env;
            NativeSupport.raw(a1, Boolean.class);
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v73 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            v71 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v37 = env;
            v38 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Cuu.class, "UI", String.class);
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = TypeDescriptor.class;
            v38[3] = Class.class;
            v38[4] = String.class;
            v38[5] = MethodHandle[].class;
            v45 = MethodType.methodType();
            return 0;
            v72 = v12.findStatic();
            v52 = new Class[1];
            v52[0] = Cuu.class;
            v54 = MethodType.methodType();
            v58 = new Object[14];
            v58[0] = v12;
            v58[1] = "hashCode";
            v58[2] = v54;
            v58[3] = Cuu.class;
            v58[4] = "m9;U7;ZS;ZR;WW;U2;ZL;W_;UI";
            v58[5] = v23;
            v58[6] = v24;
            v58[7] = v30;
            v58[8] = v73;
            v58[9] = v82;
            v58[10] = v81;
            v58[11] = v71;
            v58[12] = v75;
            v58[13] = v80;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 86243, v64);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37cf4930  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v26;
            long v31;
            long v32;
            long v33;
            long v39;
            long v48;
            long v55;
            long v58;
            long v60;
            long v62;
            long v68;
            long v75;
            long v76;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;

        if (((int)(NativeSupport.raw(86245, v76))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            NativeSupport.raw(a1, Boolean.class);
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v91 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v90 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v89 = MethodHandleNatives.linkMethodHandleConstant();
            v88 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v87 = MethodHandleNatives.linkMethodHandleConstant();
            v86 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v39 = new Class[6];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = TypeDescriptor.class;
            v39[3] = Class.class;
            v39[4] = String.class;
            v39[5] = MethodHandle[].class;
            v48 = MethodType.methodType();
            v75 = v14.findStatic();
            v55 = new Class[2];
            v55[0] = Cuu.class;
            v58 = env;
            NativeSupport.raw(a1, v55, 1);
            v60 = MethodType.methodType();
            v62 = new Object[14];
            v62[0] = v14;
            v62[1] = "equals";
            v62[2] = v60;
            v62[3] = Cuu.class;
            v62[4] = "m9;U7;ZS;ZR;WW;U2;ZL;W_;UI";
            v62[5] = v25;
            v62[6] = v26;
            v62[7] = v32;
            v62[8] = v91;
            v62[9] = v90;
            v62[10] = v89;
            v62[11] = v88;
            v62[12] = v87;
            v62[13] = v86;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 86245, v68);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37cf5890  (()I)
    // lift confidence: high
    public int m9() {
            return self.m9;
    }

    // native EA: 0x46ef37cf5990  (()Ljava/lang/String;)
    // lift confidence: high
    public String U7() {
            return self.U7;
    }

    // native EA: 0x46ef37cf5a90  (()Z)
    // lift confidence: high
    public boolean ZS() {
            return (self.ZS != 0);
    }

    // native EA: 0x46ef37cf5b90  (()Z)
    // lift confidence: high
    public boolean ZR() {
            return (self.ZR != 0);
    }

    // native EA: 0x46ef37cf5c90  (()La/Bt;)
    // lift confidence: high
    public Bt WW() {
            return self.WW;
    }

    // native EA: 0x46ef37cf5d90  (()Ljava/lang/String;)
    // lift confidence: high
    public String U2() {
            return self.U2;
    }

    // native EA: 0x46ef37cf5e90  (()Z)
    // lift confidence: high
    public boolean ZL() {
            return (self.ZL != 0);
    }

    // native EA: 0x46ef37cf5f90  (()La/Bt;)
    // lift confidence: high
    public Bt W_() {
            return self.W_;
    }

    // native EA: 0x46ef37cf6090  (()Ljava/lang/String;)
    // lift confidence: high
    public String UI() {
            return self.UI;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
