package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xF
public class xF {

    public static int m; // I
    public static int d; // I
    public static int X; // I
    private static AtomicInteger N; // Ljava/util/concurrent/atomic/AtomicInteger;
    private int E; // I
    private DC j; // La/DC;
    private int A; // I
    private double R; // D
    private double l; // D
    private double x; // D
    private SI P; // La/SI;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public xF(DC arg0, int arg1, double arg2, double arg3, double arg4, SI arg5) {
        // non-native constructor; body in original jar
    }

    public int q() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef42828fd0  (()I)
    // lift confidence: high
    public int B() {
            return self.A;
    }

    // native EA: 0x46ef428290d0  ((I)D)
    // lift confidence: low
    public double J(int arg0) {
            long v8;
            long v14;
            long v15;
            long v18;
            long v22;
            double v26;

        v26 = arg0;
        switch (arg0) {
            case 2:
                if (self == 0.0) {
                }
                // label LABEL_15:
                v26 = COERCE_DOUBLE(self).x;
                return 0.0;
            case 1:
                if (self == 0.0) {
                }
                // goto LABEL_15;
            case 0:
                if (self != 0.0) {
                    // goto LABEL_5;
                }
                v14 = env;
                if (NullPointerException.class == 0) {
                    v15 = NativeSupport.raw(a1);
                    // label LABEL_32:
                    v18 = env;
                    if (IndexOutOfBoundsException.class != 0) {
                        if ((NativeSupport.raw(a1, COERCE_DOUBLE(v15), IndexOutOfBoundsException.class)) != 0) {
                            v26 = COERCE_DOUBLE(xF.a(v15));
                            if (v26 != 0.0) {
                                // goto LABEL_38;
                            }
                            // goto LABEL_44;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v22 = env;
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_5:
                v26 = COERCE_DOUBLE(v26).R;
                return 0.0;
                v15 = NativeSupport.exceptionOccurred();
                // goto LABEL_32;
            default:
                break;
        }
        v8 = COERCE_DOUBLE(new IndexOutOfBoundsException());
        if (v8 != 0.0) {
            if (v8 != 0) {
                super.<init>(0);
                // label LABEL_38:
                v22 = env;
                // label LABEL_41:
                NativeSupport.raw(a1, COERCE_DOUBLE(v8));
                return 0.0;
            }
            // label LABEL_44:
        }
    }

    // native EA: 0x46ef428295e0  (()La/SI;)
    // lift confidence: high
    public SI D() {
            return self.P;
    }

    // native EA: 0x46ef428296e0  (()La/Wm;)
    // lift confidence: high
    public Wm b() {
            long v11;

        if (self.j != 0) {
            v11 = self.j.I(new Object[0]);
        }
            return v11 = self.j.I(new Object[0]);
    }

    // native EA: 0x46ef42829a70  (()V)
    // lift confidence: medium
    public void N() {
            long v12;

        if (self.j == 0) {
            // label LABEL_18:
            return;
        }
        v12 = self.j.I(new Object[0]);
        if (v12 != 0) {
            v12.V();
            return;
        }
        // goto LABEL_18;
    }

    public int W() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef42829d30  (()F)
    // lift confidence: high
    public float s() {
            long v11;

        if (self.j != 0) {
            v11 = self.j.M(new Object[0]);
        }
            return v11 = self.j.M(new Object[0]);
    }

    // native EA: 0x46ef42829f50  (()Z)
    // lift confidence: high
    public boolean M() {
            long v11;

        if (self.j != 0) {
            v11 = self.j.M(new Object[0]);
        }
            return (v11 = self.j.M(new Object[0]) != 0);
    }

    // native EA: 0x46ef4282a170  (()La/RT;)
    // lift confidence: medium
    public RT c() {
            long v11;
            long v14;
            long v19;
            long v20;
            long v26;
            long v29;
            long v35;
            long v41;
            long v49;
            long v50;
            long v56;
            long v59;
            long v60;

        v11 = new Object[0];
        if (v11 != 0) {
            if (((int)(NativeSupport.raw(6359, v59))) == 0) {
                v26 = Object.lookup();
                v29 = new Class[3];
                v29[0] = MethodHandles.Lookup.class;
                v29[1] = String.class;
                v29[2] = MethodType.class;
                v35 = MethodType.methodType();
                v60 = v26.findStatic();
                v41 = new Class[4];
                v41[0] = Object.class;
                v41[1] = Object.class;
                v41[2] = Long.TYPE;
                v41[3] = Long.TYPE;
                v49 = MethodType.methodType();
                v50 = new Object[3];
                v50[0] = v26;
                v50[1] = "\u00e0";
                v50[2] = v49;
                v59 = InternalUtil.invokeMethodHandle();
                v59 = InternalUtil.spreadOf();
                v56 = NewGlobalRef(v59);
                v59 = sub_46EF4360ED20(env, 6359, v56);
            }
            v14 = new Object[4];
            v14[0] = self.j;
            v14[1] = v11;
            v19 = Long.valueOf();
            v14[2] = v19;
            v20 = Long.valueOf();
            v14[3] = v20;
            InternalUtil.invokeSpread();
        }
            return InternalUtil.invokeSpread();
    }

    public boolean W() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef4282abd0  (()Z)
    // lift confidence: medium
    public boolean o() {
            long v11;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v31;
            long v37;
            long v43;
            long v49;
            long v52;
            long v53;
            long v59;
            long v63;

        v11 = new Object[0];
        if (v11 != 0) {
            if (((int)(NativeSupport.raw(6360, v63))) == 0) {
                v28 = Object.lookup();
                v31 = new Class[3];
                v31[0] = MethodHandles.Lookup.class;
                v31[1] = String.class;
                v31[2] = MethodType.class;
                v37 = MethodType.methodType();
                v28.findStatic();
                v43 = new Class[4];
                v43[0] = Object.class;
                v43[1] = Object.class;
                v49 = GetStaticObjectField(Long.class);
                v43[2] = v49;
                v43[3] = Long.TYPE;
                v52 = MethodType.methodType();
                v53 = new Object[3];
                v53[0] = v28;
                v53[1] = "\u00e0";
                v53[2] = v52;
                v63 = InternalUtil.invokeMethodHandle();
                v63 = InternalUtil.spreadOf();
                v59 = NewGlobalRef(v63);
                v63 = sub_46EF4360ED20(env, 6360, v59);
            }
            v14 = new Object[4];
            v14[0] = self.j;
            v14[1] = v11;
            v19 = Long.valueOf();
            v14[2] = v19;
            v20 = Long.valueOf();
            v14[3] = v20;
            v24 = InternalUtil.invokeSpread();
            if (v24 != 0) {
                v24.M();
        }
        }
            return (v24.M() != 0);
    }

    public boolean P() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef4282b6b0  (()Z)
    // lift confidence: high
    public boolean T() {
            long v11;

        if (self.j != 0) {
            v11 = self.j.E(new Object[0]);
        }
            return (v11 = self.j.E(new Object[0]) != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4282b8d0  ((Ljava/lang/IndexOutOfBoundsException;)Ljava/lang/IndexOutOfBoundsException;)
    // lift confidence: high
    private static IndexOutOfBoundsException a(IndexOutOfBoundsException arg0) {
        return arg0;
    }

    // native EA: 0x46ef4282b8e0  ((JJ)I)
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
        if (xF.class == 0) {
            // goto LABEL_138;
        }
        if (xF.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xF.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xF.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xF.c[0] != 0) {
            // goto LABEL_7;
        }
        if (xF.class == 0) {
            // goto LABEL_138;
        }
        if (xF.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xF.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xF.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xF.b[0] != 0) && ((xF.b[0] instanceof String) != 0)) {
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
                    v62 = ((-43) + ((v5 >> 35) & 0x7F)) + ((((-43) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = xF.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xF.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xF.b[0].toCharArray();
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
                        if (xF.class == 0) {
                            break;
                        }
                        if (xF.c == 0) {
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
                        if (xF.c == 0) {
                            // goto LABEL_135;
                        }
                        xF.c[(int)v6] = v50;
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

    // native EA: 0x46ef4282c7a0  (()V)
    // lift confidence: low
    private static void a() {
            long v21;
            long v23;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v46;
            long v48;
            long v50;
            long v51;
            long v52;
            long v53;
            long v54;
            long v55;
            long v56;
            long v57;
            long v58;
            Object[] v70 = new Object[4];
            Object[] v73 = new Object[4];
            Object[] v76 = new Object[4];
            Object[] v78 = new Object[4];
            Object[] v79 = new Object[8];
            Object[] v81 = new Object[8];
            Object[] v83 = new Object[11];

        if (((int)(NativeSupport.raw(6361, v58))) != 0) {
            if (xF.b == 0) {
                // goto LABEL_43;
            }
        } else {
            __rdtsc();
            v21 = NativeSupport.newString(&0x19005E00750042);
            v58 = v21.intern();
            v23 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(env, 6361, v23);
            if (xF.b == 0) {
                // goto LABEL_43;
            }
        }
        xF.b[0] = v58;
        if (((int)(NativeSupport.raw(6362, v57))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v25 = NativeSupport.newString(stack);
            v57 = v25.intern();
            v27 = NewGlobalRef(v57);
            v57 = sub_46EF4360ED20(env, 6362, v27);
        }
        xF.b[1] = v57;
        if (((int)(NativeSupport.raw(6363, v56))) != 0) {
        } else {
            __rdtsc();
            v28 = NativeSupport.newString(&0x1B002D00760000);
            v56 = v28.intern();
            v30 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 6363, v30);
        }
        xF.b[2] = v56;
        xF.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(6364, v55))) != 0) {
            if (xF.c != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v31 = NativeSupport.newString(stack);
            v55 = v31.intern();
            v33 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 6364, v33);
            if (xF.c != 0) {
                // label LABEL_23:
                xF.c[3] = v55;
                if (((int)(NativeSupport.raw(6365, v54))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v34 = NativeSupport.newString(stack);
                    v54 = v34.intern();
                    v36 = NewGlobalRef(v54);
                    v54 = sub_46EF4360ED20(env, 6365, v36);
                }
                xF.b[4] = v54;
                if (((int)(NativeSupport.raw(6366, v53))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v37 = NativeSupport.newString(stack);
                    v53 = v37.intern();
                    v39 = NewGlobalRef(v53);
                    v53 = sub_46EF4360ED20(env, 6366, v39);
                }
                xF.b[5] = v53;
                if (((int)(NativeSupport.raw(6367, v52))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v40 = NativeSupport.newString(stack);
                    v52 = v40.intern();
                    v42 = NewGlobalRef(v52);
                    v52 = sub_46EF4360ED20(env, 6367, v42);
                }
                xF.b[6] = v52;
                if (((int)(NativeSupport.raw(6368, v51))) != 0) {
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
                    v43 = NativeSupport.newString(stack);
                    v51 = v43.intern();
                    v45 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 6368, v45);
                }
                xF.b[7] = v51;
                if (((int)(NativeSupport.raw(6369, v50))) != 0) {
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
                    v46 = NativeSupport.newString(stack);
                    v50 = v46.intern();
                    v48 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 6369, v48);
                }
                xF.b[8] = v50;
                return;
            }
        }
        // label LABEL_43:
    }

    // native EA: 0x46ef4282d780  ((JJ)Ljava/lang/Class;)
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

        v53 = xF.a(arg0);
        v54 = v53;
        if (xF.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xF.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xF.b[0] == 0) || (v15 = xF.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xF.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xF.class == 0) {
            // goto LABEL_41;
        }
        if (xF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xF.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xF.class, xF.c);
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
        if (xF.class == 0) {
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
        if (xF.class == 0) {
            // goto LABEL_41;
        }
        if (xF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xF.class, xF.b);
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

    // native EA: 0x46ef4282df60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4282e3e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xF.class == 0) {
            // goto LABEL_4;
        }
        if (xF.a == 0) {
            // goto LABEL_4;
        }
        v30 = xF.a(arg0);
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
                if (xF.class == 0) {
                    // goto LABEL_4;
                }
                if (xF.b == 0) {
                    // goto LABEL_4;
                }
                v30 = xF.b(v30);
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

    // native EA: 0x46ef4282e7c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (xF.class == 0) {
            // goto LABEL_4;
        }
        if (xF.a == 0) {
            // goto LABEL_4;
        }
        v150 = xF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xF.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (xF.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= xF.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (xF.b[0] != 0) {
            v16 = xF.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (xF.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (xF.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < xF.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (xF.c[0] != 0) {
                        v150 = xF.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (xF.c[0] != 0) {
                            v150 = xF.c[0].substring(v151);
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
                            if (xF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xF.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = xF.b(v150);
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
                            if (xF.c[0] != 0) {
                                v150 = xF.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (xF.c[0] != 0) {
                                    v150 = xF.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (xF.c[0] != 0) {
                                        v150 = xF.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = xF.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (xF.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = xF.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (xF.b == 0) {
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
                                                if (xF.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                xF.b[(int)v151] = v124;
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
                                                        if (xF.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (xF.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = xF.b(v150);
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
                                            if (xF.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xF.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(6370, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 6370, v94);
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
                                                if (((int)(NativeSupport.raw(6371, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 6371, v148);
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
                                            if (xF.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xF.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = xF.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (xF.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xF.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = xF.b(&0x15B579A738920);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = xF.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (xF.class == 0) {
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
        v108 = xF.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (xF.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = xF.b[0].getKey();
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

    // native EA: 0x46ef428307d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42830f50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xF.class == 0) {
            // goto LABEL_4;
        }
        if (xF.a == 0) {
            // goto LABEL_4;
        }
        v37 = xF.a(arg0);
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
                if (xF.class == 0) {
                    // goto LABEL_4;
                }
                if (xF.b == 0) {
                    // goto LABEL_4;
                }
                v37 = xF.b(v37);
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

    // native EA: 0x46ef428313b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (xF.class == 0) {
            // goto LABEL_4;
        }
        if (xF.a == 0) {
            // goto LABEL_4;
        }
        v315 = xF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xF.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xF.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xF.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xF.b[0] == 0) || (v16 = xF.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xF.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (xF.b[0] != 0) {
                v315 = xF.b[0].getKey();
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
        if (xF.class == 0) {
            // goto LABEL_4;
        }
        if (xF.b == 0) {
            // goto LABEL_4;
        }
        v315 = xF.b(v315);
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
                if (xF.class == 0) {
                    // goto LABEL_4;
                }
                if (xF.b == 0) {
                    // goto LABEL_4;
                }
                v315 = xF.b(v315);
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
        if (xF.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xF.a == 0) {
                // goto LABEL_4;
            }
            v315 = xF.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(6375, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 6375, v105);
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
                v315 = xF.b(&0x15B579A738920);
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
                            if (xF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xF.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xF.b(v315);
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
                        if (xF.b == 0) {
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
                        if (xF.b == 0) {
                            // goto LABEL_289;
                        }
                        xF.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(6376, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 6376, v172);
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
                        if (((int)(NativeSupport.raw(6377, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 6377, v197);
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
                        if (xF.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xF.b[0].getName();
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
                        if (xF.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xF.b[0].getName();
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
                                if (((int)(NativeSupport.raw(6378, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 6378, v223);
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
                        if (xF.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xF.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xF.b(&0x15B579A738920);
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
            if (xF.class == 0) {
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

    // native EA: 0x46ef428348d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 192)) > 0x35) || (, !(_bittest64(&0x20400000000001, (int)(v139 + 64))))) {
            if (((int)v139) != 97) {
                if (xF.class == 0) {
                    // goto LABEL_19;
                }
                if (xF.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (xF.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, xF.class, xF.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (xF.b == 0) {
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
                v139 = NativeSupport.raw(a1, xF.class, xF.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (xF.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, xF.class, xF.a, arg4);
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
                                    if (v139 == 107) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 224) {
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
        if (xF.class == 0) {
            // goto LABEL_19;
        }
        if (xF.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, xF.class, xF.c, arg4);
        v20 = env;
        if (xF.b == 0) {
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
        v139 = NativeSupport.raw(a1, xF.class, xF.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (xF.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, xF.class, xF.a, arg4);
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
                            case 97:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 245:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 238:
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
        if (((int)(NativeSupport.raw(6386, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 6386, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(6387, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 6387, v111);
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
        if (((int)(NativeSupport.raw(6388, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 6388, v114);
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

    // native EA: 0x46ef42836710  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = xF.a(arg0);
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

    // native EA: 0x46ef42836dc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xF.class == 0) {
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
        if (xF.class == 0) {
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
        if (((int)(NativeSupport.raw(6379, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 6379, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(6380, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 6380, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(6381, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 6381, v79);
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
            super.<init>(v86, xF.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42837f70  (()V)
    // lift confidence: low
    private static void _8d57b7eb1f3027fa4093979e0e4d1912() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v66;
            int v68;
            long v74;
            long v75;
            long v77;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            int v101;
            int v103;
            long v105;
            int v106;
            long v108;
            int v109;
            long v111;
            int v112;
            long v114;
            int v115;
            int v117;
            int v121;
            long v122;
            int v123;
            long v124;
            int v125;
            long v126;
            int v127;
            long v128;
            int v129;
            long v130;
            int v131;
            long v132;
            int v133;
            long v134;
            int v135;
            long v136;
            int v137;
            int v147;
            int v149;
            long v150;
            long v152;
            long v154;
            long v160;
            long v165;
            long v170;
            long v180;
            long v181;
            long v182;
            long v183;
            long v199;
            long v200;
            long v201;
            long v202;
            int v224;
            Object[] v225 = new Object[2];
            Object[] v227 = new Object[4];
            Object[] v229 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v180 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v180 == 0) {
            // goto LABEL_190;
        }
        v180 = v180.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ak == 0) {
            // goto LABEL_4;
        }
        v180 = odd.Ak(v180);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xF.class == 0) {
            // goto LABEL_4;
        }
        if (xF.a == 0) {
            // goto LABEL_4;
        }
        xF.a = v180;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v180 = 9;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v180 = new Object[(int)v180];
        if (v180 == 0) {
            // goto LABEL_4;
        }
        if (xF.b == 0) {
            // goto LABEL_4;
        }
        xF.b = v180;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v180 = 9;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v180 = new String[(int)v180];
        if (v180 == 0) {
            // goto LABEL_4;
        }
        if (xF.c == 0) {
            // goto LABEL_4;
        }
        xF.c = v180;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xF.a == 0) {
            // goto LABEL_4;
        }
        xF.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xF.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = xF.a ^ 0x4769D91A5F4A;
        if (((int)(NativeSupport.raw(6382, v202))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v202 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v202);
            v24 = sub_46EF4360ED20(env, 6382, v44);
        }
        v180 = Cipher.getInstance(v24);
        v181 = (int)(((int)(v180 >>> 32)) >>> 32);
        v181 = 2;
        if (((int)(NativeSupport.raw(6383, v201))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v201 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v201);
            v29 = sub_46EF4360ED20(env, 6383, v47);
        }
        v182.m256i_i64[0] = v29;
        v182.m256i_i64[0] = SecretKeyFactory.getInstance(v182);
        v182.m256i_i32[2] = 8;
        v33 = new byte[8];
        v182.m256i_i64[1] = v33;
        if (v33 != 0) {
            v182.m256i_i64[2] = v33;
            v182.m256i_i32[6] = 0;
            v35 = HIBYTE(xF.a);
            v183 = (int)(((int)(v35 >>> 32)) >>> 32);
            v183 = (byte)v35;
            if ((v182.m256i_i32[6] >= v33.length) || (v182.m256i_i32[6] < 0)) {
                // label LABEL_193:
                // label LABEL_191:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, v182.m256i_u32[6], 1, v183);
            while (1) {
                v182.m256i_i64[2] = v182.m256i_i64[1];
                v182.m256i_i32[6] = 1;
                v183 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v182.m256i_i64[1] == 0) {
                    break;
                }
                v52 = v182.m256i_i64[1].length;
                if ((v182.m256i_i32[6] >= v52) || (v182.m256i_i32[6] < 0)) {
                    // goto LABEL_193;
                }
                NativeSupport.setByteArrayRegion(v182.m256i_i64[1], v182.m256i_u32[6], 1, v183);
                if (0 >= 0xFF) {
                    v224 = *v182.m256i_i8;
                    *v182.m256i_i8 = v224;
                } else {
                    v49 = 0 + 1;
                }
                v182.m256i_i32[4] = ++v39;
                v182.m256i_i32[6] = 8;
                if (8 == 64) {
                    v182.m256i_i64[2] = new DESKeySpec();
                    if (v182.m256i_i64[2] != 0) {
                        *(v182.m256i_u64[2]) = *(v182.m256i_u64[1]);
                        v182.m256i_i64[1] = v182.m256i_i64[3];
                        v182.m256i_i64[2] = v182.m256i_i64[3];
                        v182.m256i_i64[3] = v182.m256i_i64[2];
                        if (v182.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v182.m256i_u64[3]);
                        if (v182.m256i_i64[0] == 0) {
                            break;
                        }
                        v182.m256i_i64[0] = v182.m256i_i64[0].generateSecret(v182.m256i_u64[1]);
                        v59 = new IvParameterSpec();
                        v182.m256i_i64[1] = v59;
                        if (v59 != 0) {
                            v182.m256i_i64[2] = v59;
                            v182.m256i_i32[6] = 8;
                            v182.m256i_i64[3] = new byte[8];
                            if (v182.m256i_i64[3] != 0) {
                                if (v182.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v182.m256i_u64[3]);
                                if (v180 == 0) {
                                    break;
                                }
                                v180.init(v181);
                                v180 = 3;
                                v64 = new long[3];
                                if (v64 != 0) {
                                    v180 = 0;
                                    if (((int)(NativeSupport.raw(6384, v200))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v150 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v200 = v150.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v152 = NewGlobalRef(v200);
                                        v66 = sub_46EF4360ED20(env, 6384, v152);
                                    }
                                    v180 = sub_46EF4360F510(env, v66);
                                    v181 = 0;
                                    v182.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v66 == 0) {
                                            // goto LABEL_190;
                                        }
                                        v180 = v66.substring(v181);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(6385, v199))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v75 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v199 = v75.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v77 = NewGlobalRef(v199);
                                            v74 = sub_46EF4360ED20(env, 6385, v77);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v180 == 0) {
                                            // goto LABEL_190;
                                        }
                                        v180 = v180.getBytes(v74);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v181 = 0;
                                        v182.m256i_i64[0] = v180;
                                        v182.m256i_i32[2] = 0;
                                        if (v180 == 0) {
                                            // goto LABEL_190;
                                        }
                                        if (v182.m256i_i32[2] >= v180.length) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[2] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v81 = GetPrimitiveArrayCritical(v180, 0);
                                        v182.m256i_i32[0] = *(v81 + v182.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v180, v81, 2);
                                        v182.m256i_i64[0] = ((long)v182.m256i_u32[0]) << 56;
                                        v182.m256i_i64[1] = v180;
                                        v182.m256i_i32[4] = 1;
                                        if (v182.m256i_i32[4] >= v180.length) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[4] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v83 = GetPrimitiveArrayCritical(v180, 0);
                                        v182.m256i_i32[2] = *(v83 + v182.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v180, v83, 2);
                                        v182.m256i_i64[2] = 2;
                                        v182.m256i_i64[0] = ((long)v182.m256i_u8[8]) << 48;
                                        v182.m256i_i64[1] = v180;
                                        if (v182.m256i_i32[4] >= v180.length) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[4] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v85 = GetPrimitiveArrayCritical(v180, 0);
                                        v182.m256i_i32[2] = *(v85 + v182.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v180, v85, 2);
                                        v182.m256i_i64[2] = 3;
                                        v182.m256i_i64[0] = ((long)v182.m256i_u8[8]) << 40;
                                        v182.m256i_i64[1] = v180;
                                        if (v182.m256i_i32[4] >= v180.length) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[4] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v87 = GetPrimitiveArrayCritical(v180, 0);
                                        v182.m256i_i32[2] = *(v87 + v182.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v180, v87, 2);
                                        v182.m256i_i64[2] = 4;
                                        v182.m256i_i64[0] = ((long)v182.m256i_u8[8]) << 32;
                                        v182.m256i_i64[1] = v180;
                                        if (v182.m256i_i32[4] >= v180.length) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[4] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v89 = GetPrimitiveArrayCritical(v180, 0);
                                        v182.m256i_i32[2] = *(v89 + v182.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v180, v89, 2);
                                        v182.m256i_i64[2] = 5;
                                        v182.m256i_i64[0] = (int)(v182.m256i_i32[2] << 24);
                                        v182.m256i_i64[1] = v180;
                                        if (v182.m256i_i32[4] >= v180.length) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[4] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v91 = GetPrimitiveArrayCritical(v180, 0);
                                        v182.m256i_i32[2] = *(v91 + v182.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v180, v91, 2);
                                        v182.m256i_i64[2] = 6;
                                        v182.m256i_i64[0] = v182.m256i_u8[8] << 16;
                                        v182.m256i_i64[1] = v180;
                                        if (v182.m256i_i32[4] >= v180.length) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[4] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v93 = GetPrimitiveArrayCritical(v180, 0);
                                        v182.m256i_i32[2] = *(v93 + v182.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v180, v93, 2);
                                        v182.m256i_i64[2] = 7;
                                        v182.m256i_i64[0] = (int)(v182.m256i_i16[4] << 8);
                                        v182.m256i_i64[1] = v180;
                                        if ((v182.m256i_i32[4] >= v180.length) || (v182.m256i_i32[4] < 0)) {
                                            // goto LABEL_193;
                                        }
                                        v95 = GetPrimitiveArrayCritical(v180, 0);
                                        v182.m256i_i32[2] = *(v95 + v182.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v180, v95, 2);
                                        v182.m256i_i64[0] = v182.m256i_u8[8];
                                        v182.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v182.m256i_u64[1]) = *v182.m256i_i8;
                                        v182.m256i_i64[0] = v182.m256i_i64[2];
                                        v182.m256i_i32[2] = 8;
                                        v97 = new byte[8];
                                        v182.m256i_i64[1] = v97;
                                        if (v97 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v182.m256i_i64[2] = v97;
                                        v182.m256i_i32[6] = 0;
                                        v183 = (int)(SHIBYTE(v182.m256i_u64[1]));
                                        if (v182.m256i_i32[6] >= v97.length) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        NativeSupport.setByteArrayRegion(v97, v182.m256i_u32[6], 1, v183, String.class);
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v182.m256i_i32[6] = 1;
                                        v183 = (int)(SBYTE6(v182.m256i_u64[1]));
                                        v101 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v101) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        NativeSupport.setByteArrayRegion(v182.m256i_i64[1], v182.m256i_u32[6], 1, v183);
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v182.m256i_i32[6] = 2;
                                        v183 = (int)(SBYTE5(v182.m256i_u64[1]));
                                        v103 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v103) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        NativeSupport.setByteArrayRegion(v182.m256i_i64[1], v182.m256i_u32[6], 1, v183);
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v182.m256i_i32[6] = 3;
                                        v105 = (int)(v182.m256i_u64[1] >>> 32);
                                        v105 = SBYTE4(v182.m256i_u64[1]);
                                        v106 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v106) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        NativeSupport.setByteArrayRegion(v182.m256i_i64[1], v182.m256i_u32[6], 1, v105);
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v182.m256i_i32[6] = 4;
                                        v108 = v182.m256i_u64[1] >> 24;
                                        v108 = SBYTE3(v182.m256i_u64[1]);
                                        v109 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v109) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        NativeSupport.setByteArrayRegion(v182.m256i_i64[1], v182.m256i_u32[6], 1, v108);
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v182.m256i_i32[6] = 5;
                                        v111 = v182.m256i_u64[1] >> 16;
                                        v111 = SBYTE2(v182.m256i_u64[1]);
                                        v112 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v112) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        NativeSupport.setByteArrayRegion(v182.m256i_i64[1], v182.m256i_u32[6], 1, v111);
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v182.m256i_i32[6] = 6;
                                        v114 = v182.m256i_u64[1] >> 8;
                                        v114 = SBYTE1(v182.m256i_u64[1]);
                                        v115 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v115) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        NativeSupport.setByteArrayRegion(v182.m256i_i64[1], v182.m256i_u32[6], 1, v114);
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v182.m256i_i32[6] = 7;
                                        v183 = (int)(((int)(v182.m256i_u64[1] >>> 32)) >>> 32);
                                        v183 = (byte)v182.m256i_u64[1];
                                        v117 = v182.m256i_i64[1].length;
                                        if ((v182.m256i_i32[6] >= v117) || (v182.m256i_i32[6] < 0)) {
                                            // goto LABEL_193;
                                        }
                                        NativeSupport.setByteArrayRegion(v182.m256i_i64[1], v182.m256i_u32[6], 1, v183);
                                        v182.m256i_i64[1] = v180;
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v182.m256i_i64[1] == 0) {
                                            // goto LABEL_190;
                                        }
                                        v182.m256i_i64[1] = v182.m256i_i64[1].doFinal(v182.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v182.m256i_i32[4] = 0;
                                        if (v182.m256i_i64[1] == 0) {
                                            // goto LABEL_190;
                                        }
                                        v121 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[4] >= v121) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[4] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v122 = GetPrimitiveArrayCritical(v182.m256i_i64[1], 0);
                                        v182.m256i_i32[2] = *(v122 + v182.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v182.m256i_i64[1], v122, 2);
                                        v182.m256i_i64[1] = ((long)v182.m256i_u32[2]) << 56;
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v182.m256i_i32[6] = 1;
                                        v123 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v123) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v124 = GetPrimitiveArrayCritical(v182.m256i_i64[1], 0);
                                        v182.m256i_i32[4] = *(v124 + v182.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v182.m256i_i64[1], v124, 2);
                                        v182.m256i_i64[3] = 2;
                                        v182.m256i_i64[1] = ((long)v182.m256i_u8[16]) << 48;
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v125 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v125) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v126 = GetPrimitiveArrayCritical(v182.m256i_i64[1], 0);
                                        v182.m256i_i32[4] = *(v126 + v182.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v182.m256i_i64[1], v126, 2);
                                        v182.m256i_i64[3] = 3;
                                        v182.m256i_i64[1] = ((long)v182.m256i_u8[16]) << 40;
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v127 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v127) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v128 = GetPrimitiveArrayCritical(v182.m256i_i64[1], 0);
                                        v182.m256i_i32[4] = *(v128 + v182.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v182.m256i_i64[1], v128, 2);
                                        v182.m256i_i64[3] = 4;
                                        v182.m256i_i64[1] = ((long)v182.m256i_u8[16]) << 32;
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v129 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v129) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v130 = GetPrimitiveArrayCritical(v182.m256i_i64[1], 0);
                                        v182.m256i_i32[4] = *(v130 + v182.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v182.m256i_i64[1], v130, 2);
                                        v182.m256i_i64[3] = 5;
                                        v182.m256i_i64[1] = (int)(v182.m256i_i32[4] << 24);
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v131 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v131) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v132 = GetPrimitiveArrayCritical(v182.m256i_i64[1], 0);
                                        v182.m256i_i32[4] = *(v132 + v182.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v182.m256i_i64[1], v132, 2);
                                        v182.m256i_i64[3] = 6;
                                        v182.m256i_i64[1] = v182.m256i_u8[16] << 16;
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v133 = v182.m256i_i64[1].length;
                                        if (v182.m256i_i32[6] >= v133) {
                                            // goto LABEL_193;
                                        }
                                        if (v182.m256i_i32[6] < 0) {
                                            // goto LABEL_193;
                                        }
                                        v134 = GetPrimitiveArrayCritical(v182.m256i_i64[1], 0);
                                        v182.m256i_i32[4] = *(v134 + v182.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v182.m256i_i64[1], v134, 2);
                                        v182.m256i_i64[3] = 7;
                                        v182.m256i_i64[1] = (int)(v182.m256i_i16[8] << 8);
                                        v182.m256i_i64[2] = v182.m256i_i64[1];
                                        v135 = v182.m256i_i64[1].length;
                                        if ((v182.m256i_i32[6] >= v135) || (v182.m256i_i32[6] < 0)) {
                                            // goto LABEL_193;
                                        }
                                        v136 = GetPrimitiveArrayCritical(v182.m256i_i64[1], 0);
                                        v182.m256i_i32[4] = *(v136 + v182.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v182.m256i_i64[1], v136, 2);
                                        v182.m256i_i64[3] = 255;
                                        v182.m256i_i64[1] = v182.m256i_u8[16];
                                        *(v182.m256i_u64[1]) = *v182.m256i_i8;
                                        v182.m256i_i64[0] = v182.m256i_i64[2];
                                        v137 = v49 + 1;
                                        if ((v49 + 1) < 0x100) {
        }
                                        if (v64 == 0) {
                                            // goto LABEL_190;
                                        }
                                        if ((((int)v181) >= v64.length) || (((int)v181) < 0)) {
                                            // goto LABEL_193;
                                        }
                                        SetLongArrayRegion(v64, (int)v181, 1, v182.m256i_i64[0], Cipher.class);
                                        v180 = 8;
                                        v181 = v180;
                                        if (8 >= v180) {
                                            v182.m256i_i32[0] = 2;
                                            if (v64 == 0) {
                                                // goto LABEL_190;
                                            }
                                            if ((v182.m256i_i32[0] < v64.length) && (v182.m256i_i32[0] >= 0)) {
                                                v154 = GetPrimitiveArrayCritical(v64, 0);
                                                v181 = *(v154 + (8 * v182.m256i_i32[0]));
                                                ReleasePrimitiveArrayCritical(v64, v154, 2);
                                                if (xF.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xF.d == 0) {
                                                    // goto LABEL_4;
                                                }
                                                xF.d = (int)v181;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v182.m256i_i32[0] = 1;
                                                if (v64 == 0) {
                                                    // goto LABEL_190;
                                                }
                                                if ((v182.m256i_i32[0] < v64.length) && (v182.m256i_i32[0] >= 0)) {
                                                    v160 = GetPrimitiveArrayCritical(v64, 0);
                                                    v181 = *(v160 + (8 * v182.m256i_i32[0]));
                                                    ReleasePrimitiveArrayCritical(v64, v160, 2);
                                                    if (xF.X == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    xF.X = (int)v181;
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v182.m256i_i32[0] = 0;
                                                    if (v64 == 0) {
                                                        // goto LABEL_190;
                                                    }
                                                    if ((v182.m256i_i32[0] < v64.length) && (v182.m256i_i32[0] >= 0)) {
                                                        v165 = GetPrimitiveArrayCritical(v64, 0);
                                                        v181 = *(v165 + (8 * v182.m256i_i32[0]));
                                                        ReleasePrimitiveArrayCritical(v64, v165, 2);
                                                        xF.m = (int)v181;
                                                        v170 = new AtomicInteger();
                                                        if (v170 != 0) {
                                                            if (v170 == 0) {
                                                                // goto LABEL_190;
                                                            }
                                                            super.<init>();
                                                            xF.N = v170;
                                                        }
                                                        // goto LABEL_4;
                                                    }
                                                }
                                            }
                                            // goto LABEL_193;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v147 = 0 + 1;
                                        }
                                        v181 = 8;
                                        v149 = 8 + 8;
                                        v182.m256i_i32[0] = 8 + 8;
                                        v68 = 0 + 1;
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
            // label LABEL_190:
            // goto LABEL_191;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
