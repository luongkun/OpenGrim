package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/va
public class va extends Record {

    private tS dS; // La/tS;
    private boolean g1; // Z
    private boolean gy; // Z
    private boolean gG; // Z
    private mz ZH; // La/mz;
    private wX EZ; // La/wX;
    private wX EJ; // La/wX;
    private wX Ew; // La/wX;
    private static va h; // La/va;

    public va(tS arg0, boolean arg1, boolean arg2, boolean arg3, mz arg4, wX arg5, wX arg6, wX arg7) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41c5c840  (()La/va;)
    // lift confidence: high
    public static va l() {
            return va.h;
    }

    // native EA: 0x46ef41c5c8e0  (()Z)
    // lift confidence: high
    public boolean gN() {
            return (self.ZH != 0);
    }

    // native EA: 0x46ef41c5c9e0  (()Z)
    // lift confidence: high
    public boolean g4() {
            return (self.EZ != 0);
    }

    // native EA: 0x46ef41c5cae0  (()Z)
    // lift confidence: high
    public boolean gZ() {
            return (self.EJ != 0);
    }

    // native EA: 0x46ef41c5cbe0  (()Z)
    // lift confidence: high
    public boolean g3() {
            return (self.Ew != 0);
    }

    // native EA: 0x46ef41c5cce0  (()La/EM;)
    // lift confidence: low
    public static EM U() {
            long v4;

        v4 = new EM();
        if (v4 != 0) {
            super.<init>();
        }
            return v4 = new EM();
    }

    // native EA: 0x46ef41c5cdc0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v24;
            long v26;
            long v27;
            long v28;
            long v29;
            long v35;
            long v36;
            long v39;
            long v48;
            long v54;
            long v56;
            long v60;
            long v66;
            long v72;
            long v74;
            long v75;
            long v78;
            long v82;
            long v83;

        if (((int)(NativeSupport.raw(9179, v74))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = env;
            NativeSupport.raw(a1, Boolean.class);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v72 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v35 = env;
            v36 = NativeSupport.raw(a1, 6, Class.class, 0, 1, va.class, "Ew", wX.class);
            v39 = env;
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            v36[1] = String.class;
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v48 = MethodType.methodType();
            v75 = v10.findStatic();
            return null;
            v54 = new Class[1];
            v54[0] = va.class;
            v56 = MethodType.methodType();
            v60 = new Object[13];
            v60[0] = v10;
            v60[1] = "toString";
            v60[2] = v56;
            v60[3] = va.class;
            v60[4] = "dS;g1;gy;gG;ZH;EZ;EJ;Ew";
            v60[5] = v18;
            v60[6] = v26;
            v60[7] = v28;
            v60[8] = v29;
            v60[9] = v78;
            v60[10] = v83;
            v60[11] = v82;
            v60[12] = v72;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(a1, 9179, v66);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef41c5dbe0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v26;
            long v28;
            long v29;
            long v30;
            long v31;
            long v37;
            long v38;
            long v41;
            long v50;
            long v59;
            long v61;
            long v64;
            long v70;
            long v76;
            long v78;
            long v82;
            long v85;
            long v86;

        if (((int)(NativeSupport.raw(9182, v78))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = env;
            NativeSupport.raw(a1, Boolean.class);
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v86 = MethodHandleNatives.linkMethodHandleConstant();
            v85 = MethodHandleNatives.linkMethodHandleConstant();
            v76 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v37 = env;
            v38 = NativeSupport.raw(a1, 6, Class.class, 0, 1, va.class, "Ew", wX.class);
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = TypeDescriptor.class;
            v38[3] = Class.class;
            v38[4] = String.class;
            v38[5] = MethodHandle[].class;
            v50 = MethodType.methodType();
            v12.findStatic();
            v59 = new Class[1];
            v59[0] = va.class;
            v61 = MethodType.methodType();
            v64 = new Object[13];
            v64[0] = v12;
            v64[1] = "hashCode";
            v64[2] = v61;
            v64[3] = va.class;
            v64[4] = "dS;g1;gy;gG;ZH;EZ;EJ;Ew";
            v64[5] = v20;
            v64[6] = v28;
            v64[7] = v30;
            v64[8] = v31;
            v64[9] = v82;
            v64[10] = v86;
            v64[11] = v85;
            v64[12] = v76;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 9182, v70);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef41c5ea80  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v28;
            long v29;
            long v30;
            long v31;
            long v33;
            long v38;
            long v39;
            long v49;
            long v56;
            long v59;
            long v61;
            long v64;
            long v70;
            long v77;
            long v79;
            long v80;
            long v88;
            long v89;
            long v90;

        if (((int)(NativeSupport.raw(9184, v79))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v90 = MethodHandleNatives.linkMethodHandleConstant();
            v89 = MethodHandleNatives.linkMethodHandleConstant();
            v88 = MethodHandleNatives.linkMethodHandleConstant();
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v38 = env;
            v39 = NativeSupport.raw(a1, 6, Class.class, 0, 1, va.class, "Ew", wX.class);
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = TypeDescriptor.class;
            v39[3] = Class.class;
            v39[4] = String.class;
            v39[5] = MethodHandle[].class;
            v49 = MethodType.methodType();
            v80 = v14.findStatic();
            v56 = new Class[2];
            v56[0] = va.class;
            v59 = env;
            NativeSupport.raw(a1, v56, 1);
            v61 = MethodType.methodType();
            v64 = new Object[13];
            v64[0] = v14;
            v64[1] = "equals";
            v64[2] = v61;
            v64[3] = va.class;
            v64[4] = "dS;g1;gy;gG;ZH;EZ;EJ;Ew";
            v64[5] = v22;
            v64[6] = v28;
            v64[7] = v30;
            v64[8] = v33;
            v64[9] = v90;
            v64[10] = v89;
            v64[11] = v88;
            v64[12] = v77;
            v79 = InternalUtil.invokeMethodHandle();
            v79 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(a1, 9184, v70);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef41c5f900  (()La/tS;)
    // lift confidence: high
    public tS dS() {
            return self.dS;
    }

    // native EA: 0x46ef41c5fa00  (()Z)
    // lift confidence: high
    public boolean g1() {
            return (self.g1 != 0);
    }

    // native EA: 0x46ef41c5fb00  (()Z)
    // lift confidence: high
    public boolean gy() {
            return (self.gy != 0);
    }

    // native EA: 0x46ef41c5fc00  (()Z)
    // lift confidence: high
    public boolean gG() {
            return (self.gG != 0);
    }

    // native EA: 0x46ef41c5fd00  (()La/mz;)
    // lift confidence: high
    public mz ZH() {
            return self.ZH;
    }

    // native EA: 0x46ef41c5fe00  (()La/wX;)
    // lift confidence: high
    public wX EZ() {
            return self.EZ;
    }

    // native EA: 0x46ef41c5ff00  (()La/wX;)
    // lift confidence: high
    public wX EJ() {
            return self.EJ;
    }

    // native EA: 0x46ef41c60000  (()La/wX;)
    // lift confidence: high
    public wX Ew() {
            return self.Ew;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41c60100  (()V)
    // lift confidence: low
    private static void _a491a0b2de617016363ac829fb7d4756() {
            long v3;
            long v6;
            long v19;
            int v22;

        v3 = new va();
        if (v3 != 0) {
            v6 = new tS();
            if (v6 != 0) {
                v22 = 0;
                DWORD2(v22) = 0;
                super.<init>(&0);
                v19 = 0;
                if (v3 != 0) {
                    super.<init>(v6);
                    va.h = v3;
        }
            }
        }
    }

}
