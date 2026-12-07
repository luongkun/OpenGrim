package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFT
public class CFT extends Record {

    private DI lv; // La/DI;
    private String ap; // Ljava/lang/String;
    private Map m5; // Ljava/util/Map;
    private jQ eu; // La/jQ;

    public CFT(DI arg0, String arg1, Map arg2, jQ arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3748f6e0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v23;
            long v26;
            long v36;
            long v42;
            long v44;
            long v48;
            long v54;
            long v60;

        if (((int)(NativeSupport.raw(90265, v60))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v26 = new Class[6];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = TypeDescriptor.class;
            v26[3] = Class.class;
            v26[4] = String.class;
            v26[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            v10.findStatic();
            return null;
            v42 = new Class[1];
            v42[0] = CFT.class;
            v44 = MethodType.methodType();
            v48 = new Object[9];
            v48[0] = v10;
            v48[1] = "toString";
            v48[2] = v44;
            v48[3] = CFT.class;
            v48[4] = "lv;ap;m5;eu";
            v48[5] = v18;
            v48[6] = v20;
            v48[7] = v21;
            v48[8] = v23;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 90265, v54);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37490e50  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v25;
            long v28;
            long v37;
            long v45;
            long v47;
            long v50;
            long v56;
            long v62;

        if (((int)(NativeSupport.raw(90267, v62))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = CFT.class;
            v47 = MethodType.methodType();
            v50 = new Object[9];
            v50[0] = v12;
            v50[1] = "hashCode";
            v50[2] = v47;
            v50[3] = CFT.class;
            v50[4] = "lv;ap;m5;eu";
            v50[5] = v20;
            v50[6] = v22;
            v50[7] = v23;
            v50[8] = v25;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 90267, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37490230  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v27;
            long v30;
            long v39;
            long v46;
            long v50;
            long v52;
            long v58;
            long v65;

        if (((int)(NativeSupport.raw(90266, v65))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v14.findStatic();
            v46 = new Class[2];
            v46[0] = CFT.class;
            v46[0] = /*value unresolved*/ null;
            v50 = MethodType.methodType();
            v52 = new Object[9];
            v52[0] = v14;
            v52[1] = "equals";
            v52[2] = v50;
            v52[3] = CFT.class;
            v52[4] = "lv;ap;m5;eu";
            v52[5] = v22;
            v52[6] = v24;
            v52[7] = v25;
            v52[8] = v27;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 90266, v58);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37491a40  (()La/DI;)
    // lift confidence: high
    public DI lv() {
            return self.lv;
    }

    // native EA: 0x46ef37491b40  (()Ljava/lang/String;)
    // lift confidence: high
    public String ap() {
            return self.ap;
    }

    // native EA: 0x46ef37491c40  (()Ljava/util/Map;)
    // lift confidence: high
    public Map m5() {
            return self.m5;
    }

    // native EA: 0x46ef37491d40  (()La/jQ;)
    // lift confidence: high
    public jQ eu() {
            return self.eu;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
