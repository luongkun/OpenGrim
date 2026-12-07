package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/vO
public class vO extends Record implements Sl {

    public vO() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41d756d0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v13;
            long v16;
            long v27;
            long v31;
            long v34;
            long v37;
            long v43;
            long v46;

        if (((int)(NativeSupport.raw(9420, v46))) == 0) {
            v10 = Object.lookup();
            v13 = unk_46EF43BC18C8;
            return null;
            v16 = new Class[6];
            v16[0] = MethodHandles.Lookup.class;
            v16[1] = String.class;
            v16[2] = TypeDescriptor.class;
            v16[3] = Class.class;
            v16[4] = String.class;
            v16[5] = MethodHandle[].class;
            v27 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v31 = new Class[1];
            v31[0] = vO.class;
            v34 = MethodType.methodType();
            v37 = new Object[5];
            v37[0] = v10;
            v37[1] = "toString";
            v37[2] = v34;
            v37[3] = vO.class;
            v37[4] = v13;
            v46 = InternalUtil.invokeMethodHandle();
            v46 = InternalUtil.spreadOf();
            v43 = NewGlobalRef(v46);
            v46 = sub_46EF4360ED20(env, 9420, v43);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef41d75f30  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v15;
            long v18;
            long v29;
            long v37;
            long v39;
            long v42;
            long v48;
            long v51;

        if (((int)(NativeSupport.raw(9421, v51))) == 0) {
            v12 = Object.lookup();
            v15 = unk_46EF43BC18C8;
            return 0;
            v18 = new Class[6];
            v18[0] = MethodHandles.Lookup.class;
            v18[1] = String.class;
            v18[2] = TypeDescriptor.class;
            v18[3] = Class.class;
            v18[4] = String.class;
            v18[5] = MethodHandle[].class;
            v29 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v37 = new Class[1];
            v37[0] = vO.class;
            v39 = MethodType.methodType();
            v42 = new Object[5];
            v42[0] = v12;
            v42[1] = "hashCode";
            v42[2] = v39;
            v42[3] = vO.class;
            v42[4] = v15;
            v51 = InternalUtil.invokeMethodHandle();
            v51 = InternalUtil.spreadOf();
            v48 = NewGlobalRef(v51);
            v51 = sub_46EF4360ED20(env, 9421, v48);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef41d76820  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v17;
            long v20;
            long v30;
            long v39;
            long v44;
            long v45;
            long v51;
            Object[] v55 = new Object[2];

        if (((int)(NativeSupport.raw(9422, stack))) == 0) {
            v14 = Object.lookup();
            v17 = unk_46EF43BC18C8;
            return false;
            v20 = new Class[6];
            v20[0] = MethodHandles.Lookup.class;
            v20[1] = String.class;
            v20[2] = TypeDescriptor.class;
            v20[3] = Class.class;
            v20[4] = String.class;
            v20[5] = MethodHandle[].class;
            v30 = MethodType.methodType();
            return false;
            v14.findStatic();
            v39 = new Class[2];
            v39[0] = vO.class;
            v39[1] = Object.class;
            v44 = MethodType.methodType();
            v45 = new Object[5];
            v45[0] = v14;
            v45[1] = "equals";
            v45[2] = v44;
            v45[3] = vO.class;
            v45[4] = v17;
            v51 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
