package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/kQ
public class kQ {

    private static long Z; // J
    private static int Y; // I
    private static int B; // I
    private static int b; // I
    private static double C; // D
    private static int h; // I
    private static int N; // I
    private static int c; // I
    private static int T; // I
    private static int s; // I
    private static int r; // I
    private static double W; // D
    private wH S; // La/wH;
    private iM v; // La/iM;
    private p6 w; // La/p6;
    private C0U A; // La/C0U;
    private jn L; // La/jn;
    private MK P; // La/MK;
    private boolean l; // Z
    private boolean f; // Z
    private bx M; // La/bx;
    private static double K; // D
    private Em q; // La/Em;
    private NX y; // La/NX;
    private int G; // I
    private double H; // D
    private int m; // I
    private wX p; // La/wX;
    private int o; // I
    private int X; // I
    private static int u; // I
    private static long a; // J
    private static long[] d; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long[] i; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map k; // Ljava/util/Map;
    private static Object[] n; // [Ljava/lang/Object;
    private static String[] t; // [Ljava/lang/String;

    public kQ(wH arg0, iM arg1, p6 arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bb15260  ((La/C0U;La/jn;)V)
    // lift confidence: low
    public void c(C0U arg0, jn arg1) {
            long v11;
            long v20;
            long v33;

        v11 = kQ.a ^ 0x177D736121C4;
        v33 = Objects.requireNonNull(arg0);
        v33 = Objects.requireNonNull(arg1);
        v20 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.o(v11);
            self.A = arg0;
            self.L = arg1;
            self.M = bx.H;
        }
    }

