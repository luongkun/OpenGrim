package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/fg
public class fg extends Record {

    private nu FD; // La/nu;
    private v YR; // La/v;
    private c nB; // La/c;
    private Mt _8; // La/Mt;
    private List lG; // Ljava/util/List;

    public fg(nu arg0, v arg1, c arg2, Mt arg3, List arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38963550  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v22;
            long v26;
            long v27;
            long v37;
            long v43;
            long v45;
            long v50;
            long v56;
            long v62;
            long v63;
            long v68;

        if (((int)(NativeSupport.raw(52563, v62))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v68 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v26 = env;
            v27 = NativeSupport.raw(a1, 6, Class.class, 0, 1, fg.class, "lG", List.class);
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            v63 = v10.findStatic();
            return null;
            v43 = new Class[1];
            v43[0] = fg.class;
            v45 = MethodType.methodType();
            v50 = new Object[10];
            v50[0] = v10;
            v50[1] = "toString";
            v50[2] = v45;
            v50[3] = fg.class;
            v50[4] = "FD;YR;nB;_8;lG";
            v50[5] = v18;
            v50[6] = v20;
            v50[7] = v21;
            v50[8] = v22;
            v50[9] = v68;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(a1, 52563, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38964150  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v24;
            long v28;
            long v29;
            long v38;
            long v46;
            long v48;
            long v50;
            long v56;
            long v61;
            long v67;

        if (((int)(NativeSupport.raw(52565, v61))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v67 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v28 = env;
            v29 = NativeSupport.raw(a1, 6, Class.class, 0, 1, fg.class, "lG", List.class);
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v46 = new Class[1];
            v46[0] = fg.class;
            v48 = MethodType.methodType();
            v50 = new Object[10];
            v50[0] = v12;
            v50[1] = "hashCode";
            v50[2] = v48;
            v50[3] = fg.class;
            v50[4] = "FD;YR;nB;_8;lG";
            v50[5] = v20;
            v50[6] = v22;
            v50[7] = v23;
            v50[8] = v24;
            v50[9] = v67;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(a1, 52565, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef38964de0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v26;
            long v30;
            long v31;
            long v40;
            long v48;
            long v51;
            long v53;
            long v55;
            long v61;
            long v69;
            long v76;

        if (((int)(NativeSupport.raw(52567, v69))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v76 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v30 = env;
            v31 = NativeSupport.raw(a1, 6, Class.class, 0, 1, fg.class, "lG", List.class);
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            return false;
            v14.findStatic();
            v48 = new Class[2];
            v48[0] = fg.class;
            v51 = env;
            NativeSupport.raw(a1, v48, 1);
            v53 = MethodType.methodType();
            v55 = new Object[10];
            v55[0] = v14;
            v55[1] = "equals";
            v55[2] = v53;
            v55[3] = fg.class;
            v55[4] = "FD;YR;nB;_8;lG";
            v55[5] = v22;
            v55[6] = v24;
            v55[7] = v25;
            v55[8] = v26;
            v55[9] = v76;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 52567, v61);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef38965ac0  (()La/nu;)
    // lift confidence: high
    public nu FD() {
            return self.FD;
    }

    // native EA: 0x46ef38965bc0  (()La/v;)
    // lift confidence: high
    public v YR() {
            return self.YR;
    }

    // native EA: 0x46ef38965ec0  (()La/c;)
    // lift confidence: high
    public c nB() {
            return self.nB;
    }

    // native EA: 0x46ef38965cc0  (()La/Mt;)
    // lift confidence: high
    public Mt _8() {
            return self._8;
    }

    // native EA: 0x46ef38965dc0  (()Ljava/util/List;)
    // lift confidence: high
    public List lG() {
            return self.lG;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
