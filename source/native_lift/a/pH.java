package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/pH
public class pH {

    static int C; // I
    private static double G; // D
    private static int w; // I
    private static int s; // I
    private Rx Y; // La/Rx;
    private ST a; // La/ST;
    private ov Z; // La/ov;
    private NL K; // La/NL;
    private S N; // La/S;
    private Tn y; // La/Tn;
    private a6 H; // La/a6;
    private Da l; // La/Da;
    private GO q; // La/GO;
    private nv n; // La/nv;
    private fO h; // La/fO;
    private j2 f; // La/j2;
    private iP S; // La/iP;
    private Predicate r; // Ljava/util/function/Predicate;
    private Predicate E; // Ljava/util/function/Predicate;
    private List L; // Ljava/util/List;
    private int J; // I
    private List M; // Ljava/util/List;
    private Nr O; // La/Nr;
    private Set v; // Ljava/util/Set;
    private Cm x; // La/Cm;
    private Set c; // Ljava/util/Set;
    private wX z; // La/wX;
    private boolean U; // Z
    private static long b; // J
    private static long[] d; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public pH(Rx arg0, ST arg1, ov arg2, NL arg3, Cm arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ee2cb30  ((La/Cm;)V)
    // lift confidence: low
    public void u(Cm arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v28;
            long v31;
            long v37;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v61;
            long v62;
            long v65;
            long v68;
            long v69;
            long v75;
            long v76;
            long v80;
            byte v81;
            long v83;
            long v84;
            long v89;
            long v91;
            long v94;
            long v98;
            long v100;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v132;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v167;
            long v170;
            long v172;
            long v178;
            long v183;
            long v187;
            long v188;
            long v189;

        v9 = pH.b ^ 0x21AF9D6C19BB;
        if (((int)(NativeSupport.raw(23188, v188))) == 0) {
            v26 = Object.lookup();
            return;
            v28 = new Class[3];
            v31 = env;
            NativeSupport.raw(a1, v28, 0, MethodHandles.Lookup.class);
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v37 = MethodType.methodType();
            v187 = v26.findStatic();
            return;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "\u00fc";
            v51[2] = v49;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 23188, v57);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_16;
        }
        if (Objects.class == 0) {
            // goto LABEL_54;
        }
        if (Objects.class == 0) {
            // goto LABEL_54;
        }
        v61 = env;
        if (Objects.requireNonNull == 0) {
            v62 = NativeSupport.raw(a1);
            // goto LABEL_55;
        }
        v189 = NativeSupport.raw(a1, Objects.class, Objects.requireNonNull, arg0);
        if (NativeSupport.hasException()) {
            // label LABEL_54:
            v62 = NativeSupport.exceptionOccurred();
            // goto LABEL_55;
        }
        if (self == 0) {
            v89 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            // goto LABEL_80;
            v62 = NativeSupport.raw(a1);
            // label LABEL_55:
            v65 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    v81 = v62 instanceof Pl;
                    // label LABEL_117:
                    if (v81 != 0) {
                        // label LABEL_119:
                        if (((int)(NativeSupport.raw(23195, v188))) == 0) {
                            v136 = Object.lookup();
                            return;
                            v138 = new Class[3];
                            v138[0] = MethodHandles.Lookup.class;
                            v138[1] = String.class;
                            v138[2] = MethodType.class;
                            v145 = MethodType.methodType();
                            return;
                            v136.findStatic();
                            return;
                            v150 = new Class[3];
                            v150[0] = Object.class;
                            v150[1] = Long.TYPE;
                            v150[2] = Long.TYPE;
                            v159 = MethodType.methodType();
                            v161 = new Object[3];
                            v161[0] = v136;
                            v161[1] = "\u00fc";
                            v161[2] = v159;
                            v188 = InternalUtil.invokeMethodHandle();
                            v188 = InternalUtil.spreadOf();
                            v167 = NewGlobalRef(v188);
                            v188 = sub_46EF4360ED20(a1, 23195, v167);
                        }
                        v121 = new Object[3];
                        v121[0] = v62;
                        v126 = Long.valueOf();
                        v121[1] = v126;
                        v127 = Long.valueOf();
                        v121[2] = v127;
                        v131 = InternalUtil.invokeSpread();
                        if (v131 == 0) {
                            // goto LABEL_131;
                        }
                        v132 = env;
                        // label LABEL_163:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_162:
                    v132 = env;
                    // goto LABEL_163;
                }
                if (((int)(NativeSupport.raw(23193, v188))) != 0) {
                    // label LABEL_58:
                    v68 = env;
                    v69 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                    v69[0] = v62;
                    v75 = Long.valueOf();
                    v69[1] = v75;
                    v76 = Long.valueOf();
                    v69[2] = v76;
                    v80 = InternalUtil.invokeSpread();
                    if (v80 != 0) {
                        Throw();
                    } else {
                        v170 = env;
                        if (NullPointerException.class == 0) {
                            v84 = NativeSupport.raw(a1);
                            // goto LABEL_115;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_77;
                    // goto LABEL_114;
                }
                // label LABEL_77:
                v84 = NativeSupport.exceptionOccurred();
                // label LABEL_115:
                v119 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_162;
                }
                v81 = NativeSupport.raw(a1, v84, Pl.class);
                // goto LABEL_117;
                v68 = env;
                if (Class.class == 0) {
                    // goto LABEL_114;
                }
                v91 = NativeSupport.raw(a1, 3, Class.class, 0);
                v68 = env;
                // label LABEL_114:
                v84 = NativeSupport.raw(a1);
                // goto LABEL_115;
                NativeSupport.raw(a1, v91, 2, v94);
                if (methodType == 0) {
                    // goto LABEL_77;
                }
                v98 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                // goto LABEL_77;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_77;
                }
                v100 = env;
                if (self.findStatic == 0) {
                    v84 = NativeSupport.raw(a1);
                    // goto LABEL_115;
                }
                v183 = NativeSupport.raw(a1, aBxes);
                v83.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                v105 = env;
                v106 = NativeSupport.raw(a1, 3, Class.class, 0, v183, v98);
                v105 = env;
                NativeSupport.raw(a1, v106, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_113;
                }
                v111 = env;
                if (Long.TYPE == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                }
                v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v106[1] = v113;
                v106[2] = Long.TYPE;
                // label LABEL_113:
                // label LABEL_182:
                if ((v117 instanceof Pl) == 0) {
                    v132 = env;
                    // goto LABEL_163;
                }
                // goto LABEL_119;
                v105 = env;
                v172 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                v172[0] = v83;
                v172[1] = "\u00fc";
                v172[2] = v116;
                v188 = InternalUtil.invokeMethodHandle();
                v188 = InternalUtil.spreadOf();
                v178 = NewGlobalRef(v188);
                v188 = sub_46EF4360ED20(a1, 23193, v178);
                // goto LABEL_58;
                // goto LABEL_113;
                v117 = NativeSupport.raw(a1);
                // goto LABEL_182;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_162;
        }
        // label LABEL_80:
        if (pH.class == 0) {
            // goto LABEL_54;
        }
        if (self.x == 0) {
            // goto LABEL_54;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        if (v117.x == arg0) {
            return;
        }
        if (self == 0) {
        }
        // label LABEL_16:
        if (self.x != 0) {
            self.x.N();
            self.x = arg0;
            return;
        }
        // label LABEL_131:
    }

    // native EA: 0x46ef3ee2ec80  ((La/tt;La/il;La/CEs;La/C0i;)La/tM;)
    // lift confidence: low
    public tM V(tt arg0, il arg1, CEs arg2, C0i arg3) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x11, CallObjectMethodA x4, CallStaticObjectMethodA x26, CallVoidMethodA x10, ExceptionCheck x613, ExceptionClear x95, ExceptionOccurred x182, GetIntField x1, GetObjectField x29, GetStaticLongField x1, GetStaticObjectField x109, IsInstanceOf x91, IsSameObject x2, NewGlobalRef x43, NewObjectArray x196, NewStringUTF x87, PopLocalFrame x2, SetIntField x1, SetObjectArrayElement x564,
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ee52540  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean T(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x198, ExceptionClear x20, ExceptionOccurred x58, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x23, NewGlobalRef x18, NewObjectArray x72, NewStringUTF x36, SetObjectArrayElement x225, Throw x6, ThrowNew x16
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3ee5dd00  ((La/wX;La/i9;La/i9;)V)
    // lift confidence: low
    public void y(wX arg0, i9 arg1, i9 arg2) {
            long v20;
            long v29;

        v29 = 3;
        if (arg2 == 0) {
            // goto LABEL_27;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_27;
        }
        arg1[0] = /*value unresolved*/ null;
        v20 = Long.valueOf(pH.b ^ 0x4720E4251334);
        // [invalid target] pH.b ^ 0x4720E4251334[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // label LABEL_27:
            return;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self.y != 0) {
            self.y.o(arg0);
            return;
        }
        // goto LABEL_27;
    }

