package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/pA
public class pA extends Record {

    private xC rw; // La/xC;
    private AY fr; // La/AY;
    private HS HQ; // La/HS;
    private int nn; // I
    private CharSequence oZ; // Ljava/lang/CharSequence;
    private CharSequence oL; // Ljava/lang/CharSequence;
    private CharSequence oO; // Ljava/lang/CharSequence;

    public pA(xC arg0, AY arg1, HS arg2, int arg3, CharSequence arg4, CharSequence arg5, CharSequence arg6) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ea6bb90  (()Z)
    // lift confidence: high
     boolean R() {
            return (self.fr != 0);
    }

    // native EA: 0x46ef3ea6bd40  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v29;
            long v30;
            long v33;
            long v42;
            long v46;
            long v48;
            long v52;
            long v58;
            long v65;
            long v66;
            long v68;
            long v72;
            long v73;

        if (((int)(NativeSupport.raw(23932, v65))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v68 = MethodHandleNatives.linkMethodHandleConstant();
            v73 = MethodHandleNatives.linkMethodHandleConstant();
            v72 = MethodHandleNatives.linkMethodHandleConstant();
            v66 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = env;
            v30 = NativeSupport.raw(a1, 6, Class.class, 0, 1, pA.class, "oO", CharSequence.class);
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v46 = new Class[1];
            v46[0] = pA.class;
            v48 = MethodType.methodType();
            v52 = new Object[12];
            v52[0] = v10;
            v52[1] = "toString";
            v52[2] = v48;
            v52[3] = pA.class;
            v52[4] = "rw;fr;HQ;nn;oZ;oL;oO";
            v52[5] = v18;
            v52[6] = v20;
            v52[7] = v21;
            v52[8] = v68;
            v52[9] = v73;
            v52[10] = v72;
            v52[11] = v66;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 23932, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ea6caa0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v27;
            long v33;
            long v34;
            long v37;
            long v46;
            long v50;
            long v52;
            long v56;
            long v62;
            long v69;
            long v70;
            long v77;
            long v78;
            long v80;

        if (((int)(NativeSupport.raw(23936, v69))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = env;
            NativeSupport.raw(a1, Integer.class);
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            v70 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v33 = env;
            v34 = NativeSupport.raw(a1, 6, Class.class, 0, 1, pA.class, "oO", CharSequence.class);
            v37 = env;
            NativeSupport.raw(a1, v34, 0, MethodHandles.Lookup.class);
            v34[1] = String.class;
            v34[2] = TypeDescriptor.class;
            v34[3] = Class.class;
            v34[4] = String.class;
            v34[5] = MethodHandle[].class;
            v46 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v50 = new Class[1];
            v50[0] = pA.class;
            v52 = MethodType.methodType();
            v56 = new Object[12];
            v56[0] = v12;
            v56[1] = "hashCode";
            v56[2] = v52;
            v56[3] = pA.class;
            v56[4] = "rw;fr;HQ;nn;oZ;oL;oO";
            v56[5] = v20;
            v56[6] = v22;
            v56[7] = v23;
            v56[8] = v80;
            v56[9] = v78;
            v56[10] = v77;
            v56[11] = v70;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 23936, v62);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3ea6d860  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v33;
            long v34;
            long v43;
            long v51;
            long v54;
            long v56;
            long v58;
            long v64;
            long v71;
            long v79;
            long v80;
            long v81;
            long v82;

        if (((int)(NativeSupport.raw(23937, v71))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v33 = env;
            v34 = NativeSupport.raw(a1, 6, Class.class, 0, 1, pA.class, "oO", CharSequence.class);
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
            v51[0] = pA.class;
            v54 = env;
            NativeSupport.raw(a1, v51, 1);
            v56 = MethodType.methodType();
            v58 = new Object[12];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v56;
            v58[3] = pA.class;
            v58[4] = "rw;fr;HQ;nn;oZ;oL;oO";
            v58[5] = v22;
            v58[6] = v24;
            v58[7] = v25;
            v58[8] = v82;
            v58[9] = v81;
            v58[10] = v80;
            v58[11] = v79;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 23937, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3ea6e690  (()La/xC;)
    // lift confidence: high
    public xC rw() {
            return self.rw;
    }

    // native EA: 0x46ef3ea6e790  (()La/AY;)
    // lift confidence: high
    public AY fr() {
            return self.fr;
    }

    // native EA: 0x46ef3ea6e890  (()La/HS;)
    // lift confidence: high
    public HS HQ() {
            return self.HQ;
    }

    // native EA: 0x46ef3ea6e990  (()I)
    // lift confidence: high
    public int nn() {
            return self.nn;
    }

    // native EA: 0x46ef3ea6ea90  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence oZ() {
            return self.oZ;
    }

    // native EA: 0x46ef3ea6eb90  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence oL() {
            return self.oL;
    }

    // native EA: 0x46ef3ea6ec90  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence oO() {
            return self.oO;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