    // native EA: 0x46ef3bb15ab0  (()V)
    // lift confidence: low
    public void L() {
            long v12;

        v12 = Long.valueOf(kQ.a ^ 0x177D736121C4);
        // [invalid target] kQ.a ^ 0x177D736121C4[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.o(kQ.a ^ 0x177D736121C4);
        }
    }

    // native EA: 0x46ef3bb15d70  (()Z)
    // lift confidence: low
    public boolean y() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v24;
            long v26;
            long v33;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v60;
            long v61;
            long v63;
            long v66;
            long v68;
            long v70;
            long v77;
            long v82;
            long v85;
            long v93;
            long v95;
            long v101;
            long v105;
            long v107;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v125;
            long v126;
            byte v130;
            long v132;
            long v134;
            long v137;
            long v141;
            long v143;
            long v148;
            long v149;
            long v154;
            long v156;
            long v160;
            long v161;
            long v175;
            long v176;
            long v215;
            long v217;
            long v223;
            long v227;
            long v233;

        if (((int)(NativeSupport.raw(31958, v233))) == 0) {
            v24 = Object.lookup();
            return false;
            v26 = new Class[3];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = MethodType.class;
            v33 = MethodType.methodType();
            v24.findStatic();
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v24;
            v52[1] = "i";
            v52[2] = v50;
            v233 = InternalUtil.invokeMethodHandle();
            v233 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 31958, v58);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 != 0) {
            // goto LABEL_18;
        }
        // goto LABEL_51;
        v60 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_94;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_51:
        v60 = env;
        v61 = NativeSupport.raw(a1, self, self.A);
        if (v61 != 0) {
            return false;
        }
        // label LABEL_18:
        // goto LABEL_19;
        v22 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_59;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        v22 = env;
        NativeSupport.raw(a1, self, self.f);
        return false;
        // goto LABEL_58;
        // label LABEL_59:
        v63 = NativeSupport.raw(a1);
        // label LABEL_60:
        v66 = env;
        if ((NativeSupport.raw(a1, v63, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(31961, v233))) != 0) {
                // goto LABEL_140;
            }
            v68 = Object.lookup();
            return false;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            return false;
            v68.findStatic();
            return false;
            v82 = new Class[3];
            v85 = env;
            NativeSupport.raw(a1, v82, 0, Object.class);
            v82[1] = Long.TYPE;
            v82[2] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v68;
            v95[1] = "i";
            v95[2] = v93;
            v233 = InternalUtil.invokeMethodHandle();
            v233 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v233);
            // goto LABEL_182;
        }
        // goto LABEL_152;
        // label LABEL_151:
        NativeSupport.raw(a1);
        // goto LABEL_152;
        // label LABEL_58:
        v63 = NativeSupport.exceptionOccurred();
        // goto LABEL_60;
        // goto LABEL_93;
        // label LABEL_94:
        v105 = NativeSupport.raw(a1);
        // label LABEL_95:
        v107 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
            v126 = env;
            // label LABEL_111:
            v130 = NativeSupport.raw(a1, v105, Pl.class);
            // goto LABEL_138;
        }
        if (((int)(NativeSupport.raw(31959, v233))) != 0) {
            // goto LABEL_98;
        }
        if (Object.class == 0) {
            // goto LABEL_115;
        }
        if (lookup == 0) {
            // goto LABEL_115;
        }
        v132 = Object.lookup();
        // goto LABEL_115;
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v134 = NativeSupport.raw(a1, 3, Class.class, 0);
        v110 = env;
        // label LABEL_135:
        v125 = NativeSupport.raw(a1);
        // goto LABEL_136;
        NativeSupport.raw(a1, v134, 2, v137);
        if (methodType == 0) {
            // goto LABEL_115;
        }
        v141 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        // goto LABEL_115;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_115;
        }
        v143 = env;
        if (self.findStatic == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        v227 = NativeSupport.raw(a1, "c");
        v132.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (Pl.class == 0) {
            v175 = NativeSupport.exceptionOccurred();
            // label LABEL_150:
            v176 = env;
            // label LABEL_153:
            NativeSupport.raw(a1, v175);
            return false;
        }
        v148 = env;
        v149 = NativeSupport.raw(a1, 3, Class.class, 0, v227, v141);
        v148 = env;
        NativeSupport.raw(a1, v149, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_134;
        }
        v154 = env;
        if (Long.TYPE == 0) {
            v161 = NativeSupport.raw(a1);
            // goto LABEL_202;
        }
        v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v149[1] = v156;
        v149[2] = Long.TYPE;
        // label LABEL_134:
        // label LABEL_202:
        v126 = env;
        // goto LABEL_111;
        v148 = env;
        v217 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
        v217[0] = v132;
        v217[1] = "i";
        v217[2] = v160;
        v233 = InternalUtil.invokeMethodHandle();
        v233 = InternalUtil.spreadOf();
        v223 = NewGlobalRef(v233);
        v233 = sub_46EF4360ED20(a1, 31959, v223);
        // label LABEL_98:
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Object.class, 0);
        v111[0] = v161;
        v117 = Long.valueOf();
        v111[1] = v117;
        v118 = Long.valueOf();
        v111[2] = v118;
        v122 = InternalUtil.invokeSpread();
        v124 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v122 != 0) {
                Throw(v122);
            } else {
                v215 = env;
                if (NullPointerException.class == 0) {
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_136;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_115:
        v125 = NativeSupport.exceptionOccurred();
        // goto LABEL_136;
        // goto LABEL_135;
        // goto LABEL_134;
        v161 = NativeSupport.raw(a1);
        // goto LABEL_202;
        // label LABEL_93:
        v105 = NativeSupport.exceptionOccurred();
        // goto LABEL_95;
    }

    // native EA: 0x46ef3bb18360  (()La/bx;)
    // lift confidence: high
    public bx W() {
            return self.M;
    }

    // native EA: 0x46ef3bb18460  (()La/C0U;)
    // lift confidence: high
    public C0U Y() {
            return self.A;
    }

    // native EA: 0x46ef3bb18560  (()La/MK;)
    // lift confidence: high
    public MK h() {
            return self.P;
    }

    // native EA: 0x46ef3bb18660  ((La/wd;)La/va;)
    // lift confidence: low
    public va d(wd arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x7, CallStaticObjectMethodA x15, CallVoidMethodA x6, ExceptionCheck x628, ExceptionClear x251, ExceptionOccurred x366, GetBooleanField x4, GetIntField x1, GetObjectField x8, GetStaticLongField x1, GetStaticObjectField x128, IsInstanceOf x253, NewGlobalRef x52, NewObjectArray x222, NewStringUTF x104, PopLocalFrame x2, SetIntField x2, SetObjectArrayElement x6
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3bb40610  (([Ljava/lang/Object;)La/va;)
    // lift confidence: medium
    private va A(Object[] arg0) {
            long v12;
            long v18;

        self.M = bx.Z;
        v12 = va.U();
        if (v12 == 0) {
            // label LABEL_22:
            return null;
        }
        v18 = v12.s(1);
        if (v18 != 0) {
            v18 = v18.C();
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3bb40970  (([Ljava/lang/Object;)La/va;)
    // lift confidence: low
    private va w(Object[] arg0) {
            byte v8;
            long v15;
            long v19;
            long v20;
            long v26;
            long v27;
            long v31;
            boolean v33;
            long v43;
            long v44;
            long v46;
            long v48;
            long v55;
            long v57;
            long v64;
            long v70;
            long v74;
            long v76;
            long v77;
            long v82;
            long v85;
            long v87;
            long v92;
            long v93;
            long v97;
            long v98;
            long v102;
            long v104;
            long v111;
            long v116;
            long v125;
            long v127;
            long v133;
            long v135;
            long v139;
            long v143;
            long v147;
            long v158;
            long v160;
            long v167;
            long v176;
            long v183;
            long v185;
            long v191;
            long v199;
            long v200;
            long v201;
            long v202;
            long v205;

        v202 = 0;
        if (arg0 == 0) {
            // goto LABEL_89;
        }
        if (arg0.length <= 0) {
            // goto LABEL_90;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_90;
        }
        if (arg0[0] == 0) {
            // label LABEL_89:
            // label LABEL_90:
            return null;
        }
        v201 = arg0[0].longValue();
        v201 = (int)(((int)(v201 >>> 32)) >>> 32);
        v15 = kQ.a ^ v201;
        v201 = 1;
        if ((((int)v201) >= arg0.length) || (((int)v201) < 0)) {
            // goto LABEL_41;
        }
        v200 = arg0[v201];
        if (wd.class == 0) {
            // label LABEL_43:
            v44 = NativeSupport.exceptionOccurred();
            // goto LABEL_75;
        }
        if ((v200 instanceof wd) == 0) {
            // goto LABEL_41;
        }
        if (((int)(NativeSupport.raw(31962, v199))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_43;
            }
            if (lookup == 0) {
                // goto LABEL_43;
            }
            v46 = Object.lookup();
            // goto LABEL_43;
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_124;
            }
            v48 = NativeSupport.raw(a1, 3, Class.class, 0);
            v19 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_124;
            }
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v19 = env;
            if (String.class == 0) {
                // goto LABEL_124;
            }
            NativeSupport.raw(a1, v48, 1, String.class);
            v19 = env;
            if (MethodType.class == 0) {
                // goto LABEL_124;
            }
            NativeSupport.raw(a1, v48, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_43;
            }
            v55 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            // goto LABEL_43;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_43;
            }
            v57 = env;
            if (self.findStatic == 0) {
                v44 = NativeSupport.raw(a1);
                // label LABEL_75:
                v85 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v44, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(31963, v199))) == 0) {
                            v102 = Object.lookup();
                            return null;
                            v104 = new Class[3];
                            v104[0] = MethodHandles.Lookup.class;
                            v104[1] = String.class;
                            v104[2] = MethodType.class;
                            v111 = MethodType.methodType();
                            return null;
                            v102.findStatic();
                            return null;
                            v116 = new Class[3];
                            v116[0] = Object.class;
                            v116[1] = Long.TYPE;
                            v116[2] = Long.TYPE;
                            v125 = MethodType.methodType();
                            v127 = new Object[3];
                            v127[0] = v102;
                            v127[1] = "i";
                            v127[2] = v125;
                            v199 = InternalUtil.invokeMethodHandle();
                            v199 = InternalUtil.spreadOf();
                            v133 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(a1, 31963, v133);
                        }
                        v87 = new Object[3];
                        v87[0] = v44;
                        v92 = Long.valueOf();
                        v87[1] = v92;
                        v93 = Long.valueOf();
                        v87[2] = v93;
                        v97 = InternalUtil.invokeSpread();
                        if (v97 != 0) {
                            v98 = env;
                            // label LABEL_95:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // goto LABEL_89;
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v98 = env;
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, "c");
            v46.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            if (Boolean.class == 0) {
                // goto LABEL_43;
            }
            v43 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_74;
            }
            v205 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_124;
            }
            v64 = NativeSupport.raw(a1, 3, Class.class, 0);
            v19 = env;
            if (Object.class == 0) {
                // goto LABEL_124;
            }
            NativeSupport.raw(a1, v64, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_43;
            }
            v43 = env;
            if (Long.TYPE == 0) {
                // label LABEL_74:
                v44 = NativeSupport.raw(a1);
                // goto LABEL_75;
            }
            v70 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v64[1] = v70;
            v64[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_43;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            v19 = env;
            if (Object.class == 0) {
                // goto LABEL_124;
            }
            v76 = NativeSupport.raw(a1, 3, Object.class, 0, v64, v55);
            v76[0] = v46;
            v77 = &aBxes[1];
            v76[1] = v77;
            v76[2] = v74;
            if (InternalUtil.class == 0) {
                // goto LABEL_43;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_43;
            }
            v199 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_43;
            }
            v199 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            v82 = NewGlobalRef(v199);
            v199 = sub_46EF4360ED20(a1, 31962, v82);
        }
        v19 = env;
        if (Object.class == 0) {
            // label LABEL_124:
            v44 = NativeSupport.raw(a1);
            // goto LABEL_75;
        }
        v20 = NativeSupport.raw(a1, 3, Object.class, 0);
        v20[0] = v97;
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_43;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v27 = Long.valueOf();
        v20[2] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_43;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_43;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_43;
        }
        v31 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (Boolean.class == 0) {
            // goto LABEL_43;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_43;
        }
        v200 = (int)(v31.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v33 = ((int)v200) == 0;
        if (!v33) {
            v201 = 0;
            if (Object.class == 0) {
                // goto LABEL_43;
            }
            v201 = new Object[(int)v201];
            if (v201 == 0) {
                // goto LABEL_43;
            }
            if (kQ.class == 0) {
                // goto LABEL_43;
            }
            if (self.A == 0) {
                // goto LABEL_43;
            }
            v200 = self.A(v201);
            return null;
            // goto LABEL_43;
            // label LABEL_41:
            v43 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_43;
            // goto LABEL_74;
        }
        v201 = 2440;
        v202 = v15 ^ 0x77C3DCE620753E5B;
        if (((int)(NativeSupport.raw(31964, v199))) == 0) {
            v158 = Object.lookup();
            return null;
            v160 = new Class[3];
            v160[0] = MethodHandles.Lookup.class;
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v167 = MethodType.methodType();
            return null;
            v158.findStatic();
            v176 = new Class[2];
            v176[0] = Integer.TYPE;
            v176[1] = Long.TYPE;
            v183 = MethodType.methodType();
            v185 = new Object[3];
            v185[0] = v158;
            v185[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v185[2] = v183;
            v199 = InternalUtil.invokeMethodHandle();
            v199 = InternalUtil.spreadOf();
            v191 = NewGlobalRef(v199);
            v199 = sub_46EF4360ED20(a1, 31964, v191);
        }
        v135 = new Object[2];
        v139 = Integer.valueOf();
        v135[0] = v139;
        v143 = Long.valueOf();
        v135[1] = v143;
        v147 = InternalUtil.invokeSpread();
        v201 = v147.intValue();
        v200.f = (int)v201;
        self.M = bx.V;
        v200 = va.l();
    }

    // native EA: 0x46ef3bb42d00  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean M(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            int v30;
            long v35;
            long v36;
            long v41;
            long v43;
            long v46;
            long v51;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            byte v93;
            long v95;
            long v97;
            long v103;
            long v107;
            long v113;
            long v118;
            long v122;
            long v124;
            long v125;
            long v130;
            long v133;
            long v135;
            long v136;
            long v142;
            long v143;
            long v147;
            long v149;
            long v150;
            long v152;
            long v153;
            byte v155;
            long v157;
            long v160;
            long v164;
            long v166;
            long v171;
            long v172;
            long v173;
            long v177;
            long v179;
            long v183;
            long v184;
            long v187;
            long v190;
            long v196;
            long v197;
            long v201;
            long v202;
            long v206;
            long v208;
            long v215;
            long v220;
            long v223;
            long v231;
            long v233;
            long v239;
            long v240;
            long v243;
            long v245;
            long v246;
            long v250;
            long v251;
            long v254;
            long v255;
            long v261;
            long v263;
            long v264;
            long v266;
            long v269;
            long v270;
            long v273;
            long v277;
            long v279;
            long v285;
            long v288;
            long v293;
            long v294;
            long v296;
            long v298;
            long v304;
            long v308;
            long v309;
            long v315;
            long v316;
            long v320;
            long v322;
            long v323;
            long v325;
            long v326;
            byte v329;
            long v333;
            long v337;
            long v340;
            long v343;
            long v347;
            long v349;
            long v355;
            long v356;
            long v361;
            long v363;
            long v366;
            long v368;
            long v374;
            long v377;
            long v383;
            long v384;
            long v390;
            long v392;
            long v399;
            long v405;
            long v414;
            long v416;
            long v422;
            long v424;
            long v426;
            long v429;
            long v433;
            long v439;
            long v440;
            long v441;

        if (arg0 == 0) {
            // goto LABEL_342;
        }
        if (arg0.length <= 0) {
            // goto LABEL_343;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_343;
        }
        if (arg0[0] == 0) {
            // label LABEL_342:
            // label LABEL_343:
            return false;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(31965, v439))) == 0) {
            v41 = Object.lookup();
            return false;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v51 = MethodType.methodType();
            v41.findStatic();
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v41;
            v69[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v69[2] = v67;
            v439 = InternalUtil.invokeMethodHandle();
            v439 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v439);
            v439 = sub_46EF4360ED20(a1, 31965, v75);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ kQ.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.intValue();
        if (arg0.length <= 1) {
            // goto LABEL_26;
        }
        v35 = env;
        if (wd.class == 0) {
            // goto LABEL_106;
        }
        if ((NativeSupport.raw(a1, arg0[1], wd.class)) == 0) {
            // label LABEL_26:
            v35 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_28:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_107;
            // goto LABEL_106;
        }
        if (((int)(NativeSupport.raw(31966, v439))) != 0) {
            // goto LABEL_61;
        }
        if (Object.class == 0) {
            // goto LABEL_28;
        }
        if (lookup == 0) {
            // goto LABEL_28;
        }
        v95 = Object.lookup();
        // goto LABEL_28;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_129;
        }
        v97 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_129;
        }
        NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
        v79 = env;
        if (String.class == 0) {
            // goto LABEL_129;
        }
        NativeSupport.raw(a1, v97, 1, String.class);
        v79 = env;
        if (MethodType.class == 0) {
            // goto LABEL_129;
        }
        NativeSupport.raw(a1, v97, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_28;
        }
        v103 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (kQ.class == 0) {
            // goto LABEL_28;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_28;
        }
        v107 = env;
        if (self.findStatic == 0) {
            v36 = NativeSupport.raw(a1);
            // label LABEL_107:
            v133 = env;
            if (Pl.class == 0) {
                // goto LABEL_346;
            }
            if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                // goto LABEL_347;
            }
            if (((int)(NativeSupport.raw(31967, v439))) != 0) {
                // label LABEL_110:
                v135 = env;
                v136 = NativeSupport.raw(a1, 3, Object.class, 0);
                v136[0] = v36;
                v142 = Long.valueOf();
                v136[1] = v142;
                v143 = Long.valueOf();
                v136[2] = v143;
                v147 = InternalUtil.invokeSpread();
                v149 = env;
                if (NativeSupport.hasException()) {
                    v150 = NativeSupport.raw(a1);
                    // goto LABEL_158;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v147 != 0) {
                        Throw(v147);
                    } else {
                        v187 = env;
                        if (NullPointerException.class == 0) {
                            v150 = NativeSupport.raw(a1);
                            // label LABEL_158:
                            v133 = env;
                            if ((NativeSupport.raw(a1, v150, Pl.class)) != 0) {
                                // goto LABEL_160;
                            }
                            // label LABEL_347:
                            v202 = env;
                            // goto LABEL_348;
                            // label LABEL_346:
                            NativeSupport.raw(a1);
                            // goto LABEL_347;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_157:
                v150 = NativeSupport.exceptionOccurred();
                // goto LABEL_158;
                // goto LABEL_150;
            }
            if (Object.class == 0) {
                // goto LABEL_157;
            }
            if (lookup == 0) {
                // goto LABEL_157;
            }
            v152 = Object.lookup();
            // goto LABEL_157;
            v135 = env;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v157 = NativeSupport.raw(a1, 3, Class.class, 0);
            v135 = env;
            // label LABEL_150:
            v150 = NativeSupport.raw(a1);
            // goto LABEL_158;
            NativeSupport.raw(a1, v157, 2, v160);
            if (methodType == 0) {
                // goto LABEL_157;
            }
            v164 = Object.methodType();
            // goto LABEL_157;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_157;
            }
            v166 = env;
            if (self.findStatic == 0) {
                v150 = NativeSupport.raw(a1);
                // goto LABEL_158;
            }
            v429 = NativeSupport.raw(a1, "c");
            v152.findStatic();
            v171 = env;
            NativeSupport.raw(a1, v172, 0, v173);
            if (Long.class != 0) {
                v177 = env;
                v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v172[1] = v179;
                v172[2] = Long.TYPE;
                v183 = Object.methodType();
                v254 = env;
                if (Object.class == 0) {
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_149;
                }
                v255 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
                v255[0] = v152;
                v255[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v255[2] = v183;
                v439 = InternalUtil.invokeMethodHandle();
                v439 = InternalUtil.spreadOf();
                v261 = NewGlobalRef(v439);
                v439 = sub_46EF4360ED20(a1, 31967, v261);
                // goto LABEL_110;
                v184 = NativeSupport.exceptionOccurred();
                // label LABEL_149:
                v155 = v184 instanceof Pl;
                // goto LABEL_127;
                v240 = NativeSupport.raw(a1);
            } else {
                v240 = NativeSupport.exceptionOccurred();
            }
            if ((v240 instanceof Pl) != 0) {
                // goto LABEL_160;
            }
            // goto LABEL_347;
            // label LABEL_326:
            v201 = NativeSupport.exceptionOccurred();
            // goto LABEL_171;
            // goto LABEL_124;
        }
        NativeSupport.raw(a1, "c");
        v95.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Boolean.class == 0) {
            // goto LABEL_28;
        }
        v35 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_106:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v441 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_129;
        }
        v113 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        if (Object.class == 0) {
            // goto LABEL_129;
        }
        NativeSupport.raw(a1, v113, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        v35 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_106;
        }
        v118 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v113[1] = v118;
        v113[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_28;
        }
        v122 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v79 = env;
        if (Object.class == 0) {
            // goto LABEL_129;
        }
        v124 = NativeSupport.raw(a1, 3, Object.class, 0, v113, v103);
        v124[0] = v95;
        v125 = &aBxes[1];
        v124[1] = v125;
        v124[2] = v122;
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_28;
        }
        v439 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_28;
        }
        v439 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v130 = NewGlobalRef(v439);
        v439 = sub_46EF4360ED20(a1, 31966, v130);
        // label LABEL_61:
        v79 = env;
        if (Object.class == 0) {
            // label LABEL_129:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v80 = NativeSupport.raw(a1, 3, Object.class, 0);
        v80[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_28;
        }
        v86 = Long.valueOf();
        v80[1] = v86;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v87 = Long.valueOf();
        v80[2] = v87;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_28;
        }
        v91 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Boolean.class == 0) {
            // goto LABEL_28;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_28;
        }
        v93 = v91.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if ((v30 != 0) || (v93 == 0)) {
            return false;
        }
        if (self == 0) {
            v243 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
        }
        if (kQ.class == 0) {
            // goto LABEL_124;
        }
        v243 = env;
        if (self.X == 0) {
            // label LABEL_223:
            v153 = NativeSupport.raw(a1);
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, self, self.X);
        if (v23 <= 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(31969, v439))) != 0) {
            // goto LABEL_212;
        }
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        if (lookup == 0) {
            // goto LABEL_236;
        }
        v263 = Object.lookup();
        // goto LABEL_236;
        v269 = env;
        if (Class.class == 0) {
            // goto LABEL_288;
        }
        v270 = NativeSupport.raw(a1, 3, Class.class, 0);
        v269 = env;
        // label LABEL_288:
        v264 = NativeSupport.raw(a1);
        // goto LABEL_237;
        NativeSupport.raw(a1, v270, 2, v273);
        v277 = Object.methodType();
        v279 = env;
        if (self.findStatic == 0) {
            v264 = NativeSupport.raw(a1);
            // goto LABEL_237;
        }
        NativeSupport.raw(a1, "a");
        v440 = v263.findStatic();
        v285 = env;
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v269 = env;
        v288 = NativeSupport.raw(a1, 2, Class.class, 0);
        v288[0] = Integer.TYPE;
        v293 = env;
        if (Long.TYPE == 0) {
            v251 = NativeSupport.raw(a1);
            // label LABEL_267:
            v266 = env;
            if ((NativeSupport.raw(a1, v251, Pl.class)) == 0) {
                v326 = env;
                // label LABEL_287:
                v329 = NativeSupport.raw(a1, v251, Pl.class);
                // label LABEL_330:
                if (v329 == 0) {
                    // goto LABEL_347;
                }
                // goto LABEL_331;
            }
            // label LABEL_269:
            if (((int)(NativeSupport.raw(31970, v439))) != 0) {
                // goto LABEL_270;
            }
            if (Object.class == 0) {
                // goto LABEL_285;
            }
            if (lookup == 0) {
                // goto LABEL_285;
            }
            v325 = Object.lookup();
            // goto LABEL_285;
            v308 = env;
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v340 = NativeSupport.raw(a1, 3, Class.class, 0);
            v308 = env;
            // label LABEL_327:
            v323 = NativeSupport.raw(a1);
            // goto LABEL_328;
            NativeSupport.raw(a1, v340, 2, v343);
            if (methodType == 0) {
                // goto LABEL_285;
            }
            v347 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            // goto LABEL_285;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_285;
            }
            v349 = env;
            if (self.findStatic == 0) {
                v323 = NativeSupport.raw(a1);
                // goto LABEL_328;
            }
            v433 = NativeSupport.raw(a1, "c");
            v440 = v325.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (Pl.class == 0) {
                // goto LABEL_326;
            }
            v355 = env;
            v356 = NativeSupport.raw(a1, 3, Class.class, 0, v433, v347);
            v355 = env;
            NativeSupport.raw(a1, v356, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            v361 = env;
            if (Long.TYPE == 0) {
                v374 = NativeSupport.raw(a1);
                // goto LABEL_386;
            }
            v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v356[1] = v363;
            v356[2] = Long.TYPE;
            // label LABEL_325:
            // label LABEL_386:
            v326 = env;
            // goto LABEL_287;
            v355 = env;
            v368 = NativeSupport.raw(a1, 3, Object.class, 0, v356);
            v368[0] = v325;
            v368[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v368[2] = v366;
            v439 = InternalUtil.invokeMethodHandle();
            v439 = InternalUtil.spreadOf();
            v424 = NewGlobalRef(v439);
            v439 = sub_46EF4360ED20(a1, 31970, v424);
            // label LABEL_270:
            v308 = env;
            v309 = NativeSupport.raw(a1, 3, Object.class, 0);
            v309[0] = v374;
            v315 = Long.valueOf();
            v309[1] = v315;
            v316 = Long.valueOf();
            v309[2] = v316;
            v320 = InternalUtil.invokeSpread();
            v322 = env;
            if (NativeSupport.hasException()) {
                v323 = NativeSupport.raw(a1);
                // label LABEL_328:
                v133 = env;
                if (Pl.class == 0) {
                    // goto LABEL_346;
                }
                v329 = NativeSupport.raw(a1, v323, Pl.class);
                // goto LABEL_330;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v320 != 0) {
                    Throw(v320);
                } else {
                    v426 = env;
                    if (NullPointerException.class == 0) {
                        v323 = NativeSupport.raw(a1);
                        // goto LABEL_328;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_285:
            v323 = NativeSupport.exceptionOccurred();
            // goto LABEL_328;
            // goto LABEL_327;
            // goto LABEL_325;
            v374 = NativeSupport.raw(a1);
            // goto LABEL_386;
            // goto LABEL_281;
        }
        v294 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v288[1] = v294;
        if (MethodType.class == 0) {
            // goto LABEL_217;
        }
        v296 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        v245 = env;
        if (Object.class == 0) {
            // label LABEL_266:
            v251 = NativeSupport.raw(a1);
            // goto LABEL_267;
        }
        v298 = NativeSupport.raw(a1, 3, Object.class, 0, v288, v277);
        v298[0] = v263;
        v298[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
        v298[2] = v296;
        // label LABEL_217:
        v251 = NativeSupport.exceptionOccurred();
        // goto LABEL_267;
        v304 = NewGlobalRef(v439);
        v439 = sub_46EF4360ED20(a1, 31969, v304);
        // label LABEL_212:
        v245 = env;
        v246 = NativeSupport.raw(a1, 2, Object.class, 0);
        v250 = Integer.valueOf();
        v246[0] = v250;
        v333 = Long.valueOf();
        v246[1] = v333;
        v337 = InternalUtil.invokeSpread();
        v337.intValue();
        return false;
        // goto LABEL_217;
        // goto LABEL_266;
        // goto LABEL_236;
        // goto LABEL_288;
        v264 = NativeSupport.raw(a1);
        // label LABEL_237:
        v266 = env;
        if ((NativeSupport.raw(a1, v264, Pl.class)) == 0) {
            if ((v264 instanceof Pl) == 0) {
                // goto LABEL_347;
            }
            // label LABEL_331:
            if (((int)(NativeSupport.raw(31971, v439))) == 0) {
                v390 = Object.lookup();
                return false;
                v392 = new Class[3];
                v392[0] = MethodHandles.Lookup.class;
                v392[1] = String.class;
                v392[2] = MethodType.class;
                v399 = MethodType.methodType();
                return false;
                v440 = v390.findStatic();
                return false;
                v405 = new Class[3];
                v405[0] = Object.class;
                v405[1] = Long.TYPE;
                v405[2] = Long.TYPE;
                v414 = MethodType.methodType();
                v416 = new Object[3];
                v416[0] = v390;
                v416[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v416[2] = v414;
                v439 = InternalUtil.invokeMethodHandle();
                v439 = InternalUtil.spreadOf();
                v422 = NewGlobalRef(v439);
                v439 = sub_46EF4360ED20(a1, 31971, v422);
            }
            v377 = new Object[3];
            v377[0] = v264;
            v383 = Long.valueOf();
            v377[1] = v383;
            v384 = Long.valueOf();
            v377[2] = v384;
            v201 = InternalUtil.invokeSpread();
            if (v201 != 0) {
                // goto LABEL_171;
            }
            // goto LABEL_342;
        }
        // goto LABEL_269;
        // label LABEL_281:
        NativeSupport.raw(a1);
        // goto LABEL_347;
        // label LABEL_236:
        v264 = NativeSupport.exceptionOccurred();
        // goto LABEL_237;
        // label LABEL_124:
        v153 = NativeSupport.exceptionOccurred();
        // label LABEL_125:
        v133 = env;
        if (Pl.class == 0) {
            // goto LABEL_346;
        }
        v155 = NativeSupport.raw(a1, v153, Pl.class);
        // label LABEL_127:
        if (v155 == 0) {
            // goto LABEL_347;
        }
        // label LABEL_160:
        if (((int)(NativeSupport.raw(31968, v439))) == 0) {
            v206 = Object.lookup();
            return false;
            v208 = new Class[3];
            v208[0] = MethodHandles.Lookup.class;
            v208[1] = String.class;
            v208[2] = MethodType.class;
            v215 = MethodType.methodType();
            return false;
            v206.findStatic();
            return false;
            v220 = new Class[3];
            v223 = env;
            NativeSupport.raw(a1, v220, 0, Object.class);
            v220[1] = Long.TYPE;
            v220[2] = Long.TYPE;
            v231 = MethodType.methodType();
            v233 = new Object[3];
            v233[0] = v206;
            v233[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v233[2] = v231;
            v439 = InternalUtil.invokeMethodHandle();
            v439 = InternalUtil.spreadOf();
            v239 = NewGlobalRef(v439);
            v439 = sub_46EF4360ED20(a1, 31968, v239);
        }
        v190 = new Object[3];
        v190[0] = v153;
        v196 = Long.valueOf();
        v190[1] = v196;
        v197 = Long.valueOf();
        v190[2] = v197;
        v201 = InternalUtil.invokeSpread();
        if (v201 != 0) {
            // label LABEL_171:
            v202 = env;
            // label LABEL_348:
            NativeSupport.raw(a1, v201);
            return false;
        }
        // goto LABEL_342;
    }

    // native EA: 0x46ef3bb47440  (([Ljava/lang/Object;)La/va;)
    // lift confidence: low
    private va j(Object[] arg0) {
            byte v8;
            long v21;
            long v25;
            long v35;
            long v36;
            long v37;
            Object[] v49 = new Object[5];
            long v50;

        if (arg0 == 0) {
            // goto LABEL_47;
        }
        if (arg0.length <= 0) {
            // label LABEL_48:
            // goto LABEL_51;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_50:
            // label LABEL_51:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_47;
        }
        if (arg0 == 0) {
            // goto LABEL_47;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_48;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_54:
            // goto LABEL_50;
        }
        if (arg0 == 0) {
            // label LABEL_47:
            // goto LABEL_51;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_48;
        }
        if ((arg0[2] instanceof wd) == 0) {
            // goto LABEL_54;
        }
        v21 = kQ.a ^ (*(arg0 + 1));
        ++LODWORD(v49[1]);
        v25 = (int)self.X;
        if (self == 0) {
            v25 = (int)self.X;
        }
        self.X = v25;
        self.M = bx.Z;
        v50 = 2;
        if (arg0[2] != 0) {
            arg0[2][0] = /*value unresolved*/ null;
            v35 = Long.valueOf(v21 ^ 0x7E21B6C0BB70);
        // [invalid target] v21 ^ 0x7E21B6C0BB70[0] = /*value unresolved*/ null;
            v36 = *(arg0 + 1);
            v37 = *(arg0 + 1);
            if ((*(arg0 + 1)) != 0) {
                v37[0] = /*value unresolved*/ null;
                return null;
            }
        }
        // goto LABEL_47;
    }

    // native EA: 0x46ef3bb47d90  (([Ljava/lang/Object;)La/va;)
    // lift confidence: low
    private static va q(Object[] arg0) {
            long v8;
            byte v12;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v61;
            long v62;
            long v66;
            long v69;
            long v71;
            long v77;
            long v85;
            long v94;
            long v96;
            long v97;
            long v100;
            long v102;
            long v107;
            long v108;
            long v111;
            long v114;
            long v116;
            long v123;
            long v131;
            long v140;
            long v142;
            long v143;
            long v146;
            long v148;
            long v153;
            long v154;
            long v158;
            long v167;
            long v169;
            long v176;
            long v184;
            long v187;
            long v196;
            long v198;
            long v199;
            long v204;
            long v206;
            long v208;
            long v214;
            long v219;
            long v222;
            long v230;
            long v232;
            long v233;
            long v236;
            long v238;
            long v240;
            long v246;
            long v254;
            long v263;
            long v265;
            long v269;
            long v279;
            long v280;
            long v282;
            long v283;
            long v284;
            double v285;
            double v286;
            double v287;
            double v290;

        v284 = 2;
        if (arg0 == 0) {
            // label LABEL_158:
            // goto LABEL_159;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_159;
        }
        v8 = COERCE_DOUBLE(arg0[2]);
        if ((v8 instanceof wd) == 0) {
            // goto LABEL_162;
        }
        v284 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_163;
        }
        if (arg0[1] == 0) {
            // goto LABEL_158;
        }
        v283 = arg0[1].longValue();
        v284 = 0;
        if (arg0 == 0) {
            // goto LABEL_158;
        }
        if ((((int)v284) >= arg0.length) || (((int)v284) < 0)) {
            // goto LABEL_3;
        }
        v283 = arg0[v284];
        if ((v283 instanceof wX) == 0) {
            // label LABEL_162:
            // label LABEL_163:
            // label LABEL_159:
            // goto LABEL_160;
        }
        v290 = kQ.a ^ v283;
        v282 = va.U();
        v283 = 1;
        if (v282 == 0) {
            // goto LABEL_158;
        }
        v282 = v282.s(v283);
        if (v282 == 0) {
            // goto LABEL_158;
        }
        v282 = v282.w();
        v29 = new mz();
        if (v29 != 0) {
            v286 = -5.87118716434439e-118;
            if (((int)(NativeSupport.raw(31972, v279))) == 0) {
                v167 = Object.lookup();
                return null;
                v169 = new Class[3];
                v169[0] = MethodHandles.Lookup.class;
                v169[1] = String.class;
                v169[2] = MethodType.class;
                v176 = MethodType.methodType();
                return null;
                v167.findStatic();
                v184 = new Class[3];
                v187 = env;
                NativeSupport.raw(a1, v184, 0, Object.class);
                v184[1] = Long.TYPE;
                v184[2] = Long.TYPE;
                v196 = MethodType.methodType();
                v198 = new Object[3];
                v198[0] = v167;
                v199 = &aBxes[1];
                v198[1] = v199;
                v198[2] = v196;
                v279 = InternalUtil.invokeMethodHandle();
                v279 = InternalUtil.spreadOf();
                v204 = NewGlobalRef(v279);
                v279 = sub_46EF4360ED20(a1, 31972, v204);
            }
            v31 = new Object[3];
            v31[0] = COERCE_DOUBLE(v283);
            v36 = Long.valueOf();
            v31[1] = v36;
            v37 = Long.valueOf();
            v31[2] = v37;
            v41 = InternalUtil.invokeSpread();
            v285 = v41.intValue();
            v285 = ((double)((int)v285)) + 0.5;
            v287 = -6.703790720108068e-118;
            if (((int)(NativeSupport.raw(31973, v279))) == 0) {
                v206 = Object.lookup();
                return null;
                v208 = new Class[3];
                v208[0] = MethodHandles.Lookup.class;
                v208[1] = String.class;
                v208[2] = MethodType.class;
                v214 = MethodType.methodType();
                return null;
                v206.findStatic();
                return null;
                v219 = new Class[3];
                v222 = env;
                NativeSupport.raw(a1, v219, 0, Object.class);
                v219[1] = Long.TYPE;
                v219[2] = Long.TYPE;
                v230 = MethodType.methodType();
                v232 = new Object[3];
                v232[0] = v206;
                v233 = &aBxes[1];
                v232[1] = v233;
                v232[2] = v230;
                v279 = InternalUtil.invokeMethodHandle();
                v279 = InternalUtil.spreadOf();
                v236 = NewGlobalRef(v279);
                v279 = sub_46EF4360ED20(a1, 31973, v236);
            }
            v44 = new Object[3];
            v44[0] = COERCE_DOUBLE(v8);
            v49 = Long.valueOf();
            v44[1] = v49;
            v50 = Long.valueOf();
            v44[2] = v50;
            v54 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            v287 = -5.309988417715053e-118;
            if (((int)(NativeSupport.raw(31974, v279))) == 0) {
                v238 = Object.lookup();
                return null;
                v240 = new Class[3];
                v240[0] = MethodHandles.Lookup.class;
                v240[1] = String.class;
                v240[2] = MethodType.class;
                v246 = MethodType.methodType();
                return null;
                v280 = v238.findStatic();
                v254 = new Class[3];
                v254[0] = Object.class;
                v254[1] = Long.TYPE;
                v254[2] = Long.TYPE;
                v263 = MethodType.methodType();
                v265 = new Object[3];
                v265[0] = v238;
                v265[1] = "\u00e9";
                v265[2] = v263;
                v279 = InternalUtil.invokeMethodHandle();
                v279 = InternalUtil.spreadOf();
                v269 = NewGlobalRef(v279);
                v279 = sub_46EF4360ED20(a1, 31974, v269);
            }
            v56 = new Object[3];
            v56[0] = COERCE_DOUBLE(v54);
            v61 = Long.valueOf();
            v56[1] = v61;
            v62 = Long.valueOf();
            v56[2] = v62;
            v66 = InternalUtil.invokeSpread();
            v286 = v66.doubleValue();
            if (((int)(NativeSupport.raw(31975, v279))) == 0) {
                v69 = Object.lookup();
                return null;
                v71 = new Class[3];
                v71[0] = MethodHandles.Lookup.class;
                v71[1] = String.class;
                v71[2] = MethodType.class;
                v77 = MethodType.methodType();
                return null;
                v280 = v69.findStatic();
                v85 = new Class[3];
                v85[0] = Object.class;
                v85[1] = Long.TYPE;
                v85[2] = Long.TYPE;
                v94 = MethodType.methodType();
                v96 = new Object[3];
                v96[0] = v69;
                v97 = &aBxes[1];
                v96[1] = v97;
                v96[2] = v94;
                v279 = InternalUtil.invokeMethodHandle();
                v279 = InternalUtil.spreadOf();
                v100 = NewGlobalRef(v279);
                v279 = sub_46EF4360ED20(a1, 31975, v100);
            }
            v102 = new Object[3];
            v102[0] = COERCE_DOUBLE(v8);
            v107 = Long.valueOf();
            v102[1] = v107;
            v108 = Long.valueOf();
            v102[2] = v108;
            v111 = InternalUtil.invokeSpread();
            v287 = v111.doubleValue();
            v286 = v286 + v287;
            if (((int)(NativeSupport.raw(31977, v279))) == 0) {
                v114 = Object.lookup();
                return null;
                v116 = new Class[3];
                v116[0] = MethodHandles.Lookup.class;
                v116[1] = String.class;
                v116[2] = MethodType.class;
                v123 = MethodType.methodType();
                return null;
                v283 = COERCE_DOUBLE(v114.findStatic());
                v131 = new Class[3];
                v131[0] = Object.class;
                v131[1] = Long.TYPE;
                v131[2] = Long.TYPE;
                v140 = MethodType.methodType();
                v142 = new Object[3];
                v142[0] = v114;
                v143 = &aBxes[1];
                v142[1] = v143;
                v142[2] = v140;
                v279 = InternalUtil.invokeMethodHandle();
                v279 = InternalUtil.spreadOf();
                v146 = NewGlobalRef(v279);
                v279 = sub_46EF4360ED20(a1, 31977, v146);
            }
            v148 = new Object[3];
            v148[0] = COERCE_DOUBLE(v283);
            v153 = Long.valueOf();
            v148[1] = v153;
            v154 = Long.valueOf();
            v148[2] = v154;
            v158 = InternalUtil.invokeSpread();
            v287 = v158.intValue();
            v287 = ((double)((int)v287)) + 0.5;
            if (v29 == 0) {
                // goto LABEL_249;
            }
            super.<init>(v285);
            if (v282 == 0) {
                // goto LABEL_249;
            }
            v282 = v282.S(v29);
            if (v282 != 0) {
                v282 = v282.C();
                return null;
            }
            // label LABEL_249:
            // label LABEL_160:
        }
    }

    // native EA: 0x46ef3bb4b2c0  (([Ljava/lang/Object;)La/wX;)
    // lift confidence: low
    private wX X(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallIntMethodA x1, CallNonvirtualVoidMethodA x2, ExceptionCheck x130, ExceptionClear x108, ExceptionOccurred x115, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x8, NewGlobalRef x12, NewObjectArray x48, NewStringUTF x24, SetObjectArrayElement x148, Throw x2, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3bb54910  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void q(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x3, CallStaticObjectMethodA x6, CallVoidMethodA x4, ExceptionCheck x185, ExceptionClear x86, ExceptionOccurred x120, GetArrayLength x3, GetIntField x1, GetObjectArrayElement x2, GetObjectField x10, GetPrimitiveArrayCritical x1, GetStaticLongField x1, GetStaticObjectField x29, IsInstanceOf x91, IsSameObject x1, NewGlobalRef x12, NewObjectArray x54, NewString
        return;
    }

    // native EA: 0x46ef3bb5ff90  (([Ljava/lang/Object;)La/NX;)
    // lift confidence: low
    private NX Q(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, ExceptionCheck x107, ExceptionClear x162, ExceptionOccurred x164, GetArrayLength x2, GetIntField x1, GetObjectArrayElement x2, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x27, IsInstanceOf x159, NewGlobalRef x9, NewObjectArray x36, NewStringUTF x18, SetObjectArrayElement x110, Throw x3, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3bb69a40  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void C(Object[] arg0) {
            byte v13;
            int v16;
            byte v20;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v43;
            int v44;
            long v52;
            long v54;
            long v57;
            long v62;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v89;
            long v91;
            long v92;
            long v94;
            long v96;
            long v98;
            long v103;
            long v104;
            long v108;
            long v111;
            long v113;
            long v120;
            long v125;
            long v134;
            long v136;
            long v142;
            long v146;
            long v147;
            long v154;
            int v157;
            long v162;
            long v165;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            long v184;
            long v186;
            long v193;
            long v195;
            long v201;
            long v202;
            long v207;
            long v209;
            long v212;
            long v214;
            long v220;
            byte v221;
            long v227;
            long v232;
            long v238;
            long v240;
            long v241;
            long v243;
            long v245;
            long v246;
            long v252;
            long v253;
            long v257;
            long v259;
            long v262;
            long v269;
            long v271;
            long v277;
            long v278;
            long v283;
            long v285;
            long v288;
            long v290;
            long v296;
            long v297;
            long v299;
            long v302;
            long v308;
            long v309;
            long v312;
            long v314;
            long v317;
            long v322;
            long v323;
            long v327;
            long v329;
            long v331;
            long v338;
            long v343;
            long v352;
            long v354;
            long v360;
            long v362;
            long v365;
            long v370;
            long v371;
            long v373;
            long v375;
            long v382;
            long v387;
            long v396;
            long v398;
            long v404;
            long v406;
            byte v410;
            long v412;
            long v413;
            long v417;
            long v419;
            long v426;
            long v435;
            long v442;
            long v444;
            long v450;
            long v452;
            long v456;
            long v460;
            long v464;
            long v472;
            long v474;
            long v475;
            long v478;
            long v482;
            long v484;
            long v490;
            long v491;
            long v496;
            long v498;
            long v501;
            long v503;
            long v509;
            long v511;
            byte v512;
            long v513;
            long v515;
            long v517;
            long v523;
            long v524;
            long v528;
            long v531;
            byte v533;
            long v535;
            long v537;
            long v538;
            long v541;
            long v545;
            long v547;
            long v553;
            long v554;
            long v559;
            long v561;
            long v564;
            long v566;
            long v572;
            long v575;
            long v577;
            long v584;
            long v589;
            long v598;
            long v600;
            long v606;
            long v608;
            long v613;
            long v614;
            long v618;
            long v620;
            long v623;
            long v625;
            long v632;
            long v637;
            long v646;
            long v648;
            long v654;
            long v656;
            long v661;
            long v662;
            long v666;
            long v667;
            long v669;
            long v675;
            long v676;
            long v680;
            long v682;
            long v685;
            long v687;
            long v691;
            long v693;
            long v700;
            long v701;
            Object[] v702 = new Object[7];

        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v13 = arg0[2] instanceof Boolean;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[2] == 0) {
            // goto LABEL_119;
        }
        v16 = (int)(arg0[2].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_119;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_120;
        }
        v20 = arg0[1] instanceof Long;
        if (v20 == 0) {
            // goto LABEL_120;
        }
        if (arg0[1] == 0) {
            // goto LABEL_119;
        }
        v23 = arg0[1].longValue();
        v27 = kQ.a ^ v23;
        if (((int)(NativeSupport.raw(32016, v700))) == 0) {
            v52 = Object.lookup();
            return;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v62 = MethodType.methodType();
            v52.findStatic();
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v52;
            v80[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v80[2] = v78;
            v700 = InternalUtil.invokeMethodHandle();
            v700 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v700);
            v700 = sub_46EF4360ED20(a1, 32016, v86);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v701 = v39.intValue();
        if (self.v != 0) {
            v43 = self.v.G();
            if ((self.v.G()) == 0) {
                return;
            }
            if (self == 0) {
            }
            if (self == 0) {
                v91 = env;
                if (NullPointerException.class == 0) {
                    v89 = NativeSupport.raw(a1);
                    // goto LABEL_106;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_102:
                    v92 = NativeSupport.exceptionOccurred();
                    v94 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_678;
                    }
                    if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                        // goto LABEL_755;
                    }
                    // goto LABEL_108;
                }
            }
            self.q = 0;
            if (v27 <= 0) {
                if (v701 != 0) {
                    // goto LABEL_152;
                }
            } else {
                if (v701 != 0) {
                    if (self.q == 0) {
                        return;
                    }
                    // label LABEL_152:
                    if (Em.class == 0) {
                        v92 = NativeSupport.exceptionOccurred();
                        v162 = env;
                        if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                            if ((v92 instanceof Pl) != 0) {
                                // label LABEL_376:
                                // goto LABEL_377;
                            }
                            // label LABEL_755:
                            Throw(v92);
                            return;
                        }
                        // goto LABEL_207;
                        // label LABEL_569:
                        NativeSupport.raw(a1);
                        // label LABEL_684:
                        // goto LABEL_755;
                    }
                    v146 = env;
                    if (Em.j == 0) {
                        v147 = NativeSupport.raw(a1);
                        // label LABEL_205:
                        v162 = env;
                        if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                            v221 = v147 instanceof Pl;
                            // goto LABEL_375;
                        }
                        // label LABEL_207:
                        if (((int)(NativeSupport.raw(32019, v700))) != 0) {
                            // goto LABEL_208;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_372;
                        }
                        if (lookup == 0) {
                            // goto LABEL_372;
                        }
                        v184 = Object.lookup();
                        // goto LABEL_372;
                        v170 = env;
                        if (Class.class == 0) {
                            // goto LABEL_276;
                        }
                        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v170 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_276;
                        }
                        NativeSupport.raw(a1, v186, 0, MethodHandles.Lookup.class);
                        v170 = env;
                        if (String.class == 0) {
                            // goto LABEL_276;
                        }
                        NativeSupport.raw(a1, v186, 1, String.class);
                        v170 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_276;
                        }
                        NativeSupport.raw(a1, v186, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_372;
                        }
                        v193 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        // goto LABEL_372;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_372;
                        }
                        v195 = env;
                        if (self.findStatic == 0) {
                            v238 = NativeSupport.raw(a1);
                            // goto LABEL_373;
                        }
                        v685 = NativeSupport.raw(a1, "c");
                        v184.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        v201 = env;
                        v202 = NativeSupport.raw(a1, 3, Class.class, 0, v685, v193, MethodHandles.Lookup.class, v700);
                        v201 = env;
                        NativeSupport.raw(a1, v202, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_248;
                        }
                        v207 = env;
                        if (Long.TYPE == 0) {
                            v220 = NativeSupport.raw(a1);
                            // label LABEL_367:
                            if ((v220 instanceof Pl) != 0) {
                                // label LABEL_377:
                                if (((int)(NativeSupport.raw(32023, v700))) == 0) {
                                    v329 = Object.lookup();
                                    return;
                                    v331 = new Class[3];
                                    v331[0] = MethodHandles.Lookup.class;
                                    v331[1] = String.class;
                                    v331[2] = MethodType.class;
                                    v338 = MethodType.methodType();
                                    return;
                                    v329.findStatic();
                                    return;
                                    v343 = new Class[3];
                                    v343[0] = Object.class;
                                    v343[1] = Long.TYPE;
                                    v343[2] = Long.TYPE;
                                    v352 = MethodType.methodType();
                                    v354 = new Object[3];
                                    v354[0] = v329;
                                    v354[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                    v354[2] = v352;
                                    v700 = InternalUtil.invokeMethodHandle();
                                    v700 = InternalUtil.spreadOf();
                                    v360 = NewGlobalRef(v700);
                                    v700 = sub_46EF4360ED20(a1, 32023, v360);
                                }
                                v317 = new Object[3];
                                v317[0] = v220;
                                v322 = Long.valueOf();
                                v317[1] = v322;
                                v323 = Long.valueOf();
                                v317[2] = v323;
                                v327 = InternalUtil.invokeSpread();
                                // label LABEL_676:
                                if (v327 != 0) {
                                    // goto LABEL_727;
                                }
                                // label LABEL_681:
                                return;
                                return;
                            }
                            // label LABEL_577:
                            Throw(v220);
                            return;
                        }
                        v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v202[1] = v209;
                        v202[2] = Long.TYPE;
                        // label LABEL_248:
                        // goto LABEL_367;
                        v201 = env;
                        v214 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
                        v214[0] = v184;
                        v214[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v214[2] = v212;
                        v700 = InternalUtil.invokeMethodHandle();
                        v700 = InternalUtil.spreadOf();
                        v312 = NewGlobalRef(v700);
                        v700 = sub_46EF4360ED20(a1, 32019, v312);
                        // label LABEL_208:
                        v170 = env;
                        v171 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v171[0] = v327;
                        if (Long.class == 0) {
                            // goto LABEL_372;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_372;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_372;
                        }
                        v177 = Long.valueOf();
                        v171[1] = v177;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        v178 = Long.valueOf();
                        v171[2] = v178;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_372;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_372;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_372;
                        }
                        v182 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        if (v182 != 0) {
                            Throw();
                            // goto LABEL_372;
                        }
                        // label LABEL_370:
                        v314 = env;
                        if (NullPointerException.class == 0) {
                            v238 = NativeSupport.raw(a1);
                            // label LABEL_373:
                            v94 = env;
                            v221 = NativeSupport.raw(a1, v238, Pl.class);
                            // label LABEL_375:
                            if (v221 != 0) {
                                // goto LABEL_376;
                            }
                            // goto LABEL_755;
                            // label LABEL_678:
                            NativeSupport.raw(a1);
                            // goto LABEL_755;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_372:
                        v238 = NativeSupport.exceptionOccurred();
                        // goto LABEL_373;
                        // goto LABEL_276;
                        // goto LABEL_248;
                        v220 = NativeSupport.raw(a1);
                        // goto LABEL_367;
                        // goto LABEL_683;
                        // goto LABEL_569;
                    }
                    if (v182 == NativeSupport.raw(a1, Em.class, Em.j)) {
                        if (Object.class == 0) {
                            // goto LABEL_372;
                        }
                        // goto LABEL_372;
                        if (Long.class == 0) {
                            // goto LABEL_372;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_372;
                        }
                        v170 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        v227 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        // [invalid target] v27 ^ 0x58BA9D7A3455[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_372;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_372;
                        }
                        v170 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        v232 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+4);
                        if (v16 != 0) {
                            v16[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_372;
                            }
                            if (arg0[0] != 0) {
                                arg0[0][0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_372;
                                }
                                if (v43 != 0) {
                                    v43[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_372;
                                    }
                                    if (kQ.class == 0) {
                                        // goto LABEL_372;
                                    }
                                    if (self.r == 0) {
                                        // goto LABEL_372;
                                    }
                                    self.r(v43);
                                    return;
                                    // goto LABEL_372;
                                }
                            }
                        }
                        // goto LABEL_370;
                        // label LABEL_276:
                        v238 = NativeSupport.raw(a1);
                        // goto LABEL_373;
                    }
                    // goto LABEL_158;
                    v147 = NativeSupport.exceptionOccurred();
                    // goto LABEL_205;
                }
            }
            // label LABEL_158:
            if (self == 0) {
                v165 = env;
                if (NullPointerException.class == 0) {
                    v92 = NativeSupport.raw(a1);
                    v96 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_429;
                    }
                    if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                        // goto LABEL_755;
                    }
                    // label LABEL_283:
                    if (((int)(NativeSupport.raw(32025, v700))) != 0) {
                        // goto LABEL_284;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_418;
                    }
                    if (lookup == 0) {
                        // goto LABEL_418;
                    }
                    v259 = Object.lookup();
                    // goto LABEL_418;
                    v245 = env;
                    if (Class.class == 0) {
                        // goto LABEL_328;
                    }
                    v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v245 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_328;
                    }
                    NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
                    v245 = env;
                    if (String.class == 0) {
                        // goto LABEL_328;
                    }
                    NativeSupport.raw(a1, v262, 1, String.class);
                    v245 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_328;
                    }
                    NativeSupport.raw(a1, v262, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_418;
                    }
                    v269 = MethodType.methodType();
                    // goto LABEL_418;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_418;
                    }
                    v271 = env;
                    if (self.findStatic == 0) {
                        v297 = NativeSupport.raw(a1);
                        // goto LABEL_419;
                    }
                    v687 = NativeSupport.raw(a1, "c");
                    v259.findStatic();
                    if (Pl.class == 0) {
                        v92 = NativeSupport.exceptionOccurred();
                        // goto LABEL_755;
                    }
                    v277 = env;
                    v278 = NativeSupport.raw(a1, 3, Class.class, 0, v687, v269, MethodHandles.Lookup.class, v700);
                    v277 = env;
                    NativeSupport.raw(a1, v278, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_327;
                    }
                    v283 = env;
                    if (Long.TYPE == 0) {
                        v296 = NativeSupport.raw(a1);
                        // goto LABEL_462;
                    }
                    v285 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v278[1] = v285;
                    v278[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_327;
                    }
                    v288 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_327;
                    }
                    v277 = env;
                    v290 = NativeSupport.raw(a1, 3, Object.class, 0, v278);
                    v290[0] = v259;
                    v290[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                    v290[2] = v288;
                    v700 = InternalUtil.invokeMethodHandle();
                    v700 = InternalUtil.spreadOf();
                    v406 = NewGlobalRef(v700);
                    v700 = sub_46EF4360ED20(a1, 32025, v406);
                    // label LABEL_284:
                    v245 = env;
                    v246 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v246[0] = v92;
                    if (Long.class == 0) {
                        // goto LABEL_418;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_418;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_418;
                    }
                    v252 = Long.valueOf();
                    v246[1] = v252;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    v253 = Long.valueOf();
                    v246[2] = v253;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_418;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_418;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_418;
                    }
                    v257 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    if (v257 != 0) {
                        Throw();
                        // label LABEL_418:
                        v297 = NativeSupport.exceptionOccurred();
                        // goto LABEL_419;
                    }
                    v362 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_418;
                    v297 = NativeSupport.raw(a1);
                    // label LABEL_419:
                    v96 = env;
                    if ((NativeSupport.raw(a1, v297, Pl.class)) == 0) {
                        // goto LABEL_755;
                    }
                    // label LABEL_421:
                    // label LABEL_422:
                    if (((int)(NativeSupport.raw(32027, v700))) == 0) {
                        v373 = Object.lookup();
                        return;
                        v375 = new Class[3];
                        v375[0] = MethodHandles.Lookup.class;
                        v375[1] = String.class;
                        v375[2] = MethodType.class;
                        v382 = MethodType.methodType();
                        return;
                        v373.findStatic();
                        return;
                        v387 = new Class[3];
                        v387[0] = Object.class;
                        v387[1] = Long.TYPE;
                        v387[2] = Long.TYPE;
                        v396 = MethodType.methodType();
                        v398 = new Object[3];
                        v398[0] = v373;
                        v398[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v398[2] = v396;
                        v700 = InternalUtil.invokeMethodHandle();
                        v700 = InternalUtil.spreadOf();
                        v404 = NewGlobalRef(v700);
                        v700 = sub_46EF4360ED20(a1, 32027, v404);
                    }
                    v365 = new Object[3];
                    v365[0] = v297;
                    v370 = Long.valueOf();
                    v365[1] = v370;
                    v371 = Long.valueOf();
                    v365[2] = v371;
                    // goto LABEL_114;
                    // label LABEL_429:
                    NativeSupport.raw(a1);
                    // goto LABEL_755;
                    // label LABEL_328:
                    v297 = NativeSupport.raw(a1);
                    // goto LABEL_419;
                    // label LABEL_327:
                    v296 = NativeSupport.exceptionOccurred();
                    // label LABEL_462:
                    if ((v296 instanceof Pl) == 0) {
                        // goto LABEL_577;
                    }
                    // goto LABEL_422;
                    v296 = NativeSupport.raw(a1);
                    // goto LABEL_462;
                    v92 = NativeSupport.exceptionOccurred();
                    v243 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_754;
                    }
                    if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                        // goto LABEL_755;
                    }
                    // goto LABEL_421;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_201:
                    v92 = NativeSupport.exceptionOccurred();
                    v94 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_678;
                    }
                    if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                        // goto LABEL_755;
                    }
                    // goto LABEL_283;
                }
            }
            if (kQ.class == 0) {
                // goto LABEL_280;
            }
            if (self.P == 0) {
                // goto LABEL_280;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_201;
            }
            if (Em.class == 0) {
                // goto LABEL_280;
            }
            if (self.XB == 0) {
                // goto LABEL_280;
            }
            if (self.q != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_201;
                }
                if (self.S == 0) {
                    // goto LABEL_280;
                }
                if (v296 != 0) {
                    v701 = v296.S(0xC172532E33D50105.P, self.q.XB());
                    if ((v27 < 0xF11A053648B325F0) || (, 1 != 0)) {
                        // label LABEL_182:
                        v157 = -(v27 != 1);
                        if (v27 >= 2) {
                        }
                        if (v27 < 2) {
                            // label LABEL_191:
                            if (((int)v701) <= v701) {
                                // goto LABEL_193;
                            }
                            // goto LABEL_192;
                        }
                        if (v701 == 0) {
                            // label LABEL_336:
                            if (1 != 0) {
                                return;
                            }
                            // label LABEL_337:
                            if (v701 == 0) {
                                // label LABEL_475:
                                if (((int)(NativeSupport.raw(32040, v700))) == 0) {
                                    v417 = Object.lookup();
                                    return;
                                    v419 = new Class[3];
                                    v419[0] = MethodHandles.Lookup.class;
                                    v419[1] = String.class;
                                    v419[2] = MethodType.class;
                                    v426 = MethodType.methodType();
                                    return;
                                    v417.findStatic();
                                    v435 = new Class[2];
                                    v435[0] = Integer.TYPE;
                                    v435[1] = Long.TYPE;
                                    v442 = MethodType.methodType();
                                    v444 = new Object[3];
                                    v444[0] = v417;
                                    v444[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                                    v444[2] = v442;
                                    v700 = InternalUtil.invokeMethodHandle();
                                    v700 = InternalUtil.spreadOf();
                                    v450 = NewGlobalRef(v700);
                                    v700 = sub_46EF4360ED20(a1, 32040, v450);
                                }
                                v452 = new Object[2];
                                v456 = Integer.valueOf();
                                v452[0] = v456;
                                v460 = Long.valueOf();
                                v452[1] = v460;
                                v464 = InternalUtil.invokeSpread();
                                self.o = (int)((int)(v464.intValue()));
                                return;
                            }
                            if (Hj.class == 0) {
                                v92 = NativeSupport.exceptionOccurred();
                                v162 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_569;
                                }
                                if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                                    v410 = v92 instanceof Pl;
                                    // goto LABEL_752;
                                }
                                // goto LABEL_593;
                            }
                            if (v43 != 0) {
                                v701 = (int)(v43.P());
                                if (((int)v701) != 0) {
                                    if (self == 0) {
                                        v302 = env;
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_570;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        if (NativeSupport.hasException()) {
                                            // label LABEL_597:
                                            v511 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_598;
                                        }
                                    }
                                    if (kQ.class == 0) {
                                        // goto LABEL_597;
                                    }
                                    if (self.P == 0) {
                                        // goto LABEL_597;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_597;
                                    }
                                    if (Em.class == 0) {
                                        // goto LABEL_597;
                                    }
                                    if (self.XB == 0) {
                                        // goto LABEL_597;
                                    }
                                    if (self.q != 0) {
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_597;
                                        }
                                        if (Hj.class == 0) {
                                            // goto LABEL_597;
                                        }
                                        if (self.O6 == 0) {
                                            // goto LABEL_597;
                                        }
                                        if (v43 != 0) {
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_597;
                                            }
                                            if (MK.class == 0) {
                                                // goto LABEL_597;
                                            }
                                            if (self.w == 0) {
                                                // goto LABEL_597;
                                            }
                                            if (self.P != 0) {
                                                self.P.w(self.q.XB(), v43.O6());
                                                return;
                                                // goto LABEL_597;
                                            }
                                        }
                                    }
                                    v302 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_597;
                                    // label LABEL_570:
                                    v511 = NativeSupport.raw(a1);
                                    // label LABEL_598:
                                    v94 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_678;
                                    }
                                    v533 = NativeSupport.raw(a1, v511, Pl.class);
                                    // goto LABEL_605;
                                }
                                // goto LABEL_475;
                            } else {
                                v412 = env;
                                if (NullPointerException.class == 0) {
                                    v413 = NativeSupport.raw(a1);
                                    // label LABEL_568:
                                    v162 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_569;
                                    }
                                    if ((NativeSupport.raw(a1, v413, Pl.class)) == 0) {
                                        v533 = v413 instanceof Pl;
                                        // label LABEL_605:
                                        if (v533 == 0) {
                                            // goto LABEL_755;
                                        }
                                        // label LABEL_753:
                                        // label LABEL_688:
                                        if (((int)(NativeSupport.raw(32038, v700))) == 0) {
                                            v623 = Object.lookup();
                                            return;
                                            v625 = new Class[3];
                                            v625[0] = MethodHandles.Lookup.class;
                                            v625[1] = String.class;
                                            v625[2] = MethodType.class;
                                            v632 = MethodType.methodType();
                                            return;
                                            v623.findStatic();
                                            return;
                                            v637 = new Class[3];
                                            v637[0] = Object.class;
                                            v637[1] = Long.TYPE;
                                            v637[2] = Long.TYPE;
                                            v646 = MethodType.methodType();
                                            v648 = new Object[3];
                                            v648[0] = v623;
                                            v648[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                            v648[2] = v646;
                                            v700 = InternalUtil.invokeMethodHandle();
                                            v700 = InternalUtil.spreadOf();
                                            v654 = NewGlobalRef(v700);
                                            v700 = sub_46EF4360ED20(a1, 32038, v654);
                                        }
                                        v656 = new Object[3];
                                        v656[0] = v413;
                                        v661 = Long.valueOf();
                                        v656[1] = v661;
                                        v662 = Long.valueOf();
                                        v656[2] = v662;
                                        v666 = InternalUtil.invokeSpread();
                                        if (v666 == 0) {
                                            // goto LABEL_681;
                                        }
                                        // goto LABEL_727;
                                    }
                                    // label LABEL_593:
                                    if (((int)(NativeSupport.raw(32036, v700))) != 0) {
                                        // goto LABEL_730;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_748;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_748;
                                    }
                                    v531 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_597;
                                    }
                                    // goto LABEL_748;
                                    v537 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_745;
                                    }
                                    v538 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v537 = env;
                                    // label LABEL_745:
                                    v620 = NativeSupport.raw(a1);
                                    // goto LABEL_750;
                                    NativeSupport.raw(a1, v538, 2, v541);
                                    if (methodType == 0) {
                                        // goto LABEL_748;
                                    }
                                    v545 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_748;
                                    }
                                    // goto LABEL_748;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_748;
                                    }
                                    v547 = env;
                                    if (self.findStatic == 0) {
                                        v620 = NativeSupport.raw(a1);
                                        // goto LABEL_750;
                                    }
                                    v693 = NativeSupport.raw(a1, "c");
                                    v531.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_748;
                                    }
                                    v553 = env;
                                    v554 = NativeSupport.raw(a1, 3, Class.class, 0, v693, v545, MethodHandles.Lookup.class, v700);
                                    v553 = env;
                                    NativeSupport.raw(a1, v554, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v559 = env;
                                    if (Long.TYPE == 0) {
                                        v572 = NativeSupport.raw(a1);
                                        // goto LABEL_686;
                                    }
                                    v561 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v554[1] = v561;
                                    v554[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v564 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_631;
                                    }
                                    v553 = env;
                                    v566 = NativeSupport.raw(a1, 3, Object.class, 0, v554);
                                    v566[0] = v531;
                                    v566[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                    v566[2] = v564;
                                    // label LABEL_631:
                                    v572 = NativeSupport.exceptionOccurred();
                                    // label LABEL_686:
                                    if ((v572 instanceof Pl) == 0) {
                                        // goto LABEL_577;
                                    }
                                    // goto LABEL_688;
                                    v667 = NewGlobalRef(v700);
                                    v700 = sub_46EF4360ED20(a1, 32036, v667);
                                    // label LABEL_730:
                                    v537 = env;
                                    v669 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v669[0] = v572;
                                    v675 = Long.valueOf();
                                    v669[1] = v675;
                                    v676 = Long.valueOf();
                                    v669[2] = v676;
                                    v680 = InternalUtil.invokeSpread();
                                    if (v680 != 0) {
                                        Throw();
                                    } else {
                                        v682 = env;
                                        if (NullPointerException.class == 0) {
                                            v620 = NativeSupport.raw(a1);
                                            // label LABEL_750:
                                            v243 = env;
                                            v410 = NativeSupport.raw(a1, v620, Pl.class);
                                            // label LABEL_752:
                                            if (v410 == 0) {
                                                // goto LABEL_755;
                                            }
                                            // goto LABEL_753;
                                            // label LABEL_754:
                                            NativeSupport.raw(a1);
                                            // goto LABEL_755;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                    // label LABEL_748:
                                    v620 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_750;
                                    // goto LABEL_745;
                                    v572 = NativeSupport.raw(a1);
                                    // goto LABEL_686;
                                    // label LABEL_683:
                                    v92 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_684;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            v413 = NativeSupport.exceptionOccurred();
                            // goto LABEL_568;
                        }
                        if (self.q != 0) {
                            v44 = ((int)(self.q.XB())) + 1;
                            // goto LABEL_191;
                        } else {
                            v308 = env;
                            if (NullPointerException.class == 0) {
                                v309 = NativeSupport.raw(a1);
                                // label LABEL_532:
                                v162 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_569;
                                }
                                if ((NativeSupport.raw(a1, v309, Pl.class)) == 0) {
                                    v512 = v309 instanceof Pl;
                                    // label LABEL_636:
                                    if (v512 == 0) {
                                        // goto LABEL_755;
                                    }
                                    // label LABEL_638:
                                    if (((int)(NativeSupport.raw(32032, v700))) == 0) {
                                        v575 = Object.lookup();
                                        return;
                                        v577 = new Class[3];
                                        v577[0] = MethodHandles.Lookup.class;
                                        v577[1] = String.class;
                                        v577[2] = MethodType.class;
                                        v584 = MethodType.methodType();
                                        return;
                                        v575.findStatic();
                                        return;
                                        v589 = new Class[3];
                                        v589[0] = Object.class;
                                        v589[1] = Long.TYPE;
                                        v589[2] = Long.TYPE;
                                        v598 = MethodType.methodType();
                                        v600 = new Object[3];
                                        v600[0] = v575;
                                        v600[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                        v600[2] = v598;
                                        v700 = InternalUtil.invokeMethodHandle();
                                        v700 = InternalUtil.spreadOf();
                                        v606 = NewGlobalRef(v700);
                                        v700 = sub_46EF4360ED20(a1, 32032, v606);
                                    }
                                    v608 = new Object[3];
                                    v608[0] = v309;
                                    v613 = Long.valueOf();
                                    v608[1] = v613;
                                    v614 = Long.valueOf();
                                    v608[2] = v614;
                                    v618 = InternalUtil.invokeSpread();
                                    // goto LABEL_676;
                                    return;
                                }
                                if (((int)(NativeSupport.raw(32030, v700))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_603;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_603;
                                    }
                                    v472 = Object.lookup();
                                    // goto LABEL_603;
                                    v474 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_600;
                                    }
                                    v475 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v474 = env;
                                    // label LABEL_600:
                                    v513 = NativeSupport.raw(a1);
                                    // goto LABEL_634;
                                    NativeSupport.raw(a1, v475, 2, v478);
                                    if (methodType == 0) {
                                        // goto LABEL_603;
                                    }
                                    v482 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_603;
                                    }
                                    // goto LABEL_603;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_603;
                                    }
                                    v484 = env;
                                    if (self.findStatic == 0) {
                                        v513 = NativeSupport.raw(a1);
                                        // label LABEL_634:
                                        v94 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_678;
                                        }
                                        v512 = NativeSupport.raw(a1, v513, Pl.class);
                                        // goto LABEL_636;
                                    }
                                    v691 = NativeSupport.raw(a1, "c");
                                    v472.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // label LABEL_603:
                                        v513 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_634;
                                    }
                                    if (Pl.class == 0) {
                                        // goto LABEL_683;
                                    }
                                    v490 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_574;
                                    }
                                    v491 = NativeSupport.raw(a1, 3, Class.class, 0, v691, v482, MethodHandles.Lookup.class, v700);
                                    v490 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_574;
                                    }
                                    NativeSupport.raw(a1, v491, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_562;
                                    }
                                    v496 = env;
                                    if (Long.TYPE == 0) {
                                        v509 = NativeSupport.raw(a1);
                                        // goto LABEL_575;
                                    }
                                    v498 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v491[1] = v498;
                                    v491[2] = Long.TYPE;
                                    // label LABEL_562:
                                    // label LABEL_575:
                                    if ((v509 instanceof Pl) == 0) {
                                        // goto LABEL_577;
                                    }
                                    // goto LABEL_638;
                                    v490 = env;
                                    if (Object.class == 0) {
                                        // label LABEL_574:
                                        v509 = NativeSupport.raw(a1);
                                        // goto LABEL_575;
                                    }
                                    v503 = NativeSupport.raw(a1, 3, Object.class, 0, v491);
                                    v503[0] = v472;
                                    v503[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                    v503[2] = v501;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_562;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_562;
                                    }
                                    v700 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_562;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_562;
                                    }
                                    v700 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_562;
                                    }
                                    v515 = NewGlobalRef(v700);
                                    v700 = sub_46EF4360ED20(a1, 32030, v515);
                                }
                                v474 = env;
                                v517 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v517[0] = v509;
                                v523 = Long.valueOf();
                                v517[1] = v523;
                                v524 = Long.valueOf();
                                v517[2] = v524;
                                v528 = InternalUtil.invokeSpread();
                                if (v528 != 0) {
                                    Throw();
                                } else {
                                    v535 = env;
                                    if (NullPointerException.class == 0) {
                                        v513 = NativeSupport.raw(a1);
                                        // goto LABEL_634;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // goto LABEL_603;
                                // goto LABEL_600;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v309 = NativeSupport.exceptionOccurred();
                        // goto LABEL_532;
                    }
                    if (((int)v528) == 0) {
                        // label LABEL_192:
                        // label LABEL_193:
                        if (v27 <= 0) {
                            // goto LABEL_337;
                        }
                        // goto LABEL_336;
                    }
                    if (self == 0) {
                        v154 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_465;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // label LABEL_334:
                            v299 = NativeSupport.exceptionOccurred();
                            // label LABEL_466:
                            v94 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_678;
                            }
                            if ((NativeSupport.raw(a1, v299, Pl.class)) == 0) {
                                // goto LABEL_755;
                            }
                            // goto LABEL_421;
                        }
                    }
                    if (kQ.class == 0) {
                        // goto LABEL_334;
                    }
                    if (self.P == 0) {
                        // goto LABEL_334;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    if (MK.class == 0) {
                        // goto LABEL_334;
                    }
                    if (self.d == 0) {
                        // goto LABEL_334;
                    }
                    if (self.P != 0) {
                        v701 = self.P.d();
                        // goto LABEL_182;
                        // goto LABEL_334;
                    }
                    v154 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_334;
                    // label LABEL_465:
                    v299 = NativeSupport.raw(a1);
                    // goto LABEL_466;
                    // goto LABEL_201;
                }
            }
            v240 = env;
            if (NullPointerException.class == 0) {
                v241 = NativeSupport.raw(a1);
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_280:
            v241 = NativeSupport.exceptionOccurred();
            // label LABEL_281:
            v243 = env;
            if (Pl.class == 0) {
                // goto LABEL_754;
            }
            if ((NativeSupport.raw(a1, v241, Pl.class)) == 0) {
                // goto LABEL_755;
            }
            // goto LABEL_283;
            // goto LABEL_102;
            v89 = NativeSupport.exceptionOccurred();
            // label LABEL_106:
            v96 = env;
            if (Pl.class == 0) {
                // goto LABEL_429;
            }
            if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                // goto LABEL_755;
            }
            // label LABEL_108:
            if (((int)(NativeSupport.raw(32018, v700))) == 0) {
                v111 = Object.lookup();
                return;
                v113 = new Class[3];
                v113[0] = MethodHandles.Lookup.class;
                v113[1] = String.class;
                v113[2] = MethodType.class;
                v120 = MethodType.methodType();
                return;
                v111.findStatic();
                return;
                v125 = new Class[3];
                v125[0] = Object.class;
                v125[1] = Long.TYPE;
                v125[2] = Long.TYPE;
                v134 = MethodType.methodType();
                v136 = new Object[3];
                v136[0] = v111;
                v136[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v136[2] = v134;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v142 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 32018, v142);
            }
            v98 = new Object[3];
            v98[0] = v89;
            v103 = Long.valueOf();
            v98[1] = v103;
            v104 = Long.valueOf();
            v98[2] = v104;
            // label LABEL_114:
            v108 = InternalUtil.invokeSpread();
            if (v108 != 0) {
                // label LABEL_727:
                Throw();
                return;
            }
        }
        // label LABEL_119:
        // label LABEL_120:
    }

    // native EA: 0x46ef3bb71d60  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void r(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x4, CallVoidMethodA x3, ExceptionCheck x176, ExceptionClear x34, ExceptionOccurred x55, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x33, IsInstanceOf x33, IsSameObject x1, NewGlobalRef x14, NewObjectArray x60, NewStringUTF x28, SetBooleanField 
        return;
    }

    // native EA: 0x46ef3bb7c1b0  (([Ljava/lang/Object;)La/kj;)
    // lift confidence: low
    private kj p(Object[] arg0) {
            byte v11;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v42;
            long v47;
            long v48;
            long v54;
            long v55;
            long v59;
            long v63;
            long v65;
            long v72;
            long v80;
            long v89;
            long v91;
            long v92;
            long v97;
            long v99;
            long v104;
            long v105;
            long v109;
            long v114;
            long v116;
            long v118;
            long v125;
            long v133;
            long v142;
            long v144;
            long v145;
            long v150;
            long v152;
            long v157;
            long v158;
            long v162;
            double v164;
            double v165;
            long v167;
            long v171;
            long v173;
            long v175;
            long v182;
            long v187;
            long v195;
            long v197;
            long v203;
            long v205;
            long v210;
            long v211;
            long v215;
            long v217;
            long v219;
            long v226;
            long v234;
            long v243;
            long v245;
            long v246;
            long v249;
            long v251;
            long v256;
            long v257;
            long v261;
            long v264;
            long v266;
            long v273;
            long v281;
            long v290;
            long v292;
            long v293;
            long v296;
            long v298;
            long v303;
            long v304;
            long v308;
            long v311;
            long v313;
            long v320;
            long v328;
            long v337;
            long v339;
            long v340;
            long v343;
            long v345;
            long v350;
            long v351;
            long v355;
            long v367;
            long v369;
            long v376;
            long v384;
            long v390;
            long v393;
            long v395;
            long v401;
            long v403;
            long v406;
            long v408;
            long v409;
            long v415;
            long v416;
            long v420;
            long v422;
            long v423;
            long v425;
            long v428;
            long v432;
            long v434;
            long v440;
            long v441;
            long v446;
            long v448;
            long v451;
            long v452;
            long v456;
            long v457;
            long v463;
            long v464;
            long v468;
            long v470;
            long v471;
            long v473;
            long v476;
            long v480;
            long v482;
            long v488;
            long v489;
            long v494;
            long v496;
            long v499;
            long v500;
            long v503;
            long v504;
            long v510;
            long v511;
            long v515;
            long v517;
            long v518;
            long v520;
            long v523;
            long v527;
            long v529;
            long v534;
            long v535;
            long v540;
            long v542;
            long v545;
            long v546;
            long v550;
            long v551;
            long v557;
            long v558;
            long v562;
            long v564;
            long v565;
            long v567;
            long v574;
            long v576;
            long v582;
            long v583;
            long v588;
            long v590;
            long v593;
            long v594;
            long v598;
            long v603;
            long v604;
            long v608;
            long v609;
            long v613;
            long v615;
            long v622;
            long v627;
            long v636;
            long v638;
            long v644;
            long v646;
            long v647;
            long v649;
            long v652;
            long v653;
            long v657;
            long v662;
            long v663;
            long v665;
            long v667;
            long v669;
            long v676;
            long v681;
            long v690;
            long v692;
            long v698;
            long v700;
            long v702;
            long v704;
            long v706;
            long v713;
            long v715;
            long v722;
            long v729;
            long v732;
            long v734;
            long v735;
            long v740;
            long v742;
            long v746;
            long v748;
            long v754;
            long v758;
            long v764;
            long v768;
            long v774;
            long v778;
            long v784;
            long v790;
            long v792;
            long v794;
            long v796;
            long v808;
            long v809;
            long v810;
            long v811;
            long v812;
            long v813;
            long v815;
            long v816;
            long v817;
            long v819;
            long v821;
            long v822;
            long v823;
            long v824;

        v811 = 1;
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_559;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_347:
            // goto LABEL_559;
        }
        if (arg0[1] == 0) {
            // goto LABEL_558;
        }
        v810 = arg0[1].longValue();
        v811 = 0;
        if (arg0 == 0) {
            // goto LABEL_558;
        }
        if ((((int)v811) >= arg0.length) || (((int)v811) < 0)) {
            // goto LABEL_3;
        }
        v810 = arg0[v811];
        if ((v810 instanceof Hj) == 0) {
            // goto LABEL_347;
        }
        v22 = kQ.a ^ v810;
        if (((int)(NativeSupport.raw(32044, v808))) == 0) {
            v367 = Object.lookup();
            return null;
            v369 = new Class[3];
            v369[0] = MethodHandles.Lookup.class;
            v369[1] = String.class;
            v369[2] = MethodType.class;
            v376 = MethodType.methodType();
            v367.findStatic();
            v384 = new Class[2];
            v390 = GetStaticObjectField(Long.class);
            v384[0] = v390;
            v384[1] = Long.TYPE;
            v393 = MethodType.methodType();
            v395 = new Object[3];
            v395[0] = v367;
            v395[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v395[2] = v393;
            v808 = InternalUtil.invokeMethodHandle();
            v808 = InternalUtil.spreadOf();
            v401 = NewGlobalRef(v808);
            v808 = sub_46EF4360ED20(a1, 32044, v401);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v809 = v34.intValue();
        if (v810 == 0) {
            // goto LABEL_558;
        }
        v810 = v810.O6();
        if (Hj.class == 0) {
            // goto LABEL_378;
        }
        if (self.sI == 0) {
            // goto LABEL_378;
        }
        if (v810 == 0) {
            v42 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_378;
            // label LABEL_399:
            v403 = NativeSupport.raw(a1);
            // label LABEL_379:
            v406 = env;
            if (Pl.class == 0) {
                // goto LABEL_613;
            }
            if ((NativeSupport.raw(a1, v403, Pl.class)) == 0) {
                // goto LABEL_614;
            }
            if (((int)(NativeSupport.raw(32045, v808))) != 0) {
                // label LABEL_382:
                v408 = env;
                v409 = NativeSupport.raw(a1, 3, Object.class, 0);
                v409[0] = v403;
                v415 = Long.valueOf();
                v409[1] = v415;
                v416 = Long.valueOf();
                v409[2] = v416;
                v420 = InternalUtil.invokeSpread();
                if (v420 != 0) {
                    Throw();
                } else {
                    v665 = env;
                    if (NullPointerException.class == 0) {
                        v423 = NativeSupport.raw(a1);
                        // goto LABEL_420;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_398;
                // goto LABEL_419;
            }
            // label LABEL_398:
            v423 = NativeSupport.exceptionOccurred();
            // label LABEL_420:
            v406 = env;
            if (Pl.class == 0) {
                // goto LABEL_613;
            }
            if ((NativeSupport.raw(a1, v423, Pl.class)) == 0) {
                // goto LABEL_614;
            }
            // label LABEL_422:
            // goto LABEL_423;
            v408 = env;
            if (Class.class == 0) {
                // goto LABEL_419;
            }
            v425 = NativeSupport.raw(a1, 3, Class.class, 0);
            v408 = env;
            // label LABEL_419:
            v423 = NativeSupport.raw(a1);
            // goto LABEL_420;
            NativeSupport.raw(a1, v425, 2, v428);
            if (methodType == 0) {
                // goto LABEL_398;
            }
            v432 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            // goto LABEL_398;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_398;
            }
            v434 = env;
            if (self.findStatic == 0) {
                v423 = NativeSupport.raw(a1);
                // goto LABEL_420;
            }
            v790 = NativeSupport.raw(a1, "c");
            v422.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            if (Pl.class == 0) {
                // goto LABEL_647;
            }
            v440 = env;
            v441 = NativeSupport.raw(a1, 3, Class.class, 0, v790, v432, MethodHandles.Lookup.class, v808);
            v440 = env;
            NativeSupport.raw(a1, v441, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_418;
            }
            v446 = env;
            if (Long.TYPE == 0) {
                v452 = NativeSupport.raw(a1);
                // goto LABEL_708;
            }
            v448 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v441[1] = v448;
            v441[2] = Long.TYPE;
            // label LABEL_418:
            // label LABEL_708:
            if ((v452 instanceof Pl) == 0) {
                // goto LABEL_742;
            }
            // label LABEL_423:
            if (((int)(NativeSupport.raw(32048, v808))) != 0) {
                // goto LABEL_424;
            }
            // label LABEL_440:
            v471 = NativeSupport.exceptionOccurred();
            // label LABEL_461:
            v406 = env;
            if (Pl.class == 0) {
                // goto LABEL_613;
            }
            if ((NativeSupport.raw(a1, v471, Pl.class)) == 0) {
                // goto LABEL_614;
            }
            // goto LABEL_463;
            v456 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v473 = NativeSupport.raw(a1, 3, Class.class, 0);
            v456 = env;
            // label LABEL_460:
            v471 = NativeSupport.raw(a1);
            // goto LABEL_461;
            NativeSupport.raw(a1, v473, 2, v476);
            if (methodType == 0) {
                // goto LABEL_440;
            }
            v480 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            // goto LABEL_440;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            v482 = env;
            if (self.findStatic == 0) {
                v471 = NativeSupport.raw(a1);
                // goto LABEL_461;
            }
            v792 = NativeSupport.raw(a1, "c");
            v470.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (Pl.class == 0) {
                // goto LABEL_647;
            }
            v488 = env;
            v489 = NativeSupport.raw(a1, 3, Class.class, 0, v792, v480, MethodHandles.Lookup.class);
            v488 = env;
            NativeSupport.raw(a1, v489, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_459;
            }
            v494 = env;
            if (Long.TYPE == 0) {
                v500 = NativeSupport.raw(a1);
                // goto LABEL_718;
            }
            v496 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v489[1] = v496;
            v489[2] = Long.TYPE;
            // label LABEL_459:
            // label LABEL_718:
            if ((v500 instanceof Pl) == 0) {
                // goto LABEL_742;
            }
            // label LABEL_464:
            if (((int)(NativeSupport.raw(32049, v808))) != 0) {
                // goto LABEL_465;
            }
            // label LABEL_481:
            v518 = NativeSupport.exceptionOccurred();
            // label LABEL_502:
            v406 = env;
            if (Pl.class == 0) {
                // goto LABEL_613;
            }
            if ((NativeSupport.raw(a1, v518, Pl.class)) == 0) {
                // goto LABEL_614;
            }
            // goto LABEL_505;
            v503 = env;
            if (Class.class == 0) {
                // goto LABEL_501;
            }
            v520 = NativeSupport.raw(a1, 3, Class.class, 0);
            v503 = env;
            // label LABEL_501:
            v518 = NativeSupport.raw(a1);
            // goto LABEL_502;
            NativeSupport.raw(a1, v520, 2, v523);
            if (methodType == 0) {
                // goto LABEL_481;
            }
            v527 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            // goto LABEL_481;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_481;
            }
            v529 = env;
            if (self.findStatic == 0) {
                v518 = NativeSupport.raw(a1);
                // goto LABEL_502;
            }
            v794 = NativeSupport.raw(a1, "c");
            v517.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            v534 = env;
            v535 = NativeSupport.raw(a1, 3, Class.class, 0, v794, v527, MethodHandles.Lookup.class);
            v534 = env;
            NativeSupport.raw(a1, v535, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_500;
            }
            v540 = env;
            if (Long.TYPE == 0) {
                v546 = NativeSupport.raw(a1);
                // goto LABEL_729;
            }
            v542 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v535[1] = v542;
            v535[2] = Long.TYPE;
            // label LABEL_500:
            // label LABEL_729:
            if ((v546 instanceof Pl) == 0) {
                // goto LABEL_742;
            }
            // label LABEL_505:
            if (((int)(NativeSupport.raw(32051, v808))) != 0) {
                // goto LABEL_506;
            }
            if (Object.class == 0) {
                // goto LABEL_522;
            }
            if (lookup == 0) {
                // goto LABEL_522;
            }
            v564 = Object.lookup();
            // goto LABEL_522;
            v550 = env;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v567 = NativeSupport.raw(a1, 3, Class.class, 0);
            v550 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            NativeSupport.raw(a1, v567, 0, MethodHandles.Lookup.class);
            v550 = env;
            if (String.class == 0) {
                // goto LABEL_542;
            }
            NativeSupport.raw(a1, v567, 1, String.class);
            v550 = env;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            NativeSupport.raw(a1, v567, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_522;
            }
            v574 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            // goto LABEL_522;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_522;
            }
            v576 = env;
            if (self.findStatic == 0) {
                v565 = NativeSupport.raw(a1);
                // goto LABEL_543;
            }
            v796 = NativeSupport.raw(a1, "c");
            v564.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            v582 = env;
            v583 = NativeSupport.raw(a1, 3, Class.class, 0, v796, v574, MethodHandles.Lookup.class);
            v582 = env;
            NativeSupport.raw(a1, v583, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_541:
                v594 = NativeSupport.exceptionOccurred();
                // goto LABEL_740;
            }
            v588 = env;
            if (Long.TYPE == 0) {
                v594 = NativeSupport.raw(a1);
                // goto LABEL_740;
            }
            v590 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v583[1] = v590;
            v583[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_541;
            }
            v593 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_541;
            }
            v582 = env;
            v778 = NativeSupport.raw(a1, 3, Object.class, 0, v583);
            v778[0] = v564;
            v778[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v778[2] = v593;
            v808 = InternalUtil.invokeMethodHandle();
            v808 = InternalUtil.spreadOf();
            v784 = NewGlobalRef(v808);
            v808 = sub_46EF4360ED20(a1, 32051, v784);
            // label LABEL_506:
            v550 = env;
            v551 = NativeSupport.raw(a1, 3, Object.class, 0);
            v551[0] = v546;
            v557 = Long.valueOf();
            v551[1] = v557;
            v558 = Long.valueOf();
            v551[2] = v558;
            v562 = InternalUtil.invokeSpread();
            if (v562 == 0) {
                // goto LABEL_648;
            }
            Throw();
            // label LABEL_522:
            v565 = NativeSupport.exceptionOccurred();
            // label LABEL_543:
            v406 = env;
            if (Pl.class == 0) {
                // goto LABEL_613;
            }
            if ((NativeSupport.raw(a1, v565, Pl.class)) == 0) {
                // goto LABEL_614;
            }
            // goto LABEL_546;
            // label LABEL_542:
            v565 = NativeSupport.raw(a1);
            // goto LABEL_543;
            // goto LABEL_541;
            v594 = NativeSupport.raw(a1);
            // label LABEL_740:
            if ((v594 instanceof Pl) != 0) {
                // label LABEL_546:
                if (((int)(NativeSupport.raw(32053, v808))) == 0) {
                    v613 = Object.lookup();
                    return null;
                    v615 = new Class[3];
                    v615[0] = MethodHandles.Lookup.class;
                    v615[1] = String.class;
                    v615[2] = MethodType.class;
                    v622 = MethodType.methodType();
                    return null;
                    v613.findStatic();
                    return null;
                    v627 = new Class[3];
                    v627[0] = Object.class;
                    v627[1] = Long.TYPE;
                    v627[2] = Long.TYPE;
                    v636 = MethodType.methodType();
                    v638 = new Object[3];
                    v638[0] = v613;
                    v638[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                    v638[2] = v636;
                    v808 = InternalUtil.invokeMethodHandle();
                    v808 = InternalUtil.spreadOf();
                    v644 = NewGlobalRef(v808);
                    v808 = sub_46EF4360ED20(a1, 32053, v644);
                }
                v598 = new Object[3];
                v598[0] = v594;
                v603 = Long.valueOf();
                v598[1] = v603;
                v604 = Long.valueOf();
                v598[2] = v604;
                v608 = InternalUtil.invokeSpread();
                if (v608 != 0) {
                    // label LABEL_557:
                    v609 = env;
                    // label LABEL_615:
                    NativeSupport.raw(a1);
                    return null;
                }
                // goto LABEL_558;
            }
            // label LABEL_742:
            v609 = env;
            // goto LABEL_615;
            // goto LABEL_647;
            v534 = env;
            v768 = NativeSupport.raw(a1, 3, Object.class, 0, v535);
            v768[0] = v517;
            v768[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v768[2] = v545;
            v808 = InternalUtil.invokeMethodHandle();
            v808 = InternalUtil.spreadOf();
            v774 = NewGlobalRef(v808);
            v808 = sub_46EF4360ED20(a1, 32049, v774);
            // label LABEL_465:
            v503 = env;
            v504 = NativeSupport.raw(a1, 3, Object.class, 0);
            v504[0] = v608;
            v510 = Long.valueOf();
            v504[1] = v510;
            v511 = Long.valueOf();
            v504[2] = v511;
            v515 = InternalUtil.invokeSpread();
            if (v515 != 0) {
                Throw();
            } else {
                v742 = env;
                if (NullPointerException.class == 0) {
                    v518 = NativeSupport.raw(a1);
                    // goto LABEL_502;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_481;
            // goto LABEL_501;
            // goto LABEL_500;
            v546 = NativeSupport.raw(a1);
            // goto LABEL_729;
            // label LABEL_647:
            NativeSupport.exceptionOccurred();
            // goto LABEL_598;
            v488 = env;
            v758 = NativeSupport.raw(a1, 3, Object.class, 0, v489);
            v758[0] = v470;
            v758[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v758[2] = v499;
            v808 = InternalUtil.invokeMethodHandle();
            v808 = InternalUtil.spreadOf();
            v764 = NewGlobalRef(v808);
            v808 = sub_46EF4360ED20(a1, 32048, v764);
            // label LABEL_424:
            v456 = env;
            v457 = NativeSupport.raw(a1, 3, Object.class, 0);
            v457[0] = v515;
            v463 = Long.valueOf();
            v457[1] = v463;
            v464 = Long.valueOf();
            v457[2] = v464;
            v468 = InternalUtil.invokeSpread();
            if (v468 != 0) {
                Throw();
            } else {
                v702 = env;
                if (NullPointerException.class == 0) {
                    v471 = NativeSupport.raw(a1);
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_440;
            // goto LABEL_460;
            // goto LABEL_459;
            v500 = NativeSupport.raw(a1);
            // goto LABEL_718;
            v440 = env;
            v748 = NativeSupport.raw(a1, 3, Object.class, 0, v441);
            v748[0] = v422;
            v748[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v748[2] = v451;
            v808 = InternalUtil.invokeMethodHandle();
            v808 = InternalUtil.spreadOf();
            v754 = NewGlobalRef(v808);
            v808 = sub_46EF4360ED20(a1, 32045, v754);
            // goto LABEL_382;
            // goto LABEL_418;
            v452 = NativeSupport.raw(a1);
            // goto LABEL_708;
        }
        v809 = v468.sI();
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (JZ.class == 0) {
            // goto LABEL_378;
        }
        if (JZ.class == 0) {
            // goto LABEL_378;
        }
        v42 = env;
        if (JZ.L == 0) {
            // goto LABEL_399;
        }
        v810 = NativeSupport.raw(a1, JZ.class, JZ.L);
        if (NativeSupport.hasException()) {
            // label LABEL_378:
            v403 = NativeSupport.exceptionOccurred();
            // goto LABEL_379;
        }
        if ((v809 != v810) || (Pl.class == 0)) {
            return null;
        }
        if (self == 0) {
            v646 = env;
            if (NullPointerException.class == 0) {
                v647 = NativeSupport.raw(a1);
                // label LABEL_593:
                v649 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_598:
                    // goto LABEL_614;
                }
                if ((NativeSupport.raw(a1, v647, Pl.class)) == 0) {
                    if ((v647 instanceof Pl) == 0) {
                        // goto LABEL_614;
                    }
                    // label LABEL_463:
                    // goto LABEL_464;
                }
                // goto LABEL_422;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_592;
            }
        }
        // label LABEL_592:
        v647 = NativeSupport.exceptionOccurred();
        // goto LABEL_593;
        if ((v22 > 0) && (v809 == 0)) {
            if (v647 == 0) {
                return null;
            }
            v809 = Pl.class.d();
            // goto LABEL_55;
            // goto LABEL_522;
            // label LABEL_648:
            v700 = env;
            if (NullPointerException.class == 0) {
                v565 = NativeSupport.raw(a1);
                // goto LABEL_543;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_522;
            // goto LABEL_522;
        }
        // label LABEL_55:
        if (self == 0) {
            v652 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_683;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_603;
            }
        }
        if (kQ.class == 0) {
            // goto LABEL_603;
        }
        if (self.p == 0) {
            // goto LABEL_603;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        if (((int)(NativeSupport.raw(32054, v808))) != 0) {
            // goto LABEL_60;
        }
        if (Object.class == 0) {
            // goto LABEL_603;
        }
        if (lookup == 0) {
            // goto LABEL_603;
        }
        v704 = Object.lookup();
        // goto LABEL_603;
        v47 = env;
        if (Class.class == 0) {
            // goto LABEL_689;
        }
        v706 = NativeSupport.raw(a1, 3, Class.class, 0);
        v47 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_689;
        }
        NativeSupport.raw(a1, v706, 0, MethodHandles.Lookup.class);
        v47 = env;
        if (String.class == 0) {
            // goto LABEL_689;
        }
        NativeSupport.raw(a1, v706, 1, String.class);
        v47 = env;
        if (MethodType.class == 0) {
            // goto LABEL_689;
        }
        NativeSupport.raw(a1, v706, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_603;
        }
        v713 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        // goto LABEL_603;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_603;
        }
        v715 = env;
        if (self.findStatic == 0) {
            v653 = NativeSupport.raw(a1);
            // label LABEL_604:
            v406 = env;
            if ((NativeSupport.raw(a1, v653, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(32056, v808))) == 0) {
                    v667 = Object.lookup();
                    return null;
                    v669 = new Class[3];
                    v669[0] = MethodHandles.Lookup.class;
                    v669[1] = String.class;
                    v669[2] = MethodType.class;
                    v676 = MethodType.methodType();
                    return null;
                    v667.findStatic();
                    return null;
                    v681 = new Class[3];
                    v681[0] = Object.class;
                    v681[1] = Long.TYPE;
                    v681[2] = Long.TYPE;
                    v690 = MethodType.methodType();
                    v692 = new Object[3];
                    v692[0] = v667;
                    v692[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                    v692[2] = v690;
                    v808 = InternalUtil.invokeMethodHandle();
                    v808 = InternalUtil.spreadOf();
                    v698 = NewGlobalRef(v808);
                    v808 = sub_46EF4360ED20(a1, 32056, v698);
                }
                v657 = new Object[3];
                v657[0] = v653;
                v662 = Long.valueOf();
                v657[1] = v662;
                v663 = Long.valueOf();
                v657[2] = v663;
                v746 = InternalUtil.invokeSpread();
                if (v746 == 0) {
                    // label LABEL_697:
                    // goto LABEL_560;
                }
                // goto LABEL_557;
            }
            // label LABEL_614:
            v609 = env;
            // goto LABEL_615;
            // label LABEL_613:
            NativeSupport.raw(a1);
            // goto LABEL_614;
        }
        NativeSupport.raw(a1, "c");
        v823 = v704.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        if (Boolean.class == 0) {
            // goto LABEL_603;
        }
        v652 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_683:
            v653 = NativeSupport.raw(a1);
            // goto LABEL_604;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v47 = env;
        if (Class.class == 0) {
            // goto LABEL_689;
        }
        v722 = NativeSupport.raw(a1, 4, Class.class, 0);
        v47 = env;
        if (Object.class == 0) {
            // goto LABEL_689;
        }
        NativeSupport.raw(a1, v722, 0, Object.class);
        v722[1] = Object.class;
        if (Long.class == 0) {
            // label LABEL_603:
            v653 = NativeSupport.exceptionOccurred();
            // goto LABEL_604;
        }
        v652 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_683;
        }
        v729 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v722[2] = v729;
        v722[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_603;
        }
        v732 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        v47 = env;
        if (Object.class == 0) {
            // goto LABEL_689;
        }
        v734 = NativeSupport.raw(a1, 3, Object.class, 0, v722, v713);
        v734[0] = v704;
        v735 = &aBxes[1];
        v734[1] = v735;
        v734[2] = v732;
        if (InternalUtil.class == 0) {
            // goto LABEL_603;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_603;
        }
        v808 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_603;
        }
        v808 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        v740 = NewGlobalRef(v808);
        v808 = sub_46EF4360ED20(a1, 32054, v740);
        // label LABEL_60:
        v47 = env;
        if (Object.class == 0) {
            // label LABEL_689:
            v653 = NativeSupport.raw(a1);
            // goto LABEL_604;
        }
        v48 = NativeSupport.raw(a1, 4, Object.class, 0);
        v48[0] = v746;
        v48[1] = 0xBF6239C5AD307F15;
        if (Long.class == 0) {
            // goto LABEL_603;
        }
        if (Long.class == 0) {
            // goto LABEL_603;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_603;
        }
        v54 = Long.valueOf();
        v48[2] = v54;
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        v55 = Long.valueOf();
        v48[3] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_603;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_603;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_603;
        }
        v59 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        if (Boolean.class == 0) {
            // goto LABEL_603;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_603;
        }
        v809 = (int)(v59.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        if (((int)v809) != 0) {
            return null;
        }
        if (Pl.class == 0) {
            // goto LABEL_697;
        }
        v809 = Pl.class.d();
        if (((int)(NativeSupport.raw(32057, v808))) == 0) {
            v63 = Object.lookup();
            return null;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            return null;
            v822 = v63.findStatic();
            v80 = new Class[3];
            v80[0] = Object.class;
            v80[1] = Long.TYPE;
            v80[2] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v63;
            v92 = &aBxes[1];
            v91[1] = v92;
            v91[2] = v89;
            v808 = InternalUtil.invokeMethodHandle();
            v808 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v808);
            v808 = sub_46EF4360ED20(a1, 32057, v97);
        }
        v99 = new Object[3];
        v99[0] = v809;
        v104 = Long.valueOf();
        v99[1] = v104;
        v105 = Long.valueOf();
        v99[2] = v105;
        v109 = InternalUtil.invokeSpread();
        v809 = v109.intValue();
        v114 = env;
        v810 = NativeSupport.raw(a1, self);
        if (((int)(NativeSupport.raw(32059, v808))) == 0) {
            v116 = Object.lookup();
            return null;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v125 = MethodType.methodType();
            return null;
            v824 = v116.findStatic();
            v133 = new Class[3];
            v133[0] = Object.class;
            v133[1] = Long.TYPE;
            v133[2] = Long.TYPE;
            v142 = MethodType.methodType();
            v144 = new Object[3];
            v144[0] = v116;
            v145 = &aBxes[1];
            v144[1] = v145;
            v144[2] = v142;
            v808 = InternalUtil.invokeMethodHandle();
            v808 = InternalUtil.spreadOf();
            v150 = NewGlobalRef(v808);
            v808 = sub_46EF4360ED20(a1, 32059, v150);
        }
        v152 = new Object[3];
        v152[0] = v810;
        v157 = Long.valueOf();
        v152[1] = v157;
        v158 = Long.valueOf();
        v152[2] = v158;
        v162 = InternalUtil.invokeSpread();
        v810 = v162.intValue();
        v164 = (double)(((int)v809) - ((int)v810));
        v165 = v164 * 9.09090909090909;
        v167 = new kj();
        if (v167 != 0) {
            if (self == 0) {
            }
            v171 = new cw();
            if (v171 != 0) {
                if (((int)(NativeSupport.raw(32060, v808))) == 0) {
                    v173 = Object.lookup();
                    return null;
                    v175 = new Class[3];
                    v175[0] = MethodHandles.Lookup.class;
                    v175[1] = String.class;
                    v175[2] = MethodType.class;
                    v182 = MethodType.methodType();
                    return null;
                    v173.findStatic();
                    return null;
                    v187 = new Class[2];
                    v187[0] = Long.TYPE;
                    v187[1] = Long.TYPE;
                    v195 = MethodType.methodType();
                    v197 = new Object[3];
                    v197[0] = v173;
                    v197[1] = "S";
                    v197[2] = v195;
                    v808 = InternalUtil.invokeMethodHandle();
                    v808 = InternalUtil.spreadOf();
                    v203 = NewGlobalRef(v808);
                    v808 = sub_46EF4360ED20(a1, 32060, v203);
                }
                v205 = new Object[2];
                v210 = Long.valueOf();
                v205[0] = v210;
                v211 = Long.valueOf();
                v205[1] = v211;
                v215 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(32062, v808))) == 0) {
                    v217 = Object.lookup();
                    return null;
                    v219 = new Class[3];
                    v219[0] = MethodHandles.Lookup.class;
                    v219[1] = String.class;
                    v219[2] = MethodType.class;
                    v226 = MethodType.methodType();
                    return null;
                    v822 = v217.findStatic();
                    v234 = new Class[3];
                    v234[0] = Object.class;
                    v234[1] = Long.TYPE;
                    v234[2] = Long.TYPE;
                    v243 = MethodType.methodType();
                    v245 = new Object[3];
                    v245[0] = v217;
                    v246 = &aBxes[1];
                    v245[1] = v246;
                    v245[2] = v243;
                    v808 = InternalUtil.invokeMethodHandle();
                    v808 = InternalUtil.spreadOf();
                    v249 = NewGlobalRef(v808);
                    v808 = sub_46EF4360ED20(a1, 32062, v249);
                }
                v251 = new Object[3];
                v251[0] = v809;
                v256 = Long.valueOf();
                v251[1] = v256;
                v257 = Long.valueOf();
                v251[2] = v257;
                v261 = InternalUtil.invokeSpread();
                v815 = v261.intValue();
                if (((int)(NativeSupport.raw(32063, v808))) == 0) {
                    v264 = Object.lookup();
                    return null;
                    v266 = new Class[3];
                    v266[0] = MethodHandles.Lookup.class;
                    v266[1] = String.class;
                    v266[2] = MethodType.class;
                    v273 = MethodType.methodType();
                    return null;
                    v822 = v264.findStatic();
                    v281 = new Class[3];
                    v281[0] = Object.class;
                    v281[1] = Long.TYPE;
                    v281[2] = Long.TYPE;
                    v290 = MethodType.methodType();
                    v292 = new Object[3];
                    v292[0] = v264;
                    v293 = &aBxes[1];
                    v292[1] = v293;
                    v292[2] = v290;
                    v808 = InternalUtil.invokeMethodHandle();
                    v808 = InternalUtil.spreadOf();
                    v296 = NewGlobalRef(v808);
                    v808 = sub_46EF4360ED20(a1, 32063, v296);
                }
                v298 = new Object[3];
                v298[0] = v809;
                v303 = Long.valueOf();
                v298[1] = v303;
                v304 = Long.valueOf();
                v298[2] = v304;
                v308 = InternalUtil.invokeSpread();
                v816 = v308.intValue();
                if (((int)(NativeSupport.raw(32065, v808))) == 0) {
                    v311 = Object.lookup();
                    return null;
                    v313 = new Class[3];
                    v313[0] = MethodHandles.Lookup.class;
                    v313[1] = String.class;
                    v313[2] = MethodType.class;
                    v320 = MethodType.methodType();
                    return null;
                    v821 = v311.findStatic();
                    v328 = new Class[3];
                    v328[0] = Object.class;
                    v328[1] = Long.TYPE;
                    v328[2] = Long.TYPE;
                    v337 = MethodType.methodType();
                    v339 = new Object[3];
                    v339[0] = v311;
                    v340 = &aBxes[1];
                    v339[1] = v340;
                    v339[2] = v337;
                    v808 = InternalUtil.invokeMethodHandle();
                    v808 = InternalUtil.spreadOf();
                    v343 = NewGlobalRef(v808);
                    v808 = sub_46EF4360ED20(a1, 32065, v343);
                }
                v345 = new Object[3];
                v345[0] = v809;
                v350 = Long.valueOf();
                v345[1] = v350;
                v351 = Long.valueOf();
                v345[2] = v351;
                v355 = InternalUtil.invokeSpread();
                v817 = v355.intValue();
                v819 = 0;
                if (v171 == 0) {
                    // goto LABEL_743;
                }
                super.<init>(v215);
                v812 = List.of(v171);
                if (Pl.class == 0) {
                    // goto LABEL_743;
                }
                v813 = Pl.class.a();
                if (v167 != 0) {
                    super.<init>(self.p);
                    return null;
                }
                // label LABEL_743:
                // label LABEL_560:
            }
        }
    }

    // native EA: 0x46ef3bb852e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Q(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallNonvirtualVoidMethodA x2, CallObjectMethodA x2, CallStaticObjectMethodA x2, CallVoidMethodA x2, ExceptionCheck x229, ExceptionClear x182, ExceptionOccurred x211, GetArrayLength x2, GetIntField x2, GetObjectArrayElement x2, GetObjectField x10, GetStaticLongField x1, GetStaticObjectField x47, IsInstanceOf x180, NewGlobalRef x18, NewObjectArray x74, NewStringUTF x36, SetObjectArra
        return;
    }

    // native EA: 0x46ef3bb95840  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void b(Object[] arg0) {
            byte v8;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v41;
            long v53;
            long v55;
            long v57;
            long v59;
            long v67;
            long v69;
            long v76;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v108;
            long v109;
            long v111;
            long v114;
            long v116;
            long v118;
            long v125;
            long v130;
            long v139;
            long v141;
            long v147;
            long v149;
            long v154;
            long v155;
            long v159;
            long v161;
            int v164;
            long v172;
            byte v174;
            long v176;
            long v177;
            long v179;
            long v181;
            long v187;
            long v196;
            long v203;
            long v205;
            long v211;
            long v213;
            long v217;
            long v221;
            long v225;
            long v230;
            long v237;
            long v239;
            long v246;
            long v254;
            long v264;
            long v266;
            long v267;
            long v272;
            long v274;
            long v278;
            long v282;
            long v285;
            long v288;
            long v290;
            long v296;
            long v301;
            long v317;
            long v319;
            long v323;
            long v325;
            long v329;
            long v333;
            long v338;
            long v339;
            long v343;
            long v349;
            long v352;
            long v354;
            long v355;
            long v358;
            long v362;
            long v364;
            byte v368;
            long v369;
            long v373;
            long v374;
            long v379;
            long v381;
            long v384;
            long v386;
            long v392;
            long v395;
            long v397;
            long v403;
            long v404;
            long v408;
            long v410;
            long v413;
            long v415;
            long v422;
            long v427;
            long v436;
            long v438;
            long v444;
            long v446;
            long v451;
            long v452;
            long v456;
            long v461;
            long v468;
            long v469;
            long v470;
            long v471;
            long v472;
            long v473;
            long v476;
            long v477;
            long v478;
            long v479;

        v471 = 0;
        if (arg0 == 0) {
            // goto LABEL_90;
        }
        if (arg0.length <= 0) {
            // goto LABEL_90;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_90:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_383;
        }
        v470 = arg0[0].longValue();
        v471 = 2;
        if (arg0 == 0) {
            // goto LABEL_383;
        }
        if ((((int)v471) >= arg0.length) || (((int)v471) < 0)) {
            // goto LABEL_92;
        }
        v470 = arg0[v471];
        if ((v470 instanceof Em) == 0) {
            // label LABEL_93:
            // goto LABEL_384;
        }
        v471 = 1;
        if (arg0 == 0) {
            // goto LABEL_383;
        }
        if ((((int)v471) >= arg0.length) || (((int)v471) < 0)) {
            // label LABEL_92:
            // goto LABEL_384;
        }
        v470 = arg0[v471];
        if ((v470 instanceof wX) == 0) {
            // goto LABEL_93;
        }
        v22 = kQ.a ^ v470;
        if (((int)(NativeSupport.raw(32068, v468))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            v67.findStatic();
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v67;
            v95[1] = "i";
            v95[2] = v93;
            v468 = InternalUtil.invokeMethodHandle();
            v468 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 32068, v101);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v469 = v34.intValue();
        v472 = self.m;
        if (self.y == 0) {
            // goto LABEL_383;
        }
        v471 = self.y.J(v472);
        if (self == 0) {
        }
        self.y = v471;
        v41 = new o_();
        if (v41 == 0) {
            return;
        }
        if (self == 0) {
        }
        if (self.w == 0) {
            // goto LABEL_383;
        }
        v472 = self.w.p(v470);
        if (self == 0) {
        }
        if (self == 0) {
        }
        if (self == 0) {
        }
        if (v41 == 0) {
            // goto LABEL_383;
        }
        super.<init>(v472);
        v55 = env;
        v470 = NativeSupport.raw(a1, v53, o_.j);
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        if (v470 == v470) {
            if (self == 0) {
                v57 = env;
                if (NullPointerException.class == 0) {
                    v59 = NativeSupport.raw(a1);
                    // label LABEL_146:
                    v114 = env;
                    if ((NativeSupport.raw(a1, v59, Pl.class)) != 0) {
                        // goto LABEL_148;
                    }
                    // goto LABEL_500;
                    // label LABEL_427:
                    NativeSupport.raw(a1);
                    // goto LABEL_500;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_86;
                }
            }
            // label LABEL_86:
            v59 = NativeSupport.exceptionOccurred();
            // goto LABEL_146;
        }
        v478 = 0;
        v470 = v469;
        if (v469 == 0) {
            // goto LABEL_205;
        }
        // goto LABEL_505;
        v161 = env;
        if (NullPointerException.class == 0) {
            v109 = NativeSupport.raw(a1);
            v172 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_430;
            }
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                v174 = v109 instanceof Pl;
                // goto LABEL_457;
            }
            // label LABEL_391:
            if (((int)(NativeSupport.raw(32078, v468))) != 0) {
                // goto LABEL_437;
            }
            if (Object.class == 0) {
                // goto LABEL_453;
            }
            if (lookup == 0) {
                // goto LABEL_453;
            }
            v352 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            // goto LABEL_453;
            v354 = env;
            if (Class.class == 0) {
                // goto LABEL_450;
            }
            v355 = NativeSupport.raw(a1, 3, Class.class, 0);
            v354 = env;
            // label LABEL_450:
            v369 = NativeSupport.raw(a1);
            // goto LABEL_455;
            NativeSupport.raw(a1, v355, 2, v358);
            if (methodType == 0) {
                // goto LABEL_453;
            }
            v362 = Object.methodType();
            if (NativeSupport.hasException()) {
                // label LABEL_406:
                v109 = NativeSupport.exceptionOccurred();
                v114 = env;
                if (Pl.class == 0) {
                    // goto LABEL_427;
                }
                v368 = NativeSupport.raw(a1, v109, Pl.class);
                // goto LABEL_410;
            }
            // goto LABEL_453;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_453;
            }
            v364 = env;
            if (self.findStatic == 0) {
                v369 = NativeSupport.raw(a1);
                // goto LABEL_455;
            }
            v461 = NativeSupport.raw(a1, "c");
            v352.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            v373 = env;
            v374 = NativeSupport.raw(a1, 3, Class.class, 0, v461, v362, MethodHandles.Lookup.class, v468);
            v373 = env;
            NativeSupport.raw(a1, v374, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_426;
            }
            v379 = env;
            if (Long.TYPE == 0) {
                v392 = NativeSupport.raw(a1);
                // goto LABEL_433;
            }
            v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v374[1] = v381;
            v374[2] = Long.TYPE;
            // label LABEL_426:
            // label LABEL_433:
            if ((v392 instanceof Pl) == 0) {
                Throw(v392);
                return;
            }
            // goto LABEL_459;
            v373 = env;
            v386 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
            v386[0] = v352;
            v386[1] = "i";
            v386[2] = v384;
            if (InternalUtil.class == 0) {
                // goto LABEL_426;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_426;
            }
            v468 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_426;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_426;
            }
            v468 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_426;
            }
            v395 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 32078, v395);
            // label LABEL_437:
            v354 = env;
            v397 = NativeSupport.raw(a1, 3, Object.class, 0);
            v397[0] = v392;
            v403 = Long.valueOf();
            v397[1] = v403;
            v404 = Long.valueOf();
            v397[2] = v404;
            v408 = InternalUtil.invokeSpread();
            if (v408 != 0) {
                Throw();
            } else {
                v410 = env;
                if (NullPointerException.class == 0) {
                    v369 = NativeSupport.raw(a1);
                    // label LABEL_455:
                    v111 = env;
                    v174 = NativeSupport.raw(a1, v369, Pl.class);
                    // label LABEL_457:
                    if (v174 == 0) {
                        // goto LABEL_500;
                    }
                    // goto LABEL_458;
                    // label LABEL_499:
                    NativeSupport.raw(a1);
                    // goto LABEL_500;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_453:
            v369 = NativeSupport.exceptionOccurred();
            // goto LABEL_455;
            // goto LABEL_450;
            v392 = NativeSupport.raw(a1);
            // goto LABEL_433;
            v109 = NativeSupport.exceptionOccurred();
            // label LABEL_430:
            // goto LABEL_500;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_505:
        if (v408.L != 0) {
            v469 = v408.L.Z();
            if (v22 < 2) {
                v164 = -(v22 != 1);
            }
            v470 = v164;
            if (v22 >= 2) {
                if (((int)v469) > 0) {
                    // label LABEL_205:
                    if (self == 0) {
                    }
                    if (self.L == 0) {
                        // goto LABEL_383;
                    }
                    // goto LABEL_265;
                }
                v469 = 26848;
            }
            v470 = v22 ^ 0x1BB9CD6C6FB635C8;
            if (((int)(NativeSupport.raw(32081, v468))) == 0) {
                v179 = Object.lookup();
                return;
                v181 = new Class[3];
                v181[0] = MethodHandles.Lookup.class;
                v181[1] = String.class;
                v181[2] = MethodType.class;
                v187 = MethodType.methodType();
                return;
                v479 = v179.findStatic();
                v196 = new Class[2];
                v196[0] = Integer.TYPE;
                v196[1] = Long.TYPE;
                v203 = MethodType.methodType();
                v205 = new Object[3];
                v205[0] = v179;
                v205[1] = "m";
                v205[2] = v203;
                v468 = InternalUtil.invokeMethodHandle();
                v468 = InternalUtil.spreadOf();
                v211 = NewGlobalRef(v468);
                v468 = sub_46EF4360ED20(a1, 32081, v211);
            }
            v213 = new Object[2];
            v217 = Integer.valueOf();
            v213[0] = v217;
            v221 = Long.valueOf();
            v213[1] = v221;
            v225 = InternalUtil.invokeSpread();
            // label LABEL_265:
            v469 = v225.intValue();
            v479 = v469;
            if (self == 0) {
            }
            v230 = new WH();
            if (v230 == 0) {
                return;
            }
            if (self == 0) {
            }
            if (v230 != 0) {
                super.<init>(v41);
                v472 = 31201;
                v473 = v22 ^ 0x500D1373E4DE7B75;
                if (((int)(NativeSupport.raw(32082, v468))) == 0) {
                    v237 = Object.lookup();
                    return;
                    v239 = new Class[3];
                    v239[0] = MethodHandles.Lookup.class;
                    v239[1] = String.class;
                    v239[2] = MethodType.class;
                    v246 = MethodType.methodType();
                    return;
                    v477 = v237.findStatic();
                    v254 = new Class[2];
                    v254[0] = Integer.TYPE;
                    v254[1] = Long.TYPE;
                    v264 = MethodType.methodType();
                    v266 = new Object[3];
                    v266[0] = v237;
                    v267 = &aBxes[3];
                    v266[1] = v267;
                    v266[2] = v264;
                    v468 = InternalUtil.invokeMethodHandle();
                    v468 = InternalUtil.spreadOf();
                    v272 = NewGlobalRef(v468);
                    v468 = sub_46EF4360ED20(a1, 32082, v272);
                }
                v274 = new Object[2];
                v278 = Integer.valueOf();
                v274[0] = v278;
                v282 = Long.valueOf();
                v274[1] = v282;
                v285 = InternalUtil.invokeSpread();
                v472 = v285.longValue();
                v473 = ((int)v479) << v478;
                if (((int)(NativeSupport.raw(32084, v468))) == 0) {
                    v288 = Object.lookup();
                    return;
                    v290 = new Class[3];
                    v290[0] = MethodHandles.Lookup.class;
                    v290[1] = String.class;
                    v290[2] = MethodType.class;
                    v296 = MethodType.methodType();
                    return;
                    v476 = v288.findStatic();
                    return;
                    v301 = new Class[4];
                    v301[0] = Long.TYPE;
                    v301[1] = Integer.TYPE;
                    v301[2] = Long.TYPE;
                    v301[3] = Long.TYPE;
                    v317 = MethodType.methodType();
                    v319 = new Object[3];
                    v319[0] = v288;
                    v319[1] = "i";
                    v319[2] = v317;
                    v468 = InternalUtil.invokeMethodHandle();
                    v468 = InternalUtil.spreadOf();
                    v323 = NewGlobalRef(v468);
                    v468 = sub_46EF4360ED20(a1, 32084, v323);
                }
                v325 = new Object[4];
                v329 = Long.valueOf();
                v325[0] = v329;
                v333 = Integer.valueOf();
                v325[1] = v333;
                v338 = Long.valueOf();
                v325[2] = v338;
                v339 = Long.valueOf();
                v325[3] = v339;
                v343 = InternalUtil.invokeSpread();
                if (self.v != 0) {
                    self.v.s(v230);
                    self.q = v470;
                    return;
                }
            }
            // label LABEL_383:
            // label LABEL_384:
            return;
        } else {
            v176 = env;
            if (NullPointerException.class == 0) {
                v177 = NativeSupport.raw(a1);
                // label LABEL_389:
                v349 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_500;
                }
                if ((NativeSupport.raw(a1, v177, Pl.class)) == 0) {
                    v368 = v177 instanceof Pl;
                    // label LABEL_410:
                    if (v368 == 0) {
                        // goto LABEL_500;
                    }
                    // label LABEL_458:
                    // label LABEL_459:
                    if (((int)(NativeSupport.raw(32079, v468))) == 0) {
                        v413 = Object.lookup();
                        return;
                        v415 = new Class[3];
                        v415[0] = MethodHandles.Lookup.class;
                        v415[1] = String.class;
                        v415[2] = MethodType.class;
                        v422 = MethodType.methodType();
                        return;
                        v413.findStatic();
                        return;
                        v427 = new Class[3];
                        v427[0] = Object.class;
                        v427[1] = Long.TYPE;
                        v427[2] = Long.TYPE;
                        v436 = MethodType.methodType();
                        v438 = new Object[3];
                        v438[0] = v413;
                        v438[1] = "i";
                        v438[2] = v436;
                        v468 = InternalUtil.invokeMethodHandle();
                        v468 = InternalUtil.spreadOf();
                        v444 = NewGlobalRef(v468);
                        v468 = sub_46EF4360ED20(a1, 32079, v444);
                    }
                    v446 = new Object[3];
                    v446[0] = v177;
                    v451 = Long.valueOf();
                    v446[1] = v451;
                    v452 = Long.valueOf();
                    v446[2] = v452;
                    v456 = InternalUtil.invokeSpread();
                    if (v456 != 0) {
                        // goto LABEL_187;
                    }
                    return;
                }
                // goto LABEL_391;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v177 = NativeSupport.exceptionOccurred();
        // goto LABEL_389;
        v108 = NativeSupport.raw(a1);
        v111 = env;
        if ((NativeSupport.raw(a1, v108, Pl.class)) != 0) {
            // label LABEL_148:
            if (((int)(NativeSupport.raw(32074, v468))) == 0) {
                v116 = Object.lookup();
                return;
                v118 = new Class[3];
                v118[0] = MethodHandles.Lookup.class;
                v118[1] = String.class;
                v118[2] = MethodType.class;
                v125 = MethodType.methodType();
                return;
                v116.findStatic();
                return;
                v130 = new Class[3];
                v130[0] = Object.class;
                v130[1] = Long.TYPE;
                v130[2] = Long.TYPE;
                v139 = MethodType.methodType();
                v141 = new Object[3];
                v141[0] = v116;
                v141[1] = "i";
                v141[2] = v139;
                v468 = InternalUtil.invokeMethodHandle();
                v468 = InternalUtil.spreadOf();
                v147 = NewGlobalRef(v468);
                v468 = sub_46EF4360ED20(a1, 32074, v147);
            }
            v149 = new Object[3];
            v149[0] = v108;
            v154 = Long.valueOf();
            v149[1] = v154;
            v155 = Long.valueOf();
            v149[2] = v155;
            v159 = InternalUtil.invokeSpread();
            if (v159 != 0) {
                // label LABEL_187:
                Throw();
                return;
            }
            // goto LABEL_383;
            return;
        }
        // label LABEL_500:
        Throw(v108);
        return;
        // goto LABEL_499;
    }

    // native EA: 0x46ef3bb9b220  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void s(Object[] arg0) {
            byte v13;
            long v20;
            long v25;
            long v26;
            long v30;
            int v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v48;
            long v53;
            long v54;
            long v58;
            long v61;
            long v67;
            long v68;
            long v71;
            long v74;
            long v76;
            long v82;
            long v89;
            long v106;
            long v108;
            long v109;
            long v112;
            long v115;
            long v120;
            long v122;
            long v123;
            long v128;
            long v129;
            long v133;
            double v135;
            long v139;
            double v140;
            long v141;
            long v144;
            long v147;
            long v152;
            long v159;
            long v165;
            long v168;
            long v170;
            long v176;
            long v179;
            long v181;
            long v184;
            long v189;
            long v199;
            long v202;
            long v211;
            long v213;
            long v214;
            long v219;
            long v222;
            long v225;
            long v230;
            long v237;
            long v240;
            long v248;
            long v250;
            long v251;
            long v254;
            long v257;
            long v263;
            long v270;
            long v273;
            long v282;
            long v284;
            long v285;
            long v288;
            long v291;
            long v296;
            long v299;
            long v301;
            long v308;
            long v317;
            long v324;
            long v326;
            long v332;
            long v334;
            long v338;
            long v342;
            long v346;
            int v348;
            long v390;
            long v394;
            byte v397;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v485;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_127:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_127;
        }
        if (arg0[0] == 0) {
            // goto LABEL_413;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(32085, v477))) == 0) {
            v482 = Object.lookup();
            return;
            v144 = new Class[3];
            v147 = env;
            NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
            v144[1] = String.class;
            v144[2] = MethodType.class;
            v152 = MethodType.methodType();
            v482.findStatic();
            v159 = new Class[2];
            v165 = GetStaticObjectField(Long.class);
            v159[0] = v165;
            v159[1] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[3];
            v170[0] = v482;
            v170[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v170[2] = v168;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 32085, v176);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v32 = v30.intValue();
        if (((int)(NativeSupport.raw(32086, v477))) == 0) {
            v179 = Object.lookup();
            return;
            v181 = new Class[3];
            v184 = env;
            NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
            v181[1] = String.class;
            v181[2] = MethodType.class;
            v189 = MethodType.methodType();
            v481 = v179.findStatic();
            v199 = new Class[3];
            v202 = env;
            NativeSupport.raw(a1, v199, 0, Object.class);
            v199[1] = Long.TYPE;
            v199[2] = Long.TYPE;
            v211 = MethodType.methodType();
            v213 = new Object[3];
            v213[0] = v179;
            v214 = &aBxes[1];
            v213[1] = v214;
            v213[2] = v211;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v219 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 32086, v219);
        }
        v35 = new Object[3];
        v35[0] = arg0[1];
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        v480 = v45.intValue();
        if (((int)(NativeSupport.raw(32088, v477))) == 0) {
            v481 = Object.lookup();
            return;
            v222 = new Class[3];
            v225 = env;
            NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
            v222[1] = String.class;
            v222[2] = MethodType.class;
            v230 = MethodType.methodType();
            return;
            v479 = v481.findStatic();
            v237 = new Class[3];
            v240 = env;
            NativeSupport.raw(a1, v237, 0, Object.class);
            v237[1] = Long.TYPE;
            v237[2] = Long.TYPE;
            v248 = MethodType.methodType();
            v250 = new Object[3];
            v250[0] = v481;
            v251 = &aBxes[1];
            v250[1] = v251;
            v250[2] = v248;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v254 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 32088, v254);
        }
        v48 = new Object[3];
        v48[0] = arg0[1];
        v53 = Long.valueOf();
        v48[1] = v53;
        v54 = Long.valueOf();
        v48[2] = v54;
        v58 = InternalUtil.invokeSpread();
        v481 = v58.intValue();
        if (((int)(NativeSupport.raw(32089, v477))) == 0) {
            v478 = Object.lookup();
            v257 = new Class[3];
            v257[0] = MethodHandles.Lookup.class;
            v257[1] = String.class;
            v257[2] = MethodType.class;
            v263 = MethodType.methodType();
            v479 = v478.findStatic();
            v270 = new Class[3];
            v273 = env;
            NativeSupport.raw(a1, v270, 0, Object.class);
            v270[1] = Long.TYPE;
            v270[2] = Long.TYPE;
            v282 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v478;
            v285 = &aBxes[1];
            v284[1] = v285;
            v284[2] = v282;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v288 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 32089, v288);
        }
        v61 = new Object[3];
        v61[0] = arg0[1];
        v67 = Long.valueOf();
        v61[1] = v67;
        v68 = Long.valueOf();
        v61[2] = v68;
        v71 = InternalUtil.invokeSpread();
        v479 = v71.intValue();
        if (((int)(NativeSupport.raw(32090, v477))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v82 = MethodType.methodType();
            return;
            v485 = v74.findStatic();
            v89 = new Class[6];
            v89[0] = Object.class;
            v89[1] = Integer.TYPE;
            v89[2] = Integer.TYPE;
            v89[3] = Integer.TYPE;
            v89[4] = Long.TYPE;
            v89[5] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v74;
            v109 = &aBxes[1];
            v108[1] = v109;
            v108[2] = v106;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 32090, v112);
        }
        v115 = new Object[6];
        v115[0] = self.A;
        v120 = Integer.valueOf();
        v115[1] = v120;
        v122 = Integer.valueOf();
        v115[2] = v122;
        v123 = Integer.valueOf();
        v115[3] = v123;
        v128 = Long.valueOf();
        v115[4] = v128;
        v129 = Long.valueOf();
        v115[5] = v129;
        v133 = InternalUtil.invokeSpread();
        v135 = v133.doubleValue();
        if (v32 == 0) {
            if (kQ.class == 0) {
                // goto LABEL_125;
            }
            v139 = env;
            if (self.H == 0) {
                v141 = NativeSupport.raw(a1);
                // label LABEL_248:
                v291 = env;
                if (Pl.class == 0) {
                    // label LABEL_249:
                    NativeSupport.raw(a1);
                    // label LABEL_417:
                    Throw(v141);
                    return;
                }
                if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
                    v390 = env;
                    // label LABEL_343:
                    v397 = NativeSupport.raw(a1, v141, Pl.class);
                    // goto LABEL_372;
                }
                // goto LABEL_307;
            }
            v140 = double(a1, self, self.H);
            if (NativeSupport.hasException()) {
                // label LABEL_125:
                v141 = NativeSupport.exceptionOccurred();
                // goto LABEL_248;
            }
            if ((v140 + (-14.285714285714286)) <= v135) {
                return;
            }
            if (self == 0) {
                v296 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_369;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
            }
            if (kQ.class == 0) {
                // goto LABEL_368;
            }
            v296 = env;
            if (self.H == 0) {
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, self, self.H);
            if (NativeSupport.hasException()) {
                // label LABEL_368:
                v394 = NativeSupport.exceptionOccurred();
                // goto LABEL_370;
            }
        }
        if (((int)(NativeSupport.raw(32094, v477))) == 0) {
            v299 = Object.lookup();
            return;
            v301 = new Class[3];
            v301[0] = MethodHandles.Lookup.class;
            v301[1] = String.class;
            v301[2] = MethodType.class;
            v308 = MethodType.methodType();
            return;
            v482 = v299.findStatic();
            v317 = new Class[2];
            v317[0] = Integer.TYPE;
            v317[1] = Long.TYPE;
            v324 = MethodType.methodType();
            v326 = new Object[3];
            v326[0] = v299;
            v326[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v326[2] = v324;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v332 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 32094, v332);
        }
        v334 = new Object[2];
        v338 = Integer.valueOf();
        v334[0] = v338;
        v342 = Long.valueOf();
        v334[1] = v342;
        v346 = InternalUtil.invokeSpread();
        v348 = v346.intValue();
        self.G = v348;
    }

    // native EA: 0x46ef3bba0550  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void l(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            boolean v29;
            long v34;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v78;
            long v79;
            long v83;
            long v87;
            long v91;
            long v94;
            long v95;
            long v96;
            long v98;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v116;
            long v118;
            long v125;
            long v127;
            long v132;
            long v133;
            long v138;
            long v140;
            long v143;
            long v144;
            long v146;
            long v148;
            long v153;
            long v154;
            long v158;
            long v161;
            long v163;
            long v170;
            long v175;
            long v184;
            long v186;
            long v192;
            long v194;
            long v196;
            long v199;
            long v202;
            long v204;
            long v212;
            long v217;
            long v219;
            long v221;
            long v227;
            long v229;
            long v231;
            long v237;
            long v241;
            Object[] v247 = new Object[5];
            long v248;
            long v250;

        if (arg0 == 0) {
            // goto LABEL_38;
        }
        if (arg0.length <= 0) {
            // goto LABEL_38;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_38:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_153:
            return;
        }
        v11 = arg0[0].longValue();
        v15 = kQ.a ^ v11;
        if (((int)(NativeSupport.raw(32096, v248))) == 0) {
            v40 = Object.lookup();
            return;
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
            v68[1] = "i";
            v68[2] = v66;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 32096, v74);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = ((int)(v27.intValue())) == 0;
        if (!v29) {
            // goto LABEL_25;
        }
        if (self == 0) {
            v94 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
        }
        if (kQ.class == 0) {
            // goto LABEL_93;
        }
        if (self.G == 0) {
            // goto LABEL_93;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        ++LODWORD(v247[1]);
        self.G = (int)self;
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (((int)(NativeSupport.raw(32098, v248))) != 0) {
            // goto LABEL_73;
        }
        // label LABEL_93:
        v95 = NativeSupport.exceptionOccurred();
        // goto LABEL_94;
        v78 = env;
        if (Class.class == 0) {
            // goto LABEL_215;
        }
        v196 = NativeSupport.raw(a1, 3, Class.class, 0);
        v78 = env;
        // label LABEL_215:
        v95 = NativeSupport.raw(a1);
        // goto LABEL_94;
        NativeSupport.raw(a1, v196, 2, v199);
        if (methodType == 0) {
            // goto LABEL_93;
        }
        v202 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        // goto LABEL_93;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_93;
        }
        v204 = env;
        NativeSupport.raw(a1, "a");
        v250 = v194.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (Integer.class == 0) {
            // goto LABEL_93;
        }
        v94 = env;
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v78 = env;
        if (Class.class == 0) {
            // goto LABEL_215;
        }
        v212 = NativeSupport.raw(a1, 2, Class.class, 0);
        v212[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        v94 = env;
        v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v212[1] = v217;
        if (MethodType.class == 0) {
            // goto LABEL_93;
        }
        v219 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        v78 = env;
        v221 = NativeSupport.raw(a1, 3, Object.class, 0, v212, v202);
        v221[0] = v194;
        v221[1] = "m";
        v221[2] = v219;
        v248 = InternalUtil.invokeMethodHandle();
        v248 = InternalUtil.spreadOf();
        v227 = NewGlobalRef(v248);
        v248 = sub_46EF4360ED20(a1, 32098, v227);
        // label LABEL_73:
        v78 = env;
        v79 = NativeSupport.raw(a1, 2, Object.class, 0);
        v83 = Integer.valueOf();
        v79[0] = v83;
        v87 = Long.valueOf();
        v79[1] = v87;
        v91 = InternalUtil.invokeSpread();
        if (((int)self) <= ((int)(v91.intValue()))) {
            return;
        }
        // label LABEL_25:
        v34 = Long.valueOf(v15 ^ 0x4D6F92457A39);
        // [invalid target] v15 ^ 0x4D6F92457A39[0] = /*value unresolved*/ null;
        self.w(v15 ^ 0x4D6F92457A39);
        return;
        // goto LABEL_153;
        return;
        // goto LABEL_93;
        // goto LABEL_215;
        // goto LABEL_93;
        // goto LABEL_215;
        // label LABEL_214:
        v95 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v95 = NativeSupport.raw(a1);
        // label LABEL_94:
        v98 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1, v95, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(32100, v248))) != 0) {
                // goto LABEL_97;
            }
            if (Object.class == 0) {
                // goto LABEL_117;
            }
            if (lookup == 0) {
                // goto LABEL_117;
            }
            v115 = Object.lookup();
            // goto LABEL_117;
            v101 = env;
            if (Class.class == 0) {
                // goto LABEL_137;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0);
            v101 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_137;
            }
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v101 = env;
            if (String.class == 0) {
                // goto LABEL_137;
            }
            NativeSupport.raw(a1, v118, 1, String.class);
            v101 = env;
            if (MethodType.class == 0) {
                // goto LABEL_137;
            }
            NativeSupport.raw(a1, v118, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_117;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            // goto LABEL_117;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_117;
            }
            v127 = env;
            if (self.findStatic == 0) {
                v116 = NativeSupport.raw(a1);
                // goto LABEL_138;
            }
            v241 = NativeSupport.raw(a1, "c");
            v115.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v132 = env;
            v133 = NativeSupport.raw(a1, 3, Class.class, 0, v241, v125);
            v132 = env;
            NativeSupport.raw(a1, v133, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            v138 = env;
            if (Long.TYPE == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_231;
            }
            v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v133[1] = v140;
            v133[2] = Long.TYPE;
            // label LABEL_136:
            // label LABEL_231:
            if ((v144 instanceof Pl) == 0) {
                Throw(v144);
                return;
            }
            // goto LABEL_141;
            v132 = env;
            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
            v231[0] = v115;
            v231[1] = "i";
            v231[2] = v143;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v237 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 32100, v237);
            // label LABEL_97:
            v101 = env;
            v102 = NativeSupport.raw(a1, 3, Object.class, 0);
            v102[0] = v144;
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_117;
            }
            v108 = Long.valueOf();
            v102[1] = v108;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v109 = Long.valueOf();
            v102[2] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_117;
            }
            v113 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (v113 != 0) {
                Throw();
                // label LABEL_117:
                v116 = NativeSupport.exceptionOccurred();
                // goto LABEL_138;
            }
            v229 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_117;
            v116 = NativeSupport.raw(a1);
            // label LABEL_138:
            v146 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v116, Pl.class)) != 0) {
                    // goto LABEL_140;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_185:
            Throw(v116);
            return;
            // label LABEL_137:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_138;
            // goto LABEL_136;
            v144 = NativeSupport.raw(a1);
            // goto LABEL_231;
            v96 = NativeSupport.exceptionOccurred();
            // label LABEL_111:
            // goto LABEL_185;
        }
        if ((v96 instanceof Pl) == 0) {
            // goto LABEL_185;
        }
        // label LABEL_140:
        // label LABEL_141:
        if (((int)(NativeSupport.raw(32101, v248))) == 0) {
            v161 = Object.lookup();
            return;
            v163 = new Class[3];
            v163[0] = MethodHandles.Lookup.class;
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v170 = MethodType.methodType();
            return;
            v161.findStatic();
            return;
            v175 = new Class[3];
            v175[0] = Object.class;
            v175[1] = Long.TYPE;
            v175[2] = Long.TYPE;
            v184 = MethodType.methodType();
            v186 = new Object[3];
            v186[0] = v161;
            v186[1] = "i";
            v186[2] = v184;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 32101, v192);
        }
        v148 = new Object[3];
        v148[0] = v96;
        v153 = Long.valueOf();
        v148[1] = v153;
        v154 = Long.valueOf();
        v148[2] = v154;
        v158 = InternalUtil.invokeSpread();
        if (v158 != 0) {
            Throw();
            return;
        }
        // goto LABEL_153;
    }

    // native EA: 0x46ef3bba3120  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void w(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v20;
            long v23;
            long v27;
            long v31;
            long v35;
            long v43;
            long v45;
            long v52;
            long v61;
            long v66;
            long v68;
            long v74;
            long v78;

        if (arg0 == 0) {
            // goto LABEL_43;
        }
        if (arg0.length <= 0) {
            // goto LABEL_43;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_43:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_45;
        }
        v11 = arg0[0].longValue();
        v15 = kQ.a ^ v11;
        return;
        v20 = Long.valueOf(v15 ^ 0x71CAF2D963D3);
        // [invalid target] v15 ^ 0x71CAF2D963D3[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.o(v15 ^ 0x71CAF2D963D3);
            if (((int)(NativeSupport.raw(32103, v78))) == 0) {
                v43 = Object.lookup();
                return;
                v45 = new Class[3];
                v45[0] = MethodHandles.Lookup.class;
                v45[1] = String.class;
                v45[2] = MethodType.class;
                v52 = MethodType.methodType();
                return;
                v43.findStatic();
                v61 = new Class[2];
                v61[0] = Integer.TYPE;
                v61[1] = Long.TYPE;
                v66 = MethodType.methodType();
                v68 = new Object[3];
                v68[0] = v43;
                v68[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v68[2] = v66;
                v78 = InternalUtil.invokeMethodHandle();
                v78 = InternalUtil.spreadOf();
                v74 = NewGlobalRef(v78);
                v78 = sub_46EF4360ED20(env, 32103, v74);
            }
            v23 = new Object[2];
            v27 = Integer.valueOf();
            v23[0] = v27;
            v31 = Long.valueOf();
            v23[1] = v31;
            v35 = InternalUtil.invokeSpread();
            self.f = LOBYTE(v35.intValue());
        } else {
            // label LABEL_45:
        }
    }

    // native EA: 0x46ef3bba3fb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void o(Object[] arg0) {
            byte v8;
            long v24;
            long v28;
            long v32;
            long v36;
            int v38;
            long v42;
            long v46;
            long v50;
            long v54;
            int v56;
            long v60;
            long v62;
            long v69;
            long v78;
            long v85;
            long v87;
            long v93;
            long v95;
            long v99;
            long v103;
            long v107;
            int v109;
            long v119;
            long v121;
            long v128;
            long v137;
            long v144;
            long v146;
            long v152;
            long v154;
            long v158;
            long v162;
            long v166;
            int v168;
            long v172;
            long v174;
            long v181;
            long v190;
            long v197;
            long v199;
            long v205;
            long v207;
            long v211;
            long v215;
            long v219;
            int v221;
            long v238;
            long v240;
            long v246;
            long v255;
            long v263;
            long v265;
            long v271;
            long v275;
            long v277;
            long v284;
            long v293;
            long v300;
            long v302;
            long v308;
            long v316;
            long v317;

        if (arg0 == 0) {
            // goto LABEL_242;
        }
        if (arg0.length <= 0) {
            // goto LABEL_242;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_242:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_244;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (self.v != 0) {
            self.v.x();
            self.q = 0;
            self.y = NX.z;
            if (((int)(NativeSupport.raw(32104, v316))) == 0) {
                v238 = Object.lookup();
                return;
                v240 = new Class[3];
                v240[0] = MethodHandles.Lookup.class;
                v240[1] = String.class;
                v240[2] = MethodType.class;
                v246 = MethodType.methodType();
                return;
                v238.findStatic();
                v255 = new Class[2];
                v255[0] = Integer.TYPE;
                v255[1] = Long.TYPE;
                v263 = MethodType.methodType();
                v265 = new Object[3];
                v265[0] = v238;
                v265[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v265[2] = v263;
                v316 = InternalUtil.invokeMethodHandle();
                v316 = InternalUtil.spreadOf();
                v271 = NewGlobalRef(v316);
                v316 = sub_46EF4360ED20(env, 32104, v271);
            }
            v24 = new Object[2];
            v28 = Integer.valueOf();
            v24[0] = v28;
            v32 = Long.valueOf();
            v24[1] = v32;
            v36 = InternalUtil.invokeSpread();
            v38 = v36.intValue();
            self.G = v38;
            self.H = arg0;
            if (((int)(NativeSupport.raw(32105, v316))) == 0) {
                v275 = Object.lookup();
                return;
                v277 = new Class[3];
                v277[0] = MethodHandles.Lookup.class;
                v277[1] = String.class;
                v277[2] = MethodType.class;
                v284 = MethodType.methodType();
                return;
                v317 = v275.findStatic();
                v293 = new Class[2];
                v293[0] = Integer.TYPE;
                v293[1] = Long.TYPE;
                v300 = MethodType.methodType();
                v302 = new Object[3];
                v302[0] = v275;
                v302[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v302[2] = v300;
                v316 = InternalUtil.invokeMethodHandle();
                v316 = InternalUtil.spreadOf();
                v308 = NewGlobalRef(v316);
                v316 = sub_46EF4360ED20(env, 32105, v308);
            }
            v42 = new Object[2];
            v46 = Integer.valueOf();
            v42[0] = v46;
            v50 = Long.valueOf();
            v42[1] = v50;
            v54 = InternalUtil.invokeSpread();
            v56 = v54.intValue();
            self.o = v56;
            if (((int)(NativeSupport.raw(32107, v316))) == 0) {
                v60 = Object.lookup();
                return;
                v62 = new Class[3];
                v62[0] = MethodHandles.Lookup.class;
                v62[1] = String.class;
                v62[2] = MethodType.class;
                v69 = MethodType.methodType();
                return;
                v317 = v60.findStatic();
                v78 = new Class[2];
                v78[0] = Integer.TYPE;
                v78[1] = Long.TYPE;
                v85 = MethodType.methodType();
                v87 = new Object[3];
                v87[0] = v60;
                v87[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v87[2] = v85;
                v316 = InternalUtil.invokeMethodHandle();
                v316 = InternalUtil.spreadOf();
                v93 = NewGlobalRef(v316);
                v316 = sub_46EF4360ED20(env, 32107, v93);
            }
            v95 = new Object[2];
            v99 = Integer.valueOf();
            v95[0] = v99;
            v103 = Long.valueOf();
            v95[1] = v103;
            v107 = InternalUtil.invokeSpread();
            v109 = v107.intValue();
            self.X = v109;
            self.A = 0;
            self.L = 0;
            self.P = 0;
            if (((int)(NativeSupport.raw(32108, v316))) == 0) {
                v119 = Object.lookup();
                return;
                v121 = new Class[3];
                v121[0] = MethodHandles.Lookup.class;
                v121[1] = String.class;
                v121[2] = MethodType.class;
                v128 = MethodType.methodType();
                return;
                v317 = v119.findStatic();
                v137 = new Class[2];
                v137[0] = Integer.TYPE;
                v137[1] = Long.TYPE;
                v144 = MethodType.methodType();
                v146 = new Object[3];
                v146[0] = v119;
                v146[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v146[2] = v144;
                v316 = InternalUtil.invokeMethodHandle();
                v316 = InternalUtil.spreadOf();
                v152 = NewGlobalRef(v316);
                v316 = sub_46EF4360ED20(env, 32108, v152);
            }
            v154 = new Object[2];
            v158 = Integer.valueOf();
            v154[0] = v158;
            v162 = Long.valueOf();
            v154[1] = v162;
            v166 = InternalUtil.invokeSpread();
            v168 = v166.intValue();
            self.l = v168;
            if (((int)(NativeSupport.raw(32110, v316))) == 0) {
                v172 = Object.lookup();
                return;
                v174 = new Class[3];
                v174[0] = MethodHandles.Lookup.class;
                v174[1] = String.class;
                v174[2] = MethodType.class;
                v181 = MethodType.methodType();
                return;
                v317 = v172.findStatic();
                v190 = new Class[2];
                v190[0] = Integer.TYPE;
                v190[1] = Long.TYPE;
                v197 = MethodType.methodType();
                v199 = new Object[3];
                v199[0] = v172;
                v199[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v199[2] = v197;
                v316 = InternalUtil.invokeMethodHandle();
                v316 = InternalUtil.spreadOf();
                v205 = NewGlobalRef(v316);
                v316 = sub_46EF4360ED20(env, 32110, v205);
            }
            v207 = new Object[2];
            v211 = Integer.valueOf();
            v207[0] = v211;
            v215 = Long.valueOf();
            v207[1] = v215;
            v219 = InternalUtil.invokeSpread();
            v221 = v219.intValue();
            self.f = v221;
            self.M = bx.U;
        } else {
            // label LABEL_244:
        }
    }

    public static void B(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int U() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int v() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bba7bc0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bba7bd0  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xC07;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (kQ.e == 0) {
            // goto LABEL_206;
        }
        v158 = kQ.e.get(v9);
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
        if (kQ.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= kQ.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(kQ.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(kQ.d, v40, 2);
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
        if (kQ.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = kQ.g.get(v158);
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
            if (((int)(NativeSupport.raw(32113, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 32113, v119);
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
            if (((int)(NativeSupport.raw(32114, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 32114, v125);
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
                        if (((int)(NativeSupport.raw(32117, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x51006B002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 32117, v155);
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
            if (kQ.class == 0) {
                // goto LABEL_185;
            }
            if (kQ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (kQ.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, kQ.class, kQ.g);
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
        if (kQ.e == 0) {
            // goto LABEL_206;
        }
        v158 = kQ.e.putIfAbsent(v9);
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

    // native EA: 0x46ef3bba9eb0  ((IJIIJ)I)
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

    // native EA: 0x46ef3bba9fb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = kQ.a(v73);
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

    // native EA: 0x46ef3bbaabb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (kQ.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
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
        if (((int)(NativeSupport.raw(32122, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 32122, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(32124, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 32124, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(32126, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 32126, v86);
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

    // native EA: 0x46ef3bbabe20  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x53AB;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (kQ.j == 0) {
            // goto LABEL_214;
        }
        v166 = kQ.j.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (kQ.i == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= kQ.i.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(kQ.i, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(kQ.i, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (kQ.k == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = kQ.k.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(32131, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 32131, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(32133, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 32133, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(32136, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x51006B002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 32136, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (kQ.class == 0) {
                // goto LABEL_193;
            }
            if (kQ.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (kQ.k == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, kQ.class, kQ.k);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (kQ.j == 0) {
            // goto LABEL_214;
        }
        v166 = kQ.j.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef3bbae300  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3bbae3d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = kQ.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3bbaefd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (kQ.class == 0) {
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
        if (((int)(NativeSupport.raw(32140, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 32140, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(32141, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 32141, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(32143, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 32143, v86);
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

    // native EA: 0x46ef3bbb0240  ((JJ)I)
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
        if (kQ.class == 0) {
            // goto LABEL_138;
        }
        if (kQ.t == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kQ.t == 0) {
            // goto LABEL_135;
        }
        if (v6 >= kQ.t.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (kQ.t[0] != 0) {
            // goto LABEL_7;
        }
        if (kQ.class == 0) {
            // goto LABEL_138;
        }
        if (kQ.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kQ.n == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= kQ.n.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((kQ.n[0] != 0) && ((kQ.n[0] instanceof String) != 0)) {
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
                    v62 = ((-32) + ((v5 >> 35) & 0x7F)) + ((((-32) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = kQ.n[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (kQ.n[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = kQ.n[0].toCharArray();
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
                        if (kQ.class == 0) {
                            break;
                        }
                        if (kQ.t == 0) {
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
                        if (kQ.t == 0) {
                            // goto LABEL_135;
                        }
                        kQ.t[(int)v6] = v50;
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

    // native EA: 0x46ef3bbb1100  (()V)
    // lift confidence: low
    private static void a() {
            long v44;
            long v46;
            long v48;
            long v50;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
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
            long v118;
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            Object[] v326 = new Object[3];
            Object[] v328 = new Object[3];
            Object[] v330 = new Object[4];
            Object[] v332 = new Object[4];
            Object[] v334 = new Object[5];
            Object[] v337 = new Object[5];
            Object[] v340 = new Object[5];
            Object[] v343 = new Object[8];
            Object[] v346 = new Object[8];
            Object[] v349 = new Object[8];
            Object[] v352 = new Object[4];
            Object[] v353 = new Object[4];
            Object[] v354 = new Object[6];
            Object[] v355 = new Object[6];
            Object[] v356 = new Object[6];
            Object[] v357 = new Object[6];
            Object[] v358 = new Object[6];
            Object[] v359 = new Object[6];
            Object[] v360 = new Object[6];
            Object[] v361 = new Object[6];
            Object[] v362 = new Object[6];
            Object[] v363 = new Object[6];
            Object[] v364 = new Object[6];
            Object[] v365 = new Object[6];
            Object[] v366 = new Object[6];
            Object[] v367 = new Object[6];
            Object[] v368 = new Object[6];
            Object[] v369 = new Object[11];
            Object[] v371 = new Object[14];
            Object[] v373 = new Object[14];
            Object[] v375 = new Object[14];
            Object[] v377 = new Object[15];

        if (((int)(NativeSupport.raw(32147, v266))) != 0) {
            if (kQ.n != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x65006600320071);
            v266 = v48.intern();
            v50 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(env, 32147, v50);
            if (kQ.n != 0) {
                // label LABEL_7:
                kQ.n[0] = v266;
                if (((int)(NativeSupport.raw(32148, v265))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x1C006200460045);
                    v265 = v52.intern();
                    v54 = NewGlobalRef(v265);
                    v265 = sub_46EF4360ED20(env, 32148, v54);
                }
                kQ.n[1] = v265;
                kQ.n[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(32150, v264))) != 0) {
                    if (kQ.t != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v264 = v55.intern();
                    v57 = NewGlobalRef(v264);
                    v264 = sub_46EF4360ED20(env, 32150, v57);
                    if (kQ.t != 0) {
                        // label LABEL_20:
                        kQ.t[2] = v264;
                        if (((int)(NativeSupport.raw(32152, v263))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x5B005C003D0064);
                            v263 = v58.intern();
                            v60 = NewGlobalRef(v263);
                            v263 = sub_46EF4360ED20(env, 32152, v60);
                        }
                        kQ.n[3] = v263;
                        kQ.n[4] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(32153, v262))) != 0) {
                            if (kQ.t != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v61 = NativeSupport.newString(stack);
                            v262 = v61.intern();
                            v63 = NewGlobalRef(v262);
                            v262 = sub_46EF4360ED20(env, 32153, v63);
                            if (kQ.t != 0) {
                                // label LABEL_33:
                                kQ.t[4] = v262;
                                if (((int)(NativeSupport.raw(32155, v261))) != 0) {
                                } else {
                                    __rdtsc();
                                    v64 = NativeSupport.newString(&0x49003300500037);
                                    v261 = v64.intern();
                                    v66 = NewGlobalRef(v261);
                                    v261 = sub_46EF4360ED20(env, 32155, v66);
                                }
                                kQ.n[5] = v261;
                                if (((int)(NativeSupport.raw(32156, v260))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x24002800630058);
                                    v260 = v67.intern();
                                    v69 = NewGlobalRef(v260);
                                    v260 = sub_46EF4360ED20(env, 32156, v69);
                                }
                                kQ.n[6] = v260;
                                kQ.n[7] = Double.TYPE;
                                if (((int)(NativeSupport.raw(32158, v259))) != 0) {
                                    if (kQ.t != 0) {
                                        // label LABEL_49:
                                        kQ.t[7] = v259;
                                        if (((int)(NativeSupport.raw(32159, v258))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v73 = NativeSupport.newString(&0x71003E005B0033);
                                            v258 = v73.intern();
                                            v75 = NewGlobalRef(v258);
                                            v258 = sub_46EF4360ED20(env, 32159, v75);
                                        }
                                        kQ.n[8] = v258;
                                        if (((int)(NativeSupport.raw(32160, v257))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0xB001100330000);
                                            v257 = v76.intern();
                                            v78 = NewGlobalRef(v257);
                                            v257 = sub_46EF4360ED20(env, 32160, v78);
                                        }
                                        kQ.n[9] = v257;
                                        kQ.n[10] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(32161, v256))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v44 = NativeSupport.newString(stack);
                                            v256 = v44.intern();
                                            v46 = NewGlobalRef(v256);
                                            v256 = sub_46EF4360ED20(env, 32161, v46);
                                        }
                                        if (kQ.t != 0) {
                                            kQ.t[10] = v256;
                                            if (((int)(NativeSupport.raw(32163, v255))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v79 = NativeSupport.newString(&0x2D0010001A0026);
                                                v255 = v79.intern();
                                                v81 = NewGlobalRef(v255);
                                                v255 = sub_46EF4360ED20(env, 32163, v81);
                                            }
                                            kQ.n[11] = v255;
                                            if (((int)(NativeSupport.raw(32164, v254))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x5F004E00150038);
                                                v254 = v83.intern();
                                                v85 = NewGlobalRef(v254);
                                                v254 = sub_46EF4360ED20(env, 32164, v85);
                                            }
                                            kQ.n[12] = v254;
                                            if (((int)(NativeSupport.raw(32165, v253))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x7A003300650069);
                                                v253 = v87.intern();
                                                v89 = NewGlobalRef(v253);
                                                v253 = sub_46EF4360ED20(env, 32165, v89);
                                            }
                                            kQ.n[13] = v253;
                                            kQ.n[14] = Long.TYPE;
                                            if (((int)(NativeSupport.raw(32166, v252))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v98 = NativeSupport.newString(stack);
                                                v252 = v98.intern();
                                                v100 = NewGlobalRef(v252);
                                                v252 = sub_46EF4360ED20(env, 32166, v100);
                                            }
                                            if (kQ.t != 0) {
                                                kQ.t[14] = v252;
                                                if (((int)(NativeSupport.raw(32168, v251))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v102 = NativeSupport.newString(stack);
                                                    v251 = v102.intern();
                                                    v104 = NewGlobalRef(v251);
                                                    v251 = sub_46EF4360ED20(env, 32168, v104);
                                                }
                                                kQ.n[15] = v251;
                                                if (((int)(NativeSupport.raw(32170, v250))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v106 = NativeSupport.newString(&0x6D000200140022);
                                                    v250 = v106.intern();
                                                    v108 = NewGlobalRef(v250);
                                                    v250 = sub_46EF4360ED20(env, 32170, v108);
                                                }
                                                kQ.n[16] = v250;
                                                if (((int)(NativeSupport.raw(32172, v249))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(&0x410049007D001F);
                                                    v249 = v110.intern();
                                                    v112 = NewGlobalRef(v249);
                                                    v249 = sub_46EF4360ED20(env, 32172, v112);
                                                }
                                                kQ.n[17] = v249;
                                                if (((int)(NativeSupport.raw(32173, v248))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v114 = NativeSupport.newString(&0x5100130000006E);
                                                    v248 = v114.intern();
                                                    v116 = NewGlobalRef(v248);
                                                    v248 = sub_46EF4360ED20(env, 32173, v116);
                                                }
                                                kQ.n[18] = v248;
                                                if (((int)(NativeSupport.raw(32174, v247))) != 0) {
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
                                                    v118 = NativeSupport.newString(stack);
                                                    v247 = v118.intern();
                                                    v120 = NewGlobalRef(v247);
                                                    v247 = sub_46EF4360ED20(env, 32174, v120);
                                                }
                                                kQ.n[19] = v247;
                                                if (((int)(NativeSupport.raw(32176, v246))) != 0) {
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
                                                    v122 = NativeSupport.newString(stack);
                                                    v246 = v122.intern();
                                                    v124 = NewGlobalRef(v246);
                                                    v246 = sub_46EF4360ED20(env, 32176, v124);
                                                }
                                                kQ.n[20] = v246;
                                                if (((int)(NativeSupport.raw(32178, v245))) != 0) {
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
                                                    v126 = NativeSupport.newString(stack);
                                                    v245 = v126.intern();
                                                    v128 = NewGlobalRef(v245);
                                                    v245 = sub_46EF4360ED20(env, 32178, v128);
                                                }
                                                kQ.n[21] = v245;
                                                if (((int)(NativeSupport.raw(32181, v244))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(stack);
                                                    v244 = v130.intern();
                                                    v132 = NewGlobalRef(v244);
                                                    v244 = sub_46EF4360ED20(env, 32181, v132);
                                                }
                                                kQ.n[22] = v244;
                                                if (((int)(NativeSupport.raw(32183, v243))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v134 = NativeSupport.newString(stack);
                                                    v243 = v134.intern();
                                                    v136 = NewGlobalRef(v243);
                                                    v243 = sub_46EF4360ED20(env, 32183, v136);
                                                }
                                                kQ.n[23] = v243;
                                                if (((int)(NativeSupport.raw(32184, v242))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(stack);
                                                    v242 = v138.intern();
                                                    v140 = NewGlobalRef(v242);
                                                    v242 = sub_46EF4360ED20(env, 32184, v140);
                                                }
                                                kQ.n[24] = v242;
                                                if (((int)(NativeSupport.raw(32185, v241))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v142 = NativeSupport.newString(stack);
                                                    v241 = v142.intern();
                                                    v144 = NewGlobalRef(v241);
                                                    v241 = sub_46EF4360ED20(env, 32185, v144);
                                                }
                                                kQ.n[25] = v241;
                                                if (((int)(NativeSupport.raw(32186, v240))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(stack);
                                                    v240 = v146.intern();
                                                    v148 = NewGlobalRef(v240);
                                                    v240 = sub_46EF4360ED20(env, 32186, v148);
                                                }
                                                kQ.n[26] = v240;
                                                if (((int)(NativeSupport.raw(32203, v239))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v150 = NativeSupport.newString(stack);
                                                    v239 = v150.intern();
                                                    v152 = NewGlobalRef(v239);
                                                    v239 = sub_46EF4360ED20(env, 32203, v152);
                                                }
                                                kQ.n[27] = v239;
                                                if (((int)(NativeSupport.raw(32216, v238))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v154 = NativeSupport.newString(stack);
                                                    v238 = v154.intern();
                                                    v156 = NewGlobalRef(v238);
                                                    v238 = sub_46EF4360ED20(env, 32216, v156);
                                                }
                                                kQ.n[28] = v238;
                                                if (((int)(NativeSupport.raw(32217, v237))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(stack);
                                                    v237 = v158.intern();
                                                    v160 = NewGlobalRef(v237);
                                                    v237 = sub_46EF4360ED20(env, 32217, v160);
                                                }
                                                kQ.n[29] = v237;
                                                if (((int)(NativeSupport.raw(32219, v236))) != 0) {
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
                                                    v162 = NativeSupport.newString(stack);
                                                    v236 = v162.intern();
                                                    v164 = NewGlobalRef(v236);
                                                    v236 = sub_46EF4360ED20(env, 32219, v164);
                                                }
                                                kQ.n[30] = v236;
                                                if (((int)(NativeSupport.raw(32221, v235))) != 0) {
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
                                                    v166 = NativeSupport.newString(stack);
                                                    v235 = v166.intern();
                                                    v168 = NewGlobalRef(v235);
                                                    v235 = sub_46EF4360ED20(env, 32221, v168);
                                                }
                                                kQ.n[31] = v235;
                                                if (((int)(NativeSupport.raw(32224, v234))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v170 = NativeSupport.newString(stack);
                                                    v234 = v170.intern();
                                                    v172 = NewGlobalRef(v234);
                                                    v234 = sub_46EF4360ED20(env, 32224, v172);
                                                }
                                                kQ.n[32] = v234;
                                                if (((int)(NativeSupport.raw(32226, v233))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v174 = NativeSupport.newString(stack);
                                                    v233 = v174.intern();
                                                    v176 = NewGlobalRef(v233);
                                                    v233 = sub_46EF4360ED20(env, 32226, v176);
                                                }
                                                kQ.n[33] = v233;
                                                if (((int)(NativeSupport.raw(32227, v232))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v178 = NativeSupport.newString(stack);
                                                    v232 = v178.intern();
                                                    v180 = NewGlobalRef(v232);
                                                    v232 = sub_46EF4360ED20(env, 32227, v180);
                                                }
                                                kQ.n[34] = v232;
                                                if (((int)(NativeSupport.raw(32228, v231))) != 0) {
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
                                                    v182 = NativeSupport.newString(stack);
                                                    v231 = v182.intern();
                                                    v184 = NewGlobalRef(v231);
                                                    v231 = sub_46EF4360ED20(env, 32228, v184);
                                                }
                                                kQ.n[35] = v231;
                                                if (((int)(NativeSupport.raw(32229, v230))) != 0) {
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
                                                    v186 = NativeSupport.newString(stack);
                                                    v230 = v186.intern();
                                                    v188 = NewGlobalRef(v230);
                                                    v230 = sub_46EF4360ED20(env, 32229, v188);
                                                }
                                                kQ.n[36] = v230;
                                                if (((int)(NativeSupport.raw(32230, v229))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v190 = NativeSupport.newString(stack);
                                                    v229 = v190.intern();
                                                    v192 = NewGlobalRef(v229);
                                                    v229 = sub_46EF4360ED20(env, 32230, v192);
                                                }
                                                kQ.n[37] = v229;
                                                if (((int)(NativeSupport.raw(32231, v228))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v194 = NativeSupport.newString(stack);
                                                    v228 = v194.intern();
                                                    v196 = NewGlobalRef(v228);
                                                    v228 = sub_46EF4360ED20(env, 32231, v196);
                                                }
                                                kQ.n[38] = v228;
                                                if (((int)(NativeSupport.raw(32232, v227))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v198 = NativeSupport.newString(stack);
                                                    v227 = v198.intern();
                                                    v200 = NewGlobalRef(v227);
                                                    v227 = sub_46EF4360ED20(env, 32232, v200);
                                                }
                                                kQ.n[39] = v227;
                                                if (((int)(NativeSupport.raw(32234, v226))) != 0) {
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
                                                    v202 = NativeSupport.newString(stack);
                                                    v226 = v202.intern();
                                                    v204 = NewGlobalRef(v226);
                                                    v226 = sub_46EF4360ED20(env, 32234, v204);
                                                }
                                                kQ.n[40] = v226;
                                                if (((int)(NativeSupport.raw(32236, v225))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v206 = NativeSupport.newString(stack);
                                                    v225 = v206.intern();
                                                    v208 = NewGlobalRef(v225);
                                                    v225 = sub_46EF4360ED20(env, 32236, v208);
                                                }
                                                kQ.n[41] = v225;
                                                if (((int)(NativeSupport.raw(32239, v224))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v210 = NativeSupport.newString(stack);
                                                    v224 = v210.intern();
                                                    v212 = NewGlobalRef(v224);
                                                    v224 = sub_46EF4360ED20(env, 32239, v212);
                                                }
                                                kQ.n[42] = v224;
                                                if (((int)(NativeSupport.raw(32241, v223))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v214 = NativeSupport.newString(stack);
                                                    v223 = v214.intern();
                                                    v216 = NewGlobalRef(v223);
                                                    v223 = sub_46EF4360ED20(env, 32241, v216);
                                                }
                                                kQ.n[43] = v223;
                                                if (((int)(NativeSupport.raw(32242, v222))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v218 = NativeSupport.newString(stack);
                                                    v222 = v218.intern();
                                                    v220 = NewGlobalRef(v222);
                                                    v222 = sub_46EF4360ED20(env, 32242, v220);
                                                }
                                                kQ.n[44] = v222;
                                                return;
                                            }
        }
                                        // label LABEL_158:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v70 = NativeSupport.newString(stack);
                                    v259 = v70.intern();
                                    v72 = NewGlobalRef(v259);
                                    v259 = sub_46EF4360ED20(env, 32158, v72);
                                    if (kQ.t != 0) {
                                        // goto LABEL_49;
                                    }
                                }
                                // goto LABEL_158;
                            }
                        }
                        // goto LABEL_158;
                    }
                }
                // goto LABEL_158;
            }
        }
        // goto LABEL_158;
    }

    // native EA: 0x46ef3bbb6110  ((JJ)Ljava/lang/Class;)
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

        v53 = kQ.a(arg0);
        v54 = v53;
        if (kQ.n == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= kQ.n.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((kQ.n[0] == 0) || (v15 = kQ.n[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((kQ.n[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (kQ.class == 0) {
            // goto LABEL_41;
        }
        if (kQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (kQ.t == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, kQ.class, kQ.t);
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
        if (kQ.class == 0) {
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
        if (kQ.class == 0) {
            // goto LABEL_41;
        }
        if (kQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, kQ.class, kQ.n);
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

    // native EA: 0x46ef3bbb68f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bbb6d70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (kQ.class == 0) {
            // goto LABEL_4;
        }
        if (kQ.a == 0) {
            // goto LABEL_4;
        }
        v30 = kQ.a(arg0);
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
                if (kQ.class == 0) {
                    // goto LABEL_4;
                }
                if (kQ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = kQ.b(v30);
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

    // native EA: 0x46ef3bbb7150  ((JJ)Ljava/lang/reflect/Field;)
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

        if (kQ.class == 0) {
            // goto LABEL_4;
        }
        if (kQ.a == 0) {
            // goto LABEL_4;
        }
        v150 = kQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kQ.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (kQ.n == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= kQ.n.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (kQ.n[0] != 0) {
            v16 = kQ.n[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (kQ.t == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (kQ.t == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < kQ.t.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (kQ.t[0] != 0) {
                        v150 = kQ.t[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (kQ.t[0] != 0) {
                            v150 = kQ.t[0].substring(v151);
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
                            if (kQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = kQ.b(v150);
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
                            if (kQ.t[0] != 0) {
                                v150 = kQ.t[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (kQ.t[0] != 0) {
                                    v150 = kQ.t[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (kQ.t[0] != 0) {
                                        v150 = kQ.t[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = kQ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (kQ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = kQ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (kQ.n == 0) {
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
                                                if (kQ.n == 0) {
                                                    // goto LABEL_182;
                                                }
                                                kQ.n[(int)v151] = v124;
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
                                                        if (kQ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (kQ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = kQ.b(v150);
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
                                            if (kQ.t[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kQ.t[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(32187, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 32187, v94);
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
                                                if (((int)(NativeSupport.raw(32188, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 32188, v148);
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
                                            if (kQ.t[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kQ.t[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = kQ.t[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (kQ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (kQ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = kQ.b(&0x3F045ED8DC0A9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = kQ.t[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (kQ.class == 0) {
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
        v108 = kQ.n[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (kQ.n[0] == 0) {
            // goto LABEL_182;
        }
        v150 = kQ.n[0].getKey();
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

    // native EA: 0x46ef3bbb9130  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bbb98b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (kQ.class == 0) {
            // goto LABEL_4;
        }
        if (kQ.a == 0) {
            // goto LABEL_4;
        }
        v37 = kQ.a(arg0);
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
                if (kQ.class == 0) {
                    // goto LABEL_4;
                }
                if (kQ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = kQ.b(v37);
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

    // native EA: 0x46ef3bbb9d10  ((JJ)Ljava/lang/reflect/Method;)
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

        if (kQ.class == 0) {
            // goto LABEL_4;
        }
        if (kQ.a == 0) {
            // goto LABEL_4;
        }
        v315 = kQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kQ.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (kQ.n == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= kQ.n.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((kQ.n[0] == 0) || (v16 = kQ.n[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = kQ.n[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (kQ.n[0] != 0) {
                v315 = kQ.n[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.t == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.t == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.t.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.t[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.t[0].substring(v316);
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
        if (kQ.class == 0) {
            // goto LABEL_4;
        }
        if (kQ.b == 0) {
            // goto LABEL_4;
        }
        v315 = kQ.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.t[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.t[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.t[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.t[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.t[0].substring(v316);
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
                if (kQ.class == 0) {
                    // goto LABEL_4;
                }
                if (kQ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = kQ.b(v315);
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
        if (kQ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (kQ.a == 0) {
                // goto LABEL_4;
            }
            v315 = kQ.a(&AbstractMap.SimpleImmutableEntry.t[0]);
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
            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.t[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(32189, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 32189, v105);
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
            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.t[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = kQ.b(&0x3F045ED8DC0A9);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.t[0].getInterfaces();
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
                            if (kQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = kQ.b(v315);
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
                        if (kQ.n == 0) {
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
                        if (kQ.n == 0) {
                            // goto LABEL_289;
                        }
                        kQ.n[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(32190, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 32190, v172);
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
                        if (((int)(NativeSupport.raw(32191, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 32191, v197);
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
                        if (kQ.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kQ.n[0].getName();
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
                        if (kQ.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kQ.n[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.t[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.t[0][0];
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
                                if (((int)(NativeSupport.raw(32192, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 32192, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.t[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.t[0].toString();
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
                        if (kQ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (kQ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = kQ.b(&0x3F045ED8DC0A9);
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
            if (kQ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.n == 0) {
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
        if (Class.n == 0) {
            // goto LABEL_289;
        }
        Class.n[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3bbbd230  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v16;
            long v20;
            long v21;
            long v25;
            long v28;
            long v35;
            long v40;
            long v46;
            long v47;
            long v50;
            byte v54;
            long v67;
            byte v71;
            long v91;
            long v93;
            long v94;
            long v96;
            long v102;
            long v106;
            long v109;
            long v111;
            long v112;
            long v114;
            long v120;
            long v124;
            long v130;
            long v134;
            long v139;
            long v140;
            long v141;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;

        v140 = 0;
        v139 = arg2.charAt(v140);
        if ((((int)(v139 - 83)) > 0x18) || (, !(_bittest(&17039361, (int)(v139 - 83))))) {
            if (((int)v139) != 233) {
                if (kQ.class == 0) {
                    // goto LABEL_19;
                }
                if (kQ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (kQ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, kQ.class, kQ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (kQ.n == 0) {
                    // label LABEL_219:
                    v47 = NativeSupport.raw(a1);
                    // label LABEL_220:
                    v28 = env;
                    if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                        // goto LABEL_24;
                    }
                    // goto LABEL_224;
                    // goto LABEL_223;
                }
                v139 = NativeSupport.raw(a1, kQ.class, kQ.n);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (kQ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, kQ.class, kQ.a, arg4);
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (v139 == 0) {
                    // goto LABEL_216;
                }
                if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                    // goto LABEL_217;
                }
                v139 = v139[v140];
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
                if (v71 != 0) {
                    if (AbstractMap.SimpleImmutableEntry.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getValue == 0) {
                        // goto LABEL_48;
                    }
                    if (v139 == 0) {
                        // goto LABEL_216;
                    }
                    v139 = v139.getValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_48;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_48;
                    }
                    if ((v139 instanceof Class) != 0) {
                        if (Method.class == 0) {
                            // goto LABEL_48;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_48;
                        }
                        if (v139 != 0) {
                            v139 = v139.getName();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getReturnType == 0) {
                                // goto LABEL_48;
                            }
                            if (v139 != 0) {
                                v139 = v139.getReturnType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (self.getParameterTypes == 0) {
                                    // goto LABEL_48;
                                }
                                if (v139 != 0) {
                                    v140 = v139.getParameterTypes();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    v67 = env;
                                    v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (v139 == 105) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 120) {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        } else {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        }
                                    }
                                    if (self.findSpecial == 0) {
                                        // goto LABEL_48;
                                    }
                                    v139 = arg0.findSpecial(v139);
                                    // goto LABEL_176;
                                    // goto LABEL_48;
                                    // goto LABEL_216;
                                    // label LABEL_106:
                                    v47 = NativeSupport.raw(a1);
                                    // goto LABEL_220;
                                }
                            }
                        }
                        // label LABEL_216:
                        // label LABEL_217:
                        v46 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_48;
                        // goto LABEL_219;
                    }
        }
                // goto LABEL_217;
            }
        }
        if (kQ.class == 0) {
            // goto LABEL_19;
        }
        if (kQ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, kQ.class, kQ.c, arg4);
        v20 = env;
        if (kQ.n == 0) {
            // label LABEL_197:
            v21 = NativeSupport.raw(a1);
            // label LABEL_198:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v106 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_223;
        }
        v139 = NativeSupport.raw(a1, kQ.class, kQ.n);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (kQ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, kQ.class, kQ.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v139 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_195;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v139 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v139) {
                            case 83:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 101:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 233:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_14;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        // label LABEL_176:
                        if (MethodType.class == 0) {
                            // goto LABEL_203;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_203;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_203;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_203;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v25 = NativeSupport.raw(a1);
        // label LABEL_20:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_156;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(32193, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 32193, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(32194, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 32194, v111);
                }
                // goto LABEL_129;
            }
        }
        if (v94 == 0) {
            // goto LABEL_156;
        }
        v140 = v94.toString();
        // label LABEL_129:
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(32195, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 32195, v114);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_156;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef3bbbf040  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = kQ.a(arg0);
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

    // native EA: 0x46ef3bbbf6c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (kQ.class == 0) {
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
        if (kQ.class == 0) {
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
        if (((int)(NativeSupport.raw(32196, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 32196, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(32197, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 32197, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(32198, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 32198, v79);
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
            super.<init>(v86, kQ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bbc0870  (()V)
    // lift confidence: low
    private static void _c6814af5eb45c02a3f1531aced047629() {
        // assembly fallback; JNI calls observed: AllocObject x8, CallNonvirtualVoidMethodA x6, CallObjectMethodA x10, CallStaticLongMethodA x1, CallStaticObjectMethodA x4, CallVoidMethodA x2, ExceptionCheck x172, GetArrayLength x63, GetPrimitiveArrayCritical x40, GetStaticLongField x1, GetStaticObjectField x34, NewByteArray x7, NewGlobalRef x21, NewLongArray x2, NewObjectArray x46, NewString x10, NewStringUTF x22, PopLocalFrame x1, ReleasePrimit
        return;
    }

}
