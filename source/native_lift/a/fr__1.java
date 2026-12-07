package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/fr
public class fr {

    private int[] v; // [I
    private rl m; // La/rl;
    private OK x; // La/OK;
    private List S; // Ljava/util/List;
    private int[] M; // [I
    private int[] q; // [I
    private int[] n; // [I
    private int[] o; // [I
    private List k; // Ljava/util/List;
    private List R; // Ljava/util/List;
    private List D; // Ljava/util/List;
    private List i; // Ljava/util/List;
    private List t; // Ljava/util/List;
    private List C; // Ljava/util/List;
    private List w; // Ljava/util/List;
    private List d; // Ljava/util/List;
    private List Z; // Ljava/util/List;
    private List u; // Ljava/util/List;
    private List K; // Ljava/util/List;
    private static AY[] A; // [La/AY;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] l; // [Ljava/lang/String;

    // native EA: 0x46ef38ae3c20  (()Ljava/util/Optional;)
    // lift confidence: low
    public Optional j() {
            long v7;
            long v12;
            long v17;
            long v18;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v34;
            long v37;
            long v39;
            long v46;
            long v51;
            long v60;
            long v62;
            long v68;
            long v70;
            long v75;
            long v76;
            long v80;
            long v88;
            long v90;
            long v97;
            long v102;
            long v110;
            long v112;
            long v118;
            long v124;
            long v125;

        v7 = fr.a ^ 0x7DC1B3A15071;
        if (self == 0) {
            v17 = env;
            if (NullPointerException.class == 0) {
                v18 = NativeSupport.raw(a1);
                // goto LABEL_21;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
        }
        if (fr.class == 0) {
            // goto LABEL_20;
        }
        if (self.M == 0) {
            // goto LABEL_20;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (Pb.class == 0) {
            // goto LABEL_20;
        }
        if (Pb.class == 0) {
            // goto LABEL_20;
        }
        v12 = env;
        if (Pb.S == 0) {
            v18 = NativeSupport.raw(a1);
            // label LABEL_21:
            v21 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v18, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(52065, v124))) == 0) {
                        v37 = Object.lookup();
                        return null;
                        v39 = new Class[3];
                        v39[0] = MethodHandles.Lookup.class;
                        v39[1] = String.class;
                        v39[2] = MethodType.class;
                        v46 = MethodType.methodType();
                        return null;
                        v37.findStatic();
                        return null;
                        v51 = new Class[3];
                        v51[0] = Object.class;
                        v51[1] = Long.TYPE;
                        v51[2] = Long.TYPE;
                        v60 = MethodType.methodType();
                        v62 = new Object[3];
                        v62[0] = v37;
                        v62[1] = "C";
                        v62[2] = v60;
                        v124 = InternalUtil.invokeMethodHandle();
                        v124 = InternalUtil.spreadOf();
                        v68 = NewGlobalRef(v124);
                        v124 = sub_46EF4360ED20(a1, 52065, v68);
                    }
                    v23 = new Object[3];
                    v23[0] = v18;
                    v28 = Long.valueOf();
                    v23[1] = v28;
                    v29 = Long.valueOf();
                    v23[2] = v29;
                    v33 = InternalUtil.invokeSpread();
                    if (v33 != 0) {
                        v34 = env;
                        // label LABEL_37:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_121:
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v34 = env;
            // goto LABEL_37;
        }
        v125 = NativeSupport.raw(a1, Pb.class, Pb.S, v33);
        if (NativeSupport.hasException()) {
            // label LABEL_20:
            v18 = NativeSupport.exceptionOccurred();
            // goto LABEL_21;
        }
        if (((int)v125) != 0) {
            v125 = Optional.empty();
            return null;
            // goto LABEL_20;
        }
        if (((int)(NativeSupport.raw(52068, v124))) == 0) {
            v88 = Object.lookup();
            return null;
            v90 = new Class[3];
            v90[0] = MethodHandles.Lookup.class;
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v97 = MethodType.methodType();
            return null;
            return null;
            v102 = new Class[2];
            v102[0] = Long.TYPE;
            v102[1] = Long.TYPE;
            v110 = MethodType.methodType();
            v112 = new Object[3];
            v112[0] = v88;
            v112[1] = "C";
            v112[2] = v110;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 52068, v118);
        }
        v70 = new Object[2];
        v75 = Long.valueOf();
        v70[0] = v75;
        v76 = Long.valueOf();
        v70[1] = v76;
        v80 = InternalUtil.invokeSpread();
        if (v80 == 0) {
            // goto LABEL_121;
        }
        v125 = v80.l();
        if (v125 == 0) {
            // goto LABEL_121;
        }
        v125 = v125.E(self.M);
        v125 = Optional.ofNullable(v125);
    }

    // native EA: 0x46ef38ae53f0  (()Ljava/util/Optional;)
    // lift confidence: low
    public Optional W() {
            long v7;
            long v12;
            long v17;
            long v18;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v34;
            long v37;
            long v39;
            long v46;
            long v51;
            long v60;
            long v62;
            long v68;
            long v70;
            long v75;
            long v76;
            long v80;
            long v88;
            long v90;
            long v97;
            long v102;
            long v110;
            long v112;
            long v118;
            long v124;
            long v125;

        v7 = fr.a ^ 0x4B84A4256C48;
        if (self == 0) {
            v17 = env;
            if (NullPointerException.class == 0) {
                v18 = NativeSupport.raw(a1);
                // goto LABEL_21;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
        }
        if (fr.class == 0) {
            // goto LABEL_20;
        }
        if (self.n == 0) {
            // goto LABEL_20;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (Pb.class == 0) {
            // goto LABEL_20;
        }
        if (Pb.class == 0) {
            // goto LABEL_20;
        }
        v12 = env;
        if (Pb.S == 0) {
            v18 = NativeSupport.raw(a1);
            // label LABEL_21:
            v21 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v18, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(52074, v124))) == 0) {
                        v37 = Object.lookup();
                        return null;
                        v39 = new Class[3];
                        v39[0] = MethodHandles.Lookup.class;
                        v39[1] = String.class;
                        v39[2] = MethodType.class;
                        v46 = MethodType.methodType();
                        return null;
                        v37.findStatic();
                        return null;
                        v51 = new Class[3];
                        v51[0] = Object.class;
                        v51[1] = Long.TYPE;
                        v51[2] = Long.TYPE;
                        v60 = MethodType.methodType();
                        v62 = new Object[3];
                        v62[0] = v37;
                        v62[1] = "C";
                        v62[2] = v60;
                        v124 = InternalUtil.invokeMethodHandle();
                        v124 = InternalUtil.spreadOf();
                        v68 = NewGlobalRef(v124);
                        v124 = sub_46EF4360ED20(a1, 52074, v68);
                    }
                    v23 = new Object[3];
                    v23[0] = v18;
                    v28 = Long.valueOf();
                    v23[1] = v28;
                    v29 = Long.valueOf();
                    v23[2] = v29;
                    v33 = InternalUtil.invokeSpread();
                    if (v33 != 0) {
                        v34 = env;
                        // label LABEL_37:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_121:
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v34 = env;
            // goto LABEL_37;
        }
        v125 = NativeSupport.raw(a1, Pb.class, Pb.S, v33);
        if (NativeSupport.hasException()) {
            // label LABEL_20:
            v18 = NativeSupport.exceptionOccurred();
            // goto LABEL_21;
        }
        if (((int)v125) != 0) {
            v125 = Optional.empty();
            return null;
            // goto LABEL_20;
        }
        if (((int)(NativeSupport.raw(52077, v124))) == 0) {
            v88 = Object.lookup();
            return null;
            v90 = new Class[3];
            v90[0] = MethodHandles.Lookup.class;
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v97 = MethodType.methodType();
            return null;
            return null;
            v102 = new Class[2];
            v102[0] = Long.TYPE;
            v102[1] = Long.TYPE;
            v110 = MethodType.methodType();
            v112 = new Object[3];
            v112[0] = v88;
            v112[1] = "C";
            v112[2] = v110;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 52077, v118);
        }
        v70 = new Object[2];
        v75 = Long.valueOf();
        v70[0] = v75;
        v76 = Long.valueOf();
        v70[1] = v76;
        v80 = InternalUtil.invokeSpread();
        if (v80 == 0) {
            // goto LABEL_121;
        }
        v125 = v80.r();
        if (v125 == 0) {
            // goto LABEL_121;
        }
        v125 = v125.M(self.n);
        v125 = Optional.ofNullable(v125);
    }

    public fr() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38ae6b60  (()[I)
    // lift confidence: high
    public int[] K() {
            return self.v;
    }

    // native EA: 0x46ef38ae6c60  (()La/rl;)
    // lift confidence: high
    public rl M() {
            return self.m;
    }

    // native EA: 0x46ef38ae6d60  (()La/OK;)
    // lift confidence: high
    public OK R() {
            return self.x;
    }

    // native EA: 0x46ef38ae6e60  (()Ljava/util/List;)
    // lift confidence: high
    public List b() {
            return self.S;
    }

    // native EA: 0x46ef38ae6f60  (()[I)
    // lift confidence: high
    public int[] f() {
            return self.M;
    }

    // native EA: 0x46ef38ae7060  (()[I)
    // lift confidence: high
    public int[] s() {
            return self.q;
    }

    // native EA: 0x46ef38ae7160  (()[I)
    // lift confidence: high
    public int[] p() {
            return self.n;
    }

    // native EA: 0x46ef38ae7260  (()[I)
    // lift confidence: high
    public int[] t() {
            return self.o;
    }

    // native EA: 0x46ef38ae7360  (()Ljava/util/List;)
    // lift confidence: high
    public List J() {
            return self.k;
    }

    // native EA: 0x46ef38ae7460  (()Ljava/util/List;)
    // lift confidence: high
    public List q() {
            return self.R;
    }

    // native EA: 0x46ef38ae7560  (()Ljava/util/List;)
    // lift confidence: high
    public List L() {
            return self.D;
    }

    // native EA: 0x46ef38ae7660  (()Ljava/util/List;)
    // lift confidence: high
    public List Y() {
            return self.i;
    }

    // native EA: 0x46ef38ae7960  (()Ljava/util/List;)
    // lift confidence: high
    public List I() {
            return self.t;
    }

    // native EA: 0x46ef38ae7760  (()Ljava/util/List;)
    // lift confidence: high
    public List V() {
            return self.C;
    }

    // native EA: 0x46ef38ae7860  (()Ljava/util/List;)
    // lift confidence: high
    public List h() {
            return self.w;
    }

    // native EA: 0x46ef38ae7a60  (()Ljava/util/List;)
    // lift confidence: high
    public List z() {
            return self.d;
    }

    // native EA: 0x46ef38ae7b60  (()Ljava/util/List;)
    // lift confidence: high
    public List D() {
            return self.Z;
    }

    // native EA: 0x46ef38ae8260  (()Ljava/util/List;)
    // lift confidence: high
    public List u() {
            return self.u;
    }

    // native EA: 0x46ef38ae7c60  (()Ljava/util/List;)
    // lift confidence: high
    public List O() {
            return self.K;
    }

    // native EA: 0x46ef38ae7d60  (([I)La/fr;)
    // lift confidence: high
    public fr Y(int[] arg0) {
            return self.v = arg0;
    }

    // native EA: 0x46ef38ae7e60  ((La/rl;)La/fr;)
    // lift confidence: high
    public fr g(rl arg0) {
            return self.m = arg0;
    }

    // native EA: 0x46ef38ae7f60  ((La/OK;)La/fr;)
    // lift confidence: high
    public fr u(OK arg0) {
            return self.x = arg0;
    }

    // native EA: 0x46ef38ae8060  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr q(List arg0) {
            return self.S = arg0;
    }

    // native EA: 0x46ef38ae8160  (([I)La/fr;)
    // lift confidence: high
    public fr C(int[] arg0) {
            return self.M = arg0;
    }

    // native EA: 0x46ef38ae8360  (([I)La/fr;)
    // lift confidence: high
    public fr m(int[] arg0) {
            return self.q = arg0;
    }

    // native EA: 0x46ef38b31090  (([I)La/fr;)
    // lift confidence: high
    public fr H(int[] arg0) {
            return self.n = arg0;
    }

    // native EA: 0x46ef38ae8460  (([I)La/fr;)
    // lift confidence: high
    public fr O(int[] arg0) {
            return self.o = arg0;
    }

    // native EA: 0x46ef38ae8560  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr k(List arg0) {
            return self.k = arg0;
    }

    // native EA: 0x46ef38ae8660  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr m(List arg0) {
            return self.R = arg0;
    }

    // native EA: 0x46ef38ae8760  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr Q(List arg0) {
            return self.D = arg0;
    }

    // native EA: 0x46ef38ae8860  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr i(List arg0) {
            return self.i = arg0;
    }

    // native EA: 0x46ef38ae8960  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr c(List arg0) {
            return self.t = arg0;
    }

    // native EA: 0x46ef38ae8a60  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr o(List arg0) {
            return self.C = arg0;
    }

    // native EA: 0x46ef38b075b0  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr j(List arg0) {
            return self.w = arg0;
    }

    // native EA: 0x46ef38ae8b60  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr r(List arg0) {
            return self.d = arg0;
    }

    // native EA: 0x46ef38ae8c60  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr Y(List arg0) {
            return self.Z = arg0;
    }

    // native EA: 0x46ef38ae8d60  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr B(List arg0) {
            return self.u = arg0;
    }

    // native EA: 0x46ef38ae8e60  ((Ljava/util/List;)La/fr;)
    // lift confidence: high
    public fr S(List arg0) {
            return self.K = arg0;
    }

    // native EA: 0x46ef38ae8f60  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x15, CallStaticBooleanMethodA x5, ExceptionCheck x503, ExceptionClear x89, ExceptionOccurred x177, GetStaticLongField x1, GetStaticObjectField x101, IsInstanceOf x86, IsSameObject x1, NewGlobalRef x46, NewObjectArray x182, NewStringUTF x92, PopLocalFrame x2, SetObjectArrayElement x527, Throw x34, ThrowNew x38
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef38b076b0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean R(Object arg0) {
        if ((arg0 != 0) && (fr.class != 0)) {
            arg0 instanceof fr;
        }
            return arg0 instanceof fr;
    }

    // native EA: 0x46ef38b07710  (()I)
    // lift confidence: low
    public int hashCode() {
        // assembly fallback; JNI calls observed: CallStaticIntMethodA x5, ExceptionCheck x672, ExceptionClear x77, ExceptionOccurred x246, GetStaticLongField x1, GetStaticObjectField x171, IsInstanceOf x73, NewGlobalRef x67, NewObjectArray x259, NewStringUTF x134, SetObjectArrayElement x705, Throw x17, ThrowNew x17
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef38b31190  (()Ljava/lang/String;)
    // lift confidence: low
    public String toString() {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x19, ExceptionCheck x238, GetStaticLongField x1, GetStaticObjectField x38, NewGlobalRef x21, NewObjectArray x80, NewString x1, NewStringUTF x41, SetObjectArrayElement x277, ThrowNew x1
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    public static void X(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] v() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38b3e150  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef38b3e160  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef38b3ea50  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7646;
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
        if (fr.class == 0) {
            // goto LABEL_186;
        }
        if (fr.c == 0) {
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
        if (fr.c == 0) {
            // goto LABEL_183;
        }
        v129 = fr.c.get(v9);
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
        if (fr.class == 0) {
            // goto LABEL_23;
        }
        if (fr.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (fr.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, fr.class, fr.e);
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
        if (((int)(NativeSupport.raw(52183, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 52183, v84);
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
        if (((int)(NativeSupport.raw(52186, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 52186, v108);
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
                    v129 = NativeSupport.raw(a1, fr.class, fr.e);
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
                                    if (fr.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= fr.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(52191, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 52191, v112);
                                    }
                                    if (fr.b[0] == 0) {
                                        break;
                                    }
                                    v129 = fr.b[0].getBytes(v106);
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
                                    v129 = fr.a(v129);
                                    if (fr.c == 0) {
                                        break;
                                    }
                                    v129 = fr.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(52189, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x720066002F0061);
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
                v30 = sub_46EF4360ED20(a1, 52189, v58);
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

    // native EA: 0x46ef38b40780  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef38b40880  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = fr.a(v67);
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

    // native EA: 0x46ef38b413c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fr.class == 0) {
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
        if (fr.class == 0) {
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
        if (((int)(NativeSupport.raw(52201, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 52201, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(52202, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 52202, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(52205, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 52205, v82);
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
            super.<init>(v89, fr.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef38b42570  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2226;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (fr.g == 0) {
            // goto LABEL_206;
        }
        v158 = fr.g.get(v9);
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
        if (fr.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= fr.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(fr.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(fr.f, v40, 2);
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
        if (fr.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = fr.h.get(v158);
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
            if (((int)(NativeSupport.raw(52213, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 52213, v119);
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
            if (((int)(NativeSupport.raw(52214, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 52214, v125);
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
                        if (((int)(NativeSupport.raw(52219, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x720066002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 52219, v155);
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
            if (fr.class == 0) {
                // goto LABEL_185;
            }
            if (fr.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (fr.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, fr.class, fr.h);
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
        if (fr.g == 0) {
            // goto LABEL_206;
        }
        v158 = fr.g.putIfAbsent(v9);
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

    // native EA: 0x46ef38b44850  ((IJIIJ)I)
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

    // native EA: 0x46ef38b44920  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = fr.b(v73);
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

    // native EA: 0x46ef38b45520  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fr.class == 0) {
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
        if (((int)(NativeSupport.raw(52227, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 52227, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(52228, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 52228, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(52230, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 52230, v86);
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

    // native EA: 0x46ef38b46790  ((JJ)I)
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
        if (fr.class == 0) {
            // goto LABEL_138;
        }
        if (fr.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fr.l == 0) {
            // goto LABEL_135;
        }
        if (v6 >= fr.l.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (fr.l[0] != 0) {
            // goto LABEL_7;
        }
        if (fr.class == 0) {
            // goto LABEL_138;
        }
        if (fr.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fr.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= fr.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((fr.j[0] != 0) && ((fr.j[0] instanceof String) != 0)) {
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
                    v62 = ((-52) + ((v5 >> 35) & 0x7F)) + ((((-52) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = fr.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (fr.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = fr.j[0].toCharArray();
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
                        if (fr.class == 0) {
                            break;
                        }
                        if (fr.l == 0) {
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
                        if (fr.l == 0) {
                            // goto LABEL_135;
                        }
                        fr.l[(int)v6] = v50;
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

    // native EA: 0x46ef38b47650  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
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
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            Object[] v141 = new Object[3];
            Object[] v143 = new Object[4];
            Object[] v145 = new Object[5];
            Object[] v148 = new Object[8];
            Object[] v151 = new Object[4];
            Object[] v152 = new Object[8];
            Object[] v154 = new Object[8];
            Object[] v156 = new Object[6];
            Object[] v157 = new Object[6];
            Object[] v158 = new Object[11];

        if (((int)(NativeSupport.raw(52238, v110))) != 0) {
            if (fr.j == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x4000100790070);
            v110 = v35.intern();
            v37 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 52238, v37);
            if (fr.j == 0) {
                // goto LABEL_70;
            }
        }
        fr.j[0] = v110;
        if (((int)(NativeSupport.raw(52240, v109))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(&0x59004B00760061);
            v109 = v39.intern();
            v41 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 52240, v41);
        }
        fr.j[1] = v109;
        fr.j[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(52242, v108))) != 0) {
            if (fr.l == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v108 = v42.intern();
            v44 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 52242, v44);
            if (fr.l == 0) {
                // goto LABEL_70;
            }
        }
        fr.l[2] = v108;
        if (((int)(NativeSupport.raw(52243, v107))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(&0x7700020034004B);
            v107 = v45.intern();
            v47 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 52243, v47);
        }
        fr.j[3] = v107;
        if (((int)(NativeSupport.raw(52245, v106))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x21002B00060038);
            v106 = v48.intern();
            v50 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 52245, v50);
        }
        fr.j[4] = v106;
        if (((int)(NativeSupport.raw(52247, v105))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x20001200560031);
            v105 = v51.intern();
            v53 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 52247, v53);
        }
        fr.j[5] = v105;
        if (((int)(NativeSupport.raw(52248, v104))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x29005A0077000E);
            v104 = v54.intern();
            v56 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 52248, v56);
        }
        fr.j[6] = v104;
        if (((int)(NativeSupport.raw(52250, v103))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x9005800730050);
            v103 = v57.intern();
            v59 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 52250, v59);
        }
        fr.j[7] = v103;
        if (((int)(NativeSupport.raw(52251, v102))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x30005E001E004C);
            v102 = v60.intern();
            v62 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 52251, v62);
        }
        fr.j[8] = v102;
        fr.j[9] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(52252, v101))) != 0) {
            if (fr.l != 0) {
                // goto LABEL_48;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v101 = v63.intern();
            v65 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 52252, v65);
            if (fr.l != 0) {
                // label LABEL_48:
                fr.l[9] = v101;
                if (((int)(NativeSupport.raw(52254, v100))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v100 = v66.intern();
                    v68 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 52254, v68);
                }
                fr.j[10] = v100;
                if (((int)(NativeSupport.raw(52256, v99))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v99 = v69.intern();
                    v71 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 52256, v71);
                }
                fr.j[11] = v99;
                if (((int)(NativeSupport.raw(52258, v98))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v98 = v72.intern();
                    v74 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 52258, v74);
                }
                fr.j[12] = v98;
                if (((int)(NativeSupport.raw(52262, v97))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v97 = v75.intern();
                    v77 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 52262, v77);
                }
                fr.j[13] = v97;
                if (((int)(NativeSupport.raw(52263, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v96 = v78.intern();
                    v80 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 52263, v80);
                }
                fr.j[14] = v96;
                if (((int)(NativeSupport.raw(52265, v95))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v95 = v81.intern();
                    v83 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 52265, v83);
                }
                fr.j[15] = v95;
                if (((int)(NativeSupport.raw(52267, v94))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v94 = v85.intern();
                    v87 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 52267, v87);
                }
                fr.j[16] = v94;
                if (((int)(NativeSupport.raw(52268, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v93 = v89.intern();
                    v91 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 52268, v91);
                }
                fr.j[17] = v93;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef38b49480  ((JJ)Ljava/lang/Class;)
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

        v53 = fr.a(arg0);
        v54 = v53;
        if (fr.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= fr.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((fr.j[0] == 0) || (v15 = fr.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((fr.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (fr.class == 0) {
            // goto LABEL_41;
        }
        if (fr.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (fr.l == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, fr.class, fr.l);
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
        if (fr.class == 0) {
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
        if (fr.class == 0) {
            // goto LABEL_41;
        }
        if (fr.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, fr.class, fr.j);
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

    // native EA: 0x46ef38b49c60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38b4a0e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (fr.class == 0) {
            // goto LABEL_4;
        }
        if (fr.a == 0) {
            // goto LABEL_4;
        }
        v30 = fr.a(arg0);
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
                if (fr.class == 0) {
                    // goto LABEL_4;
                }
                if (fr.b == 0) {
                    // goto LABEL_4;
                }
                v30 = fr.b(v30);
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

    // native EA: 0x46ef38b4a4c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (fr.class == 0) {
            // goto LABEL_4;
        }
        if (fr.a == 0) {
            // goto LABEL_4;
        }
        v150 = fr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fr.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (fr.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= fr.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (fr.j[0] != 0) {
            v16 = fr.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (fr.l == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (fr.l == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < fr.l.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (fr.l[0] != 0) {
                        v150 = fr.l[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (fr.l[0] != 0) {
                            v150 = fr.l[0].substring(v151);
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
                            if (fr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fr.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = fr.b(v150);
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
                            if (fr.l[0] != 0) {
                                v150 = fr.l[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (fr.l[0] != 0) {
                                    v150 = fr.l[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (fr.l[0] != 0) {
                                        v150 = fr.l[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = fr.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (fr.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = fr.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (fr.j == 0) {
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
                                                if (fr.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                fr.j[(int)v151] = v124;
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
                                                        if (fr.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (fr.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = fr.b(v150);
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
                                            if (fr.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fr.l[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(52271, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 52271, v94);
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
                                                if (((int)(NativeSupport.raw(52412, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 52412, v148);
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
                                            if (fr.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fr.l[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = fr.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (fr.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (fr.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = fr.b(&0x29A9E6187A92B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = fr.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (fr.class == 0) {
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
        v108 = fr.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (fr.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = fr.j[0].getKey();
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

    // native EA: 0x46ef38b4c4a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38b4cc20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (fr.class == 0) {
            // goto LABEL_4;
        }
        if (fr.a == 0) {
            // goto LABEL_4;
        }
        v37 = fr.a(arg0);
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
                if (fr.class == 0) {
                    // goto LABEL_4;
                }
                if (fr.b == 0) {
                    // goto LABEL_4;
                }
                v37 = fr.b(v37);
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

    // native EA: 0x46ef38b4d080  ((JJ)Ljava/lang/reflect/Method;)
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

        if (fr.class == 0) {
            // goto LABEL_4;
        }
        if (fr.a == 0) {
            // goto LABEL_4;
        }
        v315 = fr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fr.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (fr.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= fr.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((fr.j[0] == 0) || (v16 = fr.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = fr.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (fr.j[0] != 0) {
                v315 = fr.j[0].getKey();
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
        if (fr.class == 0) {
            // goto LABEL_4;
        }
        if (fr.b == 0) {
            // goto LABEL_4;
        }
        v315 = fr.b(v315);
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
                if (fr.class == 0) {
                    // goto LABEL_4;
                }
                if (fr.b == 0) {
                    // goto LABEL_4;
                }
                v315 = fr.b(v315);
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
        if (fr.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (fr.a == 0) {
                // goto LABEL_4;
            }
            v315 = fr.a(&AbstractMap.SimpleImmutableEntry.l[0]);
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
            if (((int)(NativeSupport.raw(52275, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 52275, v105);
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
                v315 = fr.b(&0x29A9E6187A92B);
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
                            if (fr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fr.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = fr.b(v315);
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
                        if (fr.j == 0) {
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
                        if (fr.j == 0) {
                            // goto LABEL_289;
                        }
                        fr.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(52277, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 52277, v172);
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
                        if (((int)(NativeSupport.raw(52279, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 52279, v197);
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
                        if (fr.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fr.j[0].getName();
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
                        if (fr.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fr.j[0].getName();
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
                                if (((int)(NativeSupport.raw(52281, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 52281, v223);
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
                        if (fr.class == 0) {
                            // goto LABEL_4;
                        }
                        if (fr.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = fr.b(&0x29A9E6187A92B);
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
            if (fr.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef38b505a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 208) {
            if ((((int)v138) != 111) && (((int)v138) != 122)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 245) || (((int)v138) == 209)) {
            // label LABEL_11:
            if (fr.class == 0) {
                // goto LABEL_22;
            }
            if (fr.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (fr.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, fr.class, fr.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (fr.j == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, fr.class, fr.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (fr.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, fr.class, fr.a, arg4);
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
                        case 111:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 209:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 122:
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
        if (fr.class == 0) {
            // goto LABEL_22;
        }
        if (fr.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, fr.class, fr.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (fr.j == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, fr.class, fr.j);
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
        if (fr.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, fr.class, fr.a, arg4);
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
                                if (v138 == 67) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 220) {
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
        if (((int)(NativeSupport.raw(52290, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 52290, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(52291, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 52291, v110);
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
        if (((int)(NativeSupport.raw(52292, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 52292, v113);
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

    // native EA: 0x46ef38b523c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = fr.a(arg0);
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

    // native EA: 0x46ef38b52a40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fr.class == 0) {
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
        if (fr.class == 0) {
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
        if (((int)(NativeSupport.raw(52297, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 52297, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(52298, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 52298, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(52299, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 52299, v79);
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
            super.<init>(v86, fr.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38b53bf0  (()V)
    // lift confidence: low
    private static void _5f5380426d4a0c81af4a56c14c38c453() {
            long v14;
            long v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v47;
            long v51;
            long v53;
            int v57;
            long v61;
            long v63;
            long v66;
            long v71;
            long v79;
            long v82;
            long v91;
            long v93;
            long v99;
            long v100;
            long v102;
            long v103;
            long v105;
            int v107;
            int v110;
            long v117;
            long v124;
            long v126;
            long v127;
            long v129;
            int v133;
            int v136;
            int v137;
            int v140;
            long v141;
            long v152;
            long v153;
            long v155;
            long v164;
            int v166;
            int v169;
            long v170;
            int v171;
            int v178;
            long v179;
            long v181;
            int v182;
            long v183;
            int v188;
            long v195;
            long v202;
            long v207;
            long v208;
            long v210;
            long v215;
            long v216;
            long v218;
            long v222;
            long v225;
            int v226;
            long v234;
            int v237;
            int v238;
            long v249;
            long v254;
            long v256;
            long v257;
            long v259;
            long v273;
            long v274;
            long v276;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            int v312;
            int v314;
            long v316;
            int v317;
            long v319;
            int v320;
            long v322;
            int v323;
            long v325;
            int v326;
            int v328;
            int v332;
            long v333;
            int v334;
            long v335;
            int v336;
            long v337;
            int v338;
            long v339;
            int v340;
            long v341;
            int v342;
            long v343;
            int v344;
            long v345;
            int v346;
            long v347;
            int v348;
            long v360;
            long v367;
            long v369;
            long v371;
            long v372;
            long v374;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            long v391;
            int v398;
            int v402;
            long v411;
            long v420;
            long v421;
            long v422;
            long v423;
            long v426;
            long v427;
            long v428;
            long v429;
            long v430;
            long v432;
            long v433;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;
            long v458;
            long v459;
            int v525;
            int v528;
            Object[] v529 = new Object[2];
            Object[] v531 = new Object[2];
            Object[] v533 = new Object[2];
            Object[] v535 = new Object[4];
            Object[] v537 = new Object[4];
            Object[] v538 = new Object[6];
            Object[] v539 = new Object[16];
            Object[] v541 = new Object[16];
            Object[] v542 = new Object[195];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v420 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v420 == 0) {
            // goto LABEL_413;
        }
        v420 = v420.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.vw == 0) {
            // goto LABEL_4;
        }
        v420 = odd.vw(v420);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fr.class == 0) {
            // goto LABEL_4;
        }
        if (fr.a == 0) {
            // goto LABEL_4;
        }
        fr.a = v420;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = fr.a ^ 0x3950AA01E3BB;
        v420 = (int)(((fr.a ^ 0x3950AA01E3BB) >> 32) >>> 32);
        v420 = 18;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v420 = new Object[(int)v420];
        if (v420 == 0) {
            // goto LABEL_4;
        }
        if (fr.j == 0) {
            // goto LABEL_4;
        }
        fr.j = v420;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v420 = 18;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v420 = new String[(int)v420];
        if (v420 == 0) {
            // goto LABEL_4;
        }
        if (fr.l == 0) {
            // goto LABEL_4;
        }
        fr.l = v420;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fr.a == 0) {
            // goto LABEL_4;
        }
        fr.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v420 = 2;
        if (AY.class == 0) {
            // goto LABEL_4;
        }
        v420 = new AY[(int)v420];
        if (v420 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v422.m256i_i64[0] = v26;
        v422.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v422.m256i_i64[0] == 0) {
            // goto LABEL_413;
        }
        super.<init>(v422.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fr.class == 0) {
            // goto LABEL_4;
        }
        if (fr.e == 0) {
            // goto LABEL_4;
        }
        fr.e = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v422.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(52309, v448))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v61 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v63 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v63[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v63[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v71 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v61.findStatic();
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
            v79 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v82 = env;
            NativeSupport.raw(a1, v79, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v79[1] = Long.TYPE;
            v79[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v93 = new Object[3];
            v93[0] = v61;
            v93[1] = "C";
            v93[2] = v91;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v448 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v448 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v448);
            v448 = sub_46EF4360ED20(a1, 52309, v99);
        }
        v32 = new Object[3];
        v32[0] = v420;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52311, v459))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v100 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v459 = v100.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v102 = NewGlobalRef(v459);
            v42 = sub_46EF4360ED20(a1, 52311, v102);
        }
        v420 = Cipher.getInstance(v42);
        v421 = (int)(((int)(v420 >>> 32)) >>> 32);
        v421 = 2;
        if (((int)(NativeSupport.raw(52312, v458))) != 0) {
        } else {
            __rdtsc();
            v103 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v458 = v103.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v105 = NewGlobalRef(v458);
            v47 = sub_46EF4360ED20(a1, 52312, v105);
        }
        v422.m256i_i64[0] = v47;
        v422.m256i_i64[0] = SecretKeyFactory.getInstance(v422);
        v422.m256i_i32[2] = 8;
        v51 = new byte[8];
        v422.m256i_i64[1] = v51;
        if (v51 != 0) {
            v422.m256i_i64[2] = v51;
            v422.m256i_i32[6] = 0;
            v53 = HIBYTE(fr.a);
            v423 = (int)(((int)(v53 >>> 32)) >>> 32);
            v432 = (byte)v53;
            v423 = (byte)v53;
            if ((v422.m256i_i32[6] >= v51.length) || (v422.m256i_i32[6] < 0)) {
                // goto LABEL_401;
            }
            NativeSupport.setByteArrayRegion(v51, v422.m256i_u32[6], 1, v423);
            do {
                v422.m256i_i64[2] = v422.m256i_i64[1];
                v422.m256i_i32[6] = 1;
                v423 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v422.m256i_i64[1] == 0) {
                    // goto LABEL_413;
                }
                v110 = v422.m256i_i64[1].length;
                if ((v422.m256i_i32[6] >= v110) || (v422.m256i_i32[6] < 0)) {
                    // goto LABEL_401;
                }
                NativeSupport.setByteArrayRegion(v422.m256i_i64[1], v422.m256i_u32[6], 1, v423);
                if (0 >= 0xFF) {
                    v528 = *v422.m256i_i8;
                    *v422.m256i_i8 = v528;
                } else {
                    v107 = 0 + 1;
                }
                v422.m256i_i32[4] = ++v57;
                v422.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v422.m256i_i64[2] = new DESKeySpec();
            if (v422.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v422.m256i_u64[2]) = *(v422.m256i_u64[1]);
            v422.m256i_i64[1] = v422.m256i_i64[3];
            v422.m256i_i64[2] = v422.m256i_i64[3];
            v422.m256i_i64[3] = v422.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v422.m256i_i64[2] == 0) {
                // goto LABEL_413;
            }
            super.<init>(v422.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v422.m256i_i64[0] == 0) {
                // goto LABEL_413;
            }
            v422.m256i_i64[0] = v422.m256i_i64[0].generateSecret(v422.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v117 = new IvParameterSpec();
            v422.m256i_i64[1] = v117;
            if (v117 == 0) {
                // goto LABEL_4;
            }
            v422.m256i_i64[2] = v117;
            v422.m256i_i32[6] = 8;
            v422.m256i_i64[3] = new byte[8];
            if (v422.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v422.m256i_i64[2] == 0) {
                // goto LABEL_413;
            }
            super.<init>(v422.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v420 == 0) {
                // goto LABEL_413;
            }
            v420.init(v421);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v420 = 19;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v124 = new String[(int)v420];
            if (v124 == 0) {
                // goto LABEL_4;
            }
            v420 = 0;
            if (((int)(NativeSupport.raw(52314, v457))) != 0) {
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
                v457 = v127.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v129 = NewGlobalRef(v457);
                v126 = sub_46EF4360ED20(a1, 52314, v129);
            }
            v420 = sub_46EF4360F510(a1, v126);
            // label LABEL_134:
            v426 = v107;
            v140 = (-1) + 1;
            v421 = (-1) + 1;
            v141 = (int)(((int)(v421 >>> 32)) >>> 32);
            v422.m256i_i32[2] = 40;
            v141 = (40 + (-1)) + 1;
            v422.m256i_i64[0] = v141;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v126 == 0) {
                // goto LABEL_413;
            }
            v420 = v126.substring(v421);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v428 = v426;
                v447 = 0;
                v430 = v420;
                v421 = -1;
                if (((int)(NativeSupport.raw(52368, v455))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v153 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v455 = v153.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v155 = NewGlobalRef(v455);
                    v152 = sub_46EF4360ED20(a1, 52368, v155);
                }
                v422.m256i_i64[0] = v152;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v420 == 0) {
                    // goto LABEL_413;
                }
                v421 = v420.getBytes(v422);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v422.m256i_i64[0] = v421;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v420 == 0) {
                    // goto LABEL_413;
                }
                v421 = v420.doFinal(v422);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (fr.class == 0) {
                    // goto LABEL_4;
                }
                if (fr.a == 0) {
                    // goto LABEL_4;
                }
                v421 = fr.a(v421);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v421 == 0) {
                    // goto LABEL_413;
                }
                v421 = v421.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v428) >= 0xFF) {
                    v164 = v421;
                } else {
                    v166 = v428 + 1;
                }
                v433 = v166;
                v422.m256i_i32[0] = v447;
                v422.m256i_i64[0] = v421;
                if (((int)v164) == 0) {
                    break;
                }
                if (v124 == 0) {
                    // goto LABEL_413;
                }
                v124[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v420 = v140 + 40;
                v169 = v140 + 40;
                v421 = __PAIR64__((int)(v420 >>> 32), v430);
                if ((v140 + 40) < ((int)v430)) {
                    v421 = v169;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v126 == 0) {
                        // goto LABEL_413;
                    }
                    v420 = v126.charAt(v421);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v188 = v447 + 1;
                    v133 = v433 + 1;
                    v136 = v447 + 1;
                    if (((int)v433) == 255) {
                    }
                    // goto LABEL_134;
                }
                if (((int)(NativeSupport.raw(52367, v456))) != 0) {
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
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v179 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v456 = v179.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v181 = NewGlobalRef(v456);
                    v170 = sub_46EF4360ED20(a1, 52367, v181);
                }
                v420 = sub_46EF4360F510(a1, v170);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_185:
                v426 = v433;
                v182 = (-1) + 1;
                v421 = v182;
                v183 = (int)(((int)(v421 >>> 32)) >>> 32);
                v422.m256i_i32[2] = 40;
                v183 = 40 + v182;
                v422.m256i_i64[0] = v183;
                if (v170 == 0) {
                    // goto LABEL_413;
                }
                v420 = v170.substring(v421);
                v137 = v447 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v426 == 0) {
                // goto LABEL_413;
            }
            v426[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v420 = v140 + 40;
            v171 = v140 + 40;
            v421 = __PAIR64__((int)(v420 >>> 32), v430);
            if ((v140 + 40) < ((int)v430)) {
                v421 = v171;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v420 == 0) {
                    // goto LABEL_413;
                }
                v420 = v420.charAt(v421);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v433) == 255) {
                } else {
                    v178 = v433 + 1;
                }
                // goto LABEL_185;
            }
            fr.b = v426;
            v195 = new ConcurrentHashMap();
            if (v195 != 0) {
                if (v195 == 0) {
                    // goto LABEL_413;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (fr.class == 0) {
                    // goto LABEL_4;
                }
                if (fr.c == 0) {
                    // goto LABEL_4;
                }
                fr.c = v195;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v202 = new HashMap();
                if (v202 == 0) {
                    // goto LABEL_4;
                }
                v422.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v202 == 0) {
                    // goto LABEL_413;
                }
                super.<init>(v422);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (fr.class == 0) {
                    // goto LABEL_4;
                }
                if (fr.h == 0) {
                    // goto LABEL_4;
                }
                fr.h = v202;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(52369, v454))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v208 = NativeSupport.newString(stack);
                    v454 = v208.intern();
                    v210 = NewGlobalRef(v454);
                    v207 = sub_46EF4360ED20(a1, 52369, v210);
                    // goto LABEL_221;
                    // goto LABEL_4;
                }
                // label LABEL_221:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v420 = Cipher.getInstance(v207);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v421 = (int)(((int)(v420 >>> 32)) >>> 32);
                v421 = 2;
                if (((int)(NativeSupport.raw(52370, v453))) == 0) {
                    __rdtsc();
                    v216 = NativeSupport.newString(&4522052);
                    v453 = v216.intern();
                    v218 = NewGlobalRef(v453);
                    v215 = sub_46EF4360ED20(a1, 52370, v218);
                    // goto LABEL_230;
                    // goto LABEL_4;
                }
                // label LABEL_230:
                v422.m256i_i64[0] = v215;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v422.m256i_i64[0] = SecretKeyFactory.getInstance(v422);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v422.m256i_i32[2] = 8;
                v222 = new byte[8];
                v422.m256i_i64[1] = v222;
                if (v222 == 0) {
                    // goto LABEL_4;
                }
                v422.m256i_i64[2] = v222;
                v422.m256i_i32[6] = 0;
                v423 = __PAIR64__((int)(v53 >>> 32), v432);
                if ((v422.m256i_i32[6] < v222.length) && (v422.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v222, v422.m256i_u32[6], 1, v423);
                    do {
                        v422.m256i_i64[2] = v422.m256i_i64[1];
                        v427 = 1;
                        v422.m256i_i32[6] = 1;
                        v234 = ((long)(v14 << 8)) >> 56;
                        v423 = (int)(((int)(v234 >>> 32)) >>> 32);
                        v423 = (byte)v234;
                        if (v422.m256i_i64[1] == 0) {
                            // goto LABEL_413;
                        }
                        v237 = v422.m256i_i64[1].length;
                        if ((v422.m256i_i32[6] >= v237) || (v422.m256i_i32[6] < 0)) {
                            // goto LABEL_401;
                        }
                        NativeSupport.setByteArrayRegion(v422.m256i_i64[1], v422.m256i_u32[6], 1, v423);
                        if (v433 >= 0xFF) {
                            v525 = *v422.m256i_i8;
                            *v422.m256i_i8 = v525;
                        } else {
                            v238 = v433 + 1;
                        }
                        v226 = v427 + 1;
                        v422.m256i_i32[4] = v427 + 1;
                        v422.m256i_i32[6] = 8;
                        v225 = 8 + 8;
                        v427 = v238;
                    } while (v225 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v422.m256i_i64[2] = new DESKeySpec();
                    if (v422.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v422.m256i_u64[2]) = *(v422.m256i_u64[1]);
                    v422.m256i_i64[1] = v422.m256i_i64[3];
                    v422.m256i_i64[2] = v422.m256i_i64[3];
                    v422.m256i_i64[3] = v422.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v422.m256i_i64[2] != 0) {
                        super.<init>(v422.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v422.m256i_i64[0] != 0) {
                            v422.m256i_i64[0] = v422.m256i_i64[0].generateSecret(v422.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v249 = new IvParameterSpec();
                            v422.m256i_i64[1] = v249;
                            if (v249 == 0) {
                                // goto LABEL_4;
                            }
                            v422.m256i_i64[2] = v249;
                            v422.m256i_i32[6] = 8;
                            v422.m256i_i64[3] = new byte[8];
                            if (v422.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v422.m256i_i64[2] != 0) {
                                super.<init>(v422.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v420 != 0) {
                                    v420.init(v421);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v420 = 10;
                                    v254 = new long[10];
                                    if (v254 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v420 = 0;
                                    if (((int)(NativeSupport.raw(52371, v452))) != 0) {
                                        // goto LABEL_271;
                                    }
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
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v257 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v452 = v257.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v259 = NewGlobalRef(v452);
                                    v256 = sub_46EF4360ED20(a1, 52371, v259);
                                    // label LABEL_271:
                                    v420 = sub_46EF4360F510(a1, v256);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v421 = 0;
                                    v422.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_274:
                                    v429 = v420;
                                    v427 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v256 != 0) {
                                        v420 = v256.substring(v421);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(52372, v451))) != 0) {
                                            // goto LABEL_282;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v274 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v451 = v274.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v276 = NewGlobalRef(v451);
                                        v273 = sub_46EF4360ED20(a1, 52372, v276);
                                        // label LABEL_282:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v420 != 0) {
                                            v420 = v420.getBytes(v273);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v421 = 0;
                                            v422.m256i_i64[0] = v420;
                                            v422.m256i_i32[2] = 0;
                                            if (v420 != 0) {
                                                if ((v422.m256i_i32[2] < v420.length) && (v422.m256i_i32[2] >= 0)) {
                                                    v280 = GetPrimitiveArrayCritical(v420, 0);
                                                    v422.m256i_i32[0] = *(v280 + v422.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v420, v280, 2);
                                                    v422.m256i_i64[0] = ((long)v422.m256i_u32[0]) << 56;
                                                    v422.m256i_i64[1] = v420;
                                                    v422.m256i_i32[4] = 1;
                                                    if ((v422.m256i_i32[4] < v420.length) && (v422.m256i_i32[4] >= 0)) {
                                                        v282 = GetPrimitiveArrayCritical(v420, 0);
                                                        v422.m256i_i32[2] = *(v282 + v422.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v420, v282, 2);
                                                        v422.m256i_i64[2] = 2;
                                                        v422.m256i_i64[0] = ((long)v422.m256i_u8[8]) << 48;
                                                        v422.m256i_i64[1] = v420;
                                                        if ((v422.m256i_i32[4] < v420.length) && (v422.m256i_i32[4] >= 0)) {
                                                            v284 = GetPrimitiveArrayCritical(v420, 0);
                                                            v422.m256i_i32[2] = *(v284 + v422.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v420, v284, 2);
                                                            v422.m256i_i64[2] = 3;
                                                            v422.m256i_i64[0] = ((long)v422.m256i_u8[8]) << 40;
                                                            v422.m256i_i64[1] = v420;
                                                            if ((v422.m256i_i32[4] < v420.length) && (v422.m256i_i32[4] >= 0)) {
                                                                v286 = GetPrimitiveArrayCritical(v420, 0);
                                                                v422.m256i_i32[2] = *(v286 + v422.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v420, v286, 2);
                                                                v422.m256i_i64[2] = 4;
                                                                v422.m256i_i64[0] = ((long)v422.m256i_u8[8]) << 32;
                                                                v422.m256i_i64[1] = v420;
                                                                if ((v422.m256i_i32[4] < v420.length) && (v422.m256i_i32[4] >= 0)) {
                                                                    v288 = GetPrimitiveArrayCritical(v420, 0);
                                                                    v422.m256i_i32[2] = *(v288 + v422.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v420, v288, 2);
                                                                    v422.m256i_i64[2] = 5;
                                                                    v422.m256i_i64[0] = (int)(v422.m256i_i32[2] << 24);
                                                                    v422.m256i_i64[1] = v420;
                                                                    if ((v422.m256i_i32[4] < v420.length) && (v422.m256i_i32[4] >= 0)) {
                                                                        v290 = GetPrimitiveArrayCritical(v420, 0);
                                                                        v422.m256i_i32[2] = *(v290 + v422.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v420, v290, 2);
                                                                        v422.m256i_i64[2] = 6;
                                                                        v422.m256i_i64[0] = v422.m256i_u8[8] << 16;
                                                                        v422.m256i_i64[1] = v420;
                                                                        if ((v422.m256i_i32[4] < v420.length) && (v422.m256i_i32[4] >= 0)) {
                                                                            v292 = GetPrimitiveArrayCritical(v420, 0);
                                                                            v422.m256i_i32[2] = *(v292 + v422.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v420, v292, 2);
                                                                            v422.m256i_i64[2] = 7;
                                                                            v422.m256i_i64[0] = (int)(v422.m256i_i16[4] << 8);
                                                                            v422.m256i_i64[1] = v420;
                                                                            if ((v422.m256i_i32[4] < v420.length) && (v422.m256i_i32[4] >= 0)) {
                                                                                v294 = GetPrimitiveArrayCritical(v420, 0);
                                                                                v422.m256i_i32[2] = *(v294 + v422.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v420, v294, 2);
                                                                                v422.m256i_i64[0] = v422.m256i_u8[8];
                                                                                v422.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v422.m256i_u64[1]) = *v422.m256i_i8;
                                                                                v422.m256i_i64[0] = v422.m256i_i64[2];
                                                                                v422.m256i_i32[2] = 8;
                                                                                v296 = new byte[8];
                                                                                v422.m256i_i64[1] = v296;
                                                                                if (v296 != 0) {
                                                                                    v446 = 0 + 1;
                                                                                    while (1) {
                                                                                        v432 = v427;
                                                                                        v429 = v429;
                                                                                        v422.m256i_i64[2] = v296;
                                                                                        v422.m256i_i32[6] = 0;
                                                                                        v423 = (int)(SHIBYTE(v422.m256i_i64[1]));
                                                                                        if (v422.m256i_i32[6] >= v296.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v296, v422.m256i_u32[6], 1, v423);
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v422.m256i_i32[6] = 1;
                                                                                        v423 = (int)(SBYTE6(v422.m256i_i64[1]));
                                                                                        v312 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v312) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v422.m256i_i64[1], v422.m256i_u32[6], 1, v423);
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v422.m256i_i32[6] = 2;
                                                                                        v423 = (int)(SBYTE5(v422.m256i_i64[1]));
                                                                                        v314 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v314) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v422.m256i_i64[1], v422.m256i_u32[6], 1, v423);
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v422.m256i_i32[6] = 3;
                                                                                        v316 = (int)(v422.m256i_i64[1] >>> 32);
                                                                                        v316 = SBYTE4(v422.m256i_i64[1]);
                                                                                        v317 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v317) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v422.m256i_i64[1], v422.m256i_u32[6], 1, v316);
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v422.m256i_i32[6] = 4;
                                                                                        v319 = v422.m256i_i64[1] >> 24;
                                                                                        v319 = SBYTE3(v422.m256i_i64[1]);
                                                                                        v320 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v320) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v422.m256i_i64[1], v422.m256i_u32[6], 1, v319);
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v422.m256i_i32[6] = 5;
                                                                                        v322 = v422.m256i_i64[1] >> 16;
                                                                                        v322 = SBYTE2(v422.m256i_i64[1]);
                                                                                        v323 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v323) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v422.m256i_i64[1], v422.m256i_u32[6], 1, v322);
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v422.m256i_i32[6] = 6;
                                                                                        v325 = v422.m256i_i64[1] >> 8;
                                                                                        v325 = SBYTE1(v422.m256i_i64[1]);
                                                                                        v326 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v326) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v422.m256i_i64[1], v422.m256i_u32[6], 1, v325);
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v422.m256i_i32[6] = 7;
                                                                                        v423 = (int)(((int)(v422.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v423 = (byte)v422.m256i_i64[1];
                                                                                        v328 = v422.m256i_i64[1].length;
                                                                                        if ((v422.m256i_i32[6] >= v328) || (v422.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v422.m256i_i64[1], v422.m256i_u32[6], 1, v423);
                                                                                        v422.m256i_i64[1] = v420;
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v422.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v422.m256i_i64[1] = v422.m256i_i64[1].doFinal(v422.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v422.m256i_i32[4] = 0;
                                                                                        if (v422.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v332 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[4] >= v332) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v422.m256i_i64[1], 0);
                                                                                        v422.m256i_i32[2] = *(v333 + v422.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v422.m256i_i64[1], v333, 2);
                                                                                        v422.m256i_i64[1] = ((long)v422.m256i_u32[2]) << 56;
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v422.m256i_i32[6] = 1;
                                                                                        v334 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v334) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v422.m256i_i64[1], 0);
                                                                                        v422.m256i_i32[4] = *(v335 + v422.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v422.m256i_i64[1], v335, 2);
                                                                                        v422.m256i_i64[3] = 2;
                                                                                        v422.m256i_i64[1] = ((long)v422.m256i_u8[16]) << 48;
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v336 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v336) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v422.m256i_i64[1], 0);
                                                                                        v422.m256i_i32[4] = *(v337 + v422.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v422.m256i_i64[1], v337, 2);
                                                                                        v422.m256i_i64[3] = 3;
                                                                                        v422.m256i_i64[1] = ((long)v422.m256i_u8[16]) << 40;
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v338 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v338) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v422.m256i_i64[1], 0);
                                                                                        v422.m256i_i32[4] = *(v339 + v422.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v422.m256i_i64[1], v339, 2);
                                                                                        v422.m256i_i64[3] = 4;
                                                                                        v422.m256i_i64[1] = ((long)v422.m256i_u8[16]) << 32;
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v340 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v340) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v341 = GetPrimitiveArrayCritical(v422.m256i_i64[1], 0);
                                                                                        v422.m256i_i32[4] = *(v341 + v422.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v422.m256i_i64[1], v341, 2);
                                                                                        v422.m256i_i64[3] = 5;
                                                                                        v422.m256i_i64[1] = (int)(v422.m256i_i32[4] << 24);
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v342 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v342) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v343 = GetPrimitiveArrayCritical(v422.m256i_i64[1], 0);
                                                                                        v422.m256i_i32[4] = *(v343 + v422.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v422.m256i_i64[1], v343, 2);
                                                                                        v422.m256i_i64[3] = 6;
                                                                                        v422.m256i_i64[1] = v422.m256i_u8[16] << 16;
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v344 = v422.m256i_i64[1].length;
                                                                                        if (v422.m256i_i32[6] >= v344) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v345 = GetPrimitiveArrayCritical(v422.m256i_i64[1], 0);
                                                                                        v422.m256i_i32[4] = *(v345 + v422.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v422.m256i_i64[1], v345, 2);
                                                                                        v422.m256i_i64[3] = 7;
                                                                                        v422.m256i_i64[1] = (int)(v422.m256i_i16[8] << 8);
                                                                                        v422.m256i_i64[2] = v422.m256i_i64[1];
                                                                                        v346 = v422.m256i_i64[1].length;
                                                                                        if ((v422.m256i_i32[6] >= v346) || (v422.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v347 = GetPrimitiveArrayCritical(v422.m256i_i64[1], 0);
                                                                                        v422.m256i_i32[4] = *(v347 + v422.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v422.m256i_i64[1], v347, 2);
                                                                                        v422.m256i_i64[3] = 255;
                                                                                        v422.m256i_i64[1] = v422.m256i_u8[16];
                                                                                        *(v422.m256i_u64[1]) = *v422.m256i_i8;
                                                                                        v422.m256i_i64[0] = v422.m256i_i64[2];
                                                                                        if (v427 >= 0xFF) {
                                                                                        } else {
                                                                                            v348 = v427 + 1;
                                                                                        }
                                                                                        if (v422.m256i_i32[2] != 0) {
                                                                                            if (v254 == 0) {
                                                                                                // goto LABEL_413;
                                                                                            }
                                                                                            if ((((int)v421) >= v254.length) || (((int)v421) < 0)) {
                                                                                                // goto LABEL_401;
                                                                                            }
                                                                                            SetLongArrayRegion(v254, (int)v421, 1, v422.m256i_i64[0]);
                                                                                            v420 = v432;
                                                                                            v421 = v429;
                                                                                            if (((int)v432) < ((int)v429)) {
                                                                                                if (v348 == 255) {
                                                                                                } else {
                                                                                                    v398 = v348 + 1;
                                                                                                }
                                                                                                v421 = v432;
                                                                                                v402 = v432 + 8;
                                                                                                v422.m256i_i32[0] = v432 + 8;
                                                                                                // goto LABEL_274;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(52373, v450))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v367 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v450 = v367.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v369 = NewGlobalRef(v450);
                                                                                                v360 = sub_46EF4360ED20(a1, 52373, v369);
                                                                                            }
                                                                                            v420 = sub_46EF4360F510(a1, v360);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v420 == 0) {
                                                                                                // goto LABEL_413;
                                                                                            }
                                                                                            if ((((int)v360) >= v420.length) || (((int)v360) < 0)) {
                                                                                                // goto LABEL_401;
                                                                                            }
                                                                                            SetLongArrayRegion(v254, (int)v360, 1, v422.m256i_i64[0]);
                                                                                            v420 = v432;
                                                                                            v421 = v429;
                                                                                            if (((int)v432) >= ((int)v429)) {
                                                                                                fr.f = v254;
                                                                                                v411 = new ConcurrentHashMap();
                                                                                                if (v411 != 0) {
                                                                                                    if (v411 == 0) {
                                                                                                        // goto LABEL_413;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    fr.g = v411;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v348 == 255) {
                                                                                                // goto LABEL_365;
                                                                                            }
                                                                                            ++v348;
                                                                                        }
                                                                                        // label LABEL_365:
                                                                                        v430 = 0;
                                                                                        v429 = v429;
                                                                                        v421 = v432;
                                                                                        v433 = v432 + 8;
                                                                                        v422.m256i_i32[0] = v432 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v256 == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v420 = v256.substring(v421);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(52374, v449))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v372 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v449 = v372.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v374 = NewGlobalRef(v449);
                                                                                            v371 = sub_46EF4360ED20(a1, 52374, v374);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v420 == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v420 = v420.getBytes(v371);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v421 = v446;
                                                                                        v422.m256i_i64[0] = v420;
                                                                                        v422.m256i_i32[2] = 0;
                                                                                        if (v420 == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        if (v422.m256i_i32[2] >= v420.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v377 = GetPrimitiveArrayCritical(v420, 0);
                                                                                        v422.m256i_i32[0] = *(v377 + v422.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v420, v377, 2);
                                                                                        v422.m256i_i64[0] = ((long)v422.m256i_u32[0]) << 56;
                                                                                        v422.m256i_i64[1] = v420;
                                                                                        v422.m256i_i32[4] = 1;
                                                                                        if (v422.m256i_i32[4] >= v420.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v379 = GetPrimitiveArrayCritical(v420, 0);
                                                                                        v422.m256i_i32[2] = *(v379 + v422.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v420, v379, 2);
                                                                                        v422.m256i_i64[2] = 2;
                                                                                        v422.m256i_i64[0] = ((long)v422.m256i_u8[8]) << 48;
                                                                                        v422.m256i_i64[1] = v420;
                                                                                        if (v422.m256i_i32[4] >= v420.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v381 = GetPrimitiveArrayCritical(v420, 0);
                                                                                        v422.m256i_i32[2] = *(v381 + v422.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v420, v381, 2);
                                                                                        v422.m256i_i64[2] = 3;
                                                                                        v422.m256i_i64[0] = ((long)v422.m256i_u8[8]) << 40;
                                                                                        v422.m256i_i64[1] = v420;
                                                                                        if (v422.m256i_i32[4] >= v420.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v383 = GetPrimitiveArrayCritical(v420, 0);
                                                                                        v422.m256i_i32[2] = *(v383 + v422.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v420, v383, 2);
                                                                                        v422.m256i_i64[2] = 4;
                                                                                        v422.m256i_i64[0] = ((long)v422.m256i_u8[8]) << 32;
                                                                                        v422.m256i_i64[1] = v420;
                                                                                        if (v422.m256i_i32[4] >= v420.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v385 = GetPrimitiveArrayCritical(v420, 0);
                                                                                        v422.m256i_i32[2] = *(v385 + v422.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v420, v385, 2);
                                                                                        v422.m256i_i64[2] = 5;
                                                                                        v422.m256i_i64[0] = (int)(v422.m256i_i32[2] << 24);
                                                                                        v422.m256i_i64[1] = v420;
                                                                                        if (v422.m256i_i32[4] >= v420.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v387 = GetPrimitiveArrayCritical(v420, 0);
                                                                                        v422.m256i_i32[2] = *(v387 + v422.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v420, v387, 2);
                                                                                        v422.m256i_i64[2] = 6;
                                                                                        v422.m256i_i64[0] = v422.m256i_u8[8] << 16;
                                                                                        v422.m256i_i64[1] = v420;
                                                                                        if (v422.m256i_i32[4] >= v420.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v422.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v389 = GetPrimitiveArrayCritical(v420, 0);
                                                                                        v422.m256i_i32[2] = *(v389 + v422.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v420, v389, 2);
                                                                                        v422.m256i_i64[2] = 7;
                                                                                        v422.m256i_i64[0] = (int)(v422.m256i_i16[4] << 8);
                                                                                        v422.m256i_i64[1] = v420;
                                                                                        if ((v422.m256i_i32[4] >= v420.length) || (v422.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v391 = GetPrimitiveArrayCritical(v420, 0);
                                                                                        v422.m256i_i32[2] = *(v391 + v422.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v420, v391, 2);
                                                                                        *v422.m256i_i8 = v422.m256i_u8[8] | ((int)v422.m256i_u64[0]);
                                                                                        *(v422.m256i_u64[1]) = *v422.m256i_i8;
                                                                                        v422.m256i_i64[0] = v422.m256i_i64[2];
                                                                                        v422.m256i_i32[2] = 8;
                                                                                        v422.m256i_i64[1] = new byte[8];
                                                                                        v446 = v446 + 1;
                                                                                        if (v422.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_401;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_413:
                    // label LABEL_414:
                    // goto LABEL_4;
                }
                // label LABEL_401:
                // goto LABEL_414;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
