package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Ht
public class Ht extends Record implements le {

    private List F; // Ljava/util/List;
    private String Z; // Ljava/lang/String;
    private List R; // Ljava/util/List;
    private List J; // Ljava/util/List;
    private boolean S; // Z
    private CNi e; // La/CNi;

    public Ht(List arg0, String arg1, List arg2, List arg3, boolean arg4, CNi arg5) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3abd8390  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v23;
            long v24;
            long v31;
            long v32;
            long v42;
            long v48;
            long v50;
            long v55;
            long v61;
            long v64;
            long v67;
            long v68;
            long v74;
            long v75;

        if (((int)(NativeSupport.raw(80763, v67))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v64 = &aBxes[2];
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v31 = env;
            v32 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Ht.class, v64, CNi.class);
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            v68 = v10.findStatic();
            return null;
            v48 = new Class[1];
            v48[0] = Ht.class;
            v50 = MethodType.methodType();
            v55 = new Object[11];
            v55[0] = v10;
            v55[1] = "toString";
            v55[2] = v50;
            v55[3] = Ht.class;
            v55[4] = "F;Z;R;J;S;e";
            v55[5] = v18;
            v55[6] = v20;
            v55[7] = v23;
            v55[8] = v24;
            v55[9] = v75;
            v55[10] = v74;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(a1, 80763, v61);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3abd9060  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v25;
            long v26;
            long v33;
            long v34;
            long v43;
            long v51;
            long v53;
            long v55;
            long v61;
            long v63;
            long v66;
            long v73;
            long v74;

        if (((int)(NativeSupport.raw(80765, v66))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            v63 = &aBxes[2];
            v73 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v33 = env;
            v34 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Ht.class, v63, CNi.class);
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = TypeDescriptor.class;
            v34[3] = Class.class;
            v34[4] = String.class;
            v34[5] = MethodHandle[].class;
            v43 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v51 = new Class[1];
            v51[0] = Ht.class;
            v53 = MethodType.methodType();
            v55 = new Object[11];
            v55[0] = v12;
            v55[1] = "hashCode";
            v55[2] = v53;
            v55[3] = Ht.class;
            v55[4] = "F;Z;R;J;S;e";
            v55[5] = v20;
            v55[6] = v22;
            v55[7] = v25;
            v55[8] = v26;
            v55[9] = v74;
            v55[10] = v73;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 80765, v61);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3abd9dd0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v27;
            long v28;
            long v32;
            long v36;
            long v37;
            long v47;
            long v54;
            long v57;
            long v59;
            long v62;
            long v68;
            long v73;
            long v77;
            long v78;
            long v85;
            long v86;

        if (((int)(NativeSupport.raw(80766, v77))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = env;
            NativeSupport.raw(a1, Boolean.class);
            v86 = MethodHandleNatives.linkMethodHandleConstant();
            v73 = &aBxes[2];
            v85 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v36 = env;
            v37 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Ht.class, v73, CNi.class);
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = TypeDescriptor.class;
            v37[3] = Class.class;
            v37[4] = String.class;
            v37[5] = MethodHandle[].class;
            v47 = MethodType.methodType();
            v78 = v14.findStatic();
            v54 = new Class[2];
            v54[0] = Ht.class;
            v57 = env;
            NativeSupport.raw(a1, v54, 1);
            v59 = MethodType.methodType();
            v62 = new Object[11];
            v62[0] = v14;
            v62[1] = "equals";
            v62[2] = v59;
            v62[3] = Ht.class;
            v62[4] = "F;Z;R;J;S;e";
            v62[5] = v22;
            v62[6] = v24;
            v62[7] = v27;
            v62[8] = v28;
            v62[9] = v86;
            v62[10] = v85;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(a1, 80766, v68);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3abdab30  (()Ljava/util/List;)
    // lift confidence: high
    public List F() {
            return self.F;
    }

    // native EA: 0x46ef3abdac30  (()Ljava/lang/String;)
    // lift confidence: high
    public String Z() {
            return self.Z;
    }

    // native EA: 0x46ef3abdad30  (()Ljava/util/List;)
    // lift confidence: high
    public List R() {
            return self.R;
    }

    // native EA: 0x46ef3abdae30  (()Ljava/util/List;)
    // lift confidence: high
    public List J() {
            return self.J;
    }

    // native EA: 0x46ef3abdaf30  (()Z)
    // lift confidence: high
    public boolean S() {
            return (self.S != 0);
    }

    // native EA: 0x46ef3abdb030  (()La/CNi;)
    // lift confidence: high
    public CNi e() {
            return self.e;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
