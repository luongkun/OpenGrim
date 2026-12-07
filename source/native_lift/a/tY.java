package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/tY
public class tY extends Record {

    private Set gu; // Ljava/util/Set;
    private int nv; // I
    private lo n1; // La/lo;
    private int nY; // I
    private boolean D1; // Z
    private xF b1; // La/xF;
    private Object dw; // Ljava/lang/Object;
    public static int J; // I
    public static int x; // I
    private static long a; // J

    public tY(Set arg0, int arg1, lo arg2, int arg3, boolean arg4, xF arg5, Object arg6) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40a5db10  ((La/CEb;[La/CEb;)La/CFN;)
    // lift confidence: low
    public static CFN A(CEb arg0, CEb[] arg1) {
            long v12;

        v12 = new CFN();
        if (v12 != 0) {
            if (v12 != 0) {
                super.<init>(EnumSet.of(arg0, arg1), EnumSet.of(arg0, arg1));
        }
        }
            return v12 = new CFN();
    }

    // native EA: 0x46ef40a5dda0  ((La/CEb;)Z)
    // lift confidence: high
    public boolean k(CEb arg0) {
            long v12;

        if (self.gu != 0) {
            v12 = self.gu.contains(arg0);
        }
            return (v12 = self.gu.contains(arg0) != 0);
    }

    // native EA: 0x46ef40a5df80  (()Z)
    // lift confidence: high
    public boolean DQ() {
            return (self.nv != 0);
    }

    // native EA: 0x46ef40a5e070  (()Z)
    // lift confidence: high
    public boolean D() {
            return (self.nY != 0);
    }

    // native EA: 0x46ef40a5e160  (()Z)
    // lift confidence: high
    public boolean u() {
            return (self.dw != 0);
    }

    // native EA: 0x46ef40a5e260  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v24;
            long v26;
            long v36;
            long v45;
            long v51;
            long v53;
            long v57;
            long v63;
            long v69;
            long v70;
            long v71;
            long v74;
            long v79;
            long v80;

        if (((int)(NativeSupport.raw(19242, v70))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v69 = MethodHandleNatives.linkMethodHandleConstant();
            v36 = new Class[6];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v45 = MethodType.methodType();
            v71 = v10.findStatic();
            return null;
            v51 = new Class[1];
            v51[0] = tY.class;
            v53 = MethodType.methodType();
            v57 = new Object[12];
            v57[0] = v10;
            v57[1] = "toString";
            v57[2] = v53;
            v57[3] = tY.class;
            v57[4] = "gu;nv;n1;nY;D1;b1;dw";
            v57[5] = v18;
            v57[6] = v24;
            v57[7] = v74;
            v57[8] = v26;
            v57[9] = v80;
            v57[10] = v79;
            v57[11] = v69;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 19242, v63);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef40a5f020  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v26;
            long v28;
            long v38;
            long v47;
            long v56;
            long v58;
            long v61;
            long v67;
            long v73;
            long v74;
            long v78;
            long v83;
            long v84;

        if (((int)(NativeSupport.raw(19244, v74))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v84 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            v73 = MethodHandleNatives.linkMethodHandleConstant();
            v38 = new Class[6];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = TypeDescriptor.class;
            v38[3] = Class.class;
            v38[4] = String.class;
            v38[5] = MethodHandle[].class;
            v47 = MethodType.methodType();
            v12.findStatic();
            v56 = new Class[1];
            v56[0] = tY.class;
            v58 = MethodType.methodType();
            v61 = new Object[12];
            v61[0] = v12;
            v61[1] = "hashCode";
            v61[2] = v58;
            v61[3] = tY.class;
            v61[4] = "gu;nv;n1;nY;D1;b1;dw";
            v61[5] = v20;
            v61[6] = v26;
            v61[7] = v78;
            v61[8] = v28;
            v61[9] = v84;
            v61[10] = v83;
            v61[11] = v73;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 19244, v67);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef40a5fe80  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v28;
            long v30;
            long v34;
            long v39;
            long v48;
            long v53;
            long v55;
            long v57;
            long v63;
            long v71;
            long v74;
            long v78;
            long v81;
            long v82;
            long v83;

        if (((int)(NativeSupport.raw(19246, v74))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v34 = env;
            NativeSupport.raw(a1, Boolean.class);
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v71 = MethodHandleNatives.linkMethodHandleConstant();
            v39 = new Class[6];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = TypeDescriptor.class;
            v39[3] = Class.class;
            v39[4] = String.class;
            v39[5] = MethodHandle[].class;
            v48 = MethodType.methodType();
            return false;
            v81 = v14.findStatic();
            v53 = new Class[2];
            v53[0] = tY.class;
            v53[1] = Object.class;
            v55 = MethodType.methodType();
            v57 = new Object[12];
            v57[0] = v14;
            v57[1] = "equals";
            v57[2] = v55;
            v57[3] = tY.class;
            v57[4] = "gu;nv;n1;nY;D1;b1;dw";
            v57[5] = v22;
            v57[6] = v28;
            v57[7] = v78;
            v57[8] = v30;
            v57[9] = v83;
            v57[10] = v82;
            v57[11] = v71;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(a1, 19246, v63);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef40a60cc0  (()Ljava/util/Set;)
    // lift confidence: high
    public Set gu() {
            return self.gu;
    }

    // native EA: 0x46ef40a60dc0  (()I)
    // lift confidence: high
    public int nv() {
            return self.nv;
    }

    // native EA: 0x46ef40a60ec0  (()La/lo;)
    // lift confidence: high
    public lo n1() {
            return self.n1;
    }

    // native EA: 0x46ef40a60fc0  (()I)
    // lift confidence: high
    public int nY() {
            return self.nY;
    }

    // native EA: 0x46ef40a610c0  (()Z)
    // lift confidence: high
    public boolean D1() {
            return (self.D1 != 0);
    }

    // native EA: 0x46ef40a611c0  (()La/xF;)
    // lift confidence: high
    public xF b1() {
            return self.b1;
    }

    // native EA: 0x46ef40a612c0  (()Ljava/lang/Object;)
    // lift confidence: high
    public Object dw() {
            return self.dw;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40a613c0  (()V)
    // lift confidence: high
    private static void _242553fbd34f93fd8af85ee450aa6cc2() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            tY.a = odd.xf(v5.lookupClass());
        }
    }

}
