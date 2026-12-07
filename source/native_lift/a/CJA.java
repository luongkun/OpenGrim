package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJA
public class CJA extends Record {

    private xC Jy; // La/xC;
    private zr _d; // La/zr;
    private TU nX; // La/TU;
    private float WU; // F
    private RM P7; // La/RM;
    private HU Sv; // La/HU;
    private RL HN; // La/RL;
    private float Wu; // F
    private int OF; // I
    private boolean wY; // Z
    private boolean w3; // Z
    private boolean w6; // Z
    private boolean wM; // Z
    private boolean wA; // Z
    private boolean wg; // Z
    private static long a; // J

    public CJA(xC arg0, zr arg1, TU arg2, float arg3, RM arg4, HU arg5, RL arg6, float arg7, int arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef375d5340  ((La/xC;La/zr;La/TU;)La/pB;)
    // lift confidence: low
    public static pB W(xC arg0, zr arg1, TU arg2) {
            long v14;
            long v15;

        v14 = new pB();
        if (v14 != 0) {
            v15 = CJA.a ^ 0x717EA55EA0B1;
            super.<init>(arg0, arg1, arg2, v15);
        }
            return v15 = CJA.a ^ 0x717EA55EA0B1;
    }

    // native EA: 0x46ef375d54d0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v25;
            long v35;
            long v38;
            long v39;
            long v49;
            long v55;
            long v57;
            long v62;
            long v68;
            long v74;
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
            long v85;
            long v95;
            long v96;

        if (((int)(NativeSupport.raw(89311, v76))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = env;
            NativeSupport.raw(a1, Float.class);
            v85 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v82 = GetStaticObjectField(Boolean.class);
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = env;
            v81 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v38 = env;
            v39 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CJA.class, "wg", Boolean.TYPE);
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = TypeDescriptor.class;
            v39[3] = Class.class;
            v39[4] = String.class;
            v39[5] = MethodHandle[].class;
            v49 = MethodType.methodType();
            v77 = v10.findStatic();
            return null;
            v55 = new Class[1];
            v55[0] = CJA.class;
            v57 = MethodType.methodType();
            v62 = new Object[20];
            v62[0] = v10;
            v62[1] = "toString";
            v62[2] = v57;
            v62[3] = CJA.class;
            v62[4] = "Jy;_d;nX;WU;P7;Sv;HN;Wu;OF;wY;w3;w6;wM;wA;wg";
            v62[5] = v18;
            v62[6] = v20;
            v62[7] = v21;
            v62[8] = v85;
            v62[9] = v84;
            v62[10] = v83;
            v62[11] = v96;
            v62[12] = v74;
            v62[13] = v95;
            v62[14] = v82;
            v62[15] = v81;
            v62[16] = v80;
            v62[17] = v79;
            v62[18] = v78;
            v62[19] = v75;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 89311, v68);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef375d6850  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v27;
            long v37;
            long v40;
            long v41;
            long v50;
            long v58;
            long v60;
            long v64;
            long v70;
            long v76;
            long v77;
            long v78;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v97;
            long v98;

        if (((int)(NativeSupport.raw(89312, v78))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = env;
            NativeSupport.raw(a1, Float.class);
            v88 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v87 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v86 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v85 = MethodHandleNatives.linkMethodHandleConstant();
            v76 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            v84 = GetStaticObjectField(Boolean.class);
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            v37 = env;
            v83 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v40 = env;
            v41 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CJA.class, "wg", Boolean.TYPE);
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = TypeDescriptor.class;
            v41[3] = Class.class;
            v41[4] = String.class;
            v41[5] = MethodHandle[].class;
            v50 = MethodType.methodType();
            return 0;
            v97 = v12.findStatic();
            v58 = new Class[1];
            v58[0] = CJA.class;
            v60 = MethodType.methodType();
            v64 = new Object[20];
            v64[0] = v12;
            v64[1] = "hashCode";
            v64[2] = v60;
            v64[3] = CJA.class;
            v64[4] = "Jy;_d;nX;WU;P7;Sv;HN;Wu;OF;wY;w3;w6;wM;wA;wg";
            v64[5] = v20;
            v64[6] = v22;
            v64[7] = v23;
            v64[8] = v88;
            v64[9] = v87;
            v64[10] = v86;
            v64[11] = v85;
            v64[12] = v76;
            v64[13] = v98;
            v64[14] = v84;
            v64[15] = v83;
            v64[16] = v82;
            v64[17] = v81;
            v64[18] = v80;
            v64[19] = v77;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 89312, v70);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef375d7c80  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v39;
            long v42;
            long v43;
            long v52;
            long v56;
            long v60;
            long v61;
            long v67;
            long v76;
            long v78;
            long v79;
            long v80;
            long v81;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;

        if (((int)(NativeSupport.raw(89313, v76))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = GetStaticObjectField(Float.class);
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v99 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            GetStaticObjectField(Boolean.class);
            v97 = MethodHandleNatives.linkMethodHandleConstant();
            v39 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v94 = MethodHandleNatives.linkMethodHandleConstant();
            v93 = MethodHandleNatives.linkMethodHandleConstant();
            v92 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v42 = env;
            v43 = NativeSupport.raw(a1, 6, Class.class, 0, 1, CJA.class, "wg", Boolean.TYPE);
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = TypeDescriptor.class;
            v43[3] = Class.class;
            v43[4] = String.class;
            v43[5] = MethodHandle[].class;
            v52 = MethodType.methodType();
            return false;
            v14.findStatic();
            v56 = new Class[2];
            v56[0] = CJA.class;
            v56[0] = /*value unresolved*/ null;
            v60 = MethodType.methodType();
            v61 = new Object[20];
            v61[0] = v14;
            v61[1] = "equals";
            v61[2] = v60;
            v61[3] = CJA.class;
            v61[4] = "Jy;_d;nX;WU;P7;Sv;HN;Wu;OF;wY;w3;w6;wM;wA;wg";
            v61[5] = v22;
            v61[6] = v24;
            v61[7] = v25;
            v61[8] = v78;
            v61[9] = v81;
            v61[10] = v80;
            v61[11] = v79;
            v61[12] = v99;
            v61[13] = v98;
            v61[14] = v97;
            v61[15] = v96;
            v61[16] = v95;
            v61[17] = v94;
            v61[18] = v93;
            v61[19] = v92;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 89313, v67);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef375d9070  (()La/xC;)
    // lift confidence: high
    public xC Jy() {
            return self.Jy;
    }

    // native EA: 0x46ef375d9170  (()La/zr;)
    // lift confidence: high
    public zr _d() {
            return self._d;
    }

    // native EA: 0x46ef375d9270  (()La/TU;)
    // lift confidence: high
    public TU nX() {
            return self.nX;
    }

    // native EA: 0x46ef375d9370  (()F)
    // lift confidence: high
    public float WU() {
            return self.WU;
    }

    // native EA: 0x46ef375d9480  (()La/RM;)
    // lift confidence: high
    public RM P7() {
            return self.P7;
    }

    // native EA: 0x46ef375d9580  (()La/HU;)
    // lift confidence: high
    public HU Sv() {
            return self.Sv;
    }

    // native EA: 0x46ef375d9680  (()La/RL;)
    // lift confidence: high
    public RL HN() {
            return self.HN;
    }

    // native EA: 0x46ef375d9780  (()F)
    // lift confidence: high
    public float Wu() {
            return self.Wu;
    }

    // native EA: 0x46ef375d9890  (()I)
    // lift confidence: high
    public int OF() {
            return self.OF;
    }

    // native EA: 0x46ef375d9990  (()Z)
    // lift confidence: high
    public boolean wY() {
            return (self.wY != 0);
    }

    // native EA: 0x46ef375d9a90  (()Z)
    // lift confidence: high
    public boolean w3() {
            return (self.w3 != 0);
    }

    // native EA: 0x46ef375d9b90  (()Z)
    // lift confidence: high
    public boolean w6() {
            return (self.w6 != 0);
    }

    // native EA: 0x46ef375d9c90  (()Z)
    // lift confidence: high
    public boolean wM() {
            return (self.wM != 0);
    }

    // native EA: 0x46ef375d9d90  (()Z)
    // lift confidence: high
    public boolean wA() {
            return (self.wA != 0);
    }

    // native EA: 0x46ef375d9e90  (()Z)
    // lift confidence: high
    public boolean wg() {
            return (self.wg != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef375d9f90  (()V)
    // lift confidence: high
    private static void _6aca0ee8ca1448eb28ae3aa2702b31d2() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            CJA.a = odd.Tf(v5.lookupClass());
        }
    }

}
