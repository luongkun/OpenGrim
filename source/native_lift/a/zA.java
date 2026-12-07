package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/zA
public class zA extends Record {

    private wX no; // La/wX;
    private wX nx; // La/wX;
    private lz sN; // La/lz;
    private boolean We; // Z

    public zA(wX arg0, wX arg1, lz arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef430960e0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v25;
            long v28;
            long v38;
            long v44;
            long v46;
            long v49;
            long v55;
            long v61;

        if (((int)(NativeSupport.raw(1630, v61))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            v10.findStatic();
            return null;
            v44 = new Class[1];
            v44[0] = zA.class;
            v46 = MethodType.methodType();
            v49 = new Object[9];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v46;
            v49[3] = zA.class;
            v49[4] = "no;nx;sN;We";
            v49[5] = v18;
            v49[6] = v20;
            v49[7] = v21;
            v49[8] = v25;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(env, 1630, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef43096c60  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v27;
            long v30;
            long v39;
            long v47;
            long v49;
            long v52;
            long v58;
            long v64;

        if (((int)(NativeSupport.raw(1632, v64))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v47 = new Class[1];
            v47[0] = zA.class;
            v49 = MethodType.methodType();
            v52 = new Object[9];
            v52[0] = v12;
            v52[1] = "hashCode";
            v52[2] = v49;
            v52[3] = zA.class;
            v52[4] = "no;nx;sN;We";
            v52[5] = v20;
            v52[6] = v22;
            v52[7] = v23;
            v52[8] = v27;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 1632, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef43097880  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v26;
            long v31;
            long v35;
            long v38;
            long v48;
            long v54;
            long v57;
            long v59;
            long v61;
            long v67;
            long v74;
            long v77;

        if (((int)(NativeSupport.raw(1633, v74))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            v77 = NativeSupport.raw(a1, Boolean.class);
            v35 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v38 = new Class[6];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = TypeDescriptor.class;
            v38[3] = Class.class;
            v38[4] = String.class;
            v38[5] = MethodHandle[].class;
            v48 = MethodType.methodType();
            v14.findStatic();
            v54 = new Class[2];
            v54[0] = zA.class;
            v57 = env;
            NativeSupport.raw(a1, v54, 1);
            v59 = MethodType.methodType();
            v61 = new Object[9];
            v61[0] = v14;
            v61[1] = "equals";
            v61[2] = v59;
            v61[3] = zA.class;
            v61[4] = "no;nx;sN;We";
            v61[5] = v22;
            v61[6] = v24;
            v61[7] = v26;
            v61[8] = v35;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(a1, 1633, v67);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef43098480  (()La/wX;)
    // lift confidence: high
    public wX no() {
            return self.no;
    }

    // native EA: 0x46ef43098580  (()La/wX;)
    // lift confidence: high
    public wX nx() {
            return self.nx;
    }

    // native EA: 0x46ef43098680  (()La/lz;)
    // lift confidence: high
    public lz sN() {
            return self.sN;
    }

    // native EA: 0x46ef43098780  (()Z)
    // lift confidence: high
    public boolean We() {
            return (self.We != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
