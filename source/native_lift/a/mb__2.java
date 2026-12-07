package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/mb
public class mb extends Record {

    private int DZ; // I
    private int DF; // I
    private int D2; // I
    private int Dx; // I
    private int Dw; // I
    private int Db; // I

    public mb(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3beeab80  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v23;
            long v24;
            long v25;
            long v26;
            long v29;
            long v39;
            long v43;
            long v45;
            long v48;
            long v54;
            long v59;
            long v60;
            long v66;

        if (((int)(NativeSupport.raw(29838, v60))) == 0) {
            v10 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v66 = MethodHandleNatives.linkMethodHandleConstant();
            v59 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v43 = new Class[1];
            v43[0] = mb.class;
            v45 = MethodType.methodType();
            v48 = new Object[11];
            v48[0] = v10;
            v48[1] = "toString";
            v48[2] = v45;
            v48[3] = mb.class;
            v48[4] = "DZ;DF;D2;Dx;Dw;Db";
            v48[5] = v22;
            v48[6] = v24;
            v48[7] = v25;
            v48[8] = v26;
            v48[9] = v66;
            v48[10] = v59;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(a1, 29838, v54);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3beeb810  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v25;
            long v26;
            long v27;
            long v29;
            long v30;
            long v31;
            long v34;
            long v44;
            long v49;
            long v51;
            long v55;
            long v61;
            long v65;
            long v68;
            long v73;

        if (((int)(NativeSupport.raw(29842, v68))) == 0) {
            v12 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v73 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = env;
            v65 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v34 = new Class[6];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = TypeDescriptor.class;
            v34[3] = Class.class;
            v34[4] = String.class;
            v34[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v49 = new Class[1];
            v49[0] = mb.class;
            v51 = MethodType.methodType();
            v55 = new Object[11];
            v55[0] = v12;
            v55[1] = "hashCode";
            v55[2] = v51;
            v55[3] = mb.class;
            v55[4] = "DZ;DF;D2;Dx;Dw;Db";
            v55[5] = v24;
            v55[6] = v26;
            v55[7] = v27;
            v55[8] = v29;
            v55[9] = v73;
            v55[10] = v31;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 29842, v61);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3beec4e0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v29;
            long v30;
            long v32;
            long v33;
            long v36;
            long v46;
            long v53;
            long v56;
            long v58;
            long v60;
            long v66;
            long v75;
            long v76;
            long v79;
            long v83;

        if (((int)(NativeSupport.raw(29846, v75))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Integer.class);
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            v76 = MethodHandleNatives.linkMethodHandleConstant();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v36 = new Class[6];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = TypeDescriptor.class;
            v36[3] = Class.class;
            v36[4] = String.class;
            v36[5] = MethodHandle[].class;
            v46 = MethodType.methodType();
            return false;
            v14.findStatic();
            v53 = new Class[2];
            v53[0] = mb.class;
            v56 = env;
            NativeSupport.raw(a1, v53, 1);
            v58 = MethodType.methodType();
            v60 = new Object[11];
            v60[0] = v14;
            v60[1] = "equals";
            v60[2] = v58;
            v60[3] = mb.class;
            v60[4] = "DZ;DF;D2;Dx;Dw;Db";
            v60[5] = v29;
            v60[6] = v32;
            v60[7] = v33;
            v60[8] = v83;
            v60[9] = v76;
            v60[10] = v79;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 29846, v66);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3beed260  (()I)
    // lift confidence: high
    public int DZ() {
            return self.DZ;
    }

    // native EA: 0x46ef3beed360  (()I)
    // lift confidence: high
    public int DF() {
            return self.DF;
    }

    // native EA: 0x46ef3beed460  (()I)
    // lift confidence: high
    public int D2() {
            return self.D2;
    }

    // native EA: 0x46ef3beed560  (()I)
    // lift confidence: high
    public int Dx() {
            return self.Dx;
    }

    // native EA: 0x46ef3beed660  (()I)
    // lift confidence: high
    public int Dw() {
            return self.Dw;
    }

    // native EA: 0x46ef3beed760  (()I)
    // lift confidence: high
    public int Db() {
            return self.Db;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
