package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CPV
public class CPV {

    private static Object D; // Ljava/lang/Object;
    private Object U; // Ljava/lang/Object;
    private Object n; // Ljava/lang/Object;
    private List V; // Ljava/util/List;
    private Priority g; // La/Priority;
    private BooleanSupplier A; // Ljava/util/function/BooleanSupplier;
    private Runnable W; // Ljava/lang/Runnable;
    private tY E; // La/tY;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public CPV(long arg0, Object arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37b62fe0  ((La/Priority;)La/CPV;)
    // lift confidence: medium
    public CPV c(Priority arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v34;
            long v37;
            long v45;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v68;
            long v70;
            long v77;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v105;
            long v106;
            long v107;

        if (((int)(NativeSupport.raw(87026, v105))) == 0) {
            v34 = Object.lookup();
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v45 = MethodType.methodType();
            v107 = v34.findStatic();
            return null;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "r";
            v60[2] = v58;
            v105 = InternalUtil.invokeMethodHandle();
            v105 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 87026, v66);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if ((arg0 | v20) == 0) {
            if (((int)(NativeSupport.raw(87028, v105))) == 0) {
                v68 = Object.lookup();
                return null;
                v70 = new Class[3];
                v70[0] = MethodHandles.Lookup.class;
                v70[1] = String.class;
                v70[2] = MethodType.class;
                v77 = MethodType.methodType();
                return null;
                v106 = v68.findStatic();
                return null;
                v82 = new Class[2];
                v88 = GetStaticObjectField(Long.class);
                v82[0] = v88;
                v82[1] = Long.TYPE;
                v91 = MethodType.methodType();
                v93 = new Object[3];
                v93[0] = v68;
                v93[1] = "\u00c5";
                v93[2] = v91;
                v105 = InternalUtil.invokeMethodHandle();
                v105 = InternalUtil.spreadOf();
                v99 = NewGlobalRef(v105);
                v105 = sub_46EF4360ED20(env, 87028, v99);
            }
            v22 = new Object[2];
            v27 = Long.valueOf();
            v22[0] = v27;
            v28 = Long.valueOf();
            v22[1] = v28;
            a3 = InternalUtil.invokeSpread();
        }
        self.g = a3;
    }

    // native EA: 0x46ef37b641f0  ((Ljava/lang/Object;)La/CPV;)
    // lift confidence: high
    public CPV q(Object arg0) {
            return self.n = arg0;
    }