    // native EA: 0x46ef3ee5e1c0  (()V)
    // lift confidence: low
    public void M() {
            long v8;
            long v14;
            long v20;
            long v29;
            long v48;
            long v56;
            long v64;

        v8 = pH.b ^ 0x2647B01E3E1B;
        v14 = Long.valueOf(pH.b ^ 0x3C3E24EB8382);
        // [invalid target] pH.b ^ 0x3C3E24EB8382[0] = /*value unresolved*/ null;
        if (self.S == 0) {
            // goto LABEL_135;
        }
        self.S.G(pH.b ^ 0x3C3E24EB8382);
        return;
        v20 = Long.valueOf(pH.b ^ 0x47908D18FB4);
        // [invalid target] pH.b ^ 0x47908D18FB4[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_135;
        }
        self.m(pH.b ^ 0x47908D18FB4);
        if (self == 0) {
        }
        if (self.M == 0) {
            // goto LABEL_135;
        }
        self.M.clear();
        if (self == 0) {
        }
        return;
        v29 = Long.valueOf(pH.b ^ 0x178B6924D889);
        // [invalid target] pH.b ^ 0x178B6924D889[0] = /*value unresolved*/ null;
        if (self.O == 0) {
            // goto LABEL_135;
        }
        self.O.A(pH.b ^ 0x178B6924D889);
        if (self == 0) {
        }
        if (self.v == 0) {
            // goto LABEL_135;
        }
        self.v.clear();
        if (self == 0) {
        }
        self.z = 0;
        if (self == 0) {
        }
        return;
        if (self.N == 0) {
            // goto LABEL_135;
        }
        self.N.S(new Object[(int)0]);
        if (self == 0) {
        }
        return;
        if (self.n == 0) {
            // goto LABEL_135;
        }
        self.n.I(new Object[(int)0]);
        if (self == 0) {
        }
        return;
        v48 = Long.valueOf(pH.b ^ 0x669A4C1ED2B3);
        // [invalid target] pH.b ^ 0x669A4C1ED2B3[0] = /*value unresolved*/ null;
        if (self.h == 0) {
            // goto LABEL_135;
        }
        self.h.A(pH.b ^ 0x669A4C1ED2B3);
        if (self == 0) {
        }
        return;
        v56 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self.y == 0) {
            // label LABEL_135:
            return;
        }
        self.y.W(v8);
        v64 = Long.valueOf(pH.b ^ 0x71C24CFDAECD);
        // [invalid target] pH.b ^ 0x71C24CFDAECD[0] = /*value unresolved*/ null;
        if (self.H != 0) {
            self.H.k(pH.b ^ 0x71C24CFDAECD);
            return;
        }
        // goto LABEL_135;
    }

    // native EA: 0x46ef3ee5fa00  ((La/bf;)Z)
    // lift confidence: low
    public boolean J(bf arg0) {
            long v21;
            long v22;
            long v23;

        v22.m256i_i64[0] = pH.b ^ 0x1E5DB3678337;
        v22.m256i_i64[1] = arg0;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_23:
                return false;
            }
            v22.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v22.m256i_u64[1]) = *v22.m256i_i8;
            v22.m256i_i64[0] = v22.m256i_i64[2];
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v22.m256i_i64[2] = Long.valueOf(v22.m256i_u64[2]);
            v22.m256i_i32[6] = 0;
            v22.m256i_i64[2] = v22.m256i_i64[3];
            v22.m256i_i64[3] = v22.m256i_i64[2];
            v22.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self.h != 0) {
                v21 = self.h.F(v22);
                return false;
            }
            // goto LABEL_23;
        }
    }

    // native EA: 0x46ef3ee5fe00  (([Ljava/lang/Object;)La/fU;)
    // lift confidence: low
    private fU I(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticObjectMethodA x5, CallVoidMethodA x1, ExceptionCheck x329, ExceptionClear x45, ExceptionOccurred x117, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x71, IsInstanceOf x52, IsSameObject x1, NewGlobalRef x30, NewObjectArray x125, NewStringUTF x60, PopLocalFrame x2, SetObjectArrayElement x385, Throw x16, Th
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ee73b60  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean B(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x21, CallStaticBooleanMethodA x3, CallStaticObjectMethodA x22, CallVoidMethodA x1, ExceptionCheck x1012, ExceptionClear x163, ExceptionOccurred x379, GetArrayLength x7, GetObjectArrayElement x7, GetObjectField x34, GetStaticLongField x1, GetStaticObjectField x187, IsInstanceOf x166, IsSameObject x8, NewGlobalRef x83, NewObjectArray x350, NewStringUTF x166, PopLocalFrame x3, SetO
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3eeae0a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean y(Object[] arg0) {
            byte v13;
            long v32;
            long v34;
            long v40;
            long v41;
            long v42;
            long v46;
            int v50;
            int v51;
            int v56;
            int v57;
            int v58;
            long v67;
            long v70;
            long v75;
            long v85;
            long v87;
            long v93;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;

        v101.m512i_i32[0] = 2;
        if (arg0 == 0) {
            // goto LABEL_81;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_82;
        }
        if ((arg0[2] instanceof CEs) == 0) {
            // goto LABEL_85;
        }
        v101.m512i_i32[0] = 4;
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v13 = arg0[4] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_86;
        }
        if (arg0[4] == 0) {
            // goto LABEL_81;
        }
        v100 = arg0[4].longValue();
        v101.m512i_i32[0] = 1;
        if (arg0 == 0) {
            // goto LABEL_81;
        }
        if ((v101.m512i_i32[0] >= arg0.length) || (v101.m512i_i32[0] < 0)) {
            // goto LABEL_3;
        }
        v100 = arg0[length];
        if ((v100 instanceof tt) == 0) {
            // goto LABEL_85;
        }
        v101.m512i_i32[0] = 3;
        if (arg0 == 0) {
            // goto LABEL_81;
        }
        if ((v101.m512i_i32[0] >= arg0.length) || (v101.m512i_i32[0] < 0)) {
            // goto LABEL_3;
        }
        v100 = arg0[length];
        if ((v100 instanceof List) == 0) {
            // goto LABEL_85;
        }
        v101.m512i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_81;
        }
        if ((v101.m512i_i32[0] >= arg0.length) || (v101.m512i_i32[0] < 0)) {
            // goto LABEL_3;
        }
        v100 = arg0[length];
        if ((v100 instanceof il) == 0) {
            // label LABEL_85:
            // label LABEL_86:
            // label LABEL_82:
            return false;
        }
        v32 = pH.b ^ v100;
        v101.m512i_i64[0] = 0x1AB63A48672A;
        if (((int)(NativeSupport.raw(23247, v104))) == 0) {
            v106 = Object.lookup();
            v67 = new Class[3];
            v70 = env;
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v75 = MethodType.methodType();
            v103 = v106.findStatic();
            return false;
            v105 = new Class[2];
            v105[0] = Long.TYPE;
            v105[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v106;
            v87[1] = "\u00fc";
            v87[2] = v85;
            v104 = InternalUtil.invokeMethodHandle();
            v104 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(a1, 23247, v93);
        }
        v34 = new Object[2];
        v40 = Long.valueOf();
        v41 = env;
        NativeSupport.raw(a1, v34, 0, v40);
        v42 = Long.valueOf();
        v34[1] = v42;
        v46 = InternalUtil.invokeSpread();
        v101.m512i_i64[0] = v100;
        v101.m512i_i64[1] = v100;
        v101.m512i_i64[2] = arg0[2];
        v101.m512i_i64[3] = v32 ^ 0x1AB63A48672A;
        v101.m512i_i64[4] = v100;
        v101.m512i_i64[5] = self;
        v101.m512i_i64[5] = v101.m512i_i64[5].v;
        v101.m512i_i32[12] = 6;
        v101.m512i_i64[6] = new Object[v101.m512i_u32[12]];
        if (v101.m512i_i64[6] != 0) {
            *(v101.m512i_u64[6]) = *(v101.m512i_u64[5]);
            v50 = *(v101.m512i_u64[6]);
            v101.m512i_i64[5] = v101.m512i_i64[7];
            v101.m512i_i64[6] = v101.m512i_i64[7];
            v102 = 5;
            v101.m512i_i64[7] = v102;
            if (v101.m512i_i64[5] == 0) {
                // goto LABEL_81;
            }
            *((v50) + 1)[0] = /*value unresolved*/ null;
            *(v101.m512i_u64[5]) = *(v101.m512i_u64[4]);
            v51 = *(v101.m512i_u64[5]);
            v101.m512i_i64[4] = v101.m512i_i64[6];
            v101.m512i_i64[5] = v101.m512i_i64[6];
            v101.m512i_i32[14] = 4;
            v101.m512i_i64[6] = v101.m512i_i64[7];
            v101.m512i_i64[7] = v51;
            if (v101.m512i_i64[4] == 0) {
                // goto LABEL_81;
            }
            *((v51) + 1)[0] = /*value unresolved*/ null;
            *(v101.m512i_u64[4]) = *(v101.m512i_u64[3]);
            v101.m512i_i64[3] = v101.m512i_i64[5];
            *(v101.m512i_u64[5]) = *(v101.m512i_u64[4]);
            v101.m512i_i64[4] = v101.m512i_i64[6];
            v101.m512i_i64[5] = Long.valueOf(v101.m512i_u64[5]);
            v101.m512i_i32[12] = 3;
            v101.m512i_i64[5] = v101.m512i_i64[6];
            v101.m512i_i64[6] = v101.m512i_i64[5];
            v101.m512i_i64[4][0] = /*value unresolved*/ null;
            *(v101.m512i_u64[3]) = *(v101.m512i_u64[2]);
            v56 = *(v101.m512i_u64[3]);
            v101.m512i_i64[2] = v101.m512i_i64[4];
            v101.m512i_i64[3] = v101.m512i_i64[4];
            v101.m512i_i32[10] = 2;
            v101.m512i_i64[4] = v101.m512i_i64[5];
            v101.m512i_i64[5] = v56;
            if (v101.m512i_i64[2] == 0) {
                // goto LABEL_81;
            }
            *((v56) + 1)[0] = /*value unresolved*/ null;
            *(v101.m512i_u64[2]) = *(v101.m512i_u64[1]);
            v57 = *(v101.m512i_u64[2]);
            v101.m512i_i64[1] = v101.m512i_i64[3];
            v101.m512i_i64[2] = v101.m512i_i64[3];
            v101.m512i_i32[8] = 1;
            v101.m512i_i64[3] = v101.m512i_i64[4];
            v101.m512i_i64[4] = v57;
            if (v101.m512i_i64[1] == 0) {
                // goto LABEL_81;
            }
            *((v57) + 1)[0] = /*value unresolved*/ null;
            *(v101.m512i_u64[1]) = *v101.m512i_i8;
            v58 = *(v101.m512i_u64[1]);
            v101.m512i_i64[0] = v101.m512i_i64[2];
            v101.m512i_i64[1] = v101.m512i_i64[2];
            v101.m512i_i32[6] = 0;
            v101.m512i_i64[2] = v101.m512i_i64[3];
            v101.m512i_i64[3] = v58;
            if (v101.m512i_i64[0] == 0) {
                // goto LABEL_81;
            }
            *((v58) + 1)[0] = /*value unresolved*/ null;
            if (self.N != 0) {
                v100 = self.N.Z(v101);
                if (v100 != 0) {
                    if (self.x != 0) {
                        self.x.U(v100);
                        return false;
                    }
                    // goto LABEL_81;
                }
                return false;
            }
            // label LABEL_81:
            // goto LABEL_82;
        }
    }

    // native EA: 0x46ef3eeaf590  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean c(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallStaticObjectMethodA x3, ExceptionCheck x402, ExceptionClear x43, ExceptionOccurred x91, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x10, GetStaticLongField x1, GetStaticObjectField x87, IsInstanceOf x42, NewGlobalRef x37, NewObjectArray x150, NewStringUTF x74, PopLocalFrame x2, SetObjectArrayElement x435, Throw x17, ThrowNew x22
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3eec8100  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean O(Object[] arg0) {
            byte v13;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v43;
            long v44;
            long v45;
            long v51;
            int v55;
            int v57;
            long v61;
            long v62;
            long v69;
            long v71;
            long v73;
            long v76;
            long v77;
            long v79;
            long v81;
            long v83;
            long v85;
            long v90;
            long v97;
            long v98;
            long v102;
            long v106;
            long v109;
            long v114;
            long v118;
            long v124;
            long v127;
            long v129;
            long v135;
            long v138;
            long v139;
            long v140;
            long v141;
            long v149;
            long v150;
            long v151;
            long v152;
            long v160;
            long v161;
            long v166;
            long v167;
            long v169;
            long v171;
            long v176;
            long v177;
            long v180;
            long v182;
            long v189;
            long v194;
            long v203;
            long v205;
            long v211;
            long v212;
            long v214;
            long v216;
            long v219;
            long v220;
            long v226;
            long v227;
            long v231;
            long v233;
            long v234;
            long v236;
            long v239;
            long v243;
            long v245;
            long v251;
            long v252;
            long v257;
            long v259;
            long v262;
            long v264;
            long v270;
            long v272;
            long v274;
            long v276;
            long v279;
            long v281;
            long v288;
            long v293;
            long v302;
            long v304;
            long v310;
            long v314;
            long v317;
            long v318;
            long v324;
            long v325;
            long v329;
            long v331;
            long v333;
            long v340;
            long v342;
            long v348;
            long v349;
            long v354;
            long v356;
            long v359;
            long v361;
            long v367;
            long v369;
            long v372;
            long v374;
            long v380;
            long v384;
            long v391;
            long v394;
            long v396;
            long v402;
            long v404;
            long v410;
            long v411;
            long v415;
            long v420;
            long v430;
            long v432;
            long v434;
            long v441;
            long v446;
            long v452;
            long v455;
            long v457;
            long v463;
            long v465;
            long v467;
            long v469;
            long v473;
            long v475;
            long v478;
            long v482;
            long v486;
            long v491;
            long v492;
            long v496;
            long v499;
            long v501;
            long v508;
            long v513;
            long v522;
            long v524;
            long v530;
            long v531;
            long v534;
            long v536;
            long v543;
            long v548;
            long v557;
            long v559;
            long v566;
            long v571;
            long v572;
            long v575;
            long v576;
            long v582;
            long v585;
            long v587;
            long v589;
            long v594;
            Object[] v595 = new Object[8];
            long v596;
            long v598;
            long v599;
            long v602;

        if (arg0 == 0) {
            // goto LABEL_526;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_527;
        }
        if ((arg0[1] instanceof tt) == 0) {
            // goto LABEL_113;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v13 = arg0[3] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_114;
        }
        if (arg0[3] == 0) {
            // goto LABEL_526;
        }
        if (arg0 == 0) {
            // goto LABEL_526;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof iQ) == 0) {
            // goto LABEL_113;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[4] instanceof wX) == 0) {
            // label LABEL_113:
            // label LABEL_114:
            // goto LABEL_527;
        }
        if (arg0 == 0) {
            // goto LABEL_526;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof il) == 0) {
            // goto LABEL_113;
        }
        v28 = pH.b ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(23322, v594))) == 0) {
            v598 = Object.lookup();
            return false;
            v106 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v114 = MethodType.methodType();
            v598 = v598.findStatic();
            return false;
            v118 = new Class[2];
            v124 = GetStaticObjectField(Long.class);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v598;
            v129[1] = "\u00fc";
            v129[2] = v127;
            v594 = InternalUtil.invokeMethodHandle();
            v594 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v594);
            v594 = sub_46EF4360ED20(a1, 23322, v135);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        return false;
        v42 = *(arg0 + 1);
        v43 = *(arg0 + 1);
        if ((*(arg0 + 1)) == 0) {
            // goto LABEL_526;
        }
        v43[0] = /*value unresolved*/ null;
        v44 = *(arg0 + 1);
        v45 = *(arg0 + 1);
        if ((*(arg0 + 1)) == 0) {
            // goto LABEL_526;
        }
        v45[0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_526;
        }
        arg0[0][0] = /*value unresolved*/ null;
        v51 = Long.valueOf(v28 ^ 0x4C950FE4A134);
        // [invalid target] v28 ^ 0x4C950FE4A134[0] = /*value unresolved*/ null;
        v55 = pH.k(v28 ^ 0x4C950FE4A134);
        if (v40 == 0) {
            if (Object.class == 0) {
                // goto LABEL_239;
            }
            // goto LABEL_239;
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            v138 = env;
            if (Long.valueOf == 0) {
                v212 = NativeSupport.raw(a1);
                // goto LABEL_240;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            v139 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+6);
        // [invalid target] v28 ^ 0x21E1BA31DA76[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            v140 = *(arg0 + 1);
            v141 = *(arg0 + 1);
            if ((*(arg0 + 1)) != 0) {
                v141[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                if (arg0[0] != 0) {
                    arg0[0][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    if (pH.class == 0) {
                        // goto LABEL_239;
                    }
                    if (self.i == 0) {
                        // goto LABEL_239;
                    }
                    if (((int)(pH.k(v28 ^ 0x4C950FE4A134))) < ((int)(self.i(arg0[0])))) {
                        return false;
                    }
                    // goto LABEL_57;
                    // goto LABEL_239;
                }
            }
            v214 = env;
            if (NullPointerException.class == 0) {
                v212 = NativeSupport.raw(a1);
                // label LABEL_240:
                v216 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_257:
                    // goto LABEL_506;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    if ((v212 instanceof Pl) == 0) {
                        // goto LABEL_506;
                    }
                    // label LABEL_292:
                    // label LABEL_515:
                    if (((int)(NativeSupport.raw(23327, v594))) == 0) {
                        v499 = Object.lookup();
                        return false;
                        v501 = new Class[3];
                        v501[0] = MethodHandles.Lookup.class;
                        v501[1] = String.class;
                        v501[2] = MethodType.class;
                        v508 = MethodType.methodType();
                        return false;
                        v499.findStatic();
                        return false;
                        v513 = new Class[3];
                        v513[0] = Object.class;
                        v513[1] = Long.TYPE;
                        v513[2] = Long.TYPE;
                        v522 = MethodType.methodType();
                        v524 = new Object[3];
                        v524[0] = v499;
                        v524[1] = "\u00fc";
                        v524[2] = v522;
                        v594 = InternalUtil.invokeMethodHandle();
                        v594 = InternalUtil.spreadOf();
                        v530 = NewGlobalRef(v594);
                        v594 = sub_46EF4360ED20(a1, 23327, v530);
                    }
                    v486 = new Object[3];
                    v486[0] = v212;
                    v491 = Long.valueOf();
                    v486[1] = v491;
                    v492 = Long.valueOf();
                    v486[2] = v492;
                    v496 = InternalUtil.invokeSpread();
                    if (v496 != 0) {
                        // label LABEL_604:
                        v478 = env;
                        // goto LABEL_507;
                    }
                    // goto LABEL_526;
                }
                if (((int)(NativeSupport.raw(23325, v594))) != 0) {
                    // label LABEL_243:
                    v219 = env;
                    v220 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v220[0] = v212;
                    v226 = Long.valueOf();
                    v220[1] = v226;
                    v227 = Long.valueOf();
                    v220[2] = v227;
                    v231 = InternalUtil.invokeSpread();
                    if (v231 != 0) {
                        Throw();
                    } else {
                        v482 = env;
                        if (NullPointerException.class == 0) {
                            v234 = NativeSupport.raw(a1);
                            // goto LABEL_290;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_263;
                    // goto LABEL_289;
                }
                // label LABEL_263:
                v234 = NativeSupport.exceptionOccurred();
                // label LABEL_290:
                v169 = env;
                if (Pl.class == 0) {
                    // goto LABEL_505;
                }
                if ((NativeSupport.raw(a1, v234, Pl.class)) == 0) {
                    // goto LABEL_506;
                }
                // goto LABEL_292;
                v219 = env;
                if (Class.class == 0) {
                    // goto LABEL_289;
                }
                v236 = NativeSupport.raw(a1, 3, Class.class, 0);
                v219 = env;
                // label LABEL_289:
                v234 = NativeSupport.raw(a1);
                // goto LABEL_290;
                NativeSupport.raw(a1, v236, 2, v239);
                if (methodType == 0) {
                    // goto LABEL_263;
                }
                v243 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                // goto LABEL_263;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_263;
                }
                v245 = env;
                if (self.findStatic == 0) {
                    v234 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                }
                v582 = NativeSupport.raw(a1, aBxes);
                v233.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                if (Pl.class == 0) {
                    // label LABEL_383:
                    v167 = NativeSupport.exceptionOccurred();
                    // goto LABEL_257;
                }
                v251 = env;
                v252 = NativeSupport.raw(a1, 3, Class.class, 0, v582, v243, MethodHandles.Lookup.class, v594);
                v251 = env;
                NativeSupport.raw(a1, v252, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_288;
                }
                v257 = env;
                if (Long.TYPE == 0) {
                    v270 = NativeSupport.raw(a1);
                    // goto LABEL_513;
                }
                v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v252[1] = v259;
                v252[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_288;
                }
                v262 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_288;
                }
                v251 = env;
                v264 = NativeSupport.raw(a1, 3, Object.class, 0, v252);
                v264[0] = v233;
                v264[1] = "\u00fc";
                v264[2] = v262;
                v594 = InternalUtil.invokeMethodHandle();
                v594 = InternalUtil.spreadOf();
                v531 = NewGlobalRef(v594);
                v594 = sub_46EF4360ED20(a1, 23325, v531);
                // goto LABEL_243;
                // label LABEL_288:
                v270 = NativeSupport.exceptionOccurred();
                // label LABEL_513:
                if ((v270 instanceof Pl) == 0) {
                    // goto LABEL_607;
                }
                // goto LABEL_515;
                v270 = NativeSupport.raw(a1);
                // goto LABEL_513;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_239:
            v212 = NativeSupport.exceptionOccurred();
            // goto LABEL_240;
        }
        // label LABEL_57:
        if (v28 > 0) {
            v57 = -(v28 != 1);
        }
        if ((v28 <= 0) || (v40 != 0)) {
            // goto LABEL_110;
        }
        if (v55 > 1) {
            // goto LABEL_495;
        }
        if (self == 0) {
            v76 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_299:
                v166 = NativeSupport.raw(a1);
                // label LABEL_197:
                v169 = env;
                if ((NativeSupport.raw(a1, v166, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(23333, v594))) == 0) {
                        v180 = Object.lookup();
                        return false;
                        v182 = new Class[3];
                        v182[0] = MethodHandles.Lookup.class;
                        v182[1] = String.class;
                        v182[2] = MethodType.class;
                        v189 = MethodType.methodType();
                        return false;
                        v180.findStatic();
                        return false;
                        v194 = new Class[3];
                        v194[0] = Object.class;
                        v194[1] = Long.TYPE;
                        v194[2] = Long.TYPE;
                        v203 = MethodType.methodType();
                        v205 = new Object[3];
                        v205[0] = v180;
                        v205[1] = "\u00fc";
                        v205[2] = v203;
                        v594 = InternalUtil.invokeMethodHandle();
                        v594 = InternalUtil.spreadOf();
                        v211 = NewGlobalRef(v594);
                        v594 = sub_46EF4360ED20(a1, 23333, v211);
                    }
                    v171 = new Object[3];
                    v171[0] = v166;
                    v176 = Long.valueOf();
                    v171[1] = v176;
                    v177 = Long.valueOf();
                    v171[2] = v177;
                    // goto LABEL_600;
                }
                // goto LABEL_506;
                // label LABEL_505:
                NativeSupport.raw(a1);
                // goto LABEL_506;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
        }
        if (pH.class == 0) {
            // goto LABEL_196;
        }
        if (self.a == 0) {
            // goto LABEL_196;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        if (((int)(NativeSupport.raw(23330, v594))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_196;
            }
            if (lookup == 0) {
                // goto LABEL_196;
            }
            v602 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            if (CallSite.class == 0) {
                // goto LABEL_196;
            }
            v61 = env;
            if (Class.class == 0) {
                // goto LABEL_236;
            }
            v62 = NativeSupport.raw(a1, 3, Class.class, 0);
            v61 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v61 = env;
            if (String.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, v62, 1, String.class);
            v61 = env;
            if (MethodType.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, v62, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_196;
            }
            v596 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            if (pH.class == 0) {
                // goto LABEL_196;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_196;
            }
            v69 = env;
            if (self.findStatic == 0) {
                v166 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v71 = NativeSupport.raw(a1, aBxes);
            v596 = v602.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            if (CNH.class == 0) {
                // goto LABEL_196;
            }
            v61 = env;
            if (Class.class == 0) {
                // goto LABEL_236;
            }
            v73 = NativeSupport.raw(a1, 2, Class.class, 0, v71, v596, MethodHandles.Lookup.class, v594);
            if (Long.class == 0) {
                // label LABEL_196:
                v166 = NativeSupport.exceptionOccurred();
                // goto LABEL_197;
            }
            v76 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_299;
            }
            v77 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v73[0] = v77;
            v79 = env;
            NativeSupport.raw(a1, v73, 1, Long.TYPE);
            if (MethodType.class == 0) {
                // goto LABEL_196;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            v61 = env;
            if (Object.class == 0) {
                // label LABEL_236:
                v166 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v83 = NativeSupport.raw(a1, 3, Object.class, 0, v73);
            v83[0] = v602;
            v83[1] = "\u00d0";
            v85 = env;
            NativeSupport.raw(a1, v83, 2, v81);
            if (InternalUtil.class == 0) {
                // goto LABEL_196;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_196;
            }
            v594 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_196;
            }
            v594 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            v90 = NewGlobalRef(v594);
            v594 = sub_46EF4360ED20(a1, 23330, v90);
        }
        v61 = env;
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        v596 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_196;
        }
        if (Long.class == 0) {
            // goto LABEL_196;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_196;
        }
        v97 = Long.valueOf();
        v596[0] = v97;
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        v98 = Long.valueOf();
        v596[1] = v98;
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_196;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_196;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_196;
        }
        v102 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        if (ST.class == 0) {
            // goto LABEL_196;
        }
        if (self.M == 0) {
            // goto LABEL_196;
        }
        if (v166.a == 0) {
            v76 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_196;
            // goto LABEL_299;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        v55 = v166.a.M(v102);
        // label LABEL_110:
        if (v40 != 0) {
            if (v55 == 0) {
                // label LABEL_112:
                // goto LABEL_178;
            }
            // label LABEL_495:
            return false;
        }
        if (v55 != 1) {
            // goto LABEL_495;
        }
        if (v28 <= 0) {
            // label LABEL_178:
            if (Object.class == 0) {
                // goto LABEL_337;
            }
            // goto LABEL_337;
            if (Long.class == 0) {
                // goto LABEL_337;
            }
            if (Long.class == 0) {
                // goto LABEL_337;
            }
            v160 = env;
            if (Long.valueOf == 0) {
                v272 = NativeSupport.raw(a1);
                // goto LABEL_338;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            v161 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v28 ^ 0x5F1B60AF1640[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            if (arg0[0] != 0) {
                arg0[0][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_337;
                }
                if (iQ.class == 0) {
                    // goto LABEL_337;
                }
                if (self.L == 0) {
                    // goto LABEL_337;
                }
                if ((*(arg0 + 1)) != 0) {
                    if (v28 < 2) {
                        if (v40 != 0) {
                            return false;
                        }
                        // goto LABEL_493;
                    }
                    if (v40 != 0) {
                        return false;
                    }
                    if (((int)(*(arg0 + 1).L(arg0[0]))) == 0) {
                        // goto LABEL_495;
                    }
                    if (self == 0) {
                        v369 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_508;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_501;
                        }
                    }
                    if (pH.class == 0) {
                        // goto LABEL_501;
                    }
                    if (self.a == 0) {
                        // goto LABEL_501;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (((int)(NativeSupport.raw(23349, v594))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_501;
                        }
                        if (lookup == 0) {
                            // goto LABEL_501;
                        }
                        v372 = Object.lookup();
                        // goto LABEL_501;
                        v317 = env;
                        if (Class.class == 0) {
                            // goto LABEL_497;
                        }
                        v374 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v317 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_497;
                        }
                        NativeSupport.raw(a1, v374, 0, MethodHandles.Lookup.class);
                        v317 = env;
                        if (String.class == 0) {
                            // goto LABEL_497;
                        }
                        NativeSupport.raw(a1, v374, 1, String.class);
                        v317 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_497;
                        }
                        NativeSupport.raw(a1, v374, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_501;
                        }
                        v380 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_501;
                        }
                        // goto LABEL_501;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_501;
                        }
                        v342 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_498;
                        }
                        v587 = NativeSupport.raw(a1, aBxes);
                        v599 = v372.findStatic();
                        // goto LABEL_501;
                        v317 = env;
                        if (Class.class == 0) {
                            // goto LABEL_497;
                        }
                        v384 = NativeSupport.raw(a1, 3, Class.class, 0, v587, v380, MethodHandles.Lookup.class);
                        v317 = env;
                        if (Object.class == 0) {
                            // goto LABEL_497;
                        }
                        NativeSupport.raw(a1, v384, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_501;
                        }
                        v369 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_508;
                        }
                        v391 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v384[1] = v391;
                        v384[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_501;
                        }
                        v394 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_501;
                        }
                        v317 = env;
                        if (Object.class == 0) {
                            // goto LABEL_497;
                        }
                        v396 = NativeSupport.raw(a1, 3, Object.class, 0, v384);
                        v396[0] = v372;
                        v396[1] = "y";
                        v396[2] = v394;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_501;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_501;
                        }
                        v594 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_501;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_501;
                        }
                        v594 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_501;
                        }
                        v402 = NewGlobalRef(v594);
                        v594 = sub_46EF4360ED20(a1, 23349, v402);
                    }
                    v317 = env;
                    if (Object.class == 0) {
                        // goto LABEL_497;
                    }
                    v404 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v404[0] = self.a;
                    if (Long.class == 0) {
                        // goto LABEL_501;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_501;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_501;
                    }
                    v410 = Long.valueOf();
                    v404[1] = v410;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    v411 = Long.valueOf();
                    v404[2] = v411;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_501;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_501;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_501;
                    }
                    v415 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_501;
                    }
                    // goto LABEL_501;
                    if (Double.class == 0) {
                        // goto LABEL_501;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_501;
                    }
                    v317 = env;
                    if (Double.valueOf == 0) {
                        // goto LABEL_497;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    v420 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+6);
                    0x7FF0000000000000[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (v415 == 0) {
                        // goto LABEL_499;
                    }
                    v415[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (arg0[1] == 0) {
                        // goto LABEL_499;
                    }
                    arg0[1][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (arg0[0] == 0) {
                        // goto LABEL_499;
                    }
                    arg0[0][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_501;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_501;
                    }
                    v317 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_497;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    v430 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v28 ^ 0x39D6C2628A55[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (((int)(NativeSupport.raw(23353, v594))) != 0) {
                        // label LABEL_479:
                        v317 = env;
                        v465 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v465[0] = v28 ^ 0x39D6C2628A55;
                        if (Long.class == 0) {
                            // goto LABEL_501;
                        }
                        v467 = Long.valueOf();
                        v465[1] = v467;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_501;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_501;
                        }
                        v469 = Long.valueOf();
                        v465[2] = v469;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_501;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_501;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_501;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_501;
                        }
                        v473 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_501;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_501;
                        }
                        if (List.class == 0) {
                            // goto LABEL_501;
                        }
                        if (self.isEmpty == 0) {
                            // goto LABEL_501;
                        }
                        if (v473 != 0) {
                            // label LABEL_493:
                            if (((int)((int)(v473.isEmpty()))) != 0) {
                                return false;
                            }
                            // goto LABEL_495;
                            // goto LABEL_501;
                        }
                        // label LABEL_499:
                        v369 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_501;
                        // label LABEL_508:
                        v475 = NativeSupport.raw(a1);
                        // label LABEL_502:
                        v169 = env;
                        if ((NativeSupport.raw(a1, v475, Pl.class)) != 0) {
                            // goto LABEL_564;
                        }
                        // label LABEL_506:
                        v478 = env;
                        // label LABEL_507:
                        NativeSupport.raw(a1, v475);
                        return false;
                        // goto LABEL_505;
                        // label LABEL_497:
                        v475 = NativeSupport.raw(a1);
                        // goto LABEL_502;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_501;
                    }
                    if (lookup == 0) {
                        // goto LABEL_501;
                    }
                    v432 = Object.lookup();
                    // goto LABEL_501;
                    v317 = env;
                    if (Class.class == 0) {
                        // goto LABEL_497;
                    }
                    v434 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v317 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_497;
                    }
                    NativeSupport.raw(a1, v434, 0, MethodHandles.Lookup.class);
                    v317 = env;
                    if (String.class == 0) {
                        // goto LABEL_497;
                    }
                    NativeSupport.raw(a1, v434, 1, String.class);
                    v317 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_497;
                    }
                    NativeSupport.raw(a1, v434, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_501;
                    }
                    v441 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    // goto LABEL_501;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_501;
                    }
                    v342 = env;
                    v589 = NativeSupport.raw(a1, aBxes);
                    v432.findStatic();
                    // goto LABEL_501;
                    v317 = env;
                    if (Class.class == 0) {
                        // goto LABEL_497;
                    }
                    v446 = NativeSupport.raw(a1, 3, Class.class, 0, v589, v441, MethodHandles.Lookup.class);
                    v317 = env;
                    if (Object.class == 0) {
                        // goto LABEL_497;
                    }
                    NativeSupport.raw(a1, v446, 0, Object.class);
                    v369 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_508;
                    }
                    v452 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v446[1] = v452;
                    v446[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_501;
                    }
                    v455 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    v317 = env;
                    if (Object.class == 0) {
                        // goto LABEL_497;
                    }
                    v457 = NativeSupport.raw(a1, 3, Object.class, 0, v446);
                    v457[0] = v432;
                    v457[1] = "\u00fc";
                    v457[2] = v455;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_501;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_501;
                    }
                    v594 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_501;
                    }
                    v594 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_501;
                    }
                    v463 = NewGlobalRef(v594);
                    v594 = sub_46EF4360ED20(a1, 23353, v463);
                    // goto LABEL_479;
                    // label LABEL_501:
                    v475 = NativeSupport.exceptionOccurred();
                    // goto LABEL_502;
                    // label LABEL_498:
                    v475 = NativeSupport.raw(a1);
                    // goto LABEL_502;
                    // goto LABEL_337;
                }
            }
            v314 = env;
            if (NullPointerException.class == 0) {
                v272 = NativeSupport.raw(a1);
                // label LABEL_338:
                v169 = env;
                if (Pl.class == 0) {
                    // goto LABEL_505;
                }
                if ((NativeSupport.raw(a1, v272, Pl.class)) == 0) {
                    // goto LABEL_506;
                }
                if (((int)(NativeSupport.raw(23345, v594))) != 0) {
                    // goto LABEL_341;
                }
                if (Object.class == 0) {
                    // goto LABEL_501;
                }
                if (lookup == 0) {
                    // goto LABEL_501;
                }
                v331 = Object.lookup();
                // goto LABEL_501;
                v317 = env;
                if (Class.class == 0) {
                    // goto LABEL_497;
                }
                v333 = NativeSupport.raw(a1, 3, Class.class, 0);
                v317 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_497;
                }
                NativeSupport.raw(a1, v333, 0, MethodHandles.Lookup.class);
                v317 = env;
                if (String.class == 0) {
                    // goto LABEL_497;
                }
                NativeSupport.raw(a1, v333, 1, String.class);
                v317 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_497;
                }
                NativeSupport.raw(a1, v333, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_501;
                }
                v340 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_501;
                }
                // goto LABEL_501;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_501;
                }
                v342 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_498;
                }
                v585 = NativeSupport.raw(a1, aBxes);
                v331.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_501;
                }
                v348 = env;
                v349 = NativeSupport.raw(a1, 3, Class.class, 0, v585, v340, MethodHandles.Lookup.class);
                v348 = env;
                NativeSupport.raw(a1, v349, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_381;
                }
                v354 = env;
                if (Long.TYPE == 0) {
                    v367 = NativeSupport.raw(a1);
                    // label LABEL_562:
                    if ((v367 instanceof Pl) != 0) {
                        // label LABEL_564:
                        if (((int)(NativeSupport.raw(23356, v594))) == 0) {
                            v534 = Object.lookup();
                            return false;
                            v536 = new Class[3];
                            v536[0] = MethodHandles.Lookup.class;
                            v536[1] = String.class;
                            v536[2] = MethodType.class;
                            v543 = MethodType.methodType();
                            return false;
                            v534.findStatic();
                            return false;
                            v548 = new Class[3];
                            v548[0] = Object.class;
                            v548[1] = Long.TYPE;
                            v548[2] = Long.TYPE;
                            v557 = MethodType.methodType();
                            v559 = new Object[3];
                            v559[0] = v534;
                            v559[1] = "\u00fc";
                            v559[2] = v557;
                            v594 = InternalUtil.invokeMethodHandle();
                            v594 = InternalUtil.spreadOf();
                            v310 = NewGlobalRef(v594);
                            // label LABEL_593:
                            v594 = sub_46EF4360ED20(a1, 23356, v310);
                            // goto LABEL_594;
                        }
                        // goto LABEL_594;
                    }
                    // label LABEL_607:
                    v478 = env;
                    // goto LABEL_507;
                }
                v356 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v349[1] = v356;
                v349[2] = Long.TYPE;
                // label LABEL_381:
                // goto LABEL_562;
                v348 = env;
                v361 = NativeSupport.raw(a1, 3, Object.class, 0, v349);
                v361[0] = v331;
                v361[1] = "\u00fc";
                v361[2] = v359;
                v594 = InternalUtil.invokeMethodHandle();
                v594 = InternalUtil.spreadOf();
                v576 = NewGlobalRef(v594);
                v594 = sub_46EF4360ED20(a1, 23345, v576);
                // label LABEL_341:
                v317 = env;
                if (Object.class == 0) {
                    // goto LABEL_497;
                }
                v318 = NativeSupport.raw(a1, 3, Object.class, 0);
                v318[0] = v367;
                if (Long.class == 0) {
                    // goto LABEL_501;
                }
                if (Long.class == 0) {
                    // goto LABEL_501;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_501;
                }
                v324 = Long.valueOf();
                v318[1] = v324;
                if (NativeSupport.hasException()) {
                    // goto LABEL_501;
                }
                v325 = Long.valueOf();
                v318[2] = v325;
                if (NativeSupport.hasException()) {
                    // goto LABEL_501;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_501;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_501;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_501;
                }
                v329 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_501;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_501;
                }
                if (v329 == 0) {
                    // goto LABEL_499;
                }
                Throw();
                // goto LABEL_501;
                // goto LABEL_381;
                v367 = NativeSupport.raw(a1);
                // goto LABEL_562;
                // goto LABEL_383;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_337:
            v272 = NativeSupport.exceptionOccurred();
            // goto LABEL_338;
        }
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        // goto LABEL_303;
        if (Long.class == 0) {
            // goto LABEL_303;
        }
        if (Long.class == 0) {
            // goto LABEL_303;
        }
        v149 = env;
        if (Long.valueOf == 0) {
            v274 = NativeSupport.raw(a1);
            // goto LABEL_304;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v150 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        // [invalid target] v28 ^ 0x42D5A7392BC7[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v151 = *(arg0 + 1);
        v152 = *(arg0 + 1);
        if ((*(arg0 + 1)) != 0) {
            v152[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // label LABEL_303:
                v274 = NativeSupport.exceptionOccurred();
                // goto LABEL_304;
            }
            Long.valueOf[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (iQ.class == 0) {
                // goto LABEL_303;
            }
            if (self.R == 0) {
                // goto LABEL_303;
            }
            if (v329 != 0) {
                if (((int)(v329.R(Long.valueOf))) == 0) {
                    // goto LABEL_112;
                }
                // goto LABEL_495;
                // goto LABEL_303;
            }
        }
        v276 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_303;
        v274 = NativeSupport.raw(a1);
        // label LABEL_304:
        v169 = env;
        if (Pl.class == 0) {
            // goto LABEL_505;
        }
        if ((NativeSupport.raw(a1, v274, Pl.class)) == 0) {
            // goto LABEL_506;
        }
        if (((int)(NativeSupport.raw(23343, v594))) == 0) {
            v279 = Object.lookup();
            return false;
            v281 = new Class[3];
            v281[0] = MethodHandles.Lookup.class;
            v281[1] = String.class;
            v281[2] = MethodType.class;
            v288 = MethodType.methodType();
            return false;
            v279.findStatic();
            return false;
            v293 = new Class[3];
            v293[0] = Object.class;
            v293[1] = Long.TYPE;
            v293[2] = Long.TYPE;
            v302 = MethodType.methodType();
            v304 = new Object[3];
            v304[0] = v279;
            v304[1] = "\u00fc";
            v304[2] = v302;
            v594 = InternalUtil.invokeMethodHandle();
            v594 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v594);
            // goto LABEL_593;
        }
        // label LABEL_594:
        v566 = new Object[3];
        v566[0] = v274;
        v571 = Long.valueOf();
        v566[1] = v571;
        v572 = Long.valueOf();
        v566[2] = v572;
        // label LABEL_600:
        v575 = InternalUtil.invokeSpread();
        if (v575 != 0) {
            // goto LABEL_604;
        }
        // label LABEL_528:
    }

    // native EA: 0x46ef3eecf3d0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int k(Object[] arg0) {
            byte v7;
            long v11;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v46;
            long v47;
            long v56;
            long v59;
            long v64;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v94;
            long v95;
            long v98;
            long v99;
            long v102;
            long v104;
            long v106;
            long v113;
            long v118;
            long v127;
            long v129;
            long v135;
            long v139;
            long v140;
            long v143;
            long v146;
            long v147;
            long v153;
            long v154;
            long v158;
            byte v159;
            long v161;
            long v162;
            long v164;
            long v167;
            long v171;
            long v173;
            long v179;
            long v180;
            long v185;
            long v187;
            long v190;
            long v191;
            long v194;
            long v199;
            long v200;
            long v204;
            long v205;
            long v209;
            long v211;
            long v218;
            long v223;
            long v232;
            long v234;
            long v241;
            long v243;
            long v249;
            long v255;
            long v259;
            Object[] v260 = new Object[5];
            long v261;
            long v262;
            long v264;

        if (arg0 == 0) {
            // goto LABEL_199;
        }
        if (arg0.length <= 0) {
            // goto LABEL_54;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_56:
            // goto LABEL_200;
        }
        if (arg0[0] == 0) {
            // goto LABEL_199;
        }
        v11 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_199;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_54:
            // goto LABEL_200;
        }
        if ((arg0[1] instanceof il) == 0) {
            // goto LABEL_57;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_54;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // label LABEL_57:
            // goto LABEL_56;
        }
        if (arg0 == 0) {
            // goto LABEL_199;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_54;
        }
        if ((arg0[2] instanceof iQ) == 0) {
            // goto LABEL_57;
        }
        v26 = pH.b ^ v11;
        if (((int)(NativeSupport.raw(23363, v262))) == 0) {
            v264 = Object.lookup();
            return 0;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v64 = MethodType.methodType();
            v264 = v264.findStatic();
            return 0;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v264;
            v79[1] = "\u00fc";
            v79[2] = v77;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 23363, v85);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if (v38 != 0) {
            // label LABEL_38:
            if (Object.class == 0) {
                // goto LABEL_103;
            }
            // goto LABEL_103;
            v261 = 2;
            if (arg0[3] != 0) {
                arg0[3][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                if (Long.class == 0) {
                    // goto LABEL_103;
                }
                if (Long.class == 0) {
                    // goto LABEL_103;
                }
                v46 = env;
                if (Long.valueOf == 0) {
                    v99 = NativeSupport.raw(a1);
                    // goto LABEL_104;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                v47 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                arg0[3][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                if (arg0[1] != 0) {
                    arg0[1][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    if (iQ.class == 0) {
                        // goto LABEL_103;
                    }
                    if (self.A == 0) {
                        // goto LABEL_103;
                    }
                    if (arg0[2] != 0) {
                        v259 = arg0[2].A(arg0[1]);
                        return 0;
                        // goto LABEL_103;
                    }
                }
            }
            v98 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_103:
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_104;
            v99 = NativeSupport.raw(a1);
            // label LABEL_104:
            v102 = env;
            if ((NativeSupport.raw(a1, v99, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(23369, v262))) == 0) {
                    v104 = Object.lookup();
                    return 0;
                    v106 = new Class[3];
                    v106[0] = MethodHandles.Lookup.class;
                    v106[1] = String.class;
                    v106[2] = MethodType.class;
                    v113 = MethodType.methodType();
                    return 0;
                    v104.findStatic();
                    return 0;
                    v118 = new Class[3];
                    v118[0] = Object.class;
                    v118[1] = Long.TYPE;
                    v118[2] = Long.TYPE;
                    v127 = MethodType.methodType();
                    v129 = new Object[3];
                    v129[0] = v104;
                    v129[1] = "\u00fc";
                    v129[2] = v127;
                    v262 = InternalUtil.invokeMethodHandle();
                    v262 = InternalUtil.spreadOf();
                    v135 = NewGlobalRef(v262);
                    // label LABEL_234:
                    v262 = sub_46EF4360ED20(a1, 23369, v135);
                    // goto LABEL_188;
                }
                // goto LABEL_188;
            }
            // label LABEL_204:
            v205 = env;
            // goto LABEL_205;
            // label LABEL_203:
            NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        if (Object.class == 0) {
            // goto LABEL_137;
        }
        // goto LABEL_137;
        v261 = 2;
        if (0xC57024AF05377E85 != 0) {
            0xC57024AF05377E85[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // label LABEL_137:
                v140 = NativeSupport.exceptionOccurred();
                // goto LABEL_138;
            }
            if (0xC57024AF05377E85 != 0) {
                0xC57024AF05377E85[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                if (Long.class == 0) {
                    // goto LABEL_137;
                }
                if (Long.class == 0) {
                    // goto LABEL_137;
                }
                v94 = env;
                if (Long.valueOf == 0) {
                    v140 = NativeSupport.raw(a1);
                    // goto LABEL_138;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                v95 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v26 ^ 0x84027E863C7[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                if (iQ.class == 0) {
                    // goto LABEL_137;
                }
                if (self.m == 0) {
                    // goto LABEL_137;
                }
                if (v99 != 0) {
                    v259 = v99.m(v26 ^ 0x84027E863C7);
                    if (((int)v259) != 0) {
                        return 0;
                    }
                    // goto LABEL_38;
                    // goto LABEL_137;
                }
            }
        }
        v139 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_137;
        v140 = NativeSupport.raw(a1);
        // label LABEL_138:
        v143 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_155;
        }
        if ((NativeSupport.raw(a1, v140, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(23364, v262))) != 0) {
                // goto LABEL_141;
            }
            // label LABEL_160:
            v162 = NativeSupport.exceptionOccurred();
            // label LABEL_183:
            v102 = env;
            if (Pl.class == 0) {
                // goto LABEL_203;
            }
            v159 = NativeSupport.raw(a1, v162, Pl.class);
            // goto LABEL_185;
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_182;
            }
            v164 = NativeSupport.raw(a1, 3, Class.class, 0);
            v146 = env;
            // label LABEL_182:
            v162 = NativeSupport.raw(a1);
            // goto LABEL_183;
            NativeSupport.raw(a1, v164, 2, v167);
            if (methodType == 0) {
                // goto LABEL_160;
            }
            v171 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            // goto LABEL_160;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_160;
            }
            v173 = env;
            if (self.findStatic == 0) {
                v162 = NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            v255 = NativeSupport.raw(a1, aBxes);
            v161.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            v179 = env;
            v180 = NativeSupport.raw(a1, 3, Class.class, 0, v255, v171);
            v179 = env;
            NativeSupport.raw(a1, v180, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_181;
            }
            v185 = env;
            if (Long.TYPE == 0) {
                v191 = NativeSupport.raw(a1);
                // goto LABEL_251;
            }
            v187 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v180[1] = v187;
            v180[2] = Long.TYPE;
            // label LABEL_181:
            // label LABEL_251:
            if ((v191 instanceof Pl) == 0) {
                v205 = env;
                // goto LABEL_205;
            }
            // goto LABEL_187;
            v179 = env;
            v243 = NativeSupport.raw(a1, 3, Object.class, 0, v180);
            v243[0] = v161;
            v243[1] = "\u00fc";
            v243[2] = v190;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v249 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 23364, v249);
            // label LABEL_141:
            v146 = env;
            v147 = NativeSupport.raw(a1, 3, Object.class, 0);
            v147[0] = v191;
            v153 = Long.valueOf();
            v147[1] = v153;
            v154 = Long.valueOf();
            v147[2] = v154;
            v158 = InternalUtil.invokeSpread();
            if (v158 != 0) {
                Throw();
            } else {
                v241 = env;
                if (NullPointerException.class == 0) {
                    v162 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_160;
            // goto LABEL_182;
            // goto LABEL_181;
            v191 = NativeSupport.raw(a1);
            // goto LABEL_251;
            NativeSupport.exceptionOccurred();
            // label LABEL_155:
            // goto LABEL_204;
        }
        v159 = v162 instanceof Pl;
        // label LABEL_185:
        if (v159 == 0) {
            // goto LABEL_204;
        }
        // label LABEL_187:
        if (((int)(NativeSupport.raw(23366, v262))) == 0) {
            v209 = Object.lookup();
            return 0;
            v211 = new Class[3];
            v211[0] = MethodHandles.Lookup.class;
            v211[1] = String.class;
            v211[2] = MethodType.class;
            v218 = MethodType.methodType();
            return 0;
            v209.findStatic();
            return 0;
            v223 = new Class[3];
            v223[0] = Object.class;
            v223[1] = Long.TYPE;
            v223[2] = Long.TYPE;
            v232 = MethodType.methodType();
            v234 = new Object[3];
            v234[0] = v209;
            v234[1] = "\u00fc";
            v234[2] = v232;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v262);
            // goto LABEL_234;
        }
        // label LABEL_188:
        v194 = new Object[3];
        v194[0] = v162;
        v199 = Long.valueOf();
        v194[1] = v199;
        v200 = Long.valueOf();
        v194[2] = v200;
        v204 = InternalUtil.invokeSpread();
        if (v204 != 0) {
            v205 = env;
            // label LABEL_205:
            NativeSupport.raw(a1);
            return 0;
        }
        // goto LABEL_199;
    }

    // native EA: 0x46ef3eed2210  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int i(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticIntMethodA x1, CallStaticObjectMethodA x4, ExceptionCheck x195, ExceptionClear x18, ExceptionOccurred x49, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x39, IsInstanceOf x20, IsSameObject x1, NewGlobalRef x17, NewObjectArray x75, NewStringUTF x34, PopLocalFrame x2, SetObjectArrayElement x226, Throw x6, 
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef3eedd9f0  ((ISCLa/CNH;)Z)
    // lift confidence: low
    private boolean x(int arg0, short arg1, char arg2, CNH arg3) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            int v29;
            long v33;
            long v37;
            long v39;
            long v45;
            long v52;
            long v60;
            long v61;
            long v67;
            long v68;
            long v73;
            long v74;
            long v78;
            long v86;
            long v88;
            long v90;
            long v97;
            long v102;
            long v112;
            long v114;
            long v120;
            long v122;
            long v127;
            long v128;
            long v132;
            int v133;
            long v137;
            long v139;
            long v140;
            long v143;
            long v147;
            long v149;
            long v153;
            long v159;
            long v161;
            long v164;
            long v166;
            long v172;
            long v174;
            long v180;
            long v181;
            long v187;
            long v191;
            long v193;
            long v194;
            long v197;
            long v201;
            long v203;
            long v207;
            long v214;
            long v217;
            long v219;
            long v225;
            long v227;
            long v233;
            long v234;
            long v238;
            long v240;
            long v242;
            long v243;
            long v250;
            long v252;
            long v258;
            long v260;
            long v261;
            long v267;
            long v270;
            long v272;
            long v278;
            long v280;
            long v286;
            long v287;
            long v294;
            long v296;
            long v303;
            long v308;
            long v314;
            long v317;
            long v319;
            long v325;
            long v326;
            long v327;
            long v329;
            long v332;
            long v333;
            long v339;
            long v340;
            long v344;
            long v346;
            long v347;
            long v349;
            long v350;
            byte v353;
            long v354;
            long v355;
            long v361;
            long v362;
            long v365;
            long v369;
            long v371;
            long v377;
            long v378;
            long v383;
            long v385;
            long v388;
            long v389;
            long v391;
            long v394;
            long v395;
            long v401;
            long v402;
            long v406;
            long v408;
            long v411;
            long v418;
            long v420;
            long v426;
            long v427;
            long v432;
            long v434;
            long v437;
            long v438;
            long v439;
            long v441;
            long v444;
            long v449;
            long v450;
            long v454;
            long v457;
            long v459;
            long v466;
            long v471;
            long v480;
            long v482;
            long v488;
            long v490;
            long v496;
            long v500;
            long v506;
            long v512;
            long v514;
            long v518;
            long v520;
            long v526;
            long v528;
            long v529;
            long v533;
            long v534;
            long v535;
            long v544;

        v526 = (arg2 | (((long)((int)arg0)) << 32)) | ((int)(arg1 << 16));
        if (pH.class == 0) {
            // goto LABEL_4;
        }
        if (pH.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v12 = v526 ^ pH.b;
        if (((int)(NativeSupport.raw(23372, v529))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v294 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v296 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v296[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v296[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v296[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v303 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v535 = v294.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v308 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v314 = GetStaticObjectField(Long.class);
            v308[0] = v314;
            v308[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v317 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v319 = new Object[3];
            v319[0] = v294;
            v319[1] = "\u00fc";
            v319[2] = v317;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v529 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v529 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v325 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 23372, v325);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v14 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v14[0] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v20 = Long.valueOf();
        v14[1] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v24 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_18:
        while (1) {
            v526 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (pH.class == 0) {
                // goto LABEL_4;
            }
            if (self.S == 0) {
                // goto LABEL_4;
            }
            v33 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (((int)(NativeSupport.raw(23374, v529))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v37 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v39 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v39[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v39[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v39[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v45 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v544 = v37.findStatic();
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
                v52 = new Class[4];
                v52[0] = Object.class;
                v52[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v52[2] = Long.TYPE;
                v52[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v60 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v61 = new Object[3];
                v61[0] = v37;
                v61[1] = "y";
                v61[2] = v60;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v529 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v529 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v67 = NewGlobalRef(v529);
                v529 = sub_46EF4360ED20(a1, 23374, v67);
            }
            v68 = new Object[4];
            v68[0] = NativeSupport.raw(a1, self);
            v68[1] = new Object[(int)0];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v73 = Long.valueOf();
            v68[2] = v73;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v74 = Long.valueOf();
            v68[3] = v74;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v78 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v526) >= ((int)(v78.intValue()))) {
                // label LABEL_285:
                v526 = 0;
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_286;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v528 = 0;
            v86 = Integer.valueOf(0);
            if (0 == 0) {
                // goto LABEL_428;
            }
            0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(23376, v529))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v88 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v90 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v90[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v90[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v90[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v97 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v534 = v88.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v102 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v102[0] = Object.class;
                v102[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v102[2] = Long.TYPE;
                v102[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v112 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v114 = new Object[3];
                v114[0] = v88;
                v114[1] = "y";
                v114[2] = v112;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v529 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v529 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v120 = NewGlobalRef(v529);
                v529 = sub_46EF4360ED20(a1, 23376, v120);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v122 = new Object[4];
            v122[0] = self.S;
            v122[1] = 0;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v127 = Long.valueOf();
            v122[2] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v128 = Long.valueOf();
            v122[3] = v128;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v132 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (arg0 >= 0) {
                break;
            }
            // label LABEL_120:
            if (v24 != 0) {
                // goto LABEL_285;
            }
            v29 = 0 + 1;
            if (0 >= 0xFF) {
                // goto LABEL_18;
            }
        }
        if (v24 != 0) {
            // label LABEL_118:
            // goto LABEL_120;
        }
        if (Object.class == 0) {
            v327 = NativeSupport.exceptionOccurred();
            v329 = env;
            if (Pl.class == 0) {
                // goto LABEL_328;
            }
            if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
                if ((v327 instanceof Pl) == 0) {
                    // goto LABEL_431;
                }
                // goto LABEL_367;
            }
            // label LABEL_290:
            if (((int)(NativeSupport.raw(23382, v529))) != 0) {
                // goto LABEL_291;
            }
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            v346 = Object.lookup();
            v361 = env;
            if (Class.class == 0) {
                // goto LABEL_354;
            }
            v362 = NativeSupport.raw(a1, 3, Class.class, 0);
            v361 = env;
            // label LABEL_354:
            v347 = NativeSupport.raw(a1);
            // goto LABEL_310;
            NativeSupport.raw(a1, v362, 2, v365);
            v369 = Object.methodType();
            v371 = env;
            v518 = NativeSupport.raw(a1, aBxes);
            v346.findStatic();
            if (Pl.class == 0) {
                // goto LABEL_460;
            }
            v377 = env;
            v378 = NativeSupport.raw(a1, 3, Class.class, 0, v518, v369);
            v377 = env;
            NativeSupport.raw(a1, v378, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_350:
                v389 = NativeSupport.exceptionOccurred();
                // goto LABEL_483;
            }
            v383 = env;
            if (Long.TYPE == 0) {
                v389 = NativeSupport.raw(a1);
                // goto LABEL_483;
            }
            v385 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v378[1] = v385;
            v378[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_350;
            }
            v388 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            v377 = env;
            v500 = NativeSupport.raw(a1, 3, Object.class, 0, v378);
            v500[0] = v346;
            v500[1] = "\u00fc";
            v500[2] = v388;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v506 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 23382, v506);
            // label LABEL_291:
            v332 = env;
            if (Object.class == 0) {
                v355 = NativeSupport.raw(a1);
                // label LABEL_365:
                v349 = env;
                if (Pl.class == 0) {
                    // goto LABEL_430;
                }
                if ((NativeSupport.raw(a1, v355, Pl.class)) == 0) {
                    // goto LABEL_431;
                }
                // label LABEL_367:
                // goto LABEL_368;
            }
            v333 = NativeSupport.raw(a1, 3, Object.class, 0);
            v333[0] = v355;
            v339 = Long.valueOf();
            v333[1] = v339;
            v340 = Long.valueOf();
            v333[2] = v340;
            v344 = InternalUtil.invokeSpread();
            if (v344 != 0) {
                Throw();
            } else {
                v391 = env;
                if (NullPointerException.class == 0) {
                    v355 = NativeSupport.raw(a1);
                    // goto LABEL_365;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_364:
            v355 = NativeSupport.exceptionOccurred();
            // goto LABEL_365;
            // goto LABEL_350;
            v389 = NativeSupport.raw(a1);
            // label LABEL_483:
            if ((v389 instanceof Pl) != 0) {
                // goto LABEL_368;
            }
            // goto LABEL_485;
            // goto LABEL_309;
            v347 = NativeSupport.raw(a1);
            // label LABEL_310:
            v349 = env;
            if ((NativeSupport.raw(a1, v347, Pl.class)) == 0) {
                // goto LABEL_431;
            }
            // goto LABEL_327;
            // goto LABEL_430;
            // label LABEL_309:
            v347 = NativeSupport.exceptionOccurred();
            // goto LABEL_310;
        }
        // goto LABEL_287;
        if (((int)(NativeSupport.raw(23379, v529))) != 0) {
            // goto LABEL_154;
        }
        if (Object.class == 0) {
            // goto LABEL_287;
        }
        if (lookup == 0) {
            // goto LABEL_287;
        }
        v137 = Object.lookup();
        // goto LABEL_287;
        v139 = env;
        if (Class.class == 0) {
            // goto LABEL_317;
        }
        v140 = NativeSupport.raw(a1, 3, Class.class, 0);
        v139 = env;
        // label LABEL_317:
        v326 = NativeSupport.raw(a1);
        // goto LABEL_288;
        NativeSupport.raw(a1, v140, 2, v143);
        if (methodType == 0) {
            // goto LABEL_287;
        }
        v147 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        // goto LABEL_287;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_287;
        }
        v149 = env;
        if (self.findStatic == 0) {
            v326 = NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        v512 = NativeSupport.raw(a1, aBxes);
        v533 = v137.findStatic();
        // goto LABEL_287;
        v139 = env;
        if (Class.class == 0) {
            // goto LABEL_317;
        }
        v153 = NativeSupport.raw(a1, 4, Class.class, 0, v512, v147);
        v139 = env;
        if (Object.class == 0) {
            // goto LABEL_317;
        }
        NativeSupport.raw(a1, v153, 0, Object.class);
        v153[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_287;
        }
        v159 = env;
        v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v153[2] = v161;
        v153[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_287;
        }
        v164 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v139 = env;
        if (Object.class == 0) {
            // goto LABEL_317;
        }
        v166 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
        v166[0] = v137;
        v166[1] = "y";
        v166[2] = v164;
        if (InternalUtil.class == 0) {
            // goto LABEL_287;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_287;
        }
        v529 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_287;
        }
        v529 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v172 = NewGlobalRef(v529);
        v529 = sub_46EF4360ED20(a1, 23379, v172);
        // label LABEL_154:
        v139 = env;
        if (Object.class == 0) {
            // goto LABEL_317;
        }
        v174 = NativeSupport.raw(a1, 4, Object.class, 0);
        v174[0] = v389;
        v174[1] = new Object[(int)0xEDA2224A99A55657];
        if (Long.class == 0) {
            // goto LABEL_287;
        }
        if (Long.class == 0) {
            // goto LABEL_287;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_287;
        }
        v180 = Long.valueOf();
        v174[2] = v180;
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v181 = Long.valueOf();
        v174[3] = v181;
        // label LABEL_287:
        v326 = NativeSupport.exceptionOccurred();
        // goto LABEL_288;
        if ((jni_c0(a1, v389)) != 0) {
            if (self == 0) {
                v187 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
            }
            if (pH.class == 0) {
                // goto LABEL_318;
            }
            if (self.x == 0) {
                // goto LABEL_318;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            // goto LABEL_318;
            if (((int)(NativeSupport.raw(23384, v529))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_318;
                }
                if (lookup == 0) {
                    // goto LABEL_318;
                }
                v191 = Object.lookup();
                // goto LABEL_318;
                v193 = env;
                if (Class.class == 0) {
                    // goto LABEL_324;
                }
                v194 = NativeSupport.raw(a1, 3, Class.class, 0);
                v193 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
                v193 = env;
                NativeSupport.raw(a1, v194, 2, v197);
                if (methodType == 0) {
                    // goto LABEL_318;
                }
                v201 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                // goto LABEL_318;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_318;
                }
                v203 = env;
                if (self.findStatic != 0) {
                    v514 = NativeSupport.raw(a1, aBxes);
                    v533 = v191.findStatic();
                    // goto LABEL_318;
                    v193 = env;
                    if (Class.class == 0) {
                        // goto LABEL_324;
                    }
                    v207 = NativeSupport.raw(a1, 4, Class.class, 0, v514, v201);
                    v193 = env;
                    if (Object.class == 0) {
                        // goto LABEL_324;
                    }
                    NativeSupport.raw(a1, v207, 0, Object.class);
                    v207[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_318;
                    }
                    v187 = env;
                    if (Long.TYPE != 0) {
                        v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v207[2] = v214;
                        v207[3] = Long.TYPE;
                        v217 = Object.methodType();
                        v193 = env;
                        if (Object.class == 0) {
                            // goto LABEL_324;
                        }
                        v219 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                        v219[0] = v191;
                        v219[1] = "y";
                        v219[2] = v217;
                        v529 = InternalUtil.invokeMethodHandle();
                        v529 = InternalUtil.spreadOf();
                        v225 = NewGlobalRef(v529);
                        v529 = sub_46EF4360ED20(a1, 23384, v225);
                        // goto LABEL_203;
                        // label LABEL_318:
                        v354 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_355:
                        v354 = NativeSupport.raw(a1);
                    }
                } else {
                    v354 = NativeSupport.raw(a1);
                }
                v329 = env;
                if ((NativeSupport.raw(a1, v354, Pl.class)) != 0) {
                    // goto LABEL_327;
                }
                if ((v354 instanceof Pl) == 0) {
                    // goto LABEL_431;
                }
                // goto LABEL_415;
                // label LABEL_328:
                NativeSupport.raw(a1);
                // label LABEL_329:
                // goto LABEL_431;
            }
            // label LABEL_203:
            v193 = env;
            if (Object.class == 0) {
                // goto LABEL_324;
            }
            v227 = NativeSupport.raw(a1, 4, Object.class, 0);
            v227[0] = v132;
            v227[1] = new Object[(int)0];
            if (Long.class == 0) {
                // goto LABEL_313;
            }
            if (Long.class == 0) {
                // goto LABEL_313;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_313;
            }
            v233 = Long.valueOf();
            v227[2] = v233;
            if (NativeSupport.hasException()) {
                // goto LABEL_313;
            }
            v234 = Long.valueOf();
            v227[3] = v234;
            if (NativeSupport.hasException()) {
                // goto LABEL_313;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_313;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_313;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_313;
            }
            v238 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_313;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_313;
            }
            if (((int)(NativeSupport.raw(23388, v529))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_313;
                }
                if (lookup == 0) {
                    // goto LABEL_313;
                }
                v240 = Object.lookup();
                // goto LABEL_313;
                v242 = env;
                if (Class.class == 0) {
                    // goto LABEL_351;
                }
                v243 = NativeSupport.raw(a1, 3, Class.class, 0);
                v242 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
                v242 = env;
                if (String.class == 0) {
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, v243, 1, String.class);
                v242 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, v243, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_313;
                }
                v250 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_313;
                }
                // goto LABEL_313;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_313;
                }
                v252 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, aBxes);
                    v533 = v240.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_313;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_313;
                    }
                    v258 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_357;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v242 = env;
                    NativeSupport.raw(a1, v260, 0, v261);
                    v260[1] = v261;
                    if (Long.class == 0) {
                        // goto LABEL_313;
                    }
                    v258 = env;
                    v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v260[2] = v267;
                    v260[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_313;
                    }
                    v270 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_313;
                    }
                    v242 = env;
                    if (Object.class == 0) {
                        // goto LABEL_351;
                    }
                    v272 = NativeSupport.raw(a1, 3, Object.class, 0, v260, v250);
                    v272[0] = v240;
                    v272[1] = "y";
                    v272[2] = v270;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_313;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_313;
                    }
                    v529 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_313;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_313;
                    }
                    v529 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_313;
                    }
                    v278 = NewGlobalRef(v529);
                    v529 = sub_46EF4360ED20(a1, 23388, v278);
                    // goto LABEL_244;
                    // label LABEL_357:
                    v350 = NativeSupport.raw(a1);
                } else {
                    v350 = NativeSupport.raw(a1);
                }
                // label LABEL_314:
                v329 = env;
                if (Pl.class == 0) {
                    // goto LABEL_328;
                }
                if ((NativeSupport.raw(a1, v350, Pl.class)) != 0) {
                    // goto LABEL_327;
                }
                v353 = v350 instanceof Pl;
                // label LABEL_387:
                if (v353 == 0) {
                    // goto LABEL_431;
                }
                // label LABEL_415:
                // goto LABEL_416;
            }
            // label LABEL_244:
            v242 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            v280 = NativeSupport.raw(a1, 4, Object.class, 0, v227);
            v280[0] = v350;
            v280[1] = v238;
            if (Long.class == 0) {
                // goto LABEL_313;
            }
            if (Long.class == 0) {
                // goto LABEL_313;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_313;
            }
            v286 = Long.valueOf();
            v280[2] = v286;
            if (NativeSupport.hasException()) {
                // goto LABEL_313;
            }
            v287 = Long.valueOf();
            v280[3] = v287;
            if (NativeSupport.hasException()) {
                // goto LABEL_313;
            }
            // label LABEL_313:
            v350 = NativeSupport.exceptionOccurred();
            // goto LABEL_314;
            if (((int)v350) != 0) {
                v526 = 1;
                if (0 == 0) {
                    return false;
                }
                // label LABEL_286:
                PopLocalFrame(0);
                return false;
            }
        }
        v133 = 0 + 1;
        // goto LABEL_118;
        v326 = NativeSupport.raw(a1);
        // label LABEL_288:
        v329 = env;
        if (Pl.class == 0) {
            // goto LABEL_328;
        }
        if ((NativeSupport.raw(a1, v326, Pl.class)) != 0) {
            // goto LABEL_290;
        }
        if ((v326 instanceof Pl) == 0) {
            // label LABEL_431:
            Throw(v326);
            // goto LABEL_4;
        }
        // label LABEL_327:
        // label LABEL_368:
        if (((int)(NativeSupport.raw(23390, v529))) != 0) {
            // label LABEL_369:
            v394 = env;
            v395 = NativeSupport.raw(a1, 3, Object.class, 0);
            v395[0] = v326;
            v401 = Long.valueOf();
            v395[1] = v401;
            v402 = Long.valueOf();
            v395[2] = v402;
            v406 = InternalUtil.invokeSpread();
            if (v406 != 0) {
                Throw();
                // goto LABEL_412;
            }
            v441 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_412;
            v439 = NativeSupport.raw(a1);
            // label LABEL_413:
            v349 = env;
            if ((NativeSupport.raw(a1, v439, Pl.class)) == 0) {
                // goto LABEL_431;
            }
            // goto LABEL_415;
            // label LABEL_430:
            NativeSupport.raw(a1);
            // goto LABEL_431;
            // label LABEL_412:
            v439 = NativeSupport.exceptionOccurred();
            // goto LABEL_413;
            // label LABEL_408:
            v439 = NativeSupport.raw(a1);
            // goto LABEL_413;
        }
        if (Object.class == 0) {
            // goto LABEL_412;
        }
        if (lookup == 0) {
            // goto LABEL_412;
        }
        v408 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_385;
        }
        // goto LABEL_412;
        v394 = env;
        if (Class.class == 0) {
            // goto LABEL_408;
        }
        v411 = NativeSupport.raw(a1, 3, Class.class, 0);
        v394 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v411, 0, MethodHandles.Lookup.class);
        v394 = env;
        if (String.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v411, 1, String.class);
        v394 = env;
        if (MethodType.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v411, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_412;
        }
        v418 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_385;
        }
        // goto LABEL_412;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_412;
        }
        v420 = env;
        if (self.findStatic == 0) {
            v439 = NativeSupport.raw(a1);
            // goto LABEL_413;
        }
        v520 = NativeSupport.raw(a1, aBxes);
        v408.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_385:
            v327 = NativeSupport.exceptionOccurred();
            v349 = env;
            if (Pl.class == 0) {
                // goto LABEL_430;
            }
            v353 = NativeSupport.raw(a1, v327, Pl.class);
            // goto LABEL_387;
        }
        if (Pl.class == 0) {
            // label LABEL_460:
            v327 = NativeSupport.exceptionOccurred();
            // goto LABEL_329;
        }
        v426 = env;
        if (Class.class == 0) {
            // goto LABEL_472;
        }
        v427 = NativeSupport.raw(a1, 3, Class.class, 0, v520, v418);
        v426 = env;
        if (Object.class == 0) {
            // goto LABEL_472;
        }
        NativeSupport.raw(a1, v427, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_407;
        }
        v432 = env;
        if (Long.TYPE == 0) {
            v438 = NativeSupport.raw(a1);
            // goto LABEL_473;
        }
        v434 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v427[1] = v434;
        v427[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_407;
        }
        v437 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_407;
        }
        v426 = env;
        if (Object.class != 0) {
            v490 = NativeSupport.raw(a1, 3, Object.class, 0, v427);
            v490[0] = v408;
            v490[1] = "\u00fc";
            v490[2] = v437;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v496 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 23390, v496);
            // goto LABEL_369;
            // label LABEL_407:
            v438 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_472:
            v438 = NativeSupport.raw(a1);
        }
        // label LABEL_473:
        if ((v438 instanceof Pl) == 0) {
            // label LABEL_485:
            Throw(v438);
            // goto LABEL_4;
        }
        // label LABEL_416:
        if (((int)(NativeSupport.raw(23393, v529))) != 0) {
            // label LABEL_417:
            v444 = new Object[3];
            v444[0] = v438;
            v449 = Long.valueOf();
            v444[1] = v449;
            v450 = Long.valueOf();
            v444[2] = v450;
            v454 = InternalUtil.invokeSpread();
            if (v454 != 0) {
                Throw();
            } else {
                // label LABEL_428:
            }
        } else {
            v457 = Object.lookup();
            v459 = new Class[3];
            v459[0] = MethodHandles.Lookup.class;
            v459[1] = String.class;
            v459[2] = MethodType.class;
            v466 = MethodType.methodType();
            v457.findStatic();
            v471 = new Class[3];
            v471[0] = Object.class;
            v471[1] = Long.TYPE;
            v471[2] = Long.TYPE;
            v480 = MethodType.methodType();
            v482 = new Object[3];
            v482[0] = v457;
            v482[1] = "\u00fc";
            v482[2] = v480;
            v529 = InternalUtil.invokeMethodHandle();
            v529 = InternalUtil.spreadOf();
            v488 = NewGlobalRef(v529);
            v529 = sub_46EF4360ED20(a1, 23393, v488);
            // goto LABEL_417;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3eee3860  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void h(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v51;
            long v52;
            long v56;
            long v62;
            long v68;
            long v70;
            long v77;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v115;
            long v118;
            long v126;
            long v128;
            long v134;
            long v137;
            long v139;
            long v142;
            long v147;
            long v156;
            long v159;
            long v167;
            long v169;
            long v175;
            long v179;
            long v180;
            long v186;
            long v187;
            long v191;
            long v194;
            long v196;
            long v198;
            long v199;
            long v200;
            long v202;
            long v205;
            long v209;
            long v211;
            long v216;
            long v220;
            long v226;
            long v228;
            long v235;
            long v238;
            long v240;
            long v246;
            long v247;
            long v251;
            long v252;
            long v258;
            long v259;
            long v263;
            long v265;
            long v266;
            byte v267;
            long v269;
            long v272;
            long v276;
            long v278;
            long v284;
            long v285;
            long v290;
            long v292;
            long v295;
            long v297;
            long v303;
            long v305;
            byte v309;
            long v311;
            long v313;
            long v314;
            long v320;
            long v322;
            long v327;
            long v328;
            long v332;
            long v334;
            long v337;
            long v339;
            long v345;
            long v347;
            long v353;
            long v354;
            long v358;
            long v363;
            long v365;
            long v369;
            long v370;
            long v376;
            long v377;
            long v381;
            long v383;
            long v385;
            long v387;
            long v394;
            long v401;
            long v402;
            long v407;
            long v409;
            long v412;
            long v414;
            long v420;
            long v421;
            long v423;
            long v425;
            long v428;
            long v433;
            long v434;
            long v438;
            long v441;
            long v443;
            long v450;
            long v455;
            long v464;
            long v466;
            long v472;
            long v473;
            long v480;
            long v482;
            long v483;
            long v488;
            long v490;
            long v491;
            long v494;

        if (arg0 == 0) {
            // goto LABEL_64;
        }
        if (arg0.length <= 0) {
            // goto LABEL_64;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_64:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_426;
        }
        v11 = arg0[0].longValue();
        v15 = pH.b ^ v11;
        if (((int)(NativeSupport.raw(23406, v490))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v491 = v68.findStatic();
            return;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v68;
            v93[1] = "\u00fc";
            v93[2] = v91;
            v490 = InternalUtil.invokeMethodHandle();
            v490 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v490);
            v490 = sub_46EF4360ED20(a1, 23406, v99);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(23407, v490))) == 0) {
            v102 = Object.lookup();
            return;
            v104 = new Class[3];
            v104[0] = MethodHandles.Lookup.class;
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v110 = MethodType.methodType();
            return;
            v102.findStatic();
            return;
            v115 = new Class[3];
            v118 = env;
            NativeSupport.raw(a1, v115, 0, Object.class);
            v115[1] = Long.TYPE;
            v115[2] = Long.TYPE;
            v126 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v102;
            v128[1] = "y";
            v128[2] = v126;
            v490 = InternalUtil.invokeMethodHandle();
            v490 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v490);
            v490 = sub_46EF4360ED20(a1, 23407, v134);
        }
        v31 = new Object[3];
        v31[0] = self.a;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(23408, v490))) == 0) {
            v137 = Object.lookup();
            return;
            v139 = new Class[3];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v147 = MethodType.methodType();
            v137.findStatic();
            v156 = new Class[3];
            v159 = env;
            NativeSupport.raw(a1, v156, 0, Object.class);
            v156[1] = Long.TYPE;
            v156[2] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v137;
            v169[1] = "y";
            v169[2] = v167;
            v490 = InternalUtil.invokeMethodHandle();
            v490 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v490);
            v490 = sub_46EF4360ED20(a1, 23408, v175);
        }
        v46 = new Object[3];
        v46[0] = self.a;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v488 = (int)(v56.booleanValue());
        if (v27 != 0) {
            // goto LABEL_51;
        }
        if (self == 0) {
            v198 = env;
            if (NullPointerException.class == 0) {
                v200 = NativeSupport.raw(a1);
                v205 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_407;
                }
                if ((NativeSupport.raw(a1, v200, Pl.class)) == 0) {
                    if ((v200 instanceof Pl) == 0) {
                        // goto LABEL_407;
                    }
                    // goto LABEL_274;
                }
                // goto LABEL_224;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
        }
        if (pH.class == 0) {
            // goto LABEL_221;
        }
        if (self.z == 0) {
            // goto LABEL_221;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (((int)(NativeSupport.raw(23409, v490))) != 0) {
            // goto LABEL_160;
        }
        if (Object.class == 0) {
            // goto LABEL_221;
        }
        if (lookup == 0) {
            // goto LABEL_221;
        }
        v491 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        // label LABEL_221:
        v247 = NativeSupport.exceptionOccurred();
        // goto LABEL_222;
        v179 = env;
        if (Class.class == 0) {
            // goto LABEL_244;
        }
        v209 = NativeSupport.raw(a1, 3, Class.class, 0);
        v211 = env;
        NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
        v211 = env;
        NativeSupport.raw(a1, v209, 1, String.class);
        v211 = env;
        NativeSupport.raw(a1, v209, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_183;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (pH.class == 0) {
            // goto LABEL_183;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_183;
        }
        v220 = env;
        if (self.findStatic == 0) {
            v199 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        NativeSupport.raw(a1, aBxes);
        v491 = v491.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (Boolean.class == 0) {
            // goto LABEL_183;
        }
        v226 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_339;
        }
        v494 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v211 = env;
        if (Class.class == 0) {
            // goto LABEL_340;
        }
        v228 = NativeSupport.raw(a1, 4, Class.class, 0);
        v211 = env;
        if (Object.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v228, 0, Object.class);
        v228[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        v226 = env;
        if (Long.TYPE == 0) {
            // label LABEL_339:
            v199 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        v235 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v228[2] = v235;
        v228[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_183;
        }
        v238 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v211 = env;
        v240 = NativeSupport.raw(a1, 3, Object.class, 0, v228, v216);
        v240[0] = v491;
        v240[1] = "y";
        v240[2] = v238;
        v490 = InternalUtil.invokeMethodHandle();
        v490 = InternalUtil.spreadOf();
        v246 = NewGlobalRef(v490);
        v490 = sub_46EF4360ED20(a1, 23409, v246);
        // label LABEL_160:
        v179 = env;
        v180 = NativeSupport.raw(a1, 4, Object.class, 0);
        v180[0] = v41;
        v180[1] = self.z;
        v186 = Long.valueOf();
        v180[2] = v186;
        v187 = Long.valueOf();
        v180[3] = v187;
        v191 = InternalUtil.invokeSpread();
        v488 = (int)(v191.booleanValue());
        if (((int)v488) != 0) {
            v488 = v488;
            if (self == 0) {
                v194 = env;
                if (NullPointerException.class == 0) {
                    v196 = NativeSupport.raw(a1);
                    // label LABEL_279:
                    v202 = env;
                    if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
                        v309 = v196 instanceof Pl;
                        // goto LABEL_367;
                    }
                    // goto LABEL_274;
                    // label LABEL_282:
                    NativeSupport.raw(a1);
                    // label LABEL_283:
                    // goto LABEL_407;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_180;
                }
            }
            // label LABEL_180:
            v196 = NativeSupport.exceptionOccurred();
            // goto LABEL_279;
            if (((int)v488) == ((int)self)) {
                return;
            }
        }
        if (((int)(NativeSupport.raw(23476, v490))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            if (lookup == 0) {
                // goto LABEL_364;
            }
            v311 = Object.lookup();
            // goto LABEL_364;
            v313 = env;
            if (Class.class == 0) {
                // goto LABEL_408;
            }
            v314 = NativeSupport.raw(a1, 3, Class.class, 0);
            v313 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, v314, 0, MethodHandles.Lookup.class);
            v313 = env;
            if (String.class == 0) {
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, v314, 1, String.class);
            v313 = env;
            if (MethodType.class == 0) {
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, v314, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_364;
            }
            v320 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            // goto LABEL_364;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            v322 = env;
            if (self.findStatic == 0) {
                // label LABEL_409:
                v363 = NativeSupport.raw(a1);
                // label LABEL_365:
                v305 = env;
                v309 = NativeSupport.raw(a1, v363, Pl.class);
                // label LABEL_367:
                if (v309 == 0) {
                    // goto LABEL_407;
                }
                // goto LABEL_405;
                // label LABEL_369:
                NativeSupport.raw(a1);
                // goto LABEL_407;
            }
            v482 = NativeSupport.raw(a1, aBxes);
            v491 = v311.findStatic();
            // label LABEL_364:
            v363 = NativeSupport.exceptionOccurred();
            // goto LABEL_365;
            v313 = env;
            // label LABEL_408:
            v363 = NativeSupport.raw(a1);
            // goto LABEL_365;
            NativeSupport.raw(a1, v327, 0, v328);
            if (Long.class == 0) {
                // goto LABEL_364;
            }
            v332 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_337;
            }
            v334 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v327[1] = v334;
            v327[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v337 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v313 = env;
            if (Object.class == 0) {
                // goto LABEL_408;
            }
            v339 = NativeSupport.raw(a1, 3, Object.class, 0, v327);
            v339[0] = v311;
            v339[1] = "y";
            v339[2] = v337;
            if (InternalUtil.class == 0) {
                // goto LABEL_364;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_364;
            }
            v490 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_364;
            }
            v490 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v345 = NewGlobalRef(v490);
            v490 = sub_46EF4360ED20(a1, 23476, v345);
        }
        v313 = env;
        if (Object.class == 0) {
            // goto LABEL_408;
        }
        v347 = NativeSupport.raw(a1, 3, Object.class, 0);
        v347[0] = v41;
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_364;
        }
        v353 = Long.valueOf();
        v347[1] = v353;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        v354 = Long.valueOf();
        v347[2] = v354;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_364;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_364;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_364;
        }
        v358 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (self == 0) {
            v332 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
        }
        if (pH.class == 0) {
            // goto LABEL_364;
        }
        if (self.z == 0) {
            // goto LABEL_364;
        }
        self.z = v358;
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        // goto LABEL_334;
        v332 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        // label LABEL_334:
        self.U = LOBYTE(v488);
        // label LABEL_51:
        v62 = Long.valueOf(v15 ^ 0x5F911AA76EB9);
        // [invalid target] v15 ^ 0x5F911AA76EB9[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.m(v15 ^ 0x5F911AA76EB9);
        }
        return;
        // goto LABEL_364;
        // label LABEL_337:
        v363 = NativeSupport.raw(a1);
        // goto LABEL_365;
        // goto LABEL_221;
        // label LABEL_244:
        v247 = NativeSupport.raw(a1);
        // label LABEL_222:
        v202 = env;
        if (Pl.class == 0) {
            // goto LABEL_282;
        }
        if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
            v267 = v247 instanceof Pl;
            // label LABEL_273:
            if (v267 == 0) {
                // goto LABEL_407;
            }
            // label LABEL_274:
            // goto LABEL_347;
        }
        // label LABEL_224:
        if (((int)(NativeSupport.raw(23410, v490))) != 0) {
            // goto LABEL_225;
        }
        // label LABEL_241:
        v266 = NativeSupport.exceptionOccurred();
        // label LABEL_271:
        v305 = env;
        if (Pl.class == 0) {
            // goto LABEL_369;
        }
        v267 = NativeSupport.raw(a1, v266, Pl.class);
        // goto LABEL_273;
        v251 = env;
        if (Class.class == 0) {
            // goto LABEL_270;
        }
        v269 = NativeSupport.raw(a1, 3, Class.class, 0);
        v251 = env;
        // label LABEL_270:
        v266 = NativeSupport.raw(a1);
        // goto LABEL_271;
        NativeSupport.raw(a1, v269, 2, v272);
        if (methodType == 0) {
            // goto LABEL_241;
        }
        v276 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_241;
        }
        // goto LABEL_241;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_241;
        }
        v278 = env;
        if (self.findStatic == 0) {
            v266 = NativeSupport.raw(a1);
            // goto LABEL_271;
        }
        v480 = NativeSupport.raw(a1, aBxes);
        v491 = v265.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_241;
        }
        if (Pl.class == 0) {
            // label LABEL_410:
            v200 = NativeSupport.exceptionOccurred();
            // goto LABEL_283;
        }
        v284 = env;
        v285 = NativeSupport.raw(a1, 3, Class.class, 0, v480, v276);
        v284 = env;
        NativeSupport.raw(a1, v285, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_269;
        }
        v290 = env;
        if (Long.TYPE == 0) {
            v303 = NativeSupport.raw(a1);
            // goto LABEL_345;
        }
        v292 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v285[1] = v292;
        v285[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_269;
        }
        v295 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        v284 = env;
        v297 = NativeSupport.raw(a1, 3, Object.class, 0, v285);
        v297[0] = v265;
        v297[1] = "\u00fc";
        v297[2] = v295;
        v490 = InternalUtil.invokeMethodHandle();
        v490 = InternalUtil.spreadOf();
        v421 = NewGlobalRef(v490);
        v490 = sub_46EF4360ED20(a1, 23410, v421);
        // label LABEL_225:
        v251 = env;
        v252 = NativeSupport.raw(a1, 3, Object.class, 0);
        v252[0] = v247;
        v258 = Long.valueOf();
        v252[1] = v258;
        v259 = Long.valueOf();
        v252[2] = v259;
        v263 = InternalUtil.invokeSpread();
        if (v263 != 0) {
            Throw();
        } else {
            v365 = env;
            if (NullPointerException.class == 0) {
                v266 = NativeSupport.raw(a1);
                // goto LABEL_271;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_241;
        // goto LABEL_270;
        // label LABEL_269:
        v303 = NativeSupport.exceptionOccurred();
        // label LABEL_345:
        if ((v303 instanceof Pl) == 0) {
            // goto LABEL_459;
        }
        // label LABEL_347:
        if (((int)(NativeSupport.raw(23474, v490))) != 0) {
            // goto LABEL_348;
        }
        if (Object.class == 0) {
            // goto LABEL_364;
        }
        if (lookup == 0) {
            // goto LABEL_364;
        }
        v383 = Object.lookup();
        // goto LABEL_364;
        v313 = env;
        v387 = NativeSupport.raw(a1, 3, Class.class, 0);
        v313 = env;
        NativeSupport.raw(a1, v387, 0, MethodHandles.Lookup.class);
        v313 = env;
        NativeSupport.raw(a1, v387, 1, String.class);
        v313 = env;
        NativeSupport.raw(a1, v387, 2, MethodType.class);
        v394 = MethodType.methodType();
        v322 = env;
        v483 = NativeSupport.raw(a1, aBxes);
        v491 = v383.findStatic();
        v401 = env;
        v402 = NativeSupport.raw(a1, 3, Class.class, 0, v483, v394);
        v401 = env;
        NativeSupport.raw(a1, v402, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_396;
        }
        v407 = env;
        if (Long.TYPE == 0) {
            v420 = NativeSupport.raw(a1);
            // label LABEL_412:
            if ((v420 instanceof Pl) != 0) {
                // goto LABEL_414;
            }
            // label LABEL_459:
            Throw(v420);
            return;
        }
        v409 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v402[1] = v409;
        v402[2] = Long.TYPE;
        // label LABEL_396:
        // goto LABEL_412;
        v401 = env;
        v414 = NativeSupport.raw(a1, 3, Object.class, 0, v402);
        v414[0] = v383;
        v414[1] = "\u00fc";
        v414[2] = v412;
        v490 = InternalUtil.invokeMethodHandle();
        v490 = InternalUtil.spreadOf();
        v473 = NewGlobalRef(v490);
        v490 = sub_46EF4360ED20(a1, 23474, v473);
        // label LABEL_348:
        v369 = env;
        if (Object.class == 0) {
            v385 = NativeSupport.raw(a1);
            // goto LABEL_403;
        }
        v370 = NativeSupport.raw(a1, 3, Object.class, 0);
        v370[0] = v420;
        v376 = Long.valueOf();
        v370[1] = v376;
        v377 = Long.valueOf();
        v370[2] = v377;
        v381 = InternalUtil.invokeSpread();
        if (v381 != 0) {
            Throw();
        } else {
            v423 = env;
            if (NullPointerException.class == 0) {
                v385 = NativeSupport.raw(a1);
                // label LABEL_403:
                v425 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v385, Pl.class)) != 0) {
                        // label LABEL_405:
                        // label LABEL_414:
                        if (((int)(NativeSupport.raw(23477, v490))) == 0) {
                            v441 = Object.lookup();
                            return;
                            v443 = new Class[3];
                            v443[0] = MethodHandles.Lookup.class;
                            v443[1] = String.class;
                            v443[2] = MethodType.class;
                            v450 = MethodType.methodType();
                            return;
                            v441.findStatic();
                            return;
                            v455 = new Class[3];
                            v455[0] = Object.class;
                            v455[1] = Long.TYPE;
                            v455[2] = Long.TYPE;
                            v464 = MethodType.methodType();
                            v466 = new Object[3];
                            v466[0] = v441;
                            v466[1] = "\u00fc";
                            v466[2] = v464;
                            v490 = InternalUtil.invokeMethodHandle();
                            v490 = InternalUtil.spreadOf();
                            v472 = NewGlobalRef(v490);
                            v490 = sub_46EF4360ED20(a1, 23477, v472);
                        }
                        v428 = new Object[3];
                        v428[0] = v385;
                        v433 = Long.valueOf();
                        v428[1] = v433;
                        v434 = Long.valueOf();
                        v428[2] = v434;
                        v438 = InternalUtil.invokeSpread();
                        if (v438 != 0) {
                            Throw();
                            return;
                        }
                        // label LABEL_426:
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_407:
                Throw(v385);
                return;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v385 = NativeSupport.exceptionOccurred();
        // goto LABEL_403;
        // goto LABEL_396;
        v420 = NativeSupport.raw(a1);
        // goto LABEL_412;
        // goto LABEL_410;
        // goto LABEL_364;
        // goto LABEL_409;
        // goto LABEL_364;
        // goto LABEL_408;
        v303 = NativeSupport.raw(a1);
        // goto LABEL_345;
        // label LABEL_183:
        v199 = NativeSupport.exceptionOccurred();
        // label LABEL_184:
        v202 = env;
        if (Pl.class == 0) {
            // goto LABEL_282;
        }
        if ((NativeSupport.raw(a1, v199, Pl.class)) == 0) {
            if ((v199 instanceof Pl) == 0) {
                // goto LABEL_407;
            }
            // goto LABEL_274;
        }
        // goto LABEL_224;
        // label LABEL_340:
        v199 = NativeSupport.raw(a1);
        // goto LABEL_184;
    }

    // native EA: 0x46ef3eee8e90  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void m(Object[] arg0) {
            byte v8;
            long v21;
            long v25;
            long v29;
            long v33;
            int v35;
            long v44;
            long v46;
            long v52;
            long v61;
            long v69;
            long v71;
            long v77;
            Object[] v82 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_48;
        }
        if (arg0.length <= 0) {
            // goto LABEL_48;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_48:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_50;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (self.c == 0) {
            // goto LABEL_50;
        }
        self.c.clear();
        if (self == 0) {
        }
        if (self.L != 0) {
            self.L.clear();
            if (((int)(NativeSupport.raw(23411, stack))) == 0) {
                v44 = Object.lookup();
                return;
                v46 = new Class[3];
                v46[0] = MethodHandles.Lookup.class;
                v46[1] = String.class;
                v46[2] = MethodType.class;
                v52 = MethodType.methodType();
                return;
                v44.findStatic();
                v61 = new Class[2];
                v61[0] = Integer.TYPE;
                v61[1] = Long.TYPE;
                v69 = MethodType.methodType();
                v71 = new Object[3];
                v71[0] = v44;
                v71[1] = "c";
                v71[2] = v69;
                v77 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v21 = new Object[2];
            v25 = Integer.valueOf();
            v21[0] = v25;
            v29 = Long.valueOf();
            v21[1] = v29;
            v33 = InternalUtil.invokeSpread();
            v35 = v33.intValue();
            self.J = v35;
        } else {
            // label LABEL_50:
        }
    }

    // native EA: 0x46ef3eee9dc0  (([Ljava/lang/Object;)La/tM;)
    // lift confidence: low
    private tM i(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallIntMethodA x1, CallObjectMethodA x3, CallStaticObjectMethodA x10, CallVoidMethodA x3, ExceptionCheck x503, ExceptionClear x54, ExceptionOccurred x131, GetArrayLength x5, GetObjectArrayElement x5, GetObjectField x25, GetStaticLongField x1, GetStaticObjectField x97, IsInstanceOf x61, NewGlobalRef x40, NewObjectArray x169, NewStringUTF x80, PopLocalFrame x2, SetObjectArrayE
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ef080a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean a(Object[] arg0) {
            byte v11;
            int v14;
            byte v17;
            long v19;
            long v24;
            long v29;
            long v30;
            long v31;
            long v35;
            long v39;
            byte v42;
            long v44;
            long v47;
            long v49;
            long v51;
            long v52;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v94;
            long v95;
            int v101;
            long v103;
            long v106;
            long v108;
            long v109;
            long v116;
            long v118;
            long v125;
            long v126;
            long v132;
            long v135;
            long v137;
            long v143;
            long v146;
            long v152;
            long v153;
            long v157;
            int v159;
            int v161;
            long v165;
            long v168;
            long v173;
            long v177;
            long v183;
            long v186;
            long v188;
            long v194;
            long v196;
            long v197;
            long v199;
            long v201;
            long v202;
            long v208;
            long v209;
            long v213;
            long v215;
            long v216;
            long v218;
            long v220;
            long v223;
            long v226;
            long v230;
            long v232;
            long v237;
            long v238;
            long v243;
            long v246;
            long v249;
            long v251;
            long v254;
            long v255;
            long v261;
            long v262;
            long v266;
            long v268;
            long v269;
            long v271;
            long v273;
            long v280;
            long v282;
            long v287;
            long v288;
            long v293;
            long v295;
            long v299;
            long v301;
            long v307;
            long v310;
            long v316;
            long v317;
            long v321;
            long v324;
            long v326;
            long v333;
            long v338;
            long v341;
            long v349;
            long v351;
            long v357;
            long v359;
            long v361;
            long v363;
            long v370;
            long v371;
            long v374;
            long v376;
            long v383;
            long v385;
            long v388;
            long v390;
            int v391;
            long v393;

        if (arg0 == 0) {
            // goto LABEL_305;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_306;
        }
        if (Integer.class == 0) {
            // goto LABEL_308;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_153;
        }
        if (Integer.class == 0) {
            // goto LABEL_308;
        }
        if (self.intValue == 0) {
            // goto LABEL_308;
        }
        if (arg0[1] == 0) {
            // goto LABEL_305;
        }
        v14 = arg0[1].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_308;
        }
        v17 = arg0[0] instanceof Long;
        if (v17 == 0) {
            // label LABEL_153:
            // label LABEL_154:
            // goto LABEL_306;
        }
        if (Long.class == 0) {
            // goto LABEL_308;
        }
        if (self.longValue == 0) {
            // goto LABEL_308;
        }
        if (arg0[0] == 0) {
            // goto LABEL_305;
        }
        v19 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (pH.class == 0) {
            // goto LABEL_308;
        }
        if (pH.b == 0) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (((int)(NativeSupport.raw(23461, v383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_308;
            }
            if (lookup == 0) {
                // goto LABEL_308;
            }
            v385 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            // goto LABEL_308;
            if (Class.class == 0) {
                // goto LABEL_308;
            }
            v165 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_308;
            }
            v168 = env;
            NativeSupport.raw(a1, v165, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_308;
            }
            v165[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_308;
            }
            v165[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_308;
            }
            v173 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_308;
            }
            if (self.findStatic == 0) {
                // goto LABEL_308;
            }
            v385 = v385.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            // goto LABEL_308;
            if (Class.class == 0) {
                // goto LABEL_308;
            }
            v177 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_308;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_308;
            }
            v183 = GetStaticObjectField(Long.class);
            v177[0] = v183;
            v177[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_308;
            }
            v186 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (Object.class == 0) {
                // goto LABEL_308;
            }
            v188 = new Object[3];
            v188[0] = v385;
            v188[1] = "\u00fc";
            v188[2] = v186;
            if (InternalUtil.class == 0) {
                // goto LABEL_308;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_308;
            }
            v383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_308;
            }
            v383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            v194 = NewGlobalRef(v383);
            v383 = sub_46EF4360ED20(a1, 23461, v194);
        }
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_308;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_308;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        v30 = v19 ^ pH.b;
        v31 = Long.valueOf();
        v24[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_308;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_308;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_308;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
        }
        if (pH.class == 0) {
            // goto LABEL_308;
        }
        if (self.M == 0) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (List.class == 0) {
            // goto LABEL_308;
        }
        if (self.iterator == 0) {
            // goto LABEL_308;
        }
        if (self.M == 0) {
            // label LABEL_305:
            // label LABEL_306:
            // goto LABEL_308;
        }
        v39 = self.M.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (Iterator.class == 0) {
            // goto LABEL_308;
        }
        v391 = v14 + 1;
        while (1) {
            v388 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_308;
            }
            if (v39 == 0) {
                // goto LABEL_305;
            }
            v42 = v39.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (v42 == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_308;
            }
            v44 = v39.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (wX.class == 0) {
                // goto LABEL_308;
            }
            v47 = env;
            if ((NativeSupport.raw(a1, v44, wX.class)) == 0) {
                // goto LABEL_154;
            }
            if (((int)(NativeSupport.raw(23462, v383))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_184;
                }
                if (lookup == 0) {
                    // goto LABEL_184;
                }
                v49 = Object.lookup();
                // goto LABEL_184;
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_185;
                }
                v52 = NativeSupport.raw(a1, 3, Class.class, 0);
                v51 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_185;
                }
                NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
                v51 = env;
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                NativeSupport.raw(a1, v52, 1, String.class);
                v51 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_185;
                }
                NativeSupport.raw(a1, v52, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_184;
                }
                v59 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_184;
                }
                // goto LABEL_184;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_184;
                }
                v61 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, aBxes);
                    v390 = v49.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_184;
                    }
                    v67 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_212;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v51 = env;
                    NativeSupport.raw(a1, v69, 0, v70);
                    if (Long.class == 0) {
                        // goto LABEL_184;
                    }
                    v67 = env;
                    v75 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v69[1] = v75;
                    v69[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_184;
                    }
                    v78 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    v51 = env;
                    if (Object.class == 0) {
                        // goto LABEL_185;
                    }
                    v80 = NativeSupport.raw(a1, 3, Object.class, 0, v69, v59);
                    v80[0] = v49;
                    v80[1] = "y";
                    v80[2] = v78;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_184;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_184;
                    }
                    v383 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_184;
                    }
                    v383 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    v86 = NewGlobalRef(v383);
                    v383 = sub_46EF4360ED20(a1, 23462, v86);
                    // goto LABEL_78;
                    // label LABEL_212:
                    v196 = NativeSupport.raw(a1);
                } else {
                    v196 = NativeSupport.raw(a1);
                }
                // label LABEL_186:
                v199 = env;
                if (Pl.class == 0) {
                    // goto LABEL_311;
                }
                if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
                    // goto LABEL_312;
                }
                if (((int)(NativeSupport.raw(23463, v383))) != 0) {
                    // label LABEL_189:
                    v201 = env;
                    v202 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v202[0] = v196;
                    v208 = Long.valueOf();
                    v202[1] = v208;
                    v209 = Long.valueOf();
                    v202[2] = v209;
                    v213 = InternalUtil.invokeSpread();
                    v215 = env;
                    if (NativeSupport.hasException()) {
                        v216 = NativeSupport.raw(a1);
                        // label LABEL_248:
                        v199 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_311;
                        }
                        if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
                            // goto LABEL_312;
                        }
                        // goto LABEL_250;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v213 != 0) {
                            Throw(v213);
                        } else {
                            v251 = env;
                            if (NullPointerException.class == 0) {
                                v216 = NativeSupport.raw(a1);
                                // goto LABEL_248;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_247:
                    v216 = NativeSupport.exceptionOccurred();
                    // goto LABEL_248;
                    // goto LABEL_233;
                }
                if (Object.class == 0) {
                    // goto LABEL_247;
                }
                if (lookup == 0) {
                    // goto LABEL_247;
                }
                v218 = Object.lookup();
                // goto LABEL_247;
                v201 = env;
                if (Class.class == 0) {
                    // goto LABEL_233;
                }
                v223 = NativeSupport.raw(a1, 3, Class.class, 0);
                v201 = env;
                // label LABEL_233:
                v216 = NativeSupport.raw(a1);
                // goto LABEL_248;
                NativeSupport.raw(a1, v223, 2, v226);
                if (methodType == 0) {
                    // goto LABEL_247;
                }
                v230 = Object.methodType();
                // goto LABEL_247;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_247;
                }
                v232 = env;
                if (self.findStatic == 0) {
                    v216 = NativeSupport.raw(a1);
                    // goto LABEL_248;
                }
                v374 = NativeSupport.raw(a1, aBxes);
                v218.findStatic();
                if (Pl.class == 0) {
                    // goto LABEL_345;
                }
                v237 = env;
                v238 = NativeSupport.raw(a1, 3, Class.class, 0, v374, v230, MethodHandles.Lookup.class);
                v237 = env;
                NativeSupport.raw(a1, v238, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_361;
                }
                v243 = env;
                if (Long.TYPE == 0) {
                    v361 = NativeSupport.raw(a1);
                    // goto LABEL_363;
                }
                v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v238[1] = v246;
                v238[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_361;
                }
                v249 = Object.methodType();
                if (NativeSupport.hasException()) {
                    v197 = NativeSupport.exceptionOccurred();
                    if ((v197 instanceof Pl) == 0) {
                        // goto LABEL_312;
                    }
                    // goto LABEL_250;
                }
                v237 = env;
                v363 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
                v363[0] = v218;
                v363[1] = "\u00fc";
                v363[2] = v249;
                v383 = InternalUtil.invokeMethodHandle();
                v383 = InternalUtil.spreadOf();
                v371 = NewGlobalRef(v383);
                v383 = sub_46EF4360ED20(a1, 23463, v371);
                // goto LABEL_189;
                // label LABEL_361:
                v361 = NativeSupport.exceptionOccurred();
                // goto LABEL_363;
                v361 = NativeSupport.raw(a1);
                // label LABEL_363:
                if ((v361 instanceof Pl) == 0) {
                    // goto LABEL_312;
                }
                // goto LABEL_250;
                v197 = NativeSupport.exceptionOccurred();
                v199 = env;
                if (Pl.class == 0) {
                    // goto LABEL_311;
                }
                if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
                    // goto LABEL_312;
                }
                // label LABEL_250:
                if (((int)(NativeSupport.raw(23464, v383))) != 0) {
                    // goto LABEL_251;
                }
                if (Object.class == 0) {
                    // goto LABEL_265;
                }
                if (lookup == 0) {
                    // goto LABEL_265;
                }
                v271 = Object.lookup();
                // goto LABEL_265;
                v254 = env;
                if (Class.class == 0) {
                    // goto LABEL_291;
                }
                v273 = NativeSupport.raw(a1, 3, Class.class, 0);
                v254 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_291;
                }
                NativeSupport.raw(a1, v273, 0, MethodHandles.Lookup.class);
                v254 = env;
                if (String.class == 0) {
                    // goto LABEL_291;
                }
                NativeSupport.raw(a1, v273, 1, String.class);
                v254 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_291;
                }
                NativeSupport.raw(a1, v273, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_265;
                }
                v280 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                // goto LABEL_265;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_265;
                }
                v282 = env;
                if (self.findStatic == 0) {
                    v269 = NativeSupport.raw(a1);
                    // goto LABEL_292;
                }
                v376 = NativeSupport.raw(a1, aBxes);
                v271.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_265:
                    v269 = NativeSupport.exceptionOccurred();
                    // goto LABEL_292;
                }
                v287 = env;
                v288 = NativeSupport.raw(a1, 3, Class.class, 0, v376, v280, MethodHandles.Lookup.class);
                v287 = env;
                NativeSupport.raw(a1, v288, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_290;
                }
                v293 = env;
                if (Long.TYPE == 0) {
                    v307 = NativeSupport.raw(a1);
                    // label LABEL_351:
                    if ((v307 instanceof Pl) == 0) {
                        // goto LABEL_312;
                    }
                    // goto LABEL_294;
                }
                v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v288[1] = v295;
                v288[2] = Long.TYPE;
                // label LABEL_290:
                // goto LABEL_351;
                v287 = env;
                v301 = NativeSupport.raw(a1, 3, Object.class, 0, v288);
                v301[0] = v271;
                v301[1] = "\u00fc";
                v301[2] = v299;
                v383 = InternalUtil.invokeMethodHandle();
                v383 = InternalUtil.spreadOf();
                v370 = NewGlobalRef(v383);
                v383 = sub_46EF4360ED20(a1, 23464, v370);
                // label LABEL_251:
                v254 = env;
                v255 = NativeSupport.raw(a1, 3, Object.class, 0);
                v255[0] = v307;
                if (Long.class == 0) {
                    // goto LABEL_265;
                }
                if (Long.class == 0) {
                    // goto LABEL_265;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_265;
                }
                v261 = Long.valueOf();
                v255[1] = v261;
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                v262 = Long.valueOf();
                v255[2] = v262;
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_265;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_265;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_265;
                }
                v266 = InternalUtil.invokeSpread();
                v268 = env;
                if (NativeSupport.hasException()) {
                    v269 = NativeSupport.raw(a1);
                    // goto LABEL_292;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_265;
                }
                if (v266 != 0) {
                    Throw(v266);
                    // goto LABEL_265;
                }
                v359 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_265;
                v269 = NativeSupport.raw(a1);
                // label LABEL_292:
                v199 = env;
                if ((NativeSupport.raw(a1, v269, Pl.class)) != 0) {
                    // goto LABEL_294;
                }
                // label LABEL_312:
                Throw(v269);
                // goto LABEL_308;
                // label LABEL_311:
                NativeSupport.raw(a1);
                // goto LABEL_312;
                // label LABEL_291:
                v269 = NativeSupport.raw(a1);
                // goto LABEL_292;
                // goto LABEL_290;
                v307 = NativeSupport.raw(a1);
                // goto LABEL_351;
                // label LABEL_345:
                v321 = NativeSupport.exceptionOccurred();
                // label LABEL_346:
                Throw(v321);
                // goto LABEL_308;
            }
            // label LABEL_78:
            v51 = env;
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            v88 = NativeSupport.raw(a1, 3, Object.class, 0);
            v88[0] = v44;
            if (Long.class == 0) {
                // goto LABEL_184;
            }
            if (Long.class == 0) {
                // goto LABEL_184;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_184;
            }
            v94 = Long.valueOf();
            v88[1] = v94;
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            v95 = Long.valueOf();
            v88[2] = v95;
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            // label LABEL_184:
            v196 = NativeSupport.exceptionOccurred();
            // goto LABEL_186;
            if ((v30 >= 2) && (v288 != 0)) {
                break;
            }
            if ((v30 >= 2) && (v288 == 0)) {
                if (v101 <= v391) {
                    // goto LABEL_148;
                }
                if (self == 0) {
                    v103 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_239;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                }
                if (pH.class == 0) {
                    // goto LABEL_206;
                }
                v103 = env;
                if (self.x == 0) {
                    // goto LABEL_239;
                }
                v390 = NativeSupport.raw(a1, self, self.x);
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                if (((int)(NativeSupport.raw(23465, v383))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_206;
                    }
                    if (lookup == 0) {
                        // goto LABEL_206;
                    }
                    v106 = Object.lookup();
                    // goto LABEL_206;
                    v108 = env;
                    if (Class.class == 0) {
                        // goto LABEL_235;
                    }
                    v109 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v108 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
                    v108 = env;
                    if (String.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v109, 1, String.class);
                    v108 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v109, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_206;
                    }
                    v116 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                    // goto LABEL_206;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_206;
                    }
                    v118 = env;
                    if (self.findStatic == 0) {
                        v220 = NativeSupport.raw(a1);
                        // goto LABEL_207;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v393 = v106.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_206;
                    }
                    v103 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_239;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v108 = env;
                    // label LABEL_235:
                    v220 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                    NativeSupport.raw(a1, v125, 0, v126);
                    v125[1] = v126;
                    if (Long.class == 0) {
                        // goto LABEL_206;
                    }
                    v103 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_239:
                        v220 = NativeSupport.raw(a1);
                        // goto LABEL_207;
                    }
                    v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v125[2] = v132;
                    v125[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_206;
                    }
                    v135 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                    v108 = env;
                    if (Object.class == 0) {
                        // goto LABEL_235;
                    }
                    v137 = NativeSupport.raw(a1, 3, Object.class, 0, v125, v116);
                    v137[0] = v106;
                    v137[1] = "y";
                    v137[2] = v135;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_206;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_206;
                    }
                    v383 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_206;
                    }
                    v383 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                    v143 = NewGlobalRef(v383);
                    v383 = sub_46EF4360ED20(a1, 23465, v143);
                }
                v108 = env;
                if (Object.class == 0) {
                    // goto LABEL_235;
                }
                v146 = NativeSupport.raw(a1, 4, Object.class, 0);
                v146[0] = v390;
                v146[1] = v44;
                v152 = Long.valueOf();
                v146[2] = v152;
                v153 = Long.valueOf();
                v146[3] = v153;
                v157 = InternalUtil.invokeSpread();
                v159 = v157.booleanValue();
                // goto LABEL_147;
                // label LABEL_206:
                v220 = NativeSupport.exceptionOccurred();
                // label LABEL_207:
                v199 = env;
                if ((NativeSupport.raw(a1, v220, Pl.class)) == 0) {
                    // goto LABEL_312;
                }
                // label LABEL_294:
                if (((int)(NativeSupport.raw(23466, v383))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_308;
                    }
                    if (lookup == 0) {
                        // goto LABEL_308;
                    }
                    v324 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    // goto LABEL_308;
                    if (Class.class == 0) {
                        // goto LABEL_308;
                    }
                    v326 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_308;
                    }
                    v326[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_308;
                    }
                    v326[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_308;
                    }
                    v326[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_308;
                    }
                    v333 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    // goto LABEL_308;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_308;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_308;
                    }
                    v324.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    // goto LABEL_308;
                    if (Class.class == 0) {
                        // goto LABEL_308;
                    }
                    v338 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_308;
                    }
                    v341 = env;
                    NativeSupport.raw(a1, v338, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_308;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_308;
                    }
                    v338[1] = Long.TYPE;
                    v338[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_308;
                    }
                    v349 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_308;
                    }
                    v351 = new Object[3];
                    v351[0] = v324;
                    v351[1] = "\u00fc";
                    v351[2] = v349;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_308;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_308;
                    }
                    v383 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_308;
                    }
                    v383 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    v357 = NewGlobalRef(v383);
                    v383 = sub_46EF4360ED20(a1, 23466, v357);
                }
                v310 = new Object[3];
                v310[0] = v220;
                v316 = Long.valueOf();
                v310[1] = v316;
                v317 = Long.valueOf();
                v310[2] = v317;
                v321 = InternalUtil.invokeSpread();
                if (v321 == 0) {
                    // goto LABEL_305;
                }
                // goto LABEL_346;
                // label LABEL_308:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
                // goto LABEL_311;
            }
            break;
            // label LABEL_147:
            if (v101 != 0) {
                break;
            }
            // label LABEL_148:
            if (((int)v388) >= 0xFF) {
            } else {
                v161 = v388 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_308;
            }
        }
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ef0c290  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ef0c2a0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x642E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (pH.e == 0) {
            // goto LABEL_206;
        }
        v158 = pH.e.get(v9);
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
        if (pH.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= pH.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(pH.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(pH.d, v40, 2);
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
        if (pH.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = pH.g.get(v158);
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
            if (((int)(NativeSupport.raw(23468, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 23468, v119);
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
            if (((int)(NativeSupport.raw(23469, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 23469, v125);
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
                        if (((int)(NativeSupport.raw(23470, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x480070002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 23470, v155);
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
            if (pH.class == 0) {
                // goto LABEL_185;
            }
            if (pH.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (pH.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, pH.class, pH.g);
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
        if (pH.e == 0) {
            // goto LABEL_206;
        }
        v158 = pH.e.putIfAbsent(v9);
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

    // native EA: 0x46ef3ef0e580  ((IJIIJ)I)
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

    // native EA: 0x46ef3ef0e680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = pH.a(v73);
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

    // native EA: 0x46ef3ef0f280  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (pH.class == 0) {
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
        if (((int)(NativeSupport.raw(23471, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 23471, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(23472, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 23472, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(23473, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 23473, v86);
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

    // native EA: 0x46ef3ef104f0  ((JJ)I)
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
        if (pH.class == 0) {
            // goto LABEL_138;
        }
        if (pH.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (pH.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= pH.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (pH.j[0] != 0) {
            // goto LABEL_7;
        }
        if (pH.class == 0) {
            // goto LABEL_138;
        }
        if (pH.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (pH.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= pH.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((pH.i[0] != 0) && ((pH.i[0] instanceof String) != 0)) {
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
                    v62 = ((-24) + ((v5 >> 35) & 0x7F)) + ((((-24) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = pH.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (pH.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = pH.i[0].toCharArray();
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
                        if (pH.class == 0) {
                            break;
                        }
                        if (pH.j == 0) {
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
                        if (pH.j == 0) {
                            // goto LABEL_135;
                        }
                        pH.j[(int)v6] = v50;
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

    // native EA: 0x46ef3ef113b0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x245, GetStaticObjectField x9, NewGlobalRef x116, NewString x116, SetObjectArrayElement x120, ThrowNew x5
        return;
    }

    // native EA: 0x46ef3ef1d550  ((JJ)Ljava/lang/Class;)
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

        v53 = pH.a(arg0);
        v54 = v53;
        if (pH.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= pH.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((pH.i[0] == 0) || (v15 = pH.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((pH.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (pH.class == 0) {
            // goto LABEL_41;
        }
        if (pH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (pH.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, pH.class, pH.j);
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
        if (pH.class == 0) {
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
        if (pH.class == 0) {
            // goto LABEL_41;
        }
        if (pH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, pH.class, pH.i);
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

    // native EA: 0x46ef3ef1dd30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ef1e1b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (pH.class == 0) {
            // goto LABEL_4;
        }
        if (pH.a == 0) {
            // goto LABEL_4;
        }
        v30 = pH.a(arg0);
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
                if (pH.class == 0) {
                    // goto LABEL_4;
                }
                if (pH.b == 0) {
                    // goto LABEL_4;
                }
                v30 = pH.b(v30);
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

    // native EA: 0x46ef3ef1e590  ((JJ)Ljava/lang/reflect/Field;)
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

        if (pH.class == 0) {
            // goto LABEL_4;
        }
        if (pH.a == 0) {
            // goto LABEL_4;
        }
        v150 = pH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pH.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (pH.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= pH.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (pH.i[0] != 0) {
            v16 = pH.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (pH.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (pH.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < pH.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (pH.j[0] != 0) {
                        v150 = pH.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (pH.j[0] != 0) {
                            v150 = pH.j[0].substring(v151);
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
                            if (pH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (pH.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = pH.b(v150);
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
                            if (pH.j[0] != 0) {
                                v150 = pH.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (pH.j[0] != 0) {
                                    v150 = pH.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (pH.j[0] != 0) {
                                        v150 = pH.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = pH.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (pH.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = pH.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (pH.i == 0) {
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
                                                if (pH.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                pH.i[(int)v151] = v124;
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
                                                        if (pH.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (pH.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = pH.b(v150);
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
                                            if (pH.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = pH.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(23500, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 23500, v94);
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
                                                if (((int)(NativeSupport.raw(23504, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 23504, v148);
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
                                            if (pH.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = pH.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = pH.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (pH.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (pH.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = pH.b(&0x70639C2B38B25);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = pH.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (pH.class == 0) {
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
        v108 = pH.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (pH.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = pH.i[0].getKey();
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

    // native EA: 0x46ef3ef20570  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ef20cf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (pH.class == 0) {
            // goto LABEL_4;
        }
        if (pH.a == 0) {
            // goto LABEL_4;
        }
        v37 = pH.a(arg0);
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
                if (pH.class == 0) {
                    // goto LABEL_4;
                }
                if (pH.b == 0) {
                    // goto LABEL_4;
                }
                v37 = pH.b(v37);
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

    // native EA: 0x46ef3ef21150  ((JJ)Ljava/lang/reflect/Method;)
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

        if (pH.class == 0) {
            // goto LABEL_4;
        }
        if (pH.a == 0) {
            // goto LABEL_4;
        }
        v315 = pH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pH.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (pH.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= pH.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((pH.i[0] == 0) || (v16 = pH.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = pH.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (pH.i[0] != 0) {
                v315 = pH.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (pH.class == 0) {
            // goto LABEL_4;
        }
        if (pH.b == 0) {
            // goto LABEL_4;
        }
        v315 = pH.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (pH.class == 0) {
                    // goto LABEL_4;
                }
                if (pH.b == 0) {
                    // goto LABEL_4;
                }
                v315 = pH.b(v315);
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
        if (pH.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (pH.a == 0) {
                // goto LABEL_4;
            }
            v315 = pH.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(23524, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 23524, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = pH.b(&0x70639C2B38B25);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (pH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (pH.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = pH.b(v315);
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
                        if (pH.i == 0) {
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
                        if (pH.i == 0) {
                            // goto LABEL_289;
                        }
                        pH.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(23528, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 23528, v172);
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
                        if (((int)(NativeSupport.raw(23533, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 23533, v197);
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
                        if (pH.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = pH.i[0].getName();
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
                        if (pH.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = pH.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(23539, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 23539, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (pH.class == 0) {
                            // goto LABEL_4;
                        }
                        if (pH.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = pH.b(&0x70639C2B38B25);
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
            if (pH.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ef24670  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 208)) > 0x23) || (, !(_bittest64(&0x900000001, (int)(v139 + 48))))) {
            if (((int)v139) != 80) {
                if (pH.class == 0) {
                    // goto LABEL_19;
                }
                if (pH.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (pH.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, pH.class, pH.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (pH.i == 0) {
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
                v139 = NativeSupport.raw(a1, pH.class, pH.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (pH.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, pH.class, pH.a, arg4);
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
                                    if (v139 == 252) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 121) {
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
        if (pH.class == 0) {
            // goto LABEL_19;
        }
        if (pH.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, pH.class, pH.c, arg4);
        v20 = env;
        if (pH.i == 0) {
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
        v139 = NativeSupport.raw(a1, pH.class, pH.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (pH.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, pH.class, pH.a, arg4);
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
                            case 208:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 243:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 240:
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
        if (((int)(NativeSupport.raw(23565, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 23565, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(23567, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 23567, v111);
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
        if (((int)(NativeSupport.raw(23568, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 23568, v114);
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

    // native EA: 0x46ef3ef26490  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = pH.a(arg0);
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

    // native EA: 0x46ef3ef26b10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (pH.class == 0) {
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
        if (pH.class == 0) {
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
        if (((int)(NativeSupport.raw(23574, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 23574, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(23576, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 23576, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(23577, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 23577, v79);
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
            super.<init>(v86, pH.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ef27cc0  (()V)
    // lift confidence: low
    private static void _d821f5126db423494bc0be72b5da4ad9() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v43;
            long v46;
            long v48;
            long v49;
            long v51;
            int v53;
            int v56;
            long v63;
            long v68;
            long v70;
            long v71;
            long v73;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v114;
            int v118;
            int v120;
            int v122;
            long v124;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            int v136;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v165;
            int v170;
            long v171;
            long v173;
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v198;
            int v201;
            long v210;
            long v216;
            long v218;
            long v225;
            long v234;
            long v241;
            long v243;
            long v249;
            long v251;
            long v255;
            long v259;
            long v263;
            long v269;
            long v271;
            long v278;
            long v287;
            long v294;
            long v296;
            long v302;
            long v304;
            long v308;
            long v312;
            long v316;
            long v322;
            long v324;
            long v331;
            long v340;
            long v347;
            long v349;
            long v355;
            long v357;
            long v361;
            long v365;
            long v369;
            long v377;
            long v378;
            long v379;
            long v380;
            long v383;
            long v396;
            long v397;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            int v435;
            Object[] v436 = new Object[2];
            Object[] v438 = new Object[2];
            Object[] v440 = new Object[4];
            Object[] v442 = new Object[4];
            Object[] v443 = new Object[63];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v377 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v377 == 0) {
            // goto LABEL_366;
        }
        v377 = v377.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Zk == 0) {
            // goto LABEL_4;
        }
        v377 = odd.Zk(v377);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pH.class == 0) {
            // goto LABEL_4;
        }
        if (pH.b == 0) {
            // goto LABEL_4;
        }
        pH.b = v377;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v377 = 116;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v377 = new Object[(int)v377];
        if (v377 == 0) {
            // goto LABEL_4;
        }
        if (pH.i == 0) {
            // goto LABEL_4;
        }
        pH.i = v377;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v377 = 116;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v377 = new String[(int)v377];
        if (v377 == 0) {
            // goto LABEL_4;
        }
        if (pH.j == 0) {
            // goto LABEL_4;
        }
        pH.j = v377;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pH.a == 0) {
            // goto LABEL_4;
        }
        pH.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v22 = new HashMap();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        v379.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_366;
        }
        super.<init>(v379);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pH.class == 0) {
            // goto LABEL_4;
        }
        if (pH.g == 0) {
            // goto LABEL_4;
        }
        pH.g = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pH.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = pH.b ^ 0x531F1C9FF060;
        if (((int)(NativeSupport.raw(23584, v405))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v405 = v46.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v48 = NewGlobalRef(v405);
            v30 = sub_46EF4360ED20(env, 23584, v48);
        }
        v377 = Cipher.getInstance(v30);
        v378 = (int)(((int)(v377 >>> 32)) >>> 32);
        v378 = 2;
        if (((int)(NativeSupport.raw(23587, v404))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v404 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v404);
            v35 = sub_46EF4360ED20(env, 23587, v51);
        }
        v379.m256i_i64[0] = v35;
        v379.m256i_i64[0] = SecretKeyFactory.getInstance(v379);
        v379.m256i_i32[2] = 8;
        v39 = new byte[8];
        v379.m256i_i64[1] = v39;
        if (v39 != 0) {
            v379.m256i_i64[2] = v39;
            v379.m256i_i32[6] = 0;
            v380 = (int)(SHIBYTE(pH.b));
            if ((v379.m256i_i32[6] >= v39.length) || (v379.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_367;
            }
            NativeSupport.setByteArrayRegion(v39, v379.m256i_u32[6], 1, v380);
            while (1) {
                v379.m256i_i64[2] = v379.m256i_i64[1];
                v379.m256i_i32[6] = 1;
                v380 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v379.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v379.m256i_i64[1].length;
                if ((v379.m256i_i32[6] >= v56) || (v379.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v380);
                if (0 >= 0xFF) {
                    v435 = *v379.m256i_i8;
                    *v379.m256i_i8 = v435;
                } else {
                    v53 = 0 + 1;
                }
                v379.m256i_i32[4] = ++v43;
                v379.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v379.m256i_i64[2] = new DESKeySpec();
                    if (v379.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v379.m256i_u64[2]) = *(v379.m256i_u64[1]);
                    v379.m256i_i64[1] = v379.m256i_i64[3];
                    v379.m256i_i64[2] = v379.m256i_i64[3];
                    v379.m256i_i64[3] = v379.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v379.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v379.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v379.m256i_i64[0] == 0) {
                        break;
                    }
                    v379.m256i_i64[0] = v379.m256i_i64[0].generateSecret(v379.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v63 = new IvParameterSpec();
                    v379.m256i_i64[1] = v63;
                    if (v63 == 0) {
                        // goto LABEL_4;
                    }
                    v379.m256i_i64[2] = v63;
                    v379.m256i_i32[6] = 8;
                    v379.m256i_i64[3] = new byte[8];
                    if (v379.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v379.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v379.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v377 == 0) {
                        break;
                    }
                    v377.init(v378);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v377 = 29;
                    v68 = new long[29];
                    if (v68 == 0) {
                        // goto LABEL_4;
                    }
                    v377 = 0;
                    if (((int)(NativeSupport.raw(23588, v403))) != 0) {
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
                        v71 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v403 = v71.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v73 = NewGlobalRef(v403);
                        v70 = sub_46EF4360ED20(env, 23588, v73);
                    }
                    v377 = sub_46EF4360F510(env, v70);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v378 = 0;
                    v379.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v70 == 0) {
                        break;
                    }
                    v377 = v70.substring(v378);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(23597, v402))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v84 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v402 = v84.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v86 = NewGlobalRef(v402);
                        v83 = sub_46EF4360ED20(env, 23597, v86);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v377 != 0) {
                        v377 = v377.getBytes(v83);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v378 = 0;
                        v379.m256i_i64[0] = v377;
                        v379.m256i_i32[2] = 0;
                        if (v377 != 0) {
                            if ((v379.m256i_i32[2] < v377.length) && (v379.m256i_i32[2] >= 0)) {
                                v90 = GetPrimitiveArrayCritical(v377, 0);
                                v379.m256i_i32[0] = *(v90 + v379.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v377, v90, 2);
                                v379.m256i_i64[0] = ((long)v379.m256i_u32[0]) << 56;
                                v379.m256i_i64[1] = v377;
                                v379.m256i_i32[4] = 1;
                                if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                    v92 = GetPrimitiveArrayCritical(v377, 0);
                                    v379.m256i_i32[2] = *(v92 + v379.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v377, v92, 2);
                                    v379.m256i_i64[2] = 2;
                                    v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 48;
                                    v379.m256i_i64[1] = v377;
                                    if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                        v94 = GetPrimitiveArrayCritical(v377, 0);
                                        v379.m256i_i32[2] = *(v94 + v379.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v377, v94, 2);
                                        v379.m256i_i64[2] = 3;
                                        v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 40;
                                        v379.m256i_i64[1] = v377;
                                        if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                            v96 = GetPrimitiveArrayCritical(v377, 0);
                                            v379.m256i_i32[2] = *(v96 + v379.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v377, v96, 2);
                                            v379.m256i_i64[2] = 4;
                                            v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 32;
                                            v379.m256i_i64[1] = v377;
                                            if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                                v98 = GetPrimitiveArrayCritical(v377, 0);
                                                v379.m256i_i32[2] = *(v98 + v379.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v377, v98, 2);
                                                v379.m256i_i64[2] = 5;
                                                v379.m256i_i64[0] = (int)(v379.m256i_i32[2] << 24);
                                                v379.m256i_i64[1] = v377;
                                                if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                                    v100 = GetPrimitiveArrayCritical(v377, 0);
                                                    v379.m256i_i32[2] = *(v100 + v379.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v377, v100, 2);
                                                    v379.m256i_i64[2] = 6;
                                                    v379.m256i_i64[0] = v379.m256i_u8[8] << 16;
                                                    v379.m256i_i64[1] = v377;
                                                    if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                                        v102 = GetPrimitiveArrayCritical(v377, 0);
                                                        v379.m256i_i32[2] = *(v102 + v379.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v377, v102, 2);
                                                        v379.m256i_i64[2] = 7;
                                                        v379.m256i_i64[0] = (int)(v379.m256i_i16[4] << 8);
                                                        v379.m256i_i64[1] = v377;
                                                        if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                                            v104 = GetPrimitiveArrayCritical(v377, 0);
                                                            v379.m256i_i32[2] = *(v104 + v379.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v377, v104, 2);
                                                            v379.m256i_i64[0] = v379.m256i_u8[8];
                                                            v379.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v379.m256i_u64[1]) = *v379.m256i_i8;
                                                            v379.m256i_i64[0] = v379.m256i_i64[2];
                                                            v379.m256i_i32[2] = 8;
                                                            v106 = new byte[8];
                                                            v379.m256i_i64[1] = v106;
                                                            if (v106 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v107 = 0 + 1;
                                                            while (1) {
                                                                v397 = v377;
                                                                v379.m256i_i64[2] = v106;
                                                                v379.m256i_i32[6] = 0;
                                                                v380 = (int)(SHIBYTE(v379.m256i_u64[1]));
                                                                v118 = jni_558(env);
                                                                if (v379.m256i_i32[6] >= v118) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v106, v379.m256i_u32[6], 1, v380);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 1;
                                                                v380 = (int)(SBYTE6(v379.m256i_u64[1]));
                                                                v120 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v120) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v380);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 2;
                                                                v380 = (int)(SBYTE5(v379.m256i_u64[1]));
                                                                v122 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v380);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 3;
                                                                v124 = (int)(v379.m256i_u64[1] >>> 32);
                                                                v124 = SBYTE4(v379.m256i_u64[1]);
                                                                v125 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v124);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 4;
                                                                v127 = v379.m256i_u64[1] >> 24;
                                                                v127 = SBYTE3(v379.m256i_u64[1]);
                                                                v128 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v127);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 5;
                                                                v130 = v379.m256i_u64[1] >> 16;
                                                                v130 = SBYTE2(v379.m256i_u64[1]);
                                                                v131 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v130);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 6;
                                                                v133 = v379.m256i_u64[1] >> 8;
                                                                v133 = SBYTE1(v379.m256i_u64[1]);
                                                                v134 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v133);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 7;
                                                                v380 = (int)(((int)(v379.m256i_u64[1] >>> 32)) >>> 32);
                                                                v380 = (byte)v379.m256i_u64[1];
                                                                v136 = v379.m256i_i64[1].length;
                                                                if ((v379.m256i_i32[6] >= v136) || (v379.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v380);
                                                                v379.m256i_i64[1] = v377;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v379.m256i_i64[1] == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v379.m256i_i64[1] = v379.m256i_i64[1].doFinal(v379.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v379.m256i_i32[4] = 0;
                                                                if (v379.m256i_i64[1] == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v140 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[4] >= v140) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v141 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[2] = *(v141 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v141, 2);
                                                                v379.m256i_i64[1] = ((long)v379.m256i_u32[2]) << 56;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 1;
                                                                v142 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v142) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v143 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v143, 2);
                                                                v379.m256i_i64[3] = 2;
                                                                v379.m256i_i64[1] = ((long)v379.m256i_u8[16]) << 48;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v144 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v144) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v145 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v145, 2);
                                                                v379.m256i_i64[3] = 3;
                                                                v379.m256i_i64[1] = ((long)v379.m256i_u8[16]) << 40;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v146 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v146) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v147 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v147, 2);
                                                                v379.m256i_i64[3] = 4;
                                                                v379.m256i_i64[1] = ((long)v379.m256i_u8[16]) << 32;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v148 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v148) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v149 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v149 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v149, 2);
                                                                v379.m256i_i64[3] = 5;
                                                                v379.m256i_i64[1] = (int)(v379.m256i_i32[4] << 24);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v150 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v150) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v151 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v151 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v151, 2);
                                                                v379.m256i_i64[3] = 6;
                                                                v379.m256i_i64[1] = v379.m256i_u8[16] << 16;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v152 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v152) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v153 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v153 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v153, 2);
                                                                v379.m256i_i64[3] = 7;
                                                                v379.m256i_i64[1] = (int)(v379.m256i_i16[8] << 8);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v154 = v379.m256i_i64[1].length;
                                                                if ((v379.m256i_i32[6] >= v154) || (v379.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v155 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v155 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v155, 2);
                                                                v379.m256i_i64[3] = 255;
                                                                v379.m256i_i64[1] = v379.m256i_u8[16];
                                                                *(v379.m256i_u64[1]) = *v379.m256i_i8;
                                                                v379.m256i_i64[0] = v379.m256i_i64[2];
                                                                if (v53 >= 0xFF) {
                                                                } else {
                                                                    v156 = v53 + 1;
                                                                }
                                                                v396 = v156;
                                                                if (v379.m256i_i32[2] != 0) {
                                                                    if (v68 == 0) {
                                                                        // goto LABEL_366;
                                                                    }
                                                                    if ((((int)v378) >= v68.length) || (((int)v378) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v68, (int)v378, 1, v379.m256i_i64[0]);
                                                                    v377 = 8;
                                                                    v378 = v397;
                                                                    if (8 < ((int)v397)) {
                                                                        if (((int)v396) == 255) {
                                                                        } else {
                                                                            v198 = v396 + 1;
                                                                        }
                                                                        v378 = 8;
                                                                        v201 = 8 + 8;
                                                                        v379.m256i_i32[0] = 8 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(23601, v401))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v171 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v401 = v171.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v173 = NewGlobalRef(v401);
                                                                        v165 = sub_46EF4360ED20(env, 23601, v173);
                                                                    }
                                                                    v377 = sub_46EF4360F510(env, v165);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v377 == 0) {
                                                                        // goto LABEL_366;
                                                                    }
                                                                    if ((((int)v165) >= v377.length) || (((int)v165) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v68, (int)v165, 1, v379.m256i_i64[0]);
                                                                    v377 = 8;
                                                                    v378 = v397;
                                                                    if (8 >= ((int)v397)) {
                                                                        pH.d = v68;
                                                                        v210 = new ConcurrentHashMap();
                                                                        if (v210 != 0) {
                                                                            if (v210 == 0) {
                                                                                // goto LABEL_366;
                                                                            }
                                                                            super.<init>();
                                                                            pH.e = v210;
                                                                            v377 = 13234;
                                                                            v379.m256i_i64[0] = 0x5D8CDD4E8D4491C0;
                                                                            v378 = pH.b ^ 0x5D8C8E5191DB61A0;
                                                                            if (((int)(NativeSupport.raw(23607, v383))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v225 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216.findStatic();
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
                                                                                v234 = new Class[2];
                                                                                v234[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v234[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v241 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v243 = new Object[3];
                                                                                v243[0] = v216;
                                                                                v243[1] = "c";
                                                                                v243[2] = v241;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v249 = NewGlobalRef(v383);
                                                                                v383 = sub_46EF4360ED20(env, 23607, v249);
                                                                            }
                                                                            v251 = new Object[2];
                                                                            v255 = Integer.valueOf();
                                                                            v251[0] = v255;
                                                                            v259 = Long.valueOf();
                                                                            v251[1] = v259;
                                                                            v263 = InternalUtil.invokeSpread();
                                                                            v377 = v263.intValue();
                                                                            pH.w = (int)v377;
                                                                            v377 = 9218;
                                                                            v379.m256i_i64[0] = 0x541A89DCAECB8666;
                                                                            v378 = pH.b ^ 0x541ADAC3B2547606;
                                                                            if (((int)(NativeSupport.raw(23609, v383))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v269 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v278 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v269.findStatic();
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
                                                                                v287 = new Class[2];
                                                                                v287[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v287[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v294 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v296 = new Object[3];
                                                                                v296[0] = v269;
                                                                                v296[1] = "c";
                                                                                v296[2] = v294;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v302 = NewGlobalRef(v383);
                                                                                v383 = sub_46EF4360ED20(env, 23609, v302);
                                                                            }
                                                                            v304 = new Object[2];
                                                                            v308 = Integer.valueOf();
                                                                            v304[0] = v308;
                                                                            v312 = Long.valueOf();
                                                                            v304[1] = v312;
                                                                            v316 = InternalUtil.invokeSpread();
                                                                            v377 = v316.intValue();
                                                                            pH.s = (int)v377;
                                                                            v377 = 22643;
                                                                            v379.m256i_i64[0] = 0x24F725279EEBFA0B;
                                                                            v378 = pH.b ^ 0x24F7763882740A6B;
                                                                            if (((int)(NativeSupport.raw(23611, v383))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v322 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v331 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v322.findStatic();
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
                                                                                v340 = new Class[2];
                                                                                v340[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v340[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v347 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v349 = new Object[3];
                                                                                v349[0] = v322;
                                                                                v349[1] = "c";
                                                                                v349[2] = v347;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v355 = NewGlobalRef(v383);
                                                                                v383 = sub_46EF4360ED20(env, 23611, v355);
                                                                            }
                                                                            v357 = new Object[2];
                                                                            v361 = Integer.valueOf();
                                                                            v357[0] = v361;
                                                                            v365 = Long.valueOf();
                                                                            v357[1] = v365;
                                                                            v369 = InternalUtil.invokeSpread();
                                                                            v377 = v369.intValue();
                                                                            pH.C = (int)v377;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v396) == 255) {
                                                                    } else {
                                                                        v170 = v396 + 1;
                                                                    }
                                                                }
                                                                v378 = 8;
                                                                v114 = 8 + 8;
                                                                v379.m256i_i32[0] = 8 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v70 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v377 = v70.substring(v378);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(23603, v400))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v400 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v400);
                                                                    v176 = sub_46EF4360ED20(env, 23603, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v377 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v377 = v377.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v378 = v107;
                                                                v379.m256i_i64[0] = v377;
                                                                v379.m256i_i32[2] = 0;
                                                                if (v377 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                if (v379.m256i_i32[2] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[0] = *(v182 + v379.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v377, v182, 2);
                                                                v379.m256i_i64[0] = ((long)v379.m256i_u32[0]) << 56;
                                                                v379.m256i_i64[1] = v377;
                                                                v379.m256i_i32[4] = 1;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v184 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v184, 2);
                                                                v379.m256i_i64[2] = 2;
                                                                v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 48;
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v186 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v186, 2);
                                                                v379.m256i_i64[2] = 3;
                                                                v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 40;
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v188 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v188, 2);
                                                                v379.m256i_i64[2] = 4;
                                                                v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 32;
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v190 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v190, 2);
                                                                v379.m256i_i64[2] = 5;
                                                                v379.m256i_i64[0] = (int)(v379.m256i_i32[2] << 24);
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v192 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v192, 2);
                                                                v379.m256i_i64[2] = 6;
                                                                v379.m256i_i64[0] = v379.m256i_u8[8] << 16;
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v194 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v194, 2);
                                                                v379.m256i_i64[2] = 7;
                                                                v379.m256i_i64[0] = (int)(v379.m256i_i16[4] << 8);
                                                                v379.m256i_i64[1] = v377;
                                                                if ((v379.m256i_i32[4] >= v377.length) || (v379.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v196 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v196, 2);
                                                                *v379.m256i_i8 = v379.m256i_u8[8] | ((int)v379.m256i_u64[0]);
                                                                *(v379.m256i_u64[1]) = *v379.m256i_i8;
                                                                v379.m256i_i64[0] = v379.m256i_i64[2];
                                                                v379.m256i_i32[2] = 8;
                                                                v379.m256i_i64[1] = new byte[8];
                                                                v107 = v107 + 1;
                                                                if (v379.m256i_i64[1] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_366:
            // label LABEL_367:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
