package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0Q
public class C0Q extends Record {

    private String jb; // Ljava/lang/String;
    private boolean _Y; // Z
    private boolean _o; // Z
    private v8 Ay; // La/v8;

    public C0Q(String arg0, boolean arg1, boolean arg2, v8 arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36c23750  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v24;
            long v26;
            long v27;
            long v29;
            long v32;
            long v42;
            long v48;
            long v50;
            long v54;
            long v60;
            long v66;

        if (((int)(NativeSupport.raw(94119, v66))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = env;
            NativeSupport.raw(a1, Boolean.class);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            v10.findStatic();
            return null;
            v48 = new Class[1];
            v48[0] = C0Q.class;
            v50 = MethodType.methodType();
            v54 = new Object[9];
            v54[0] = v10;
            v54[1] = "toString";
            v54[2] = v50;
            v54[3] = C0Q.class;
            v54[4] = "jb;_Y;_o;Ay";
            v54[5] = v18;
            v54[6] = v26;
            v54[7] = v27;
            v54[8] = v29;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 94119, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36c242f0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v27;
            long v29;
            long v32;
            long v35;
            long v44;
            long v52;
            long v54;
            long v57;
            long v63;
            long v69;

        if (((int)(NativeSupport.raw(94120, v69))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v52 = new Class[1];
            v52[0] = C0Q.class;
            v54 = MethodType.methodType();
            v57 = new Object[9];
            v57[0] = v12;
            v57[1] = "hashCode";
            v57[2] = v54;
            v57[3] = C0Q.class;
            v57[4] = "jb;_Y;_o;Ay";
            v57[5] = v20;
            v57[6] = v27;
            v57[7] = v29;
            v57[8] = v32;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(env, 94120, v63);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef36c24f20  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v28;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v48;
            long v55;
            long v58;
            long v60;
            long v62;
            long v68;
            long v75;
            long v78;

        if (((int)(NativeSupport.raw(94121, v75))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = env;
            NativeSupport.raw(a1, Boolean.class);
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v32 = MethodHandleNatives.linkMethodHandleConstant();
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
            v78 = v14.findStatic();
            v55 = new Class[2];
            v55[0] = C0Q.class;
            v58 = env;
            NativeSupport.raw(a1, v55, 1);
            v60 = MethodType.methodType();
            v62 = new Object[9];
            v62[0] = v14;
            v62[1] = "equals";
            v62[2] = v60;
            v62[3] = C0Q.class;
            v62[4] = "jb;_Y;_o;Ay";
            v62[5] = v22;
            v62[6] = v30;
            v62[7] = v32;
            v62[8] = v35;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 94121, v68);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef36c25b40  (()Ljava/lang/String;)
    // lift confidence: high
    public String jb() {
            return self.jb;
    }

    // native EA: 0x46ef36c25c40  (()Z)
    // lift confidence: high
    public boolean _Y() {
            return (self._Y != 0);
    }

    // native EA: 0x46ef36c25d40  (()Z)
    // lift confidence: high
    public boolean _o() {
            return (self._o != 0);
    }

    // native EA: 0x46ef36c25e40  (()La/v8;)
    // lift confidence: high
    public v8 Ay() {
            return self.Ay;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