    // native EA: 0x46ef37b642f0  ((Ljava/util/function/BooleanSupplier;)La/CPV;)
    // lift confidence: medium
    public CPV V(BooleanSupplier arg0) {
            long v14;
            long v18;
            long v22;
            long v25;
            long v30;
            long v32;
            long v36;
            long v41;
            long v44;
            long v51;
            long v56;
            long v61;
            long v64;
            long v71;
            long v79;
            long v80;
            long v86;
            long v88;
            long v94;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;

        if (((int)(NativeSupport.raw(87030, v106))) == 0) {
            v25 = Object.lookup();
            v30 = env;
            v104 = NativeSupport.raw(a1, Boolean.class);
            v32 = new Class[0];
            v36 = MethodType.methodType();
            v41 = new Class[3];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, BooleanSupplier.class);
            v41[1] = Long.TYPE;
            v41[2] = BooleanSupplier.class;
            v51 = MethodType.methodType();
            v105 = MethodHandleNatives.linkMethodHandleConstant();
            v56 = new Class[0];
            v107 = MethodType.methodType();
            v61 = new Class[6];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v61[3] = MethodType.class;
            v61[4] = MethodHandle.class;
            v61[5] = MethodType.class;
            v71 = MethodType.methodType();
            v103 = v25.findStatic();
            v79 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v79, 0, BooleanSupplier.class);
            v79[1] = Long.TYPE;
            v79[2] = BooleanSupplier.class;
            v86 = MethodType.methodType();
            v88 = new Object[6];
            v88[0] = v25;
            v88[1] = "getAsBoolean";
            v88[2] = v86;
            v88[3] = v36;
            v88[4] = v105;
            v88[5] = v107;
            v106 = InternalUtil.invokeMethodHandle();
            v106 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(a1, 87030, v94);
        }
        v14 = new Object[3];
        v14[0] = self.A;
        v18 = Long.valueOf();
        v14[1] = v18;
        v14[2] = arg0;
        v22 = InternalUtil.invokeSpread();
            return self.A = v22;
    }

    // native EA: 0x46ef37b6fa10  ((La/C_;)La/CPV;)
    // lift confidence: high
    public CPV f(C_ arg0) {
            long v12;

        if (self.V != 0) {
            v12 = self.V.add(arg0);
        }
            return v12 = self.V.add(arg0);
    }

    // native EA: 0x46ef37b65320  ((Ljava/lang/Runnable;)La/CPV;)
    // lift confidence: medium
    public CPV c(Runnable arg0) {
            long v7;
            long v11;
            long v14;
            long v16;
            long v22;
            long v28;
            long v32;
            long v34;
            long v35;
            long v37;
            long v42;
            long v45;
            long v52;
            long v58;
            long v61;
            long v64;
            long v70;
            long v72;
            long v81;
            long v82;
            long v83;

        if (((int)(NativeSupport.raw(87033, v81))) == 0) {
            v14 = Object.lookup();
            return null;
            v16 = new Class[1];
            v16[0] = mN.class;
            v22 = MethodType.methodType();
            v28 = new Class[2];
            v28[0] = Runnable.class;
            v32 = env;
            NativeSupport.raw(a1, v28, 1);
            v72 = (int)(((int)(v28 >>> 32)) >>> 32);
            v34 = MethodType.methodType();
            v72 = 6;
            v35 = MethodHandleNatives.linkMethodHandleConstant();
            v37 = new Class[1];
            v37[0] = mN.class;
            v82 = MethodType.methodType();
            v42 = new Class[6];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v42[3] = MethodType.class;
            v42[4] = MethodHandle.class;
            v42[5] = MethodType.class;
            v52 = MethodType.methodType();
            v14.findStatic();
            return null;
            v58 = new Class[1];
            v58[0] = Runnable.class;
            v61 = MethodType.methodType();
            v64 = new Object[6];
            v64[0] = v14;
            v64[1] = aWd;
            v64[2] = v61;
            v64[3] = v22;
            v64[4] = v35;
            v64[5] = v82;
            v81 = InternalUtil.invokeMethodHandle();
            v81 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(a1, 87033, v70);
        }
        v7 = new Object[1];
        v7[0] = arg0;
        v11 = InternalUtil.invokeSpread();
        if (self != 0) {
            v83 = self.f(v11);
        }
    }

    // native EA: 0x46ef37b65fd0  ((Ljava/util/function/BooleanSupplier;)La/CPV;)
    // lift confidence: medium
    public CPV F(BooleanSupplier arg0) {
            long v11;
            long v15;
            long v19;
            long v22;
            long v24;
            long v31;
            long v34;
            long v39;
            long v40;
            long v44;
            long v46;
            long v48;
            long v51;
            long v59;
            long v66;
            long v70;
            long v73;
            long v79;
            long v81;
            long v86;
            long v89;
            long v90;
            long v93;

        if (((int)(NativeSupport.raw(87036, v86))) == 0) {
            v22 = Object.lookup();
            return null;
            v24 = new Class[1];
            v24[0] = mN.class;
            v31 = MethodType.methodType();
            v34 = new Class[3];
            v39 = env;
            v40 = NativeSupport.raw(a1, Long.class);
            v34[0] = v40;
            v34[1] = BooleanSupplier.class;
            v44 = env;
            NativeSupport.raw(a1, v34, 2);
            v81 = (int)(((int)(v34 >>> 32)) >>> 32);
            v46 = MethodType.methodType();
            v81 = 6;
            v90 = MethodHandleNatives.linkMethodHandleConstant();
            v48 = new Class[1];
            v48[0] = mN.class;
            v89 = MethodType.methodType();
            return null;
            v51 = new Class[6];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v51[3] = MethodType.class;
            v51[4] = MethodHandle.class;
            v51[5] = MethodType.class;
            v59 = MethodType.methodType();
            v22.findStatic();
            return null;
            v66 = new Class[2];
            v66[0] = Long.TYPE;
            v66[1] = BooleanSupplier.class;
            v70 = MethodType.methodType();
            v73 = new Object[6];
            v73[0] = v22;
            v73[1] = aWd;
            v73[2] = v70;
            v73[3] = v31;
            v73[4] = v90;
            v73[5] = v89;
            v86 = InternalUtil.invokeMethodHandle();
            v86 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(a1, 87036, v79);
        }
        v11 = new Object[2];
        v15 = Long.valueOf();
        v11[0] = v15;
        v11[1] = arg0;
        v19 = InternalUtil.invokeSpread();
        if (self != 0) {
            v93 = self.f(v19);
        }
    }

    // native EA: 0x46ef37b66e70  ((Ljava/util/function/BooleanSupplier;)La/CPV;)
    // lift confidence: medium
    public CPV l(BooleanSupplier arg0) {
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            long v28;
            long v31;
            long v43;
            long v46;
            long v61;
            long v63;
            long v65;
            long v70;
            long v73;
            long v80;
            long v87;
            long v90;
            long v104;
            long v106;
            long v111;
            long v113;
            long v120;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            int v130;
            int v131;

        v10 = CPV.a ^ 0x62654B936FD3;
        v130 = ((int)v10) >> 16;
        v131 = (int)v10;
        if (((int)(NativeSupport.raw(87037, v124))) == 0) {
            v31 = Object.lookup();
            v120 = new Class[1];
            v120[0] = mN.class;
            v126 = MethodType.methodType();
            v43 = new Class[5];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, BooleanSupplier.class);
            v43[1] = Integer.TYPE;
            v43[2] = Short.TYPE;
            v43[3] = Character.TYPE;
            v61 = env;
            NativeSupport.raw(a1, v43, 4);
            v113 = (int)(((int)(v43 >>> 32)) >>> 32);
            v63 = MethodType.methodType();
            v113 = 6;
            v125 = MethodHandleNatives.linkMethodHandleConstant();
            v65 = new Class[1];
            v65[0] = mN.class;
            v120 = MethodType.methodType();
            v70 = new Class[6];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v70[3] = MethodType.class;
            v70[4] = MethodHandle.class;
            v70[5] = MethodType.class;
            v80 = MethodType.methodType();
            v127 = v31.findStatic();
            v87 = new Class[4];
            v90 = env;
            NativeSupport.raw(a1, v87, 0, BooleanSupplier.class);
            v87[1] = Integer.TYPE;
            v87[2] = Short.TYPE;
            v87[3] = Character.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[6];
            v106[0] = v31;
            v106[1] = aWd;
            v106[2] = v104;
            v106[3] = v126;
            v106[4] = v125;
            v106[5] = v120;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 87037, v111);
        }
        v12 = new Object[4];
        v12[0] = arg0;
        v16 = Integer.valueOf();
        v12[1] = v16;
        v20 = Short.valueOf();
        v12[2] = v20;
        v24 = Character.valueOf();
        v12[3] = v24;
        v28 = InternalUtil.invokeSpread();
        if (self != 0) {
            v128 = self.f(v28);
        }
            return v128 = self.f(v28);
    }

    // native EA: 0x46ef37b681a0  ((Ljava/util/function/BooleanSupplier;)La/CPV;)
    // lift confidence: medium
    public CPV A(BooleanSupplier arg0) {
            long v11;
            long v15;
            long v19;
            long v22;
            long v24;
            long v31;
            long v34;
            long v39;
            long v40;
            long v44;
            long v46;
            long v48;
            long v51;
            long v59;
            long v66;
            long v70;
            long v73;
            long v79;
            long v81;
            long v86;
            long v89;
            long v90;
            long v93;

        if (((int)(NativeSupport.raw(87038, v86))) == 0) {
            v22 = Object.lookup();
            return null;
            v24 = new Class[1];
            v24[0] = mN.class;
            v31 = MethodType.methodType();
            v34 = new Class[3];
            v39 = env;
            v40 = NativeSupport.raw(a1, Long.class);
            v34[0] = v40;
            v34[1] = BooleanSupplier.class;
            v44 = env;
            NativeSupport.raw(a1, v34, 2);
            v81 = (int)(((int)(v34 >>> 32)) >>> 32);
            v46 = MethodType.methodType();
            v81 = 6;
            v90 = MethodHandleNatives.linkMethodHandleConstant();
            v48 = new Class[1];
            v48[0] = mN.class;
            v89 = MethodType.methodType();
            return null;
            v51 = new Class[6];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v51[3] = MethodType.class;
            v51[4] = MethodHandle.class;
            v51[5] = MethodType.class;
            v59 = MethodType.methodType();
            v22.findStatic();
            return null;
            v66 = new Class[2];
            v66[0] = Long.TYPE;
            v66[1] = BooleanSupplier.class;
            v70 = MethodType.methodType();
            v73 = new Object[6];
            v73[0] = v22;
            v73[1] = aWd;
            v73[2] = v70;
            v73[3] = v31;
            v73[4] = v90;
            v73[5] = v89;
            v86 = InternalUtil.invokeMethodHandle();
            v86 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(a1, 87038, v79);
        }
        v11 = new Object[2];
        v15 = Long.valueOf();
        v11[0] = v15;
        v11[1] = arg0;
        v19 = InternalUtil.invokeSpread();
        if (self != 0) {
            v93 = self.f(v19);
        }
    }

    // native EA: 0x46ef37b69040  ((J)La/CPV;)
    // lift confidence: low
    public CPV v(long arg0) {
            long v7;
            long v13;

        v7 = new lB();
        if (v7 != 0) {
            super.<init>(arg0);
            if (self != 0) {
                v13 = self.f(v7);
        }
        }
            return v13 = self.f(v7);
    }

    // native EA: 0x46ef37b691f0  ((I)La/CPV;)
    // lift confidence: low
    public CPV Z(int arg0) {
            long v7;
            long v13;

        v7 = new CY();
        if (v7 != 0) {
            super.<init>(arg0);
            if (self != 0) {
                v13 = self.f(v7);
        }
        }
            return v13 = self.f(v7);
    }

    // native EA: 0x46ef37b693a0  ((Ljava/util/function/BooleanSupplier;J)La/CPV;)
    // lift confidence: low
    public CPV W(BooleanSupplier arg0, long arg1) {
            long v9;
            long v15;

        v9 = new DQ();
        if (v9 != 0) {
            super.<init>(arg0, arg1);
            if (self != 0) {
                v15 = self.f(v9);
        }
        }
            return v15 = self.f(v9);
    }

    // native EA: 0x46ef37b69560  ((Ljava/util/function/BooleanSupplier;IJLjava/lang/Runnable;)La/CPV;)
    // lift confidence: low
    public CPV o(BooleanSupplier arg0, int arg1, long arg2, Runnable arg3) {
        Object[] stack = new Object[256];
            long v11;
            long v17;

        v11 = new dj();
        if (v11 != 0) {
            super.<init>(arg0, arg3, stack[2], stack[3]);
            if (self != 0) {
                v17 = self.f(v11);
        }
        }
            return v17 = self.f(v11);
    }

    // native EA: 0x46ef37b69740  ((Ljava/lang/Runnable;)La/CPV;)
    // lift confidence: high
    public CPV X(Runnable arg0) {
            return self.W = arg0;
    }

    // native EA: 0x46ef37b69840  ((La/tY;)La/CPV;)
    // lift confidence: high
    public CPV A(tY arg0) {
            return self.E = arg0;
    }

    // native EA: 0x46ef37b69940  (()La/Wc;)
    // lift confidence: low
    public Wc n() {
            long v5;

        v5 = new Wc();
        if (v5 != 0) {
            super.<init>(self.U, self.n, self.A, self.V, self.W, self.g, self.E);
        }
            return v5 = new Wc();
    }

    // native EA: 0x46ef37b69f80  ((JLjava/util/function/BooleanSupplier;La/mN;)La/cL;)
    // lift confidence: low
    private static cL lambda$holdWhile$0(long arg0, BooleanSupplier arg1, mN arg2) {
            byte v10;
            long v14;
            long v16;
            long v19;
            long v21;
            long v27;
            long v28;
            long v32;
            long v33;
            long v37;
            long v39;
            long v46;
            long v52;
            long v60;
            long v62;
            long v68;
            long v73;
            long v74;

        if (BooleanSupplier.class == 0) {
            // goto LABEL_16;
        }
        if (self.getAsBoolean == 0) {
            // goto LABEL_16;
        }
        if (arg1 != 0) {
            v10 = arg1.getAsBoolean();
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            if (v10 == 0) {
                return null;
            }
            if (cL.class == 0) {
                // goto LABEL_16;
            }
            if (cL.class == 0) {
                // goto LABEL_16;
            }
            v14 = env;
            NativeSupport.raw(a1, cL.class, cL.n);
            return null;
            // goto LABEL_16;
        } else {
            v14 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_16:
            v16 = NativeSupport.exceptionOccurred();
            // goto LABEL_17;
        }
        v16 = NativeSupport.raw(a1);
        // label LABEL_17:
        v19 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_32;
        }
        if ((NativeSupport.raw(a1, v16, Pl.class)) == 0) {
            // label LABEL_32:
            v33 = env;
            // goto LABEL_33;
        }
        if (((int)(NativeSupport.raw(87039, v73))) == 0) {
            v37 = Object.lookup();
            return null;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v74 = v37.findStatic();
            return null;
            v52 = new Class[3];
            v52[0] = Object.class;
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "r";
            v62[2] = v60;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 87039, v68);
        }
        v21 = new Object[3];
        v21[0] = v16;
        v27 = Long.valueOf();
        v21[1] = v27;
        v28 = Long.valueOf();
        v21[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            v33 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v32);
            return null;
        }
    }

    // native EA: 0x46ef37b6aba0  ((Ljava/util/function/BooleanSupplier;ISCLa/mN;)La/cL;)
    // lift confidence: low
    private static cL lambda$failUnless$0(BooleanSupplier arg0, int arg1, short arg2, char arg3, mN arg4) {
            byte v9;
            long v13;
            long v15;
            long v18;
            long v20;
            long v26;
            long v27;
            long v31;
            long v32;
            long v36;
            long v38;
            long v45;
            long v51;
            long v59;
            long v61;
            long v67;
            long v72;
            long v73;

        if (BooleanSupplier.class == 0) {
            // goto LABEL_16;
        }
        if (self.getAsBoolean == 0) {
            // goto LABEL_16;
        }
        if (arg0 != 0) {
            v9 = arg0.getAsBoolean();
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            if (v9 == 0) {
                return null;
            }
            if (cL.class == 0) {
                // goto LABEL_16;
            }
            if (cL.class == 0) {
                // goto LABEL_16;
            }
            v13 = env;
            NativeSupport.raw(a1, cL.class, cL.T);
            return null;
            // goto LABEL_16;
        } else {
            v13 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_16:
            v15 = NativeSupport.exceptionOccurred();
            // goto LABEL_17;
        }
        v15 = NativeSupport.raw(a1);
        // label LABEL_17:
        v18 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_32;
        }
        if ((NativeSupport.raw(a1, v15, Pl.class)) == 0) {
            // label LABEL_32:
            v32 = env;
            // goto LABEL_33;
        }
        if (((int)(NativeSupport.raw(87040, v72))) == 0) {
            v36 = Object.lookup();
            return null;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v73 = v36.findStatic();
            return null;
            v51 = new Class[3];
            v51[0] = Object.class;
            v51[1] = Long.TYPE;
            v51[2] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "r";
            v61[2] = v59;
            v72 = InternalUtil.invokeMethodHandle();
            v72 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(a1, 87040, v67);
        }
        v20 = new Object[3];
        v20[0] = v15;
        v26 = Long.valueOf();
        v20[1] = v26;
        v27 = Long.valueOf();
        v20[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if (v31 != 0) {
            v32 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v31);
            return null;
        }
    }

    // native EA: 0x46ef37b6b7b0  ((JLjava/util/function/BooleanSupplier;La/mN;)La/cL;)
    // lift confidence: low
    private static cL lambda$attempt$0(long arg0, BooleanSupplier arg1, mN arg2) {
            byte v10;
            long v14;
            long v16;
            long v19;
            long v21;
            long v27;
            long v28;
            long v32;
            long v33;
            long v37;
            long v39;
            long v46;
            long v52;
            long v60;
            long v62;
            long v68;
            long v73;
            long v74;

        if (BooleanSupplier.class == 0) {
            // goto LABEL_16;
        }
        if (self.getAsBoolean == 0) {
            // goto LABEL_16;
        }
        if (arg1 != 0) {
            v10 = arg1.getAsBoolean();
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            if (v10 == 0) {
                return null;
            }
            if (cL.class == 0) {
                // goto LABEL_16;
            }
            if (cL.class == 0) {
                // goto LABEL_16;
            }
            v14 = env;
            NativeSupport.raw(a1, cL.class, cL.T);
            return null;
            // goto LABEL_16;
        } else {
            v14 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_16:
            v16 = NativeSupport.exceptionOccurred();
            // goto LABEL_17;
        }
        v16 = NativeSupport.raw(a1);
        // label LABEL_17:
        v19 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_32;
        }
        if ((NativeSupport.raw(a1, v16, Pl.class)) == 0) {
            // label LABEL_32:
            v33 = env;
            // goto LABEL_33;
        }
        if (((int)(NativeSupport.raw(87041, v73))) == 0) {
            v37 = Object.lookup();
            return null;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v74 = v37.findStatic();
            return null;
            v52 = new Class[3];
            v52[0] = Object.class;
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "r";
            v62[2] = v60;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 87041, v68);
        }
        v21 = new Object[3];
        v21[0] = v16;
        v27 = Long.valueOf();
        v21[1] = v27;
        v28 = Long.valueOf();
        v21[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            v33 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v32);
            return null;
        }
    }

    // native EA: 0x46ef37b6e820  ((Ljava/lang/Runnable;La/mN;)La/cL;)
    // lift confidence: high
    private static cL lambda$run$0(Runnable arg0, mN arg1) {
        if (arg0 != 0) {
            arg0.run();
        }
            return cL.T;
    }

    // native EA: 0x46ef37b6c3a0  ((Ljava/util/function/BooleanSupplier;JLjava/util/function/BooleanSupplier;)Z)
    // lift confidence: low
    private static boolean lambda$activeWhile$0(BooleanSupplier arg0, long arg1, BooleanSupplier arg2) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v27;
            long v35;
            long v39;
            long v45;
            long v48;
            long v50;
            long v56;
            byte v58;
            long v60;
            long v61;
            long v64;
            long v66;
            long v68;
            long v75;
            long v80;
            long v83;
            long v91;
            long v93;
            long v99;
            long v103;
            long v104;
            long v230;
            long v232;

        if (((int)(NativeSupport.raw(87042, v230))) == 0) {
            v24 = Object.lookup();
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v35 = MethodType.methodType();
            v232 = v24.findStatic();
            return false;
            v39 = new Class[2];
            v45 = GetStaticObjectField(Long.class);
            v39[0] = v45;
            v39[1] = Long.TYPE;
            v48 = MethodType.methodType();
            v50 = new Object[3];
            v50[0] = v24;
            v50[1] = "r";
            v50[2] = v48;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 87042, v56);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // label LABEL_16:
            if (arg0 != 0) {
                arg0.getAsBoolean();
                return false;
            } else {
                v60 = env;
                if (NullPointerException.class == 0) {
                    v61 = NativeSupport.raw(a1);
                    // label LABEL_56:
                    v64 = env;
                    if ((NativeSupport.raw(a1, v61, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(87045, v230))) != 0) {
                            // goto LABEL_137;
                        }
                        v66 = Object.lookup();
                        return false;
                        v68 = new Class[3];
                        v68[0] = MethodHandles.Lookup.class;
                        v68[1] = String.class;
                        v68[2] = MethodType.class;
                        v75 = MethodType.methodType();
                        return false;
                        v66.findStatic();
                        return false;
                        v80 = new Class[3];
                        v83 = env;
                        NativeSupport.raw(a1, v80, 0, Object.class);
                        v80[1] = Long.TYPE;
                        v80[2] = Long.TYPE;
                        v91 = MethodType.methodType();
                        v93 = new Object[3];
                        v93[0] = v66;
                        v93[1] = "r";
                        v93[2] = v91;
                        v230 = InternalUtil.invokeMethodHandle();
                        v230 = InternalUtil.spreadOf();
                        v99 = NewGlobalRef(v230);
                        // goto LABEL_178;
                    }
                    // goto LABEL_149;
                    // label LABEL_148:
                    NativeSupport.raw(a1);
                    // goto LABEL_149;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v61 = NativeSupport.exceptionOccurred();
            // goto LABEL_56;
        }
        if (arg0 != 0) {
            v58 = arg0.getAsBoolean();
            if (v58 == 0) {
                return false;
            }
            // goto LABEL_16;
        } else {
            v103 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v104 = NativeSupport.exceptionOccurred();
        // goto LABEL_90;
    }

    // native EA: 0x46ef37b6e9c0  (()Z)
    // lift confidence: medium
    private static boolean lambda$new$1() {
        return true;
    }

    // native EA: 0x46ef37b6e9d0  (()V)
    // lift confidence: medium
    private static void lambda$new$0() {
        return;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37b6e9e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37b6e9f0  ((JJ)I)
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
        if (CPV.class == 0) {
            // goto LABEL_138;
        }
        if (CPV.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CPV.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CPV.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CPV.c[0] != 0) {
            // goto LABEL_7;
        }
        if (CPV.class == 0) {
            // goto LABEL_138;
        }
        if (CPV.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CPV.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CPV.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CPV.b[0] != 0) && ((CPV.b[0] instanceof String) != 0)) {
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
                    v62 = ((-22) + ((v5 >> 35) & 0x7F)) + ((((-22) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CPV.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CPV.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CPV.b[0].toCharArray();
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
                        if (CPV.class == 0) {
                            break;
                        }
                        if (CPV.c == 0) {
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
                        if (CPV.c == 0) {
                            // goto LABEL_135;
                        }
                        CPV.c[(int)v6] = v50;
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

    // native EA: 0x46ef37b6fbf0  (()V)
    // lift confidence: low
    private static void a() {
            long v14;
            long v16;
            long v18;
            long v20;
            long v21;
            long v23;
            long v24;
            long v26;
            long v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
            long v39;
            long v41;
            long v43;
            long v44;
            long v45;
            long v46;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            Object[] v66 = new Object[2];
            Object[] v68 = new Object[4];
            Object[] v69 = new Object[8];
            Object[] v71 = new Object[6];
            Object[] v72 = new Object[11];

        if (((int)(NativeSupport.raw(87046, v51))) != 0) {
            if (CPV.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v14 = NativeSupport.newString(&0x73007D00500054);
            v51 = v14.intern();
            v16 = NewGlobalRef(v51);
            v51 = sub_46EF4360ED20(env, 87046, v16);
            if (CPV.b != 0) {
                // label LABEL_7:
                CPV.b[0] = v51;
                if (((int)(NativeSupport.raw(87047, v50))) != 0) {
                } else {
                    __rdtsc();
                    v18 = NativeSupport.newString(&0x64000900440072);
                    v50 = v18.intern();
                    v20 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 87047, v20);
                }
                CPV.b[1] = v50;
                if (((int)(NativeSupport.raw(87048, v49))) != 0) {
                } else {
                    __rdtsc();
                    v21 = NativeSupport.newString(&0x700074006D0027);
                    v49 = v21.intern();
                    v23 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 87048, v23);
                }
                CPV.b[2] = v49;
                if (((int)(NativeSupport.raw(87049, v48))) != 0) {
                } else {
                    __rdtsc();
                    v24 = NativeSupport.newString(&3211275);
                    v48 = v24.intern();
                    v26 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 87049, v26);
                }
                CPV.b[3] = v48;
                if (((int)(NativeSupport.raw(87050, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v27 = NativeSupport.newString(stack);
                    v47 = v27.intern();
                    v29 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 87050, v29);
                }
                CPV.b[4] = v47;
                if (((int)(NativeSupport.raw(87051, v46))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v30 = NativeSupport.newString(stack);
                    v46 = v30.intern();
                    v32 = NewGlobalRef(v46);
                    v46 = sub_46EF4360ED20(env, 87051, v32);
                }
                CPV.b[5] = v46;
                if (((int)(NativeSupport.raw(87052, v45))) != 0) {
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
                    v33 = NativeSupport.newString(stack);
                    v45 = v33.intern();
                    v35 = NewGlobalRef(v45);
                    v45 = sub_46EF4360ED20(env, 87052, v35);
                }
                CPV.b[6] = v45;
                if (((int)(NativeSupport.raw(87053, v44))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v36 = NativeSupport.newString(stack);
                    v44 = v36.intern();
                    v38 = NewGlobalRef(v44);
                    v44 = sub_46EF4360ED20(env, 87053, v38);
                }
                CPV.b[7] = v44;
                if (((int)(NativeSupport.raw(87054, v43))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v43 = v39.intern();
                    v41 = NewGlobalRef(v43);
                    v43 = sub_46EF4360ED20(env, 87054, v41);
                }
                CPV.b[8] = v43;
                return;
            }
        }
    }

    // native EA: 0x46ef37b70990  ((JJ)Ljava/lang/Class;)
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

        v53 = CPV.a(arg0);
        v54 = v53;
        if (CPV.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CPV.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CPV.b[0] == 0) || (v15 = CPV.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CPV.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CPV.class == 0) {
            // goto LABEL_41;
        }
        if (CPV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CPV.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CPV.class, CPV.c);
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
        if (CPV.class == 0) {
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
        if (CPV.class == 0) {
            // goto LABEL_41;
        }
        if (CPV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CPV.class, CPV.b);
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

    // native EA: 0x46ef37b71170  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37b715f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CPV.class == 0) {
            // goto LABEL_4;
        }
        if (CPV.a == 0) {
            // goto LABEL_4;
        }
        v30 = CPV.a(arg0);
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
                if (CPV.class == 0) {
                    // goto LABEL_4;
                }
                if (CPV.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CPV.b(v30);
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

    // native EA: 0x46ef37b719d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CPV.class == 0) {
            // goto LABEL_4;
        }
        if (CPV.a == 0) {
            // goto LABEL_4;
        }
        v150 = CPV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPV.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CPV.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CPV.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CPV.b[0] != 0) {
            v16 = CPV.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CPV.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CPV.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CPV.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CPV.c[0] != 0) {
                        v150 = CPV.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CPV.c[0] != 0) {
                            v150 = CPV.c[0].substring(v151);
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
                            if (CPV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CPV.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CPV.b(v150);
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
                            if (CPV.c[0] != 0) {
                                v150 = CPV.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CPV.c[0] != 0) {
                                    v150 = CPV.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CPV.c[0] != 0) {
                                        v150 = CPV.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CPV.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CPV.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CPV.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CPV.b == 0) {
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
                                                if (CPV.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CPV.b[(int)v151] = v124;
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
                                                        if (CPV.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CPV.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CPV.b(v150);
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
                                            if (CPV.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CPV.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(87055, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 87055, v94);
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
                                                if (((int)(NativeSupport.raw(87056, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 87056, v148);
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
                                            if (CPV.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CPV.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CPV.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CPV.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CPV.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CPV.b(&0x161712F4E9DC9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CPV.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CPV.class == 0) {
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
        v108 = CPV.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CPV.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CPV.b[0].getKey();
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

    // native EA: 0x46ef37b739e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37b74160  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CPV.class == 0) {
            // goto LABEL_4;
        }
        if (CPV.a == 0) {
            // goto LABEL_4;
        }
        v37 = CPV.a(arg0);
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
                if (CPV.class == 0) {
                    // goto LABEL_4;
                }
                if (CPV.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CPV.b(v37);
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

    // native EA: 0x46ef37b745c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CPV.class == 0) {
            // goto LABEL_4;
        }
        if (CPV.a == 0) {
            // goto LABEL_4;
        }
        v315 = CPV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPV.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CPV.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CPV.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CPV.b[0] == 0) || (v16 = CPV.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CPV.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CPV.b[0] != 0) {
                v315 = CPV.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (CPV.class == 0) {
            // goto LABEL_4;
        }
        if (CPV.b == 0) {
            // goto LABEL_4;
        }
        v315 = CPV.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (CPV.class == 0) {
                    // goto LABEL_4;
                }
                if (CPV.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CPV.b(v315);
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
        if (CPV.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CPV.a == 0) {
                // goto LABEL_4;
            }
            v315 = CPV.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(87057, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 87057, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CPV.b(&0x161712F4E9DC9);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (CPV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CPV.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CPV.b(v315);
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
                        if (CPV.b == 0) {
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
                        if (CPV.b == 0) {
                            // goto LABEL_289;
                        }
                        CPV.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(87058, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 87058, v172);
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
                        if (((int)(NativeSupport.raw(87059, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 87059, v197);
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
                        if (CPV.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CPV.b[0].getName();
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
                        if (CPV.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CPV.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(87063, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 87063, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (CPV.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CPV.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CPV.b(&0x161712F4E9DC9);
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
            if (CPV.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef37b77ae0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 197)) > 0x3A) || (, !(_bittest64(&0x400100000000001, (int)(v139 + 59))))) {
            if (((int)v139) != 72) {
                if (CPV.class == 0) {
                    // goto LABEL_19;
                }
                if (CPV.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CPV.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CPV.class, CPV.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CPV.b == 0) {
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
                v139 = NativeSupport.raw(a1, CPV.class, CPV.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CPV.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CPV.class, CPV.a, arg4);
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
                                    if (v139 == 114) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 165) {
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
        if (CPV.class == 0) {
            // goto LABEL_19;
        }
        if (CPV.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CPV.class, CPV.c, arg4);
        v20 = env;
        if (CPV.b == 0) {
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
        v139 = NativeSupport.raw(a1, CPV.class, CPV.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CPV.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CPV.class, CPV.a, arg4);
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
                            case 241:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 197:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 72:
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
        if (((int)(NativeSupport.raw(87064, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 87064, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(87065, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 87065, v111);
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
        if (((int)(NativeSupport.raw(87066, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 87066, v114);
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

    // native EA: 0x46ef37b79920  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CPV.a(arg0);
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

    // native EA: 0x46ef37b79fd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CPV.class == 0) {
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
        if (CPV.class == 0) {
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
        if (((int)(NativeSupport.raw(87060, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x500043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 87060, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(87061, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 87061, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(87062, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 87062, v79);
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
            super.<init>(v86, CPV.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37b7b190  (()V)
    // lift confidence: high
    private static void _d7995eec81c0e6cc2a841c5b276fd6b8() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            CPV.a = odd.pf(v5.lookupClass());
            CPV.b = new Object[(int)9];
            CPV.c = new String[(int)9];
            CPV.a();
            CPV.D = CPV.class;
        }
    }

}
