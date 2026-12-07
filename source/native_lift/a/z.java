package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/z
public class z extends Record {

    private long AM; // J
    private int mW; // I
    private String lS; // Ljava/lang/String;
    private String lf; // Ljava/lang/String;
    public static z l; // La/z;

    public z(long arg0, int arg1, String arg2, String arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef430615a0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String lS() {
            long v9;
            long v11;
            long v13;

        if (self.lS != 0) {
        } else {
            if (((int)(NativeSupport.raw(1729, v13))) == 0) {
                v9 = NativeSupport.newString(0);
                v13 = v9.intern();
                v11 = NewGlobalRef(v13);
                sub_46EF4360ED20(env, 1729, v11);
            }
        }
            return sub_46EF4360ED20(env, 1729, v11);
    }

    // native EA: 0x46ef430618a0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String lf() {
            long v9;
            long v11;
            long v13;

        if (self.lf != 0) {
        } else {
            if (((int)(NativeSupport.raw(1731, v13))) == 0) {
                v9 = NativeSupport.newString(0);
                v13 = v9.intern();
                v11 = NewGlobalRef(v13);
                sub_46EF4360ED20(env, 1731, v11);
            }
        }
            return sub_46EF4360ED20(env, 1731, v11);
    }

    // native EA: 0x46ef43061b70  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v25;
            long v31;
            long v39;
            long v45;
            long v47;
            long v49;
            long v55;
            long v61;
            long v65;
            long v66;

        if (((int)(NativeSupport.raw(1730, v61))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v66 = MethodHandleNatives.linkMethodHandleConstant();
            v65 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v31 = new Class[6];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            v10.findStatic();
            v45 = new Class[1];
            v45[0] = z.class;
            v47 = MethodType.methodType();
            v49 = new Object[9];
            v49[0] = v10;
            v49[1] = "toString";
            v49[2] = v47;
            v49[3] = z.class;
            v49[4] = "AM;mW;lS;lf";
            v49[5] = v21;
            v49[6] = v25;
            v49[7] = v66;
            v49[8] = v65;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(env, 1730, v55);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef43062690  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v28;
            long v29;
            long v35;
            long v38;
            long v39;
            long v41;
            long v50;
            long v56;
            long v58;
            long v62;
            long v68;
            long v75;
            long v82;

        if (((int)(NativeSupport.raw(1732, v75))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            NativeSupport.raw(a1, Integer.class);
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v38 = env;
            v39 = NativeSupport.raw(a1, 6, Class.class, 0, 1, z.class, "lf", String.class);
            v39[0] = MethodHandles.Lookup.class;
            v41 = env;
            NativeSupport.raw(a1, v39, 1, String.class);
            v39[2] = TypeDescriptor.class;
            v39[3] = Class.class;
            v39[4] = String.class;
            v39[5] = MethodHandle[].class;
            v50 = MethodType.methodType();
            v12.findStatic();
            v56 = new Class[1];
            v56[0] = z.class;
            v58 = MethodType.methodType();
            v62 = new Object[9];
            v62[0] = v12;
            v62[1] = "hashCode";
            v62[2] = v58;
            v62[3] = z.class;
            v62[4] = "AM;mW;lS;lf";
            v62[5] = v23;
            v62[6] = v29;
            v62[7] = v82;
            v62[8] = v35;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 1732, v68);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef43063270  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v29;
            long v36;
            long v37;
            long v44;
            long v51;
            long v55;
            long v57;
            long v63;
            long v69;
            long v71;
            long v75;
            long v76;

        if (((int)(NativeSupport.raw(1733, v69))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v76 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v36 = env;
            v37 = NativeSupport.raw(a1, 6, Class.class, 0, 1, z.class, "lf", String.class);
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = TypeDescriptor.class;
            v37[3] = Class.class;
            v37[4] = String.class;
            v37[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return false;
            v71 = v14.findStatic();
            v51 = new Class[2];
            v51[0] = z.class;
            v51[1] = Object.class;
            v55 = MethodType.methodType();
            v57 = new Object[9];
            v57[0] = v14;
            v57[1] = "equals";
            v57[2] = v55;
            v57[3] = z.class;
            v57[4] = "AM;mW;lS;lf";
            v57[5] = v25;
            v57[6] = v29;
            v57[7] = v76;
            v57[8] = v75;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 1733, v63);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef43063ec0  (()J)
    // lift confidence: high
    public long AM() {
            return self.AM;
    }

    // native EA: 0x46ef43063fc0  (()I)
    // lift confidence: high
    public int mW() {
            return self.mW;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef430640c0  (()V)
    // lift confidence: low
    private static void _b716d1e40fd488ae5076270890aec564() {
            long v4;
            long v5;
            long v6;
            long v10;
            long v12;
            long v13;
            long v15;
            long v18;
            long v19;

        v4 = new z();
        if (v4 != 0) {
            if (((int)(NativeSupport.raw(1734, v19))) != 0) {
            } else {
                v10 = NativeSupport.newString(0);
                v19 = v10.intern();
                v12 = NewGlobalRef(v19);
                v5 = sub_46EF4360ED20(env, 1734, v12);
            }
            if (((int)(NativeSupport.raw(1735, v18))) != 0) {
            } else {
                v13 = NativeSupport.newString(0);
                v18 = v13.intern();
                v15 = NewGlobalRef(v18);
                v6 = sub_46EF4360ED20(env, 1735, v15);
            }
            if (v4 != 0) {
                super.<init>(&0);
                z.l = v4;
        }
        }
    }

}
