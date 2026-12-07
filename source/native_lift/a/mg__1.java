package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/mg
public class mg extends Record implements AutoCloseable {

    private GlShaderModule H0; // Lcom/mojang/blaze3d/opengl/GlShaderModule;
    private GlShaderModule Hi; // Lcom/mojang/blaze3d/opengl/GlShaderModule;

    public mg(GlShaderModule arg0, GlShaderModule arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bfd5cc0  (()V)
    // lift confidence: low
    public void close() {
            long v21;

        v21 = 0;
        if (self.H0 != 0) {
            self.H0[0] = /*value unresolved*/ null;
            QV.R(self.H0);
            if (self == 0) {
            }
            return;
            v21 = 0;
            if (self.Hi != 0) {
                self.Hi[0] = /*value unresolved*/ null;
                QV.R(self.Hi);
                return;
            }
        }
    }

    // native EA: 0x46ef3bfd6120  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v20;
            long v23;
            long v27;
            long v36;
            long v39;
            long v41;
            long v43;
            long v49;
            long v55;

        if (((int)(NativeSupport.raw(29775, v55))) == 0) {
            v10 = Object.lookup();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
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
            v39[0] = mg.class;
            v41 = MethodType.methodType();
            v43 = new Object[7];
            v43[0] = v10;
            v43[1] = "toString";
            v43[2] = v41;
            v43[3] = mg.class;
            v43[4] = "H0;Hi";
            v43[5] = v20;
            v43[6] = v23;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v49 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 29775, v49);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3bfd6af0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v22;
            long v25;
            long v29;
            long v38;
            long v47;
            long v49;
            long v53;
            long v59;
            long v64;

        if (((int)(NativeSupport.raw(29776, v64))) == 0) {
            v12 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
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
            v47[0] = mg.class;
            v49 = MethodType.methodType();
            v53 = new Object[7];
            v53[0] = v12;
            v53[1] = "hashCode";
            v53[2] = v49;
            v53[3] = mg.class;
            v53[4] = "H0;Hi";
            v53[5] = v22;
            v53[6] = v25;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 29776, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef3bfd7560  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v24;
            long v26;
            long v29;
            long v30;
            long v39;
            long v47;
            long v50;
            long v52;
            long v54;
            long v60;
            long v65;

        if (((int)(NativeSupport.raw(29778, v65))) == 0) {
            v14 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v29 = env;
            v30 = NativeSupport.raw(a1, 6, Class.class, 0, 1, mg.class, "Hi", GlShaderModule.class);
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v14.findStatic();
            v47 = new Class[2];
            v47[0] = mg.class;
            v50 = env;
            NativeSupport.raw(a1, v47, 1);
            v52 = MethodType.methodType();
            v54 = new Object[7];
            v54[0] = v14;
            v54[1] = "equals";
            v54[2] = v52;
            v54[3] = mg.class;
            v54[4] = "H0;Hi";
            v54[5] = v24;
            v54[6] = v26;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 29778, v60);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3bfd8000  (()Lcom/mojang/blaze3d/opengl/GlShaderModule;)
    // lift confidence: high
    public GlShaderModule H0() {
            return self.H0;
    }

    // native EA: 0x46ef3bfd8100  (()Lcom/mojang/blaze3d/opengl/GlShaderModule;)
    // lift confidence: high
    public GlShaderModule Hi() {
            return self.Hi;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
