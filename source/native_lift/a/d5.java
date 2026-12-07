package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/d5
public class d5 extends Record {

    private long qE; // J
    private List YI; // Ljava/util/List;

    public d5(long arg0, List arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37e63890  ((JLjava/lang/Throwable;)La/d5;)
    // lift confidence: low
    static d5 q(long arg0, Throwable arg1) {
            long v9;
            int v13;
            long v16;
            long v31;
            long v41;
            long v42;
            long v44;
            long v45;

        v9 = new ArrayList();
        if (v9 != 0) {
            if (v9 == 0) {
                // goto LABEL_52;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            while (1) {
                if (List.class == 0) {
                    // goto LABEL_54;
                }
                if (self.size == 0) {
                    // goto LABEL_54;
                }
                if (v9 == 0) {
                    // goto LABEL_52;
                }
                v41 = v9.size();
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                v42 = 16;
                if (((int)v41) > 15) {
                    break;
                }
                if (jz.class == 0) {
                    // goto LABEL_54;
                }
                v16 = new jz();
                if (v16 == 0) {
                    // goto LABEL_54;
                }
                v44 = sub_46EF4360F4C0(env, arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                if (Throwable.class == 0) {
                    // goto LABEL_54;
                }
                if (self.getStackTrace == 0) {
                    // goto LABEL_54;
                }
                if (arg1 == 0) {
                    // goto LABEL_52;
                }
                v45 = arg1.getStackTrace();
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                if (List.class == 0) {
                    // goto LABEL_54;
                }
                if (List.of == 0) {
                    // goto LABEL_54;
                }
                v45 = List.of(v45);
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                if (jz.class == 0) {
                    // goto LABEL_54;
                }
                if (self. >= init>) {
                    // goto LABEL_54;
                }
                if (v16 == 0) {
                    // goto LABEL_52;
                }
                super.<init>(v44);
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                if (List.class == 0) {
                    // goto LABEL_54;
                }
                if (self.add == 0) {
                    // goto LABEL_54;
                }
                if (v9 == 0) {
                    // goto LABEL_52;
                }
                v41 = v9.add(v16);
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                if (Throwable.class == 0) {
                    // goto LABEL_54;
                }
                if (self.getCause == 0) {
                    // goto LABEL_54;
                }
                if (arg1 == 0) {
                    // goto LABEL_52;
                }
                v41 = arg1.getCause();
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                if (0 >= 0xFF) {
                } else {
                    ++v13;
                }
                if (v41 == 0) {
                    // goto LABEL_41;
                }
            }
            // label LABEL_41:
            if (d5.class == 0) {
                // goto LABEL_54;
            }
            v31 = new d5();
            if (v31 == 0) {
                // goto LABEL_54;
            }
            if (List.class == 0) {
                // goto LABEL_54;
            }
            if (List.copyOf == 0) {
                // goto LABEL_54;
            }
            v44 = List.copyOf(v9);
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            if (d5.class == 0) {
                // goto LABEL_54;
            }
            if (self. >= init>) {
                // goto LABEL_54;
            }
            if (v31 == 0) {
                // label LABEL_52:
                // goto LABEL_54;
            }
            super.<init>(arg0);
            if (0 != 0) {
                PopLocalFrame(v31);
            }
            return null;
        }
        // label LABEL_54:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37e640c0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v21;
            long v23;
            long v27;
            long v36;
            long v39;
            long v41;
            long v43;
            long v49;
            long v55;

        if (((int)(NativeSupport.raw(55733, v55))) == 0) {
            v10 = Object.lookup();
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v39 = new Class[1];
            v39[0] = d5.class;
            v41 = MethodType.methodType();
            v43 = new Object[7];
            v43[0] = v10;
            v43[1] = "toString";
            v43[2] = v41;
            v43[3] = d5.class;
            v43[4] = "qE;YI";
            v43[5] = v21;
            v43[6] = v23;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v49 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 55733, v49);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37e64ad0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v23;
            long v25;
            long v29;
            long v38;
            long v47;
            long v49;
            long v53;
            long v59;
            long v64;

        if (((int)(NativeSupport.raw(55735, v64))) == 0) {
            v12 = Object.lookup();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            v12.findStatic();
            v47 = new Class[1];
            v47[0] = d5.class;
            v49 = MethodType.methodType();
            v53 = new Object[7];
            v53[0] = v12;
            v53[1] = "hashCode";
            v53[2] = v49;
            v53[3] = d5.class;
            v53[4] = "qE;YI";
            v53[5] = v23;
            v53[6] = v25;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 55735, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef37e65580  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v25;
            long v27;
            long v30;
            long v31;
            long v40;
            long v47;
            long v51;
            long v53;
            long v59;
            long v65;

        if (((int)(NativeSupport.raw(55737, v65))) == 0) {
            v14 = Object.lookup();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v30 = env;
            v31 = NativeSupport.raw(a1, 6, Class.class, 0, 1, d5.class, "YI", List.class);
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = TypeDescriptor.class;
            v31[3] = Class.class;
            v31[4] = String.class;
            v31[5] = MethodHandle[].class;
            v40 = MethodType.methodType();
            return false;
            v14.findStatic();
            v47 = new Class[2];
            v47[0] = d5.class;
            v47[0] = /*value unresolved*/ null;
            v51 = MethodType.methodType();
            v53 = new Object[7];
            v53[0] = v14;
            v53[1] = "equals";
            v53[2] = v51;
            v53[3] = d5.class;
            v53[4] = "qE;YI";
            v53[5] = v25;
            v53[6] = v27;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 55737, v59);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37e66080  (()J)
    // lift confidence: high
    public long qE() {
            return self.qE;
    }

    // native EA: 0x46ef37e66180  (()Ljava/util/List;)
    // lift confidence: high
    public List YI() {
            return self.YI;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
