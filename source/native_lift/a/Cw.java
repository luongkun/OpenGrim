package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Cw
public class Cw {

    private static int n; // I
    private int a; // I
    private CF0 w; // La/CF0;
    private LM Q; // La/LM;
    private LM K; // La/LM;
    private LM U; // La/LM;
    private boolean L; // Z
    private mt I; // La/mt;
    private String R; // Ljava/lang/String;
    private int D; // I
    private String x; // Ljava/lang/String;
    private boolean Z; // Z
    private boolean C; // Z
    private String G; // Ljava/lang/String;
    private String q; // Ljava/lang/String;
    private String B; // Ljava/lang/String;
    private String j; // Ljava/lang/String;
    private boolean c; // Z
    private String P; // Ljava/lang/String;
    private boolean v; // Z
    private static int X; // I
    private static long b; // J
    private static String[] d; // [Ljava/lang/String;
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map i; // Ljava/util/Map;
    private static Object[] k; // [Ljava/lang/Object;
    private static String[] l; // [Ljava/lang/String;

    public Cw(long arg0, Uj arg1, int arg2, CF0 arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37d26a80  (([Ljava/lang/Object;)La/CF0;)
    // lift confidence: high
     CF0 U(Object[] arg0) {
            return self.w;
    }

    // native EA: 0x46ef37d26b80  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Q(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v29;
            int v30;
            int v31;
            long v37;
            long v39;
            long v42;
            long v47;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v74;
            long v76;
            long v78;
            long v84;
            long v85;
            long v91;
            long v93;
            long v100;
            long v105;
            long v108;
            long v116;
            long v118;
            long v124;
            long v130;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // goto LABEL_83;
                    }
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(86092, v130))) == 0) {
                        v37 = Object.lookup();
                        return;
                        v39 = new Class[3];
                        v42 = env;
                        NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
                        v39[1] = String.class;
                        v39[2] = MethodType.class;
                        v47 = MethodType.methodType();
                        v37.findStatic();
                        v54 = new Class[2];
                        v60 = GetStaticObjectField(Long.class);
                        v54[0] = v60;
                        v54[1] = Long.TYPE;
                        v63 = MethodType.methodType();
                        v65 = new Object[3];
                        v65[0] = v37;
                        v65[1] = "\u00e8";
                        v65[2] = v63;
                        v130 = InternalUtil.invokeMethodHandle();
                        v130 = InternalUtil.spreadOf();
                        v71 = NewGlobalRef(v130);
                        v130 = sub_46EF4360ED20(a1, 86092, v71);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    v27 = v25.intValue();
                    // goto LABEL_25;
                    v29 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_69;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_25:
                    v29 = env;
                    v30 = NativeSupport.raw(a1, self, self.L);
                    v31 = v30 == 0;
                    if (v27 == 0) {
                    }
                    self.L = v30;
                    return;
                    // goto LABEL_68;
                    // label LABEL_69:
                    v73 = NativeSupport.raw(a1);
                    // label LABEL_70:
                    v76 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v73, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(86093, v130))) == 0) {
                                v91 = Object.lookup();
                                return;
                                v93 = new Class[3];
                                v93[0] = MethodHandles.Lookup.class;
                                v93[1] = String.class;
                                v93[2] = MethodType.class;
                                v100 = MethodType.methodType();
                                return;
                                v91.findStatic();
                                return;
                                v105 = new Class[3];
                                v108 = env;
                                NativeSupport.raw(a1, v105, 0, Object.class);
                                v105[1] = Long.TYPE;
                                v105[2] = Long.TYPE;
                                v116 = MethodType.methodType();
                                v118 = new Object[3];
                                v118[0] = v91;
                                v118[1] = "\u00e8";
                                v118[2] = v116;
                                v130 = InternalUtil.invokeMethodHandle();
                                v130 = InternalUtil.spreadOf();
                                v124 = NewGlobalRef(v130);
                                v130 = sub_46EF4360ED20(a1, 86093, v124);
                            }
                            v78 = new Object[3];
                            v78[0] = v73;
                            v84 = Long.valueOf();
                            v78[1] = v84;
                            v85 = Long.valueOf();
                            v78[2] = v85;
                            v74 = InternalUtil.invokeSpread();
                            if (v74 == 0) {
                                // label LABEL_83:
                                return;
                            }
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v74);
                    return;
                    // label LABEL_68:
                    v73 = NativeSupport.exceptionOccurred();
                    // goto LABEL_70;
                }
            }
        }
    }

    // native EA: 0x46ef37d28210  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void X(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x6, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x3, CallStaticBooleanMethodA x3, CallStaticIntMethodA x2, CallStaticObjectMethodA x25, ExceptionCheck x495, ExceptionClear x67, ExceptionOccurred x124, GetArrayLength x1, GetObjectArrayElement x1, GetObjectField x16, GetStaticLongField x1, GetStaticObjectField x72, IsInstanceOf x57, NewGlobalRef x41, NewObjectArray x160, NewString x6
        return;
    }

    // native EA: 0x46ef37d43b00  (()I)
    // lift confidence: high
    public int f() {
            return self.a;
    }

    // native EA: 0x46ef37d43c00  (()La/mt;)
    // lift confidence: high
    public mt z() {
            return self.I;
    }

    // native EA: 0x46ef37d43d00  (()Ljava/lang/String;)
    // lift confidence: high
    public String h() {
            return self.R;
    }

    // native EA: 0x46ef37d43e00  (()Z)
    // lift confidence: high
    public boolean h() {
        if (self.w != 0) {
            self.w.P();
        }
            return (self.w.P() != 0);
    }

    // native EA: 0x46ef37d43fc0  (()Z)
    // lift confidence: high
    public boolean w() {
            return (self.L != 0);
    }

    // native EA: 0x46ef37d440c0  (()I)
    // lift confidence: high
    public int y() {
            return self.D;
    }

    // native EA: 0x46ef37d441c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String i() {
            return self.x;
    }

    // native EA: 0x46ef37d442c0  (()Z)
    // lift confidence: high
    public boolean o() {
            return (self.Z != 0);
    }

    // native EA: 0x46ef37d443c0  (()Z)
    // lift confidence: high
    public boolean i() {
            return (self.C != 0);
    }

    // native EA: 0x46ef37d444c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String b() {
            return self.G;
    }

    // native EA: 0x46ef37d445c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String E() {
            return self.q;
    }

    // native EA: 0x46ef37d446c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String Z() {
            return self.B;
    }

    // native EA: 0x46ef37d447c0  (()Z)
    // lift confidence: high
    public boolean V() {
            return (self.v != 0);
    }

    // native EA: 0x46ef37d448c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String I() {
            return self.j;
    }

    // native EA: 0x46ef37d449c0  (()Z)
    // lift confidence: high
    public boolean C() {
            return (self.c != 0);
    }

    // native EA: 0x46ef37d44ac0  (()Ljava/lang/String;)
    // lift confidence: high
    public String c() {
            return self.P;
    }

    // native EA: 0x46ef37d44bc0  (()Z)
    // lift confidence: low
    public boolean D() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v21;
            long v22;
            long v24;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v80;
            long v83;
            long v86;
            long v88;
            long v95;
            long v101;
            long v105;
            long v107;
            long v113;
            long v175;
            long v177;

        if (((int)(NativeSupport.raw(86094, v175))) == 0) {
            v40 = Object.lookup();
            return false;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00e8";
            v68[2] = v66;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 86094, v74);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v18.intValue();
        if (self == 0) {
            v21 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
        }
        if (Cw.class == 0) {
            // goto LABEL_65;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, self, self.Q);
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (((int)(NativeSupport.raw(86095, v175))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_65:
        v76 = NativeSupport.exceptionOccurred();
        // goto LABEL_96;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_141;
        }
        v80 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        // label LABEL_141:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_96;
        NativeSupport.raw(a1, v80, 2, v83);
        if (methodType == 0) {
            // goto LABEL_65;
        }
        v86 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        // goto LABEL_65;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_65;
        }
        v88 = env;
        NativeSupport.raw(a1, "c");
        v78.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (Boolean.class == 0) {
            // goto LABEL_65;
        }
        v21 = env;
        v177 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_141;
        }
        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, v95, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        v21 = env;
        v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v95[1] = v101;
        v95[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_65;
        }
        v105 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v24 = env;
        v107 = NativeSupport.raw(a1, 3, Object.class, 0, v95, v86);
        v107[0] = v78;
        v107[1] = "\u00d5";
        v107[2] = v105;
        v175 = InternalUtil.invokeMethodHandle();
        v175 = InternalUtil.spreadOf();
        v113 = NewGlobalRef(v175);
        v175 = sub_46EF4360ED20(a1, 86095, v113);
        // label LABEL_22:
        v24 = env;
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = v22;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v37.booleanValue();
        return false;
        // goto LABEL_65;
        // goto LABEL_141;
        // goto LABEL_65;
        // goto LABEL_141;
        // label LABEL_95:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_96;
    }

    // native EA: 0x46ef37d468d0  (()Z)
    // lift confidence: low
    public boolean P() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v21;
            long v22;
            long v24;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v80;
            long v83;
            long v86;
            long v88;
            long v95;
            long v101;
            long v105;
            long v107;
            long v113;
            long v175;
            long v177;

        if (((int)(NativeSupport.raw(86097, v175))) == 0) {
            v40 = Object.lookup();
            return false;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00e8";
            v68[2] = v66;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 86097, v74);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v18.intValue();
        if (self == 0) {
            v21 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
        }
        if (Cw.class == 0) {
            // goto LABEL_65;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, self, self.K);
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (((int)(NativeSupport.raw(86098, v175))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_65:
        v76 = NativeSupport.exceptionOccurred();
        // goto LABEL_96;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_141;
        }
        v80 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        // label LABEL_141:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_96;
        NativeSupport.raw(a1, v80, 2, v83);
        if (methodType == 0) {
            // goto LABEL_65;
        }
        v86 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        // goto LABEL_65;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_65;
        }
        v88 = env;
        NativeSupport.raw(a1, "c");
        v78.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (Boolean.class == 0) {
            // goto LABEL_65;
        }
        v21 = env;
        v177 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_141;
        }
        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, v95, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        v21 = env;
        v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v95[1] = v101;
        v95[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_65;
        }
        v105 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v24 = env;
        v107 = NativeSupport.raw(a1, 3, Object.class, 0, v95, v86);
        v107[0] = v78;
        v107[1] = "\u00d5";
        v107[2] = v105;
        v175 = InternalUtil.invokeMethodHandle();
        v175 = InternalUtil.spreadOf();
        v113 = NewGlobalRef(v175);
        v175 = sub_46EF4360ED20(a1, 86098, v113);
        // label LABEL_22:
        v24 = env;
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = v22;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v37.booleanValue();
        return false;
        // goto LABEL_65;
        // goto LABEL_141;
        // goto LABEL_65;
        // goto LABEL_141;
        // label LABEL_95:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_96;
    }

    // native EA: 0x46ef37d485e0  (()Z)
    // lift confidence: low
    public boolean Q() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v21;
            long v22;
            long v24;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v80;
            long v83;
            long v86;
            long v88;
            long v95;
            long v101;
            long v105;
            long v107;
            long v113;
            long v175;
            long v177;

        if (((int)(NativeSupport.raw(86100, v175))) == 0) {
            v40 = Object.lookup();
            return false;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00e8";
            v68[2] = v66;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 86100, v74);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v18.intValue();
        if (self == 0) {
            v21 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
        }
        if (Cw.class == 0) {
            // goto LABEL_65;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, self, self.U);
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (((int)(NativeSupport.raw(86101, v175))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_65:
        v76 = NativeSupport.exceptionOccurred();
        // goto LABEL_96;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_141;
        }
        v80 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        // label LABEL_141:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_96;
        NativeSupport.raw(a1, v80, 2, v83);
        if (methodType == 0) {
            // goto LABEL_65;
        }
        v86 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        // goto LABEL_65;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_65;
        }
        v88 = env;
        NativeSupport.raw(a1, "c");
        v78.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (Boolean.class == 0) {
            // goto LABEL_65;
        }
        v21 = env;
        v177 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_141;
        }
        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, v95, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        v21 = env;
        v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v95[1] = v101;
        v95[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_65;
        }
        v105 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v24 = env;
        v107 = NativeSupport.raw(a1, 3, Object.class, 0, v95, v86);
        v107[0] = v78;
        v107[1] = "\u00d5";
        v107[2] = v105;
        v175 = InternalUtil.invokeMethodHandle();
        v175 = InternalUtil.spreadOf();
        v113 = NewGlobalRef(v175);
        v175 = sub_46EF4360ED20(a1, 86101, v113);
        // label LABEL_22:
        v24 = env;
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = v22;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v37.booleanValue();
        return false;
        // goto LABEL_65;
        // goto LABEL_141;
        // goto LABEL_65;
        // goto LABEL_141;
        // label LABEL_95:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_96;
    }

    // native EA: 0x46ef37d4a2f0  (()La/LM;)
    // lift confidence: high
    public LM r() {
            return self.Q;
    }

    // native EA: 0x46ef37d4a3f0  (()La/LM;)
    // lift confidence: high
    public LM V() {
            return self.K;
    }

    // native EA: 0x46ef37d4a4f0  (()La/LM;)
    // lift confidence: high
    public LM I() {
            return self.U;
    }

    public static void H(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int l() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int L() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37d4a5f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37d4a600  (([B)Ljava/lang/String;)
    // lift confidence: low
    private static String a(byte[] arg0) {
            long v7;
            int v8;
            int v9;
            int v12;
            long v14;
            long v17;
            int v19;
            long v20;
            int v21;
            long v23;
            long v24;
            Object v25;
            long v28;
            int v29;
            String v33;
            long v41;
            int v47;
            String v48;
            String v50;
            Object v52;
            Object v53;
            long v54;
            long v55;
            byte v56;
            Object[] v57 = new Object[11];
            int v64;
            long v70;
            long v71;
            long v72;

        if (arg0 == 0) {
            // goto LABEL_48;
        }
        v70 = arg0.length;
        if (arg0.length >= 0) {
            v7 = new char[(int)arg0.length];
            if (v7 == 0) {
                // goto LABEL_51;
            }
            v70 = 0;
            v71 = arg0.length;
            if (arg0.length > 0) {
                v64 = arg0.length - 2;
                while (1) {
                    v70 = 255;
                    v72 = 0;
                    if (arg0 == 0) {
                        // goto LABEL_48;
                    }
                    if ((((int)v72) >= arg0.length) || (((int)v72) < 0)) {
                        // goto LABEL_54;
                    }
                    v14 = GetPrimitiveArrayCritical(arg0, 0);
                    v71 = *(v14 + ((int)v72));
                    ReleasePrimitiveArrayCritical(arg0, v14, 2);
                    v70 = v70 v71;
                    if (((int)v70) <= 191) {
                        break;
                    }
                    if (((int)v70) <= 223) {
                        v71 = ++v9;
                        if ((((int)v71) >= arg0.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        v28 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v28 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v28, 2);
                        v29 = ((v70 & 0x1F) << 6) | (v70 & 0x3F);
                        v71 = 0;
                        v72 = v29;
                        if (v7 == 0) {
                            // goto LABEL_48;
                        }
                        v23 = (int)v71;
                        if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                            // label LABEL_54:
                            // goto LABEL_49;
                        }
                        ++v12;
                        v24 = env;
                        v25 = v72;
                        // goto LABEL_32;
                    }
                    v70 = 0;
                    v72 = 2;
                    v71 = v64;
                    if (0 < v64) {
                        v71 = 0 + 1;
                        if (((int)v71) >= arg0.length) {
                            // goto LABEL_54;
                        }
                        if (((int)v71) < 0) {
                            // goto LABEL_54;
                        }
                        v17 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v17 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v17, 2);
                        v72 = 6;
                        v71 = 2;
                        if ((((int)v71) >= arg0.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        v19 = ((v70 & 0x3F) << 6) | ((int)(v70 << 12));
                        v20 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v20 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v20, 2);
                        v21 = v19 | (v70 & 0x3F);
                        v71 = 0;
                        v72 = v21;
                        if (v7 == 0) {
                            // goto LABEL_48;
                        }
                        v23 = (int)v71;
                        if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        ++v12;
                        v24 = env;
                        v25 = v72;
                        // label LABEL_32:
                        NativeSupport.raw(a1, v7, v23, 1, v25);
                    }
                    if (0 < 0xFF) {
                        ++v8;
        }
                    v70 = 2 + 1;
                    v71 = arg0.length;
                    ++v9;
                    if ((2 + 1) >= arg0.length) {
                        // goto LABEL_41;
                    }
                }
                v71 = 0;
                v72 = v70;
                if (v7 == 0) {
                    // goto LABEL_48;
                }
                v23 = (int)v71;
                if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                    // goto LABEL_54;
                }
                ++v12;
                v24 = env;
                v25 = v72;
                // goto LABEL_32;
            }
            // label LABEL_41:
            if (String.class == 0) {
                // goto LABEL_51;
            }
            v41 = new String();
            // label LABEL_51:
            if (0 == 0) {
                return null;
            }
            // goto LABEL_52;
            if (v71 != 0) {
                super.method(v72);
                if (0 != 0) {
                    PopLocalFrame(v41);
                }
                return null;
                // goto LABEL_51;
            }
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_51;
        }
        if (NegativeArraySizeException.class == 0) {
            // goto LABEL_51;
        }
        if (arg0.length < 0) {
            v47 = -arg0.length;
            v48 = v56;
            do {
                *v48 = (v47 - (10 * 0xA)) | 0x30;
                v50 = --v48;
            } while (v47 > 9);
            *v50 = 45;
        } else {
            do {
                *(--v33) = (arg0.length - (10 * 0xA)) | 0x30;
            } while (arg0.length > 9);
        }
        if ((stack) == (stack)) {
            *((&0) + 1) = 15;
            LOBYTE(0) = 0;
            v53 = &0;
        } else {
            v52 = &0;
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
            if ((*((&0) + 1)) >= 0x10) {
            }
        }
        if ((*((&0) + 1)) >= 0x10) {
            if (((long)((*((&0) + 1)) + 1)) < 0x1000) {
                v55 = (*((&0) + 1)) + 1;
            } else {
                v54 = *(0 - 8);
                if (((long)((0 - 8) - v54)) >= 0x20) {
                    sub_46EF43B3873C(0, 0, 0, 0);
                    __debugbreak();
                }
                v55 = (*((&0) + 1)) + 40;
            }
            NativeSupport.raw(v54, v55);
        }
        0 = 0;
        *((&0) + 1) = 15;
        LOBYTE(0) = 0;
        if (0 != 0) {
            // label LABEL_52:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37d4ad90  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x35EE;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Cw.class == 0) {
            // goto LABEL_186;
        }
        if (Cw.e == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (Cw.e == 0) {
            // goto LABEL_183;
        }
        v129 = Cw.e.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Cw.class == 0) {
            // goto LABEL_23;
        }
        if (Cw.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Cw.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Cw.class, Cw.f);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(86103, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 86103, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(86104, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 86104, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, Cw.class, Cw.f);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (Cw.d == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Cw.d.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(86106, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 86106, v112);
                                    }
                                    if (Cw.d[0] == 0) {
                                        break;
                                    }
                                    v129 = Cw.d[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = Cw.a(v129);
                                    if (Cw.e == 0) {
                                        break;
                                    }
                                    v129 = Cw.e.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(86105, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x770043002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 86105, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37d4ca90  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
            long v10;

        if ((arg0 != arg3) || (arg1 != arg4)) {
            v10 = new IllegalArgumentException();
            if (v10 != 0) {
                super.<init>();
                Throw(v10);
            }
        }
            return Throw(v10);
    }

    // native EA: 0x46ef37d4cb60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = Cw.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef37d4d6a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (Cw.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (Cw.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(86107, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 86107, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(86108, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 86108, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(86109, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 86109, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, Cw.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef37d4e850  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
            int v6;
            long v9;
            byte v17;
            long v20;
            long v25;
            long v27;
            long v29;
            long v31;
            long v40;
            long v42;
            long v47;
            long v49;
            long v51;
            long v53;
            long v72;
            long v73;
            byte v87;
            long v93;
            long v95;
            long v97;
            long v99;
            long v112;
            long v114;
            long v119;
            long v121;
            long v122;
            long v123;
            long v125;
            long v130;
            long v137;
            long v141;
            long v144;
            long v148;
            long v149;
            long v150;
            long v153;
            long v155;
            long v158;
            long v159;
            long v160;
            long v161;
            long v180;
            long v181;
            long v182;
            long v183;
            Object[] v190 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xDFF;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Cw.h == 0) {
            // goto LABEL_206;
        }
        v158 = Cw.h.get(v9);
        if (v158 != 0) {
            // goto LABEL_13;
        }
        v158 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v25);
        v160 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v27);
        v160 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v29);
        v160 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v31);
        v160 = 7;
        v161 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v161 = (byte)arg1;
        if ((((int)v160) >= v20.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v159 = v6;
        if (Cw.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Cw.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Cw.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Cw.g, v40, 2);
        v158 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 3;
        v47 = (int)(v158 >>> 32);
        v47 = SBYTE4(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v47);
        v160 = 4;
        v49 = v158 >> 24;
        v49 = SBYTE3(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v49);
        v160 = 5;
        v51 = v158 >> 16;
        v51 = SBYTE2(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v51);
        v160 = 6;
        v53 = v158 >> 8;
        v53 = SBYTE1(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v53);
        v160 = 7;
        v161 = (int)(((int)(v158 >>> 32)) >>> 32);
        v161 = (byte)v158;
        if ((((int)v160) >= v42.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v158 = Thread.currentThread();
        if (v158 == 0) {
            // goto LABEL_206;
        }
        v158 = v158.threadId();
        v158 = Long.valueOf(v158);
        if (Cw.i == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Cw.i.get(v158);
        if ((v158 instanceof Object[]) == 0) {
            // goto LABEL_131;
        }
        if (v158 == 0) {
            v158 = 3;
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            v112 = new Object[(int)v158];
            if (v112 == 0) {
                // goto LABEL_185;
            }
            v159 = 0;
            if (((int)(NativeSupport.raw(86111, v183))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v180 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v183 = v180.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v119 = NewGlobalRef(v183);
                v114 = sub_46EF4360ED20(a1, 86111, v119);
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_188;
            }
            v160 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v114);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 1;
            if (((int)(NativeSupport.raw(86113, v182))) != 0) {
            } else {
                __rdtsc();
                v123 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v182 = v123.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v125 = NewGlobalRef(v182);
                v122 = sub_46EF4360ED20(a1, 86113, v125);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_188:
                v141 = NativeSupport.raw(a1);
                // label LABEL_189:
                v144 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v141, Exception.class)) != 0) {
                        v148 = new RuntimeException();
                        if (v148 == 0) {
                            return 0;
                        }
                        if (((int)(NativeSupport.raw(86116, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x770043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 86116, v155);
                        }
                        if (v148 == 0) {
                            // goto LABEL_206;
                        }
                        super.<init>(v149);
                        v150 = env;
                        // label LABEL_197:
                        NativeSupport.raw(a1, v148);
                        return 0;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v150 = env;
                // goto LABEL_197;
            }
            v160 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v149);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v148 == 0) {
                // goto LABEL_182;
            }
            v148[(int)v148] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_187:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v130 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v130 == 0) {
                // goto LABEL_185;
            }
            // goto LABEL_185;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (self. >= init>) {
                // goto LABEL_185;
            }
            if (v130 == 0) {
                // goto LABEL_182;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (Cw.class == 0) {
                // goto LABEL_185;
            }
            if (Cw.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Cw.i == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Cw.class, Cw.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (Map.class == 0) {
                // goto LABEL_185;
            }
            if (self.put == 0) {
                // goto LABEL_185;
            }
            if (v158 == 0) {
                // goto LABEL_182;
            }
            v158 = v158.put(v158);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_187;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (self. >= init>) {
            // goto LABEL_185;
        }
        if (v73 == 0) {
            // goto LABEL_182;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 1;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if ((v158 instanceof SecretKeyFactory) == 0) {
            // label LABEL_138:
            // label LABEL_140:
            // goto LABEL_183;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // label LABEL_182:
            // label LABEL_183:
            v137 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_185;
            // goto LABEL_186;
        }
        v158 = v158.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 0;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (Cipher.class == 0) {
            // label LABEL_185:
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_189;
        }
        if ((v158 instanceof Cipher) == 0) {
            // goto LABEL_138;
        }
        v159 = 2;
        if ((((int)2) >= v112.length) || (((int)2) < 0)) {
            // label LABEL_137:
            // goto LABEL_183;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_185;
        }
        v87 = v112[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_140;
        }
        if (Cipher.class == 0) {
            // goto LABEL_185;
        }
        if (self.init == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158.init(v159);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        if (self.doFinal == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158 = v158.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 4;
        if (v158 == 0) {
            // goto LABEL_206;
        }
        if (((int)v159) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v159) < 0) {
            // goto LABEL_129;
        }
        v93 = GetPrimitiveArrayCritical(v158, 0);
        v158 = *(v93 + ((int)v159));
        ReleasePrimitiveArrayCritical(v158, v93, 2);
        v158 = ((int)v158) << 24;
        v160 = 5;
        if (((int)v160) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        v95 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v95 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v95, 2);
        v158 = (((int)v159) << 16) | v158;
        v160 = 6;
        if ((((((int)v160) >= v158.length) || (((int)v160) < 0)) || (v97 = GetPrimitiveArrayCritical(v158, 0), v159 = *(v97 + ((int)v160)), ReleasePrimitiveArrayCritical(v158, v97, 2), v158 = ((int)(((int)v159) << 8)) | ((int)v158), , v160 = 7, , ((int)v160) >= v158.length)) || (((int)v160) < 0)) {
            // label LABEL_129:
            // goto LABEL_207;
        }
        v99 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v99 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v99, 2);
        v160 = 255;
        v159 = (int)v159;
        v158 = ((int)v159) | ((int)v158);
        v158 = Integer.valueOf(v158);
        if (Cw.h == 0) {
            // goto LABEL_206;
        }
        v158 = Cw.h.putIfAbsent(v9);
        if (v158 == 0) {
        }
        // label LABEL_13:
        v17 = v158 instanceof Integer;
        if (v17 == 0) {
            // label LABEL_131:
            // goto LABEL_207;
        }
        if (v158 != 0) {
            v158 = v158.intValue();
            return 0;
        }
        // goto LABEL_206;
    }

    // native EA: 0x46ef37d50b30  ((IJIIJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1, int arg2, int arg3, long arg4) {
            long v10;

        if ((arg0 != arg3) || (arg1 != arg4)) {
            v10 = new IllegalArgumentException();
            if (v10 != 0) {
                super.<init>();
                Throw(v10);
            }
        }
            return Throw(v10);
    }

    // native EA: 0x46ef37d50c00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v32;
            long v38;
            long v52;
            long v54;
            long v70;
            long v73;
            long v74;
            long v76;

        v74 = 0;
        if (arg3 == 0) {
            // goto LABEL_55;
        }
        if (arg3.length <= 0) {
            // goto LABEL_56;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_57:
            // label LABEL_58:
            return 0;
        }
        if (arg3[0] == 0) {
            // label LABEL_55:
            // goto LABEL_58;
        }
        v73 = arg3[0].intValue();
        v74 = 1;
        if ((((int)v74) >= arg3.length) || (((int)v74) < 0)) {
            // label LABEL_56:
            // goto LABEL_58;
        }
        v73 = arg3[v74];
        v16 = v73 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_57;
        }
        if (v73 == 0) {
            // goto LABEL_55;
        }
        v73 = v73.longValue();
        v73 = v73;
        v73 = Cw.b(v73);
        v32 = new Class[5];
        v32[0] = Integer.TYPE;
        v38 = env;
        NativeSupport.raw(a1, v32, 1, Long.TYPE);
        v32[2] = Integer.TYPE;
        v32[3] = Integer.TYPE;
        v32[4] = Long.TYPE;
        v70 = (int)(((int)(v32 >>> 32)) >>> 32);
        v52 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v54 = new Object[(int)v76];
        if (v54 != 0) {
            v54[0] = Integer.valueOf(v73);
            v54[1] = Long.valueOf(v73);
            v54[2] = Integer.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef37d51800  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v14;
            long v16;
            long v18;
            long v21;
            long v23;
            long v24;
            long v26;
            long v28;
            long v33;
            long v34;
            long v35;
            long v36;
            long v38;
            long v41;
            long v44;
            long v46;
            long v48;
            long v51;
            long v60;
            long v63;
            long v65;
            long v67;
            long v71;
            long v79;
            long v81;
            long v83;
            long v84;
            long v86;
            long v88;
            long v92;
            long v93;
            long v94;
            long v98;
            long v99;
            long v100;
            Object[] v112 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_63:
            return null;
        }
        super.<init>(arg2);
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_21;
        v21 = env;
        if (TYPE == 0) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_21;
        }
        NativeSupport.raw(a1, v18, TYPE);
        v23 = env;
        if (Class.class == 0) {
            v35 = NativeSupport.raw(a1);
            // label LABEL_21:
            v38 = env;
            if (Exception.class == 0) {
                // goto LABEL_102;
            }
            // goto LABEL_22;
        }
        v24 = NativeSupport.raw(a1, 4, Class.class, 0);
        v26 = env;
        NativeSupport.raw(a1, v24, 0, MethodHandles.Lookup.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 1, MutableCallSite.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 2, String.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v33 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v67 = env;
        if (Cw.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
        v92 = v16.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        if (arg2 == 0) {
            // goto LABEL_111;
        }
        v94 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v92 == 0) {
            // label LABEL_111:
            v83 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_19;
            v34 = NativeSupport.raw(a1);
            // label LABEL_99:
            v38 = env;
            if ((NativeSupport.raw(a1, v34, Exception.class)) != 0) {
                // goto LABEL_24;
            }
            // label LABEL_103:
            v60 = env;
            // label LABEL_104:
            NativeSupport.raw(a1, v34);
            return null;
            // label LABEL_102:
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v92 = v92.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v93 = 0;
        v94 = 3;
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v71 = new Object[(int)v94];
        if (v71 == 0) {
            // goto LABEL_19;
        }
        v71[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, insertArguments, v92);
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v34 = NativeSupport.exceptionOccurred();
            // goto LABEL_99;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v92);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_19;
        }
        if (self.setTarget == 0) {
            // goto LABEL_19;
        }
        if (v34 != 0) {
            v34.setTarget(v92);
            return null;
            // goto LABEL_19;
        }
        // goto LABEL_111;
        v34 = NativeSupport.raw(a1);
        // goto LABEL_99;
        v36 = NativeSupport.raw(a1);
        v38 = env;
        if (Exception.class == 0) {
            // goto LABEL_102;
        }
        // label LABEL_22:
        if ((NativeSupport.raw(a1, v36, Exception.class)) == 0) {
            // goto LABEL_103;
        }
        // label LABEL_24:
        v41 = new RuntimeException();
        if (v41 == 0) {
            return null;
        }
        v44 = new StringBuilder();
        if (v44 == 0) {
            return null;
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(86112, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 86112, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(86114, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 86114, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(86115, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 86115, v86);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v51);
        if (arg2 == 0) {
            // goto LABEL_63;
        }
        v94 = arg2.toString();
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v94);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.toString();
        if (v41 != 0) {
            super.<init>(v93, v14, v88, v33);
            v60 = env;
            // goto LABEL_104;
        }
        // goto LABEL_63;
    }

    // native EA: 0x46ef37d52a70  ((JJ)I)
    // lift confidence: low
    private static int a(long arg0, long arg1) {
            long v5;
            int v6;
            long v16;
            int v19;
            int v22;
            byte v26;
            int v32;
            int v33;
            int v38;
            long v40;
            long v41;
            long v50;
            long v55;
            int v57;
            int v62;
            int v63;
            int v64;

        v5 = arg0 ^ (arg1 | (arg1 << 48));
        v6 = v5 >> 46;
        if (Cw.class == 0) {
            // goto LABEL_138;
        }
        if (Cw.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Cw.l == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Cw.l.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Cw.l[0] != 0) {
            // goto LABEL_7;
        }
        if (Cw.class == 0) {
            // goto LABEL_138;
        }
        if (Cw.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Cw.k == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Cw.k.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Cw.k[0] != 0) && ((Cw.k[0] instanceof String) != 0)) {
            switch ((v5 >> 42) & 0x3F) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 0xA:
                    break;
                case 0xB:
                    break;
                case 0xC:
                    break;
                case 0xD:
                    break;
                case 0xE:
                    break;
                case 0xF:
                    break;
                case 0x10:
                    break;
                case 0x11:
                    break;
                case 0x12:
                    break;
                case 0x13:
                    break;
                case 0x14:
                    break;
                case 0x15:
                    break;
                case 0x16:
                    break;
                case 0x17:
                    break;
                case 0x18:
                    break;
                case 0x19:
                    break;
                case 0x1A:
                    break;
                case 0x1B:
                    break;
                case 0x1C:
                    break;
                case 0x1D:
                    break;
                case 0x1E:
                    break;
                case 0x1F:
                    break;
                case 0x20:
                    break;
                case 0x21:
                    break;
                case 0x22:
                    break;
                case 0x23:
                    break;
                case 0x24:
                    break;
                case 0x25:
                    break;
                case 0x26:
                    break;
                case 0x27:
                    break;
                case 0x28:
                    break;
                case 0x29:
                    break;
                case 0x2A:
                    break;
                case 0x2B:
                    break;
                case 0x2C:
                    break;
                case 0x2D:
                    break;
                case 0x2E:
                    break;
                case 0x2F:
                    break;
                case 0x30:
                    break;
                case 0x31:
                    break;
                case 0x32:
                    break;
                case 0x33:
                    break;
                case 0x34:
                    break;
                case 0x35:
                    break;
                case 0x36:
                    break;
                case 0x37:
                    break;
                case 0x38:
                    break;
                case 0x39:
                    break;
                case 0x3A:
                    break;
                case 0x3B:
                    break;
                case 0x3C:
                    break;
                case 0x3D:
                    break;
                case 0x3E:
                    break;
                case 0x3F:
                    break;
                default:
                    abort();
            }
            v16 = new int[6];
            if (v16 != 0) {
                while (1) {
                    if (0 >= 0xFF) {
                    } else {
                        v22 = 0 + 1;
                    }
                    v62 = ((-28) + ((v5 >> 35) & 0x7F)) + ((((-28) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
                    if (v16 == 0) {
                        // goto LABEL_135;
                    }
                    if ((0 >= v16.length) || (0 < 0)) {
                        // goto LABEL_122;
                    }
                    NativeSupport.setIntArrayRegion(v16, (int)(v19++), 1, v62);
                    if (7 == (-7)) {
                        if (String.class == 0) {
                            break;
                        }
                        v26 = Cw.k[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Cw.k[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Cw.k[0].toCharArray();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v55 == 0) {
                            // goto LABEL_135;
                        }
                        if (v55.length > 0) {
                            while (1) {
                                if ((++v33) > 0xFF) {
                                    if (v16 == 0) {
                                        // goto LABEL_135;
                                    }
        }
                                if (v16.length == 0) {
                                    if (ArithmeticException.class == 0) {
                                        // goto LABEL_138;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_138;
                                    }
                                }
                                v38 = 0 == (-1) ? 0 : 0 % 0;
                                if (v16 == 0) {
                                    // goto LABEL_135;
                                }
                                if ((v38 >= v16.length) || (v38 < 0)) {
                                    // goto LABEL_122;
                                }
                                v40 = GetPrimitiveArrayCritical(v16, 0);
                                v57 = *(v40 + (4 * v38));
                                ReleasePrimitiveArrayCritical(v16, v40, 2);
                                if (v57 == 0) {
                                    // goto LABEL_125;
                                }
                                if (v55 == 0) {
                                    // goto LABEL_135;
                                }
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                if (0 < 0) {
                                    // goto LABEL_122;
                                }
                                v41 = GetPrimitiveArrayCritical(v55, 0);
                                v63 = *(v41 + (2 * 0));
                                ReleasePrimitiveArrayCritical(v55, v41, 2);
                                v64 = v63 ^ v57;
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                NativeSupport.setCharArrayRegion(v55, (int)(v32++), 1, v64);
                                if (0 >= v55.length) {
                                    // goto LABEL_125;
                                }
                            }
                        }
                        // label LABEL_125:
                        if (Cw.class == 0) {
                            break;
                        }
                        if (Cw.l == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        v50 = new String();
                        if (v50 == 0) {
                            break;
                        }
                        if (self. >= init>) {
                            break;
                        }
                        super.<init>(v55);
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Cw.l == 0) {
                            // goto LABEL_135;
                        }
                        Cw.l[(int)v6] = v50;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        // goto LABEL_7;
                    }
                }
            }
            // label LABEL_138:
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_139;
        }
        // label LABEL_7:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_139:
        PopLocalFrame(0);
    }

    // native EA: 0x46ef37d53930  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
            long v42;
            long v44;
            long v45;
            long v47;
            long v48;
            long v50;
            long v51;
            long v53;
            long v54;
            long v56;
            long v57;
            long v59;
            long v60;
            long v62;
            long v63;
            long v65;
            long v66;
            long v68;
            long v69;
            long v71;
            long v72;
            long v74;
            long v76;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            Object[] v168 = new Object[3];
            Object[] v170 = new Object[3];
            Object[] v172 = new Object[4];
            Object[] v174 = new Object[4];
            Object[] v176 = new Object[8];
            Object[] v179 = new Object[8];
            Object[] v192 = new Object[4];
            Object[] v193 = new Object[8];
            Object[] v195 = new Object[6];
            Object[] v196 = new Object[6];
            Object[] v197 = new Object[6];
            Object[] v198 = new Object[6];
            Object[] v199 = new Object[11];
            Object[] v201 = new Object[13];

        if (((int)(NativeSupport.raw(86117, v137))) != 0) {
            if (Cw.k == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x7D0042000B0064);
            v137 = v38.intern();
            v40 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 86117, v40);
            if (Cw.k == 0) {
                // goto LABEL_65;
            }
        }
        Cw.k[0] = v137;
        Cw.k[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(86118, v136))) != 0) {
            if (Cw.l == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v136 = v42.intern();
            v44 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 86118, v44);
            if (Cw.l == 0) {
                // goto LABEL_65;
            }
        }
        Cw.l[1] = v136;
        if (((int)(NativeSupport.raw(86119, v135))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x25002600790026);
            v135 = v45.intern();
            v47 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 86119, v47);
        }
        Cw.k[2] = v135;
        if (((int)(NativeSupport.raw(86120, v134))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x1C002800790022);
            v134 = v48.intern();
            v50 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 86120, v50);
        }
        Cw.k[3] = v134;
        if (((int)(NativeSupport.raw(86121, v133))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x7D0021000A0076);
            v133 = v51.intern();
            v53 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 86121, v53);
        }
        Cw.k[4] = v133;
        Cw.k[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(86122, v132))) != 0) {
            if (Cw.l == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v132 = v54.intern();
            v56 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 86122, v56);
            if (Cw.l == 0) {
                // goto LABEL_65;
            }
        }
        Cw.l[5] = v132;
        Cw.k[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(86123, v131))) != 0) {
            if (Cw.l != 0) {
                // goto LABEL_46;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v131 = v57.intern();
            v59 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 86123, v59);
            if (Cw.l != 0) {
                // label LABEL_46:
                Cw.l[6] = v131;
                if (((int)(NativeSupport.raw(86124, v130))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x18004A0036007F);
                    v130 = v60.intern();
                    v62 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 86124, v62);
                }
                Cw.k[7] = v130;
                if (((int)(NativeSupport.raw(86125, v129))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x450075001B0056);
                    v129 = v63.intern();
                    v65 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 86125, v65);
                }
                Cw.k[8] = v129;
                if (((int)(NativeSupport.raw(86126, v128))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v128 = v66.intern();
                    v68 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 86126, v68);
                }
                Cw.k[9] = v128;
                if (((int)(NativeSupport.raw(86127, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v127 = v69.intern();
                    v71 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 86127, v71);
                }
                Cw.k[10] = v127;
                if (((int)(NativeSupport.raw(86128, v126))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&0x6D000600210075);
                    v126 = v72.intern();
                    v74 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 86128, v74);
                }
                Cw.k[11] = v126;
                if (((int)(NativeSupport.raw(86129, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v125 = v76.intern();
                    v78 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 86129, v78);
                }
                Cw.k[12] = v125;
                if (((int)(NativeSupport.raw(86131, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(&0x70004900420054);
                    v124 = v80.intern();
                    v82 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 86131, v82);
                }
                Cw.k[13] = v124;
                if (((int)(NativeSupport.raw(86133, v123))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v84 = NativeSupport.newString(stack);
                    v123 = v84.intern();
                    v86 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 86133, v86);
                }
                Cw.k[14] = v123;
                if (((int)(NativeSupport.raw(86135, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v122 = v88.intern();
                    v90 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 86135, v90);
                }
                Cw.k[15] = v122;
                if (((int)(NativeSupport.raw(86136, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v121 = v92.intern();
                    v94 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 86136, v94);
                }
                Cw.k[16] = v121;
                if (((int)(NativeSupport.raw(86137, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v120 = v96.intern();
                    v98 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 86137, v98);
                }
                Cw.k[17] = v120;
                if (((int)(NativeSupport.raw(86139, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v100 = NativeSupport.newString(stack);
                    v119 = v100.intern();
                    v102 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 86139, v102);
                }
                Cw.k[18] = v119;
                if (((int)(NativeSupport.raw(86143, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v104 = NativeSupport.newString(stack);
                    v118 = v104.intern();
                    v106 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 86143, v106);
                }
                Cw.k[19] = v118;
                if (((int)(NativeSupport.raw(86145, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(stack);
                    v117 = v108.intern();
                    v110 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 86145, v110);
                }
                Cw.k[20] = v117;
                if (((int)(NativeSupport.raw(86146, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v112 = NativeSupport.newString(stack);
                    v116 = v112.intern();
                    v114 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 86146, v114);
                }
                Cw.k[21] = v116;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef37d56000  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class b(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = Cw.a(arg0);
        v54 = v53;
        if (Cw.k == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Cw.k.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Cw.k[0] == 0) || (v15 = Cw.k[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Cw.k[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Cw.class == 0) {
            // goto LABEL_41;
        }
        if (Cw.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Cw.l == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Cw.class, Cw.l);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v54 = v53;
        if (v53 == 0) {
            // goto LABEL_37;
        }
        if ((((int)v54) >= v53.length) || (((int)v54) < 0)) {
            // label LABEL_39:
            v19 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_41;
            // goto LABEL_60;
        }
        v53 = v53[v54];
        v54 = 0;
        if (Class.class == 0) {
            // goto LABEL_41;
        }
        if (self.getClassLoader == 0) {
            // goto LABEL_41;
        }
        if (Cw.class == 0) {
            // label LABEL_37:
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_41:
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_42;
        }
        v25 = env;
        v53 = NativeSupport.raw(a1, Class.class, Class.forName, v53);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (Cw.class == 0) {
            // goto LABEL_41;
        }
        if (Cw.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Cw.class, Cw.k);
        v54 = v53;
        if (v53 != 0) {
            v53[v53] = v53;
            return null;
            // goto LABEL_41;
        }
        // goto LABEL_37;
        // goto LABEL_41;
        // label LABEL_60:
        v38 = NativeSupport.raw(a1);
        // goto LABEL_42;
        v38 = NativeSupport.raw(a1);
        // label LABEL_42:
        v41 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_58;
        }
        if ((NativeSupport.raw(a1, v38, Exception.class)) == 0) {
            // label LABEL_58:
            v49 = env;
            // goto LABEL_59;
        }
        v45 = new RuntimeException();
        if (v45 == 0) {
            return null;
        }
        if (v38 == 0) {
            // goto LABEL_54;
        }
        if (v45 != 0) {
            super.<init>(v38.toString());
            v49 = env;
            // label LABEL_59:
            NativeSupport.raw(a1, v45);
            return null;
        }
        // goto LABEL_54;
    }

    // native EA: 0x46ef37d567e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field a(Class arg0, String arg1, Class arg2) {
            int v10;
            int v11;
            long v15;
            long v19;
            long v27;
            long v28;
            int v29;
            long v30;
            long v31;

        if (Class.class == 0) {
            // goto LABEL_34;
        }
        if (self.getDeclaredFields == 0) {
            // goto LABEL_34;
        }
        if (arg0 == 0) {
            // goto LABEL_31;
        }
        v27 = arg0.getDeclaredFields();
        if (v27 == 0) {
            // label LABEL_31:
            // label LABEL_32:
            // goto LABEL_34;
        }
        v31 = v27.length;
        if (((int)v31) > 0) {
            do {
                v31 = 0;
                if (v27 == 0) {
                    // goto LABEL_31;
                }
                if ((((int)v31) >= v27.length) || (((int)v31) < 0)) {
                    // goto LABEL_32;
                }
                v15 = v27[v31];
                if (Field.class == 0) {
                    // goto LABEL_34;
                }
                if (self.getName == 0) {
                    // goto LABEL_34;
                }
                if (v15 == 0) {
                    // goto LABEL_31;
                }
                v28 = v15.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (String.class == 0) {
                    // goto LABEL_34;
                }
                if (self.equals == 0) {
                    // goto LABEL_34;
                }
                if (v28 == 0) {
                    // goto LABEL_31;
                }
                v29 = v28.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (v29 != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_34;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_34;
                    }
                    v30 = v15.getType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_34;
                    }
                    if (v30 == arg2) {
                        if (0 == 0) {
                            return null;
                        }
                        v19 = env;
                        // goto LABEL_30;
                    }
                }
                if (0 >= 0xFF) {
                } else {
                    ++v10;
                }
                ++v11;
                v31 = v31;
            } while (v31 != 0);
        }
        if (0 != 0) {
            v19 = env;
            // label LABEL_30:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef37d56c60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Cw.class == 0) {
            // goto LABEL_4;
        }
        if (Cw.a == 0) {
            // goto LABEL_4;
        }
        v30 = Cw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v30 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v30 = arg0.getInterfaces();
        if (v30 != 0) {
            v30 = 0;
            while (1) {
                v31 = v30.length;
                if (((int)v30) >= ((int)v31)) {
                    if (0 == 0) {
                        return null;
                    }
                    v27 = env;
                    // goto LABEL_33;
                }
                v31 = 0;
                if ((((int)v31) >= v30.length) || (((int)v31) < 0)) {
                    // goto LABEL_26;
                }
                v30 = v30[v31];
                if (Cw.class == 0) {
                    // goto LABEL_4;
                }
                if (Cw.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Cw.b(v30);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v30 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v15;
        }
                v30 = ++v16;
                if (v30 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v27 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v30);
        }
    }

    // native EA: 0x46ef37d57040  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(long arg0, long arg1) {
            byte v16;
            int v33;
            long v57;
            int v65;
            int v73;
            long v80;
            long v91;
            long v92;
            long v94;
            int v97;
            byte v108;
            long v113;
            long v119;
            long v124;
            long v128;
            long v131;
            long v142;
            long v146;
            long v148;
            long v150;
            long v151;
            long v152;
            long v156;
            long v161;
            long v164;
            long v165;
            Object[] v197 = new Object[4];
            Object[] v198 = new Object[15];

        if (Cw.class == 0) {
            // goto LABEL_4;
        }
        if (Cw.a == 0) {
            // goto LABEL_4;
        }
        v150 = Cw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cw.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Cw.k == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Cw.k.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Cw.k[0] != 0) {
            v16 = Cw.k[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Cw.l == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Cw.l == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Cw.l.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Cw.l[0] != 0) {
                        v150 = Cw.l[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Cw.l[0] != 0) {
                            v150 = Cw.l[0].substring(v151);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v151 = 36;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.parseLong == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Long.parseLong(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Cw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Cw.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Cw.b(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v33 = v150 + 1;
                            v151 = 8;
                            v152 = v33;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.indexOf == 0) {
                                // goto LABEL_4;
                            }
                            if (Cw.l[0] != 0) {
                                v150 = Cw.l[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Cw.l[0] != 0) {
                                    v150 = Cw.l[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Cw.l[0] != 0) {
                                        v150 = Cw.l[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Cw.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Cw.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Cw.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Cw.k == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v151 = v150;
                                                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v124 = new AbstractMap.SimpleImmutableEntry();
                                                if (v124 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_133:
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v124 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>(v150, v150);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cw.k == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Cw.k[(int)v151] = v124;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (0 == 0) {
                                                    return null;
                                                }
                                                v113 = env;
                                                // goto LABEL_118;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getInterfaces == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.getInterfaces();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v57 = 0 & 0xFFFFFFFF00000000;
                                                v150 = 0;
                                                v151 = v150.length;
                                                if (((int)v150) < ((int)v151)) {
                                                    while (1) {
                                                        v161 = v156;
                                                        v151 = 0;
                                                        if ((((int)v151) >= v150.length) || (((int)v151) < 0)) {
                                                            // goto LABEL_107;
                                                        }
                                                        v150 = v150[v151];
                                                        if (Cw.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cw.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Cw.b(v150);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v150 != 0) {
                                                            v151 = v150;
                                                            v119 = new AbstractMap.SimpleImmutableEntry();
                                                            if (v119 != 0) {
                                                                // goto LABEL_133;
                                                            }
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)v161) >= 0xFF) {
                                                        } else {
                                                            v73 = v161 + 1;
                                                        }
                                                        v150 = v57 + 1;
                                                        if (v150 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v65 = v57 + 1;
                                                        v80 = ((int)(v57 + 1)) | (v57 & 0xFFFFFFFF00000000);
                                                        v151 = v150.length;
                                                        if (((int)v150) >= v150.length) {
                                                            // goto LABEL_75;
                                                        }
                                                    }
                                                }
                                                // label LABEL_75:
        }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getName == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cw.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Cw.l[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(86142, v165))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v92 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v165 = v92.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v94 = NewGlobalRef(v165);
                                                v91 = sub_46EF4360ED20(a1, 86142, v94);
                                            }
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.equals == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.equals(v91);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v150) != 0) {
                                                if (StringBuffer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v128 = new StringBuffer();
                                                if (v128 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(86144, v164))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v164 = v146.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v148 = NewGlobalRef(v164);
                                                    v131 = sub_46EF4360ED20(a1, 86144, v148);
                                                }
                                                if (self.append == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 != 0) {
                                                    v150 = v128.append(v131);
                                                    if (0 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = 0.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = v150.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v150);
                                                    v142 = new RuntimeException();
                                                    if (v142 != 0) {
                                                        if (v128 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v152 = v128.toString();
                                                        if (v142 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        super.<init>(v152);
                                                        Throw(v142);
                                                    }
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_182;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getSuperclass == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cw.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Cw.l[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Cw.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Cw.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cw.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Cw.b(&0x32F8708E94365);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Cw.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Cw.class == 0) {
                                                // goto LABEL_4;
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_182;
                                    // label LABEL_4:
                                    if (0 != 0) {
                                        PopLocalFrame(0);
                                    }
                                    return null;
                                }
                            }
                        }
                    }
                    // label LABEL_182:
                    // label LABEL_183:
                    // goto LABEL_4;
                }
                // label LABEL_107:
                // goto LABEL_183;
            }
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v108 = Cw.k[0] instanceof AbstractMap.SimpleImmutableEntry;
        if (v108 == 0) {
            // label LABEL_120:
            // goto LABEL_183;
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        if (self.getKey == 0) {
            // goto LABEL_4;
        }
        if (Cw.k[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Cw.k[0].getKey();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Field.class == 0) {
            // goto LABEL_4;
        }
        if ((v150 instanceof Field) == 0) {
            // goto LABEL_120;
        }
        if (0 != 0) {
            v113 = env;
            // label LABEL_118:
            NativeSupport.raw(a1, v150);
        }
    }

    // native EA: 0x46ef37d59020  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method a(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v17;
            long v21;
            int v32;
            int v33;
            int v39;
            long v55;
            long v59;
            long v60;
            int v61;
            long v62;
            long v63;
            long v65;
            long v66;

        if (Class.class == 0) {
            // goto LABEL_51;
        }
        if (self.getDeclaredMethods == 0) {
            // goto LABEL_51;
        }
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        v59 = arg0.getDeclaredMethods();
        if (v59 == 0) {
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_51;
        }
        v66 = v59.length;
        if (v59.length > 0) {
            do {
                v66 = 0;
                if (v59 == 0) {
                    // goto LABEL_48;
                }
                if ((((int)v66) >= v59.length) || (((int)v66) < 0)) {
                    // label LABEL_57:
                    // goto LABEL_49;
                }
                v21 = v59[v66];
                if (Method.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getName == 0) {
                    // goto LABEL_51;
                }
                if (v21 == 0) {
                    // goto LABEL_48;
                }
                v60 = v21.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (String.class == 0) {
                    // goto LABEL_51;
                }
                if (self.equals == 0) {
                    // goto LABEL_51;
                }
                if (v60 == 0) {
                    // goto LABEL_48;
                }
                v61 = v60.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (v61 != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getReturnType == 0) {
                        // goto LABEL_51;
                    }
                    v62 = v21.getReturnType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_51;
                    }
                    if (v62 == arg2) {
                        if (self.getParameterTypes == 0) {
                            // goto LABEL_51;
                        }
                        v63 = v21.getParameterTypes();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (v63 == 0) {
                            // goto LABEL_48;
                        }
                        v66 = arg3;
                        if (v63.length == arg3) {
                            if (arg3 > 0) {
                                while (1) {
                                    v66 = 0;
                                    if (v63 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((((int)v66) >= v63.length) || (((int)v66) < 0)) {
                                        // goto LABEL_57;
                                    }
                                    v65 = v63[v66];
                                    if (arg4 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((0 >= arg4.length) || (0 < 0)) {
                                        // goto LABEL_57;
                                    }
                                    if (v65 != arg4[0]) {
                                        // goto LABEL_31;
                                    }
                                    if (0 >= 0xFF) {
                                    } else {
                                        ++v32;
                                    }
                                    ++v33;
                                    v66 = arg3;
                                    if (arg3 == 0) {
                                        // goto LABEL_59;
                                    }
                                }
                            }
                            // label LABEL_59:
                            if (0 != 0) {
                                v55 = env;
                                // goto LABEL_56;
                            }
                            return null;
                        }
                    }
                }
                // label LABEL_31:
                v39 = 0 + 1;
                if (v39 >= 0x100) {
        }
                v66 = v59.length;
                v17 = 0 + 1;
            } while ((0 + 1) != v59.length);
        }
        if (0 != 0) {
            v55 = env;
            // label LABEL_56:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef37d597a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Cw.class == 0) {
            // goto LABEL_4;
        }
        if (Cw.a == 0) {
            // goto LABEL_4;
        }
        v37 = Cw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v37 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v37 = arg0.getInterfaces();
        if (v37 != 0) {
            v37 = 0;
            while (1) {
                v38 = v37.length;
                if (((int)v37) >= ((int)v38)) {
                    if (0 == 0) {
                        return null;
                    }
                    v33 = env;
                    // goto LABEL_33;
                }
                v38 = 0;
                if ((((int)v38) >= v37.length) || (((int)v38) < 0)) {
                    // goto LABEL_26;
                }
                v37 = v37[v38];
                if (Cw.class == 0) {
                    // goto LABEL_4;
                }
                if (Cw.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Cw.b(v37);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v37 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v18;
        }
                v19 = 0 + 1;
                v37 = 0 + 1;
                if (v37 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v33 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v37);
        }
    }

    // native EA: 0x46ef37d59c00  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(long arg0, long arg1) {
            byte v16;
            int v32;
            int v37;
            byte v41;
            int v48;
            int v56;
            long v59;
            int v67;
            int v78;
            long v102;
            long v103;
            long v105;
            int v108;
            long v118;
            long v120;
            long v138;
            int v152;
            long v169;
            long v170;
            long v172;
            int v176;
            long v188;
            long v192;
            long v194;
            long v195;
            long v197;
            int v216;
            int v217;
            long v220;
            long v221;
            long v223;
            int v225;
            long v232;
            Object[] v238 = new Object[4];
            Object[] v239 = new Object[4];
            Object[] v240 = new Object[4];
            Object[] v241 = new Object[6];
            long v303;
            long v304;
            long v305;
            long v306;
            long v308;
            long v310;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v321;

        if (Cw.class == 0) {
            // goto LABEL_4;
        }
        if (Cw.a == 0) {
            // goto LABEL_4;
        }
        v315 = Cw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cw.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Cw.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Cw.k.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Cw.k[0] == 0) || (v16 = Cw.k[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Cw.k[0] instanceof AbstractMap.SimpleImmutableEntry;
            if (v41 == 0) {
                // label LABEL_53:
                // goto LABEL_290;
            }
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            if (self.getKey == 0) {
                // goto LABEL_4;
            }
            if (Cw.k[0] != 0) {
                v315 = Cw.k[0].getKey();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Method.class == 0) {
                    // goto LABEL_4;
                }
                if ((v315 instanceof Method) != 0) {
                    return null;
                }
                // goto LABEL_53;
            }
            // label LABEL_289:
            // label LABEL_290:
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.l.length) || (((int)v316) < 0)) {
            // label LABEL_272:
            // goto LABEL_290;
        }
        v316 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 36;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.parseLong == 0) {
            // goto LABEL_4;
        }
        v315 = Long.parseLong(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cw.class == 0) {
            // goto LABEL_4;
        }
        if (Cw.b == 0) {
            // goto LABEL_4;
        }
        v315 = Cw.b(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v32 = v315 + 1;
        v316 = 8;
        v317 = v32;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 8;
        v313 = v315 + 1;
        v317 = v315 + 1;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v321 = 0;
            if (self.indexOf == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v316 = (int)(((int)(v315 >>> 32)) >>> 32);
            v316 = -1;
            if (((int)v315) < 0) {
                break;
            }
            if (0 < 0xFF) {
                v48 = 0 + 1;
        }
            v316 = 8;
            v317 = v315 + 1;
            v37 = v321 - 1;
            if (String.class == 0) {
                // goto LABEL_4;
            }
        }
        v315 = ~((int)v321);
        v56 = ~((int)v321);
        if (((int)v321) >= 0) {
            sub_46EF43746ED0(stack, (int)v315);
            if (v238[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        if ((Class.class == 0) || (v59 = new Class[(int)v315], , v59 == 0)) {
            // label LABEL_4:
            if (0 != 0) {
            }
            return null;
        }
        v310 = -((int)v321);
        if (((-((int)v321)) >= 0) && (((int)v321) != 0)) {
            while (1) {
                v321 = 0;
                v314 = 0;
                v316 = 8;
                v317 = v313;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.indexOf == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = 36;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.parseLong == 0) {
                    // goto LABEL_4;
                }
                v315 = Long.parseLong(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Cw.class == 0) {
                    // goto LABEL_4;
                }
                if (Cw.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Cw.b(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v321) < v56) {
                    v316 = v321;
                    if (v59 == 0) {
                        // goto LABEL_289;
                    }
                    v59[(int)v321] = v315;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                v316 = 1;
                v308 = v315 + 1;
                v315 = v315 + 1;
                if (((int)v314) >= 0xFF) {
                } else {
                    v78 = v314 + 1;
                }
                v67 = v321 + 1;
                v315 = v67;
                v316 = v310;
                if (((int)v310) == v67) {
                    // goto LABEL_94;
                }
            }
        }
        // label LABEL_94:
        v310 = v78;
        v318 = v56;
        if (Cw.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Cw.a == 0) {
                // goto LABEL_4;
            }
            v315 = Cw.a(&AbstractMap.SimpleImmutableEntry.l[0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 != 0) {
                break;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getName == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(86147, v303))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v103 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v303 = v103.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v105 = NewGlobalRef(v303);
                v102 = sub_46EF4360ED20(a1, 86147, v105);
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.equals == 0) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                // goto LABEL_289;
            }
            v315 = v315.equals(v102);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v315) != 0) {
                // goto LABEL_138;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getSuperclass == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Cw.b(&0x32F8708E94365);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.l[0].getInterfaces();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v315 = 0;
                        v138 = 0 & 0xFFFFFFFF00000000;
                        v312 = 0;
                        while (1) {
                            v314 = v310;
                            v316 = v315.length;
                            if (((int)v315) >= ((int)v316)) {
                                // goto LABEL_158;
                            }
                            v316 = v312;
                            if ((((int)v316) >= v315.length) || (((int)v316) < 0)) {
                                // goto LABEL_272;
                            }
                            v315 = v315[v316];
                            v318 = v56;
                            if (Cw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Cw.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Cw.b(v315);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v315 != 0) {
                                break;
                            }
                            if (((int)v314) >= 0xFF) {
                            } else {
                                v152 = v314 + 1;
                            }
                            v138 = ((int)(v138 + 1)) | (v138 & 0xFFFFFFFF00000000);
                            v315 = v138 + 1;
                            v312 = v138 + 1;
                            if (v315 == 0) {
                                // goto LABEL_289;
                            }
                        }
                        if (Cw.k == 0) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = v315;
                        if (AbstractMap.SimpleImmutableEntry.class == 0) {
                            // goto LABEL_4;
                        }
                        v188 = new AbstractMap.SimpleImmutableEntry();
                        if (v188 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v188 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>(v315);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Cw.k == 0) {
                            // goto LABEL_289;
                        }
                        Cw.k[(int)v316] = v188;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (0 == 0) {
                            return null;
                        }
                        v120 = env;
                        // goto LABEL_51;
                    }
                    // label LABEL_158:
                    v321 = v314;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(86148, v304))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v170 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v304 = v170.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v172 = NewGlobalRef(v304);
                        v169 = sub_46EF4360ED20(a1, 86148, v172);
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.equals == 0) {
                        // goto LABEL_4;
                    }
                    if (v315 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = v315.equals(v169);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v315) != 0) {
                        if (StringBuffer.class == 0) {
                            // goto LABEL_4;
                        }
                        v192 = new StringBuffer();
                        if (v192 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)(NativeSupport.raw(86149, v305))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v195 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v305 = v195.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v197 = NewGlobalRef(v305);
                            v194 = sub_46EF4360ED20(a1, 86149, v197);
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v192.append(v194);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (Cw.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Cw.k[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (Cw.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Cw.k[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v138);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 40;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v56 > 0) {
                            v317 = 0;
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.l[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.l[0][0];
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.getName == 0) {
                                    // goto LABEL_4;
                                }
                                if (v316 == 0) {
                                    // goto LABEL_289;
                                }
                                v316 = v316.getName();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v316);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v315 = ++v216;
                                v316 = v56;
                                if (v56 <= 0) {
                                    if (((int)(v308 - 255)) <= 0xFFFFFEFF) {
                                    }
                                    // goto LABEL_276;
                                }
                                if (((int)(NativeSupport.raw(86150, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    v221 = NativeSupport.newString(&2097196);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v306 = v221.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v223 = NewGlobalRef(v306);
                                    v220 = sub_46EF4360ED20(a1, 86150, v223);
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v220);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v225 = v308 + 1;
                                if (((int)(v308 + 1)) >= 0x100) {
        }
                                v321 = 0;
                                v317 = 0;
                                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.l[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.l[0].toString();
                            if (v232 == 0) {
                                // goto LABEL_289;
                            }
                            super.<init>(v317);
                            Throw(v232);
                        }
                        // goto LABEL_4;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getSuperclass == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getSuperclass();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // label LABEL_187:
                            // goto LABEL_188;
                        }
                    } else {
                        if (Cw.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Cw.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Cw.b(&0x32F8708E94365);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // goto LABEL_187;
                        }
                    }
                    // label LABEL_188:
                    v313 = v176;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                }
                // goto LABEL_4;
            }
            if (v310 >= 0xFF) {
            } else {
                v108 = v310 + 1;
            }
            v313 = v108;
            v318 = v56;
            if (Cw.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v118 = new AbstractMap.SimpleImmutableEntry();
        if (v118 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v118 == 0) {
            // goto LABEL_289;
        }
        super.<init>(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Class.k == 0) {
            // goto LABEL_289;
        }
        Class.k[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef37d5d120  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v15;
            long v19;
            long v20;
            long v24;
            long v27;
            long v34;
            long v39;
            long v45;
            long v46;
            long v49;
            byte v53;
            long v66;
            byte v70;
            long v90;
            long v92;
            long v93;
            long v95;
            long v101;
            long v105;
            long v108;
            long v110;
            long v111;
            long v113;
            long v119;
            long v123;
            long v129;
            long v133;
            long v138;
            long v139;
            long v140;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;

        v139 = 0;
        v138 = arg2.charAt(v139);
        if (((int)v138) <= 206) {
            if ((((int)v138) != 70) && (((int)v138) != 115)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 217) || (((int)v138) == 207)) {
            // label LABEL_11:
            if (Cw.class == 0) {
                // goto LABEL_22;
            }
            if (Cw.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Cw.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Cw.class, Cw.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Cw.k == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Cw.class, Cw.k);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Cw.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Cw.class, Cw.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            if (v138 == 0) {
                // label LABEL_197:
                // label LABEL_198:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_17;
                // label LABEL_200:
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_198;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_17;
            }
            v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v53 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_17;
                }
                if (self.getValue == 0) {
                    // goto LABEL_17;
                }
                if (v138 == 0) {
                    // goto LABEL_197;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_17;
                }
                if (Class.class == 0) {
                    // goto LABEL_17;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_17;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_17;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getType();
                    switch (v138) {
                        case 70:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 115:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 217:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        default:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                    }
                    v138 = arg0.findStaticSetter(v138);
                    // goto LABEL_179;
                    // goto LABEL_17;
                    // goto LABEL_197;
                    // label LABEL_17:
                    v20 = NativeSupport.exceptionOccurred();
                    // label LABEL_201:
                    v27 = env;
                    if (Exception.class == 0) {
                        // goto LABEL_226;
                    }
                    if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                        // goto LABEL_26;
                    }
                    // label LABEL_227:
                    v105 = env;
                    // label LABEL_228:
                    NativeSupport.raw(a1, v20);
                    return null;
                }
        }
            // goto LABEL_198;
        }
        // label LABEL_18:
        if (Cw.class == 0) {
            // goto LABEL_22;
        }
        if (Cw.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Cw.class, Cw.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Cw.k == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Cw.class, Cw.k);
        if (NativeSupport.hasException()) {
            // label LABEL_51:
            v46 = NativeSupport.exceptionOccurred();
            // label LABEL_223:
            v27 = env;
            if (Exception.class == 0) {
                // goto LABEL_226;
            }
            if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                // goto LABEL_27;
            }
            // goto LABEL_227;
        }
        v66 = env;
        if (Cw.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Cw.class, Cw.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (v46 != 0) {
            if ((((int)v139) >= v46.length) || (((int)v139) < 0)) {
                // goto LABEL_220;
            }
            v138 = v46[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_51;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getValue == 0) {
                    // goto LABEL_51;
                }
                if (v138 == 0) {
                    // goto LABEL_219;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (Class.class == 0) {
                    // goto LABEL_51;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_51;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_51;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_51;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_51;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (v138 == 232) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 213) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_51;
                                }
                                v138 = arg0.findSpecial(v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                // label LABEL_179:
                                if (arg3 != 0) {
                                    v139 = arg3.parameterCount();
                                    v139 = v139 - 2;
                                    v140 = 2;
                                    v119 = new Class[(int)v140];
                                    if (v119 != 0) {
                                        v142 = 0;
                                        v123 = env;
                                        v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v119[(int)v142] = v143;
                                        v142 = 1;
                                        v119[(int)v142] = Long.TYPE;
                                        v129 = env;
                                        if (dropArguments == 0) {
                                            v133 = NativeSupport.raw(a1);
                                            // goto LABEL_207;
                                        }
                                        v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                                        return null;
                                        // goto LABEL_206;
                                        // label LABEL_210:
                                        v133 = NativeSupport.raw(a1);
                                        // goto LABEL_207;
                                    }
                                } else {
                                    v123 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_210;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // label LABEL_206:
                                v133 = NativeSupport.exceptionOccurred();
                                // label LABEL_207:
                                v27 = env;
                                if (Exception.class == 0) {
                                    // goto LABEL_226;
                                }
                                if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                    // goto LABEL_27;
                                }
                                // goto LABEL_227;
                                // goto LABEL_219;
                                // label LABEL_109:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_223;
                            }
                        }
                    }
                    // goto LABEL_219;
                }
        }
            // goto LABEL_220;
        }
        // label LABEL_219:
        // label LABEL_220:
        v45 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_51;
        // label LABEL_222:
        v46 = NativeSupport.raw(a1);
        // goto LABEL_223;
        // label LABEL_48:
        v24 = NativeSupport.raw(a1);
        // label LABEL_23:
        v27 = env;
        if (Exception.class == 0) {
            // label LABEL_226:
            NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_227;
        }
        // label LABEL_26:
        // label LABEL_27:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_159;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(86151, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 86151, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(86152, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 86152, v110);
                }
                // goto LABEL_132;
            }
        }
        if (v93 == 0) {
            // goto LABEL_159;
        }
        v139 = v93.toString();
        // label LABEL_132:
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(86153, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 86153, v113);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_159;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_228;
        }
        // goto LABEL_159;
    }

    // native EA: 0x46ef37d5ef40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
            int v11;
            long v12;
            byte v14;
            long v18;
            int v19;
            long v20;
            long v21;
            long v33;
            long v42;
            long v43;
            long v44;
            long v45;

        if (arg4 == 0) {
            // goto LABEL_35;
        }
        v43 = 2;
        v11 = arg4.length - 2;
        if (((arg4.length - 2) >= arg4.length) || (v11 < 0)) {
            // goto LABEL_36;
        }
        v12 = arg4[(int)v11];
        v14 = v12 instanceof Long;
        if (v14 != 0) {
            if (v12 != 0) {
                v18 = v12.longValue();
                v19 = arg4.length - 1;
                if (v19 < arg4.length) {
                    v20 = arg4[(int)v19];
                    if ((v20 instanceof Long) != 0) {
                        if (v20 != 0) {
                            v21 = v20.longValue();
                            v42 = Cw.a(arg0);
                            v43 = Object.explicitCastArguments(v42);
                            arg1.setTarget(v43);
                            v44 = arg4.length;
                            if (v42 != 0) {
                                v42 = v42.asSpreader(Object[].class);
                                v43 = (int)(((int)(arg4 >>> 32)) >>> 32);
                                v43 = 1;
                                v33 = new Object[(int)v43];
                                if (v33 != 0) {
                                    v45 = 0;
                                    v33[0] = arg4;
                                    v42 = InternalUtil.invokeMethodHandle(v42);
                                }
                                return null;
                            }
                        }
                        // goto LABEL_35;
                    }
                    // goto LABEL_41;
                }
                // label LABEL_36:
                // goto LABEL_37;
            }
            // label LABEL_35:
            // goto LABEL_37;
        }
        // label LABEL_41:
        // label LABEL_37:
    }

    // native EA: 0x46ef37d5f5c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v20;
            long v21;
            long v29;
            long v30;
            long v33;
            long v36;
            long v39;
            long v41;
            long v43;
            long v46;
            long v55;
            long v58;
            long v60;
            long v62;
            long v65;
            long v72;
            long v74;
            long v76;
            long v77;
            long v79;
            long v81;
            long v85;
            long v86;
            long v87;
            long v91;
            long v92;
            long v93;
            Object[] v105 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (Cw.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_96;
        }
        v21 = NativeSupport.raw(a1, 5, Class.class, 0);
        v20 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 0, MethodHandles.Lookup.class);
        v20 = env;
        if (MutableCallSite.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 1, MutableCallSite.class);
        v20 = env;
        if (String.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 2, String.class);
        v20 = env;
        if (MethodType.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 3, MethodType.class);
        v20 = env;
        if (Object[].class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 4, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v29 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v62 = env;
        if (Cw.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "a");
        v85 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        v87 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v85 != 0) {
            v85 = v85.asCollector(Object[].class);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v86 = 0;
            v87 = 4;
            v65 = new Object[4];
            if (v65 == 0) {
                // goto LABEL_19;
            }
            v65[0] = arg0;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[1] = v10;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[2] = arg1;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[3] = arg2;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, insertArguments, v85);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v30 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v85);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (MutableCallSite.class == 0) {
                // goto LABEL_19;
            }
            if (self.setTarget == 0) {
                // goto LABEL_19;
            }
            if (v10 != 0) {
                v10.setTarget(v85);
                return null;
                // goto LABEL_19;
            }
            // goto LABEL_102;
            // label LABEL_96:
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        // label LABEL_102:
        v76 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_19;
        v30 = NativeSupport.raw(a1);
        // label LABEL_20:
        v33 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_64;
        }
        if ((NativeSupport.raw(a1, v30, Exception.class)) == 0) {
            // label LABEL_64:
            v55 = env;
            // label LABEL_65:
            NativeSupport.raw(a1, v30);
            return null;
        }
        v36 = new RuntimeException();
        if (v36 == 0) {
            return null;
        }
        v39 = new StringBuilder();
        if (v39 == 0) {
            return null;
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(86154, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 86154, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(86155, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 86155, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(86156, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 86156, v79);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v46);
        if (arg2 == 0) {
            // goto LABEL_61;
        }
        v87 = arg2.toString();
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v87);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.toString();
        if (v36 != 0) {
            super.<init>(v86, Cw.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37d60770  (()V)
    // lift confidence: low
    private static void _cc14c404372abfd4ceccb52991f7668e() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v58;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v108;
            long v111;
            int v112;
            long v119;
            long v126;
            long v127;
            long v129;
            int v133;
            int v136;
            long v137;
            long v140;
            long v141;
            long v143;
            int v157;
            int v162;
            long v170;
            long v177;
            long v182;
            long v183;
            long v185;
            long v190;
            long v191;
            long v193;
            long v197;
            long v200;
            int v201;
            int v202;
            long v209;
            int v210;
            long v220;
            long v225;
            long v227;
            long v228;
            long v230;
            int v237;
            long v241;
            long v242;
            long v244;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            int v268;
            int v270;
            long v272;
            int v273;
            long v275;
            int v276;
            long v278;
            int v279;
            long v281;
            int v282;
            int v284;
            int v288;
            long v289;
            int v290;
            long v291;
            int v292;
            long v293;
            int v294;
            long v295;
            int v296;
            long v297;
            int v298;
            long v299;
            int v300;
            long v301;
            int v302;
            long v303;
            int v311;
            int v319;
            int v321;
            long v330;
            long v336;
            long v338;
            long v345;
            long v354;
            long v361;
            long v363;
            long v369;
            long v371;
            long v375;
            long v379;
            long v383;
            long v392;
            long v393;
            long v394;
            long v395;
            long v399;
            long v414;
            long v415;
            long v417;
            long v418;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            int v476;
            int v479;
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[2];
            Object[] v484 = new Object[4];
            Object[] v486 = new Object[4];
            Object[] v487 = new Object[8];
            Object[] v489 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v392 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v392 == 0) {
            // goto LABEL_387;
        }
        v392 = v392.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.bK == 0) {
            // goto LABEL_4;
        }
        v392 = odd.bK(v392);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cw.class == 0) {
            // goto LABEL_4;
        }
        if (Cw.b == 0) {
            // goto LABEL_4;
        }
        Cw.b = v392;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Cw.b ^ 0x4B0013481A4D;
        v392 = (int)(((Cw.b ^ 0x4B0013481A4D) >> 32) >>> 32);
        v392 = 22;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v392 = new Object[(int)v392];
        if (v392 == 0) {
            // goto LABEL_4;
        }
        if (Cw.k == 0) {
            // goto LABEL_4;
        }
        Cw.k = v392;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v392 = 22;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v392 = new String[(int)v392];
        if (v392 == 0) {
            // goto LABEL_4;
        }
        if (Cw.l == 0) {
            // goto LABEL_4;
        }
        Cw.l = v392;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cw.a == 0) {
            // goto LABEL_4;
        }
        Cw.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v392 = 0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v394.m256i_i64[0] = v25;
        v394.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v394.m256i_i64[0] == 0) {
            // goto LABEL_387;
        }
        super.<init>(v394.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cw.class == 0) {
            // goto LABEL_4;
        }
        if (Cw.f == 0) {
            // goto LABEL_4;
        }
        Cw.f = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v394.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(86159, v415))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v80 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "\u00e8";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v415 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v415 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 86159, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(86161, v428))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v428 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v428);
            v45 = sub_46EF4360ED20(a1, 86161, v104);
        }
        v392 = Cipher.getInstance(v45);
        v393 = (int)(((int)(v392 >>> 32)) >>> 32);
        v393 = 2;
        if (((int)(NativeSupport.raw(86162, v427))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v427 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v427);
            v50 = sub_46EF4360ED20(a1, 86162, v107);
        }
        v394.m256i_i64[0] = v50;
        v394.m256i_i64[0] = SecretKeyFactory.getInstance(v394);
        v394.m256i_i32[2] = 8;
        v54 = new byte[8];
        v394.m256i_i64[1] = v54;
        if (v54 != 0) {
            v394.m256i_i64[2] = v54;
            v394.m256i_i32[6] = 0;
            v414 = HIBYTE(Cw.b);
            v418 = SHIBYTE(Cw.b);
            v395 = (int)(SHIBYTE(Cw.b));
            if ((v394.m256i_i32[6] >= v54.length) || (v394.m256i_i32[6] < 0)) {
                // label LABEL_331:
                // goto LABEL_388;
            }
            NativeSupport.setByteArrayRegion(v54, v394.m256i_u32[6], 1, v395);
            while (1) {
                v394.m256i_i64[2] = v394.m256i_i64[1];
                v394.m256i_i32[6] = 1;
                v111 = ((long)(v14 << 8)) >> 56;
                v395 = (int)(((int)(v111 >>> 32)) >>> 32);
                v395 = (byte)v111;
                if (v394.m256i_i64[1] == 0) {
                    break;
                }
                v112 = v394.m256i_i64[1].length;
                if ((v394.m256i_i32[6] >= v112) || (v394.m256i_i32[6] < 0)) {
                    // goto LABEL_331;
                }
                NativeSupport.setByteArrayRegion(v394.m256i_i64[1], v394.m256i_u32[6], 1, v395);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v479 = *v394.m256i_i8;
                    *v394.m256i_i8 = v479;
                }
                v394.m256i_i32[4] = ++v59;
                v394.m256i_i32[6] = 8;
                v58 = 8 + 8;
                if (8 == 56) {
                    v394.m256i_i64[2] = new DESKeySpec();
                    if (v394.m256i_i64[2] != 0) {
                        *(v394.m256i_u64[2]) = *(v394.m256i_u64[1]);
                        v394.m256i_i64[1] = v394.m256i_i64[3];
                        v394.m256i_i64[2] = v394.m256i_i64[3];
                        v394.m256i_i64[3] = v394.m256i_i64[2];
                        if (v394.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v394.m256i_u64[3]);
                        if (v394.m256i_i64[0] == 0) {
                            break;
                        }
                        v394.m256i_i64[0] = v394.m256i_i64[0].generateSecret(v394.m256i_u64[1]);
                        v119 = new IvParameterSpec();
                        v394.m256i_i64[1] = v119;
                        if (v119 != 0) {
                            v394.m256i_i64[2] = v119;
                            v394.m256i_i32[6] = 8;
                            v394.m256i_i64[3] = new byte[8];
                            if (v394.m256i_i64[3] != 0) {
                                if (v394.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v394.m256i_u64[3]);
                                if (v392 == 0) {
                                    break;
                                }
                                v392.init(v393);
                                v392 = 2;
                                v392 = new String[(int)v392];
                                if (v392 != 0) {
                                    v392 = 0;
                                    if (((int)(NativeSupport.raw(86164, v426))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v127 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v426 = v127.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v129 = NewGlobalRef(v426);
                                        v126 = sub_46EF4360ED20(a1, 86164, v129);
                                    }
                                    v392 = sub_46EF4360F510(a1, v126);
                                    v420 = v392;
                                    while (1) {
                                        v399 = 0;
                                        v417 = 0;
                                        v136 = (-1) + 1;
                                        v393 = (-1) + 1;
                                        v137 = (int)(((int)(v393 >>> 32)) >>> 32);
                                        v394.m256i_i32[2] = 16;
                                        v137 = (16 + (-1)) + 1;
                                        v394.m256i_i64[0] = v137;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v126 == 0) {
                                            // goto LABEL_387;
                                        }
                                        v392 = v126.substring(v393);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v393 = -1;
                                        if (((int)(NativeSupport.raw(86166, v425))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v141 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v425 = v141.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v143 = NewGlobalRef(v425);
                                            v140 = sub_46EF4360ED20(a1, 86166, v143);
                                        }
                                        v394.m256i_i64[0] = v140;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v392 == 0) {
                                            // goto LABEL_387;
                                        }
                                        v393 = v392.getBytes(v394);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v394.m256i_i64[0] = v393;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v392 == 0) {
                                            // goto LABEL_387;
                                        }
                                        v393 = v392.doFinal(v394);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (Cw.class == 0) {
                                            break;
                                        }
                                        if (Cw.a == 0) {
                                            break;
                                        }
                                        v393 = Cw.a(v393);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v393 == 0) {
                                            // goto LABEL_387;
                                        }
                                        v393 = v393.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v399) < 0xFF) {
                                            v157 = v399 + 1;
        }
                                        v399 = 0;
                                        v394.m256i_i32[0] = v417;
                                        v394.m256i_i64[0] = v393;
                                        if (v392 == 0) {
                                            // goto LABEL_387;
                                        }
                                        v392[(int)v417] = v393;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v392 = 16 + v136;
                                        v393 = __PAIR64__((int)(v392 >>> 32), v420);
                                        if ((16 + v136) >= ((int)v420)) {
                                            if (Cw.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cw.d == 0) {
                                                // goto LABEL_4;
                                            }
                                            Cw.d = v392;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v170 = new ConcurrentHashMap();
                                            if (v170 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v170 == 0) {
                                                // goto LABEL_387;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Cw.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cw.e == 0) {
                                                // goto LABEL_4;
                                            }
                                            Cw.e = v170;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v177 = new HashMap();
                                            if (v177 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v394.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v177 == 0) {
                                                // goto LABEL_387;
                                            }
                                            super.<init>(v394);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Cw.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cw.i == 0) {
                                                // goto LABEL_4;
                                            }
                                            Cw.i = v177;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(86168, v424))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v424 = v183.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v185 = NewGlobalRef(v424);
                                                v182 = sub_46EF4360ED20(a1, 86168, v185);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v392 = Cipher.getInstance(v182);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v393 = (int)(((int)(v392 >>> 32)) >>> 32);
                                            v393 = 2;
                                            if (((int)(NativeSupport.raw(86169, v423))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v191 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v423 = v191.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v193 = NewGlobalRef(v423);
                                                v190 = sub_46EF4360ED20(a1, 86169, v193);
                                            }
                                            v394.m256i_i64[0] = v190;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v394.m256i_i64[0] = SecretKeyFactory.getInstance(v394);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v394.m256i_i32[2] = 8;
                                            v197 = new byte[8];
                                            v394.m256i_i64[1] = v197;
                                            if (v197 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v394.m256i_i64[2] = v197;
                                            v394.m256i_i32[6] = 0;
                                            v395 = __PAIR64__((int)(v414 >>> 32), v418);
                                            if ((v394.m256i_i32[6] >= v197.length) || (v394.m256i_i32[6] < 0)) {
                                                // goto LABEL_331;
                                            }
                                            NativeSupport.setByteArrayRegion(v197, v394.m256i_u32[6], 1, v395);
                                            while (1) {
                                                v394.m256i_i64[2] = v394.m256i_i64[1];
                                                v399 = 1;
                                                v394.m256i_i32[6] = 1;
                                                v209 = ((long)(v14 << 8)) >> 56;
                                                v395 = (int)(((int)(v209 >>> 32)) >>> 32);
                                                v395 = (byte)v209;
                                                if (v394.m256i_i64[1] == 0) {
                                                    // goto LABEL_387;
                                                }
                                                v210 = v394.m256i_i64[1].length;
                                                if ((v394.m256i_i32[6] >= v210) || (v394.m256i_i32[6] < 0)) {
                                                    // goto LABEL_331;
                                                }
                                                NativeSupport.setByteArrayRegion(v394.m256i_i64[1], v394.m256i_u32[6], 1, v395);
                                                if (v399 >= 0xFF) {
                                                    v476 = *v394.m256i_i8;
                                                    *v394.m256i_i8 = v476;
                                                } else {
                                                    ++v202;
                                                }
                                                v201 = v399 + 1;
                                                v394.m256i_i32[4] = v399 + 1;
                                                v394.m256i_i32[6] = 8;
                                                v200 = 8 + 8;
                                                v399 = 0;
                                                if (v200 == 64) {
                                                    v394.m256i_i64[2] = new DESKeySpec();
                                                    if (v394.m256i_i64[2] != 0) {
                                                        *(v394.m256i_u64[2]) = *(v394.m256i_u64[1]);
                                                        v394.m256i_i64[1] = v394.m256i_i64[3];
                                                        v394.m256i_i64[2] = v394.m256i_i64[3];
                                                        v394.m256i_i64[3] = v394.m256i_i64[2];
                                                        if (v394.m256i_i64[2] == 0) {
                                                            // goto LABEL_387;
                                                        }
                                                        super.<init>(v394.m256i_u64[3]);
                                                        if (v394.m256i_i64[0] == 0) {
                                                            // goto LABEL_387;
                                                        }
                                                        v394.m256i_i64[0] = v394.m256i_i64[0].generateSecret(v394.m256i_u64[1]);
                                                        v220 = new IvParameterSpec();
                                                        v394.m256i_i64[1] = v220;
                                                        if (v220 != 0) {
                                                            v394.m256i_i64[2] = v220;
                                                            v394.m256i_i32[6] = 8;
                                                            v394.m256i_i64[3] = new byte[8];
                                                            if (v394.m256i_i64[3] != 0) {
                                                                if (v394.m256i_i64[2] == 0) {
                                                                    // goto LABEL_387;
                                                                }
                                                                super.<init>(v394.m256i_u64[3]);
                                                                if (v392 == 0) {
                                                                    // goto LABEL_387;
                                                                }
                                                                v392.init(v393);
                                                                v392 = 2;
                                                                v225 = new long[2];
                                                                if (v225 != 0) {
                                                                    v392 = 0;
                                                                    if (((int)(NativeSupport.raw(86171, v422))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v228 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v422 = v228.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v230 = NewGlobalRef(v422);
                                                                        v227 = sub_46EF4360ED20(a1, 86171, v230);
                                                                    }
                                                                    v392 = sub_46EF4360F510(a1, v227);
                                                                    v393 = 0;
                                                                    v394.m256i_i32[0] = 8;
                                                                    while (1) {
                                                                        v414 = 0;
                                                                        v418 = 8;
                                                                        if (self.substring == 0) {
                                                                            break;
                                                                        }
                                                                        if (v227 == 0) {
                                                                            // goto LABEL_387;
                                                                        }
                                                                        v392 = v227.substring(v393);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(86172, v421))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v242 = NativeSupport.newString(stack);
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v421 = v242.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v244 = NewGlobalRef(v421);
                                                                            v241 = sub_46EF4360ED20(a1, 86172, v244);
                                                                        }
                                                                        if (self.getBytes == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v392 == 0) {
                                                                            // goto LABEL_387;
                                                                        }
                                                                        v392 = v392.getBytes(v241);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v393 = v414;
                                                                        v394.m256i_i64[0] = v392;
                                                                        v394.m256i_i32[2] = 0;
                                                                        if (v392 == 0) {
                                                                            // goto LABEL_387;
                                                                        }
                                                                        if (v394.m256i_i32[2] >= v392.length) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[2] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v248 = GetPrimitiveArrayCritical(v392, 0);
                                                                        v394.m256i_i32[0] = *(v248 + v394.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v392, v248, 2);
                                                                        v394.m256i_i64[0] = ((long)v394.m256i_u32[0]) << 56;
                                                                        v394.m256i_i64[1] = v392;
                                                                        v394.m256i_i32[4] = 1;
                                                                        if (v394.m256i_i32[4] >= v392.length) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[4] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v250 = GetPrimitiveArrayCritical(v392, 0);
                                                                        v394.m256i_i32[2] = *(v250 + v394.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v392, v250, 2);
                                                                        v394.m256i_i64[2] = 2;
                                                                        v394.m256i_i64[0] = ((long)v394.m256i_u8[8]) << 48;
                                                                        v394.m256i_i64[1] = v392;
                                                                        if (v394.m256i_i32[4] >= v392.length) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[4] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v252 = GetPrimitiveArrayCritical(v392, 0);
                                                                        v394.m256i_i32[2] = *(v252 + v394.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v392, v252, 2);
                                                                        v394.m256i_i64[2] = 3;
                                                                        v394.m256i_i64[0] = ((long)v394.m256i_u8[8]) << 40;
                                                                        v394.m256i_i64[1] = v392;
                                                                        if (v394.m256i_i32[4] >= v392.length) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[4] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v254 = GetPrimitiveArrayCritical(v392, 0);
                                                                        v394.m256i_i32[2] = *(v254 + v394.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v392, v254, 2);
                                                                        v394.m256i_i64[2] = 4;
                                                                        v394.m256i_i64[0] = ((long)v394.m256i_u8[8]) << 32;
                                                                        v394.m256i_i64[1] = v392;
                                                                        if (v394.m256i_i32[4] >= v392.length) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[4] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v256 = GetPrimitiveArrayCritical(v392, 0);
                                                                        v394.m256i_i32[2] = *(v256 + v394.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v392, v256, 2);
                                                                        v394.m256i_i64[2] = 5;
                                                                        v394.m256i_i64[0] = (int)(v394.m256i_i32[2] << 24);
                                                                        v394.m256i_i64[1] = v392;
                                                                        if (v394.m256i_i32[4] >= v392.length) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[4] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v258 = GetPrimitiveArrayCritical(v392, 0);
                                                                        v394.m256i_i32[2] = *(v258 + v394.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v392, v258, 2);
                                                                        v394.m256i_i64[2] = 6;
                                                                        v394.m256i_i64[0] = v394.m256i_u8[8] << 16;
                                                                        v394.m256i_i64[1] = v392;
                                                                        if (v394.m256i_i32[4] >= v392.length) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[4] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v260 = GetPrimitiveArrayCritical(v392, 0);
                                                                        v394.m256i_i32[2] = *(v260 + v394.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v392, v260, 2);
                                                                        v394.m256i_i64[2] = 7;
                                                                        v394.m256i_i64[0] = (int)(v394.m256i_i16[4] << 8);
                                                                        v394.m256i_i64[1] = v392;
                                                                        if ((v394.m256i_i32[4] >= v392.length) || (v394.m256i_i32[4] < 0)) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v262 = GetPrimitiveArrayCritical(v392, 0);
                                                                        v394.m256i_i32[2] = *(v262 + v394.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v392, v262, 2);
                                                                        v394.m256i_i64[0] = v394.m256i_u8[8];
                                                                        v394.m256i_i64[1] = 0xFFFFFFFF;
                                                                        *(v394.m256i_u64[1]) = *v394.m256i_i8;
                                                                        v394.m256i_i64[0] = v394.m256i_i64[2];
                                                                        v394.m256i_i32[2] = 8;
                                                                        v264 = new byte[8];
                                                                        v394.m256i_i64[1] = v264;
                                                                        if (v264 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v394.m256i_i64[2] = v264;
                                                                        v394.m256i_i32[6] = 0;
                                                                        v395 = (int)(SHIBYTE(v394.m256i_u64[1]));
                                                                        if (v394.m256i_i32[6] >= v264.length) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v264, v394.m256i_u32[6], 1, v395);
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v394.m256i_i32[6] = 1;
                                                                        v395 = (int)(SBYTE6(v394.m256i_u64[1]));
                                                                        v268 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v268) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v394.m256i_i64[1], v394.m256i_u32[6], 1, v395);
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v394.m256i_i32[6] = 2;
                                                                        v395 = (int)(SBYTE5(v394.m256i_u64[1]));
                                                                        v270 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v270) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v394.m256i_i64[1], v394.m256i_u32[6], 1, v395);
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v394.m256i_i32[6] = 3;
                                                                        v272 = (int)(v394.m256i_u64[1] >>> 32);
                                                                        v272 = SBYTE4(v394.m256i_u64[1]);
                                                                        v273 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v273) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v394.m256i_i64[1], v394.m256i_u32[6], 1, v272);
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v394.m256i_i32[6] = 4;
                                                                        v275 = v394.m256i_u64[1] >> 24;
                                                                        v275 = SBYTE3(v394.m256i_u64[1]);
                                                                        v276 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v276) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v394.m256i_i64[1], v394.m256i_u32[6], 1, v275);
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v394.m256i_i32[6] = 5;
                                                                        v278 = v394.m256i_u64[1] >> 16;
                                                                        v278 = SBYTE2(v394.m256i_u64[1]);
                                                                        v279 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v279) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v394.m256i_i64[1], v394.m256i_u32[6], 1, v278);
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v394.m256i_i32[6] = 6;
                                                                        v281 = v394.m256i_u64[1] >> 8;
                                                                        v281 = SBYTE1(v394.m256i_u64[1]);
                                                                        v282 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v282) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v394.m256i_i64[1], v394.m256i_u32[6], 1, v281);
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v394.m256i_i32[6] = 7;
                                                                        v395 = (int)(((int)(v394.m256i_u64[1] >>> 32)) >>> 32);
                                                                        v395 = (byte)v394.m256i_u64[1];
                                                                        v284 = v394.m256i_i64[1].length;
                                                                        if ((v394.m256i_i32[6] >= v284) || (v394.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v394.m256i_i64[1], v394.m256i_u32[6], 1, v395);
                                                                        v394.m256i_i64[1] = v392;
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        if (Cipher.class == 0) {
                                                                            break;
                                                                        }
                                                                        if (self.doFinal == 0) {
                                                                            break;
                                                                        }
                                                                        if (v394.m256i_i64[1] == 0) {
                                                                            // goto LABEL_387;
                                                                        }
                                                                        v394.m256i_i64[1] = v394.m256i_i64[1].doFinal(v394.m256i_u64[2]);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        v394.m256i_i32[4] = 0;
                                                                        if (v394.m256i_i64[1] == 0) {
                                                                            // goto LABEL_387;
                                                                        }
                                                                        v288 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[4] >= v288) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[4] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v289 = GetPrimitiveArrayCritical(v394.m256i_i64[1], 0);
                                                                        v394.m256i_i32[2] = *(v289 + v394.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v394.m256i_i64[1], v289, 2);
                                                                        v394.m256i_i64[1] = ((long)v394.m256i_u32[2]) << 56;
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v394.m256i_i32[6] = 1;
                                                                        v290 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v290) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v291 = GetPrimitiveArrayCritical(v394.m256i_i64[1], 0);
                                                                        v394.m256i_i32[4] = *(v291 + v394.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v394.m256i_i64[1], v291, 2);
                                                                        v394.m256i_i64[3] = 2;
                                                                        v394.m256i_i64[1] = ((long)v394.m256i_u8[16]) << 48;
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v292 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v292) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v293 = GetPrimitiveArrayCritical(v394.m256i_i64[1], 0);
                                                                        v394.m256i_i32[4] = *(v293 + v394.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v394.m256i_i64[1], v293, 2);
                                                                        v394.m256i_i64[3] = 3;
                                                                        v394.m256i_i64[1] = ((long)v394.m256i_u8[16]) << 40;
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v294 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v294) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v295 = GetPrimitiveArrayCritical(v394.m256i_i64[1], 0);
                                                                        v394.m256i_i32[4] = *(v295 + v394.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v394.m256i_i64[1], v295, 2);
                                                                        v394.m256i_i64[3] = 4;
                                                                        v394.m256i_i64[1] = ((long)v394.m256i_u8[16]) << 32;
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v296 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v296) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v297 = GetPrimitiveArrayCritical(v394.m256i_i64[1], 0);
                                                                        v394.m256i_i32[4] = *(v297 + v394.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v394.m256i_i64[1], v297, 2);
                                                                        v394.m256i_i64[3] = 5;
                                                                        v394.m256i_i64[1] = (int)(v394.m256i_i32[4] << 24);
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v298 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v298) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v299 = GetPrimitiveArrayCritical(v394.m256i_i64[1], 0);
                                                                        v394.m256i_i32[4] = *(v299 + v394.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v394.m256i_i64[1], v299, 2);
                                                                        v394.m256i_i64[3] = 6;
                                                                        v394.m256i_i64[1] = v394.m256i_u8[16] << 16;
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v300 = v394.m256i_i64[1].length;
                                                                        if (v394.m256i_i32[6] >= v300) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        if (v394.m256i_i32[6] < 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v301 = GetPrimitiveArrayCritical(v394.m256i_i64[1], 0);
                                                                        v394.m256i_i32[4] = *(v301 + v394.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v394.m256i_i64[1], v301, 2);
                                                                        v394.m256i_i64[3] = 7;
                                                                        v394.m256i_i64[1] = (int)(v394.m256i_i16[8] << 8);
                                                                        v394.m256i_i64[2] = v394.m256i_i64[1];
                                                                        v302 = v394.m256i_i64[1].length;
                                                                        if ((v394.m256i_i32[6] >= v302) || (v394.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        v303 = GetPrimitiveArrayCritical(v394.m256i_i64[1], 0);
                                                                        v394.m256i_i32[4] = *(v303 + v394.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v394.m256i_i64[1], v303, 2);
                                                                        v394.m256i_i64[3] = 255;
                                                                        v394.m256i_i64[1] = v394.m256i_u8[16];
                                                                        *(v394.m256i_u64[1]) = *v394.m256i_i8;
                                                                        v394.m256i_i64[0] = v394.m256i_i64[2];
                                                                        if (v399 < 0xFF) {
                                                                            v311 = v399 + 1;
        }
                                                                        if (v225 == 0) {
                                                                            // goto LABEL_387;
                                                                        }
                                                                        if ((((int)v393) >= v225.length) || (((int)v393) < 0)) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        SetLongArrayRegion(v225, (int)v393, 1, v394.m256i_i64[0]);
                                                                        v392 = v418;
                                                                        v393 = v392;
                                                                        if (((int)v418) >= v392) {
                                                                            Cw.g = v225;
                                                                            v330 = new ConcurrentHashMap();
                                                                            if (v330 != 0) {
                                                                                if (v330 == 0) {
                                                                                    // goto LABEL_387;
                                                                                }
                                                                                super.<init>();
                                                                                Cw.h = v330;
                                                                                v392 = 30206;
                                                                                v394.m256i_i64[0] = 0xF0D33843EE5B4BD;
                                                                                v393 = Cw.b ^ 0xF0D78842DADAEF0;
                                                                                if (((int)(NativeSupport.raw(86174, v415))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v336 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v338 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v338[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v338[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v338[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v345 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.findStatic == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v336.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Integer.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Integer.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v354 = new Class[2];
                                                                                    v354[0] = Integer.TYPE;
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v354[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v361 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v363 = new Object[3];
                                                                                    v363[0] = v336;
                                                                                    v363[1] = "f";
                                                                                    v363[2] = v361;
                                                                                    if (InternalUtil.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v415 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v415 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v369 = NewGlobalRef(v415);
                                                                                    v415 = sub_46EF4360ED20(a1, 86174, v369);
                                                                                }
                                                                                v371 = new Object[2];
                                                                                v375 = Integer.valueOf();
                                                                                v371[0] = v375;
                                                                                v379 = Long.valueOf();
                                                                                v371[1] = v379;
                                                                                v383 = InternalUtil.invokeSpread();
                                                                                v392 = v383.intValue();
                                                                                Cw.n = (int)v392;
                                                                            }
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (0 == 255) {
                                                                        } else {
                                                                            v319 = 0 + 1;
                                                                        }
                                                                        v393 = v418;
                                                                        v321 = v418 + 8;
                                                                        v394.m256i_i32[0] = v418 + 8;
                                                                        v237 = v414 + 1;
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                        v393 = v392 + v136;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v225 == 0) {
                                            // goto LABEL_387;
                                        }
                                        v392 = v225.charAt(v393);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v126) == 255) {
                                        } else {
                                            v162 = v126 + 1;
                                        }
                                        v133 = v392 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_387:
            // label LABEL_388:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
