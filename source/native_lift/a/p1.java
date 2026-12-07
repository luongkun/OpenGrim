package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/p1
public class p1 {

    public static int N; // I
    public static int F; // I
    public static int q; // I
    public static int P; // I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public p1() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e73b110  ((Ljava/lang/String;F)I)
    // lift confidence: low
    public static int d(String arg0, float arg1) {
            long v11;
            long v13;
            long v17;
            long v22;
            long v26;
            long v29;
            long v30;
            long v34;
            long v38;
            long v40;
            long v47;
            long v55;
            long v64;
            long v66;
            long v72;
            Object[] v75 = new Object[5];
            long v76;
            Object[] v77 = new Object[2];

        v11 = p1.a ^ 0x38CC6587A9D2;
        v75 = arg1;
        v13 = (int)(8051 >>> 32);
        v76 = 2;
        v17 = Float.valueOf(v13);
        if ((int)(8051 <= >> 32)) {
            // goto LABEL_29;
        }
        // [invalid target] (int)(8051 >>> 32)[0] = /*value unresolved*/ null;
        v22 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(24068, stack))) == 0) {
                v38 = Object.lookup();
                return 0;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v47 = MethodType.methodType();
                return 0;
                v38.findStatic();
                v55 = new Class[3];
                v55[0] = Object.class;
                v55[1] = Long.TYPE;
                v55[2] = Long.TYPE;
                v64 = MethodType.methodType();
                v66 = new Object[3];
                v66[0] = v38;
                v66[1] = "\u00c4";
                v66[2] = v64;
                v72 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v26 = new Object[3];
            v26[0] = arg0;
            v29 = Long.valueOf();
            v26[1] = v29;
            v30 = Long.valueOf();
            v26[2] = v30;
            v34 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_29:
        }
    }

    // native EA: 0x46ef3e73c040  (()V)
    // lift confidence: low
    public static void B() {
            long v13;
            long v16;
            long v17;
            long v22;
            long v24;
            long v31;
            long v39;
            long v46;
            long v48;
            long v54;
            long v57;
            long v58;

        v58.m256i_i64[0] = p1.a;
        v58.m256i_i64[2] = 0x3C30799EC246;
        v58.m256i_i32[3] = (v58.m256i_i64[0] ^ 0x333563702CA5) >> 32;
        v58.m256i_i64[0] = 0x333563702CA5;
        v58.m256i_i32[2] = 1;
        v58.m256i_i64[1] = new Object[v58.m256i_u32[2]];
        if (v58.m256i_i64[1] != 0) {
            *(v58.m256i_u64[1]) = *v58.m256i_i8;
            v58.m256i_i64[0] = v58.m256i_i64[2];
            *(v58.m256i_u64[2]) = *(v58.m256i_u64[1]);
            v58.m256i_i64[1] = v58.m256i_i64[3];
            v58.m256i_i64[2] = Long.valueOf(v58.m256i_u64[2]);
            v58.m256i_i32[6] = 0;
            v58.m256i_i64[2] = v58.m256i_i64[3];
            v58.m256i_i64[3] = v58.m256i_i64[2];
            v58.m256i_i64[1][0] = /*value unresolved*/ null;
            v58.m256i_i64[1] = 0x51E9ED56804D38B0;
            v58.m256i_i64[2] = v58.m256i_i64[0] ^ 0xF051AEEEEE3;
            if (((int)(NativeSupport.raw(24069, v57))) == 0) {
                v22 = Object.lookup();
                return;
                v24 = new Class[3];
                v24[0] = MethodHandles.Lookup.class;
                v24[1] = String.class;
                v24[2] = MethodType.class;
                v31 = MethodType.methodType();
                return;
                v22.findStatic();
                v39 = new Class[3];
                v39[0] = Object.class;
                v39[1] = Long.TYPE;
                v39[2] = Long.TYPE;
                v46 = MethodType.methodType();
                v48 = new Object[3];
                v48[0] = v22;
                v48[1] = "\u00c4";
                v48[2] = v46;
                v57 = InternalUtil.invokeMethodHandle();
                v57 = InternalUtil.spreadOf();
                v54 = NewGlobalRef(v57);
                v57 = sub_46EF4360ED20(env, 24069, v54);
            }
            v13 = new Object[3];
            v13[0] = v58.m256i_i64[0];
            v16 = Long.valueOf();
            v13[1] = v16;
            v17 = Long.valueOf();
            v13[2] = v17;
            InternalUtil.invokeSpread();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e73cac0  ((JJ)I)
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
        if (p1.class == 0) {
            // goto LABEL_138;
        }
        if (p1.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (p1.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= p1.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (p1.c[0] != 0) {
            // goto LABEL_7;
        }
        if (p1.class == 0) {
            // goto LABEL_138;
        }
        if (p1.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (p1.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= p1.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((p1.b[0] != 0) && ((p1.b[0] instanceof String) != 0)) {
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
                    v62 = ((-48) + ((v5 >> 35) & 0x7F)) + ((((-48) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = p1.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (p1.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = p1.b[0].toCharArray();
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
                        if (p1.class == 0) {
                            break;
                        }
                        if (p1.c == 0) {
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
                        if (p1.c == 0) {
                            // goto LABEL_135;
                        }
                        p1.c[(int)v6] = v50;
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

    // native EA: 0x46ef3e73d980  (()V)
    // lift confidence: low
    private static void a() {
            long v27;
            long v29;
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
            long v49;
            long v51;
            long v53;
            long v54;
            long v55;
            long v56;
            long v57;
            long v58;
            long v59;
            long v60;
            Object[] v70 = new Object[4];
            Object[] v73 = new Object[4];
            Object[] v76 = new Object[3];
            Object[] v78 = new Object[4];
            Object[] v80 = new Object[4];
            Object[] v81 = new Object[8];
            Object[] v83 = new Object[8];

        if (((int)(NativeSupport.raw(24070, v60))) != 0) {
            if (p1.b == 0) {
                // goto LABEL_47;
            }
        } else {
            __rdtsc();
            v27 = NativeSupport.newString(&0x380051007B0037);
            v60 = v27.intern();
            v29 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 24070, v29);
            if (p1.b == 0) {
                // goto LABEL_47;
            }
        }
        p1.b[0] = v60;
        if (((int)(NativeSupport.raw(24071, v59))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v31 = NativeSupport.newString(stack);
            v59 = v31.intern();
            v33 = NewGlobalRef(v59);
            v59 = sub_46EF4360ED20(env, 24071, v33);
        }
        p1.b[1] = v59;
        p1.b[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(24072, v58))) != 0) {
            if (p1.c == 0) {
                // goto LABEL_47;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(stack);
            v58 = v34.intern();
            v36 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(env, 24072, v36);
            if (p1.c == 0) {
                // goto LABEL_47;
            }
        }
        p1.c[2] = v58;
        if (((int)(NativeSupport.raw(24073, v57))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v37 = NativeSupport.newString(stack);
            v57 = v37.intern();
            v39 = NewGlobalRef(v57);
            v57 = sub_46EF4360ED20(env, 24073, v39);
        }
        p1.b[3] = v57;
        p1.b[4] = Integer.TYPE;
        if (((int)(NativeSupport.raw(24074, v56))) != 0) {
            if (p1.c != 0) {
                // goto LABEL_33;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            v56 = v40.intern();
            v42 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 24074, v42);
            if (p1.c != 0) {
                // label LABEL_33:
                p1.c[4] = v56;
                if (((int)(NativeSupport.raw(24075, v55))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v55 = v43.intern();
                    v45 = NewGlobalRef(v55);
                    v55 = sub_46EF4360ED20(env, 24075, v45);
                }
                p1.b[5] = v55;
                if (((int)(NativeSupport.raw(24076, v54))) != 0) {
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
                    v54 = v46.intern();
                    v48 = NewGlobalRef(v54);
                    v54 = sub_46EF4360ED20(env, 24076, v48);
                }
                p1.b[6] = v54;
                if (((int)(NativeSupport.raw(24077, v53))) != 0) {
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
                    v49 = NativeSupport.newString(stack);
                    v53 = v49.intern();
                    v51 = NewGlobalRef(v53);
                    v53 = sub_46EF4360ED20(env, 24077, v51);
                }
                p1.b[7] = v53;
                return;
            }
        }
        // label LABEL_47:
    }

    // native EA: 0x46ef3e73e950  ((JJ)Ljava/lang/Class;)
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

        v53 = p1.a(arg0);
        v54 = v53;
        if (p1.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= p1.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((p1.b[0] == 0) || (v15 = p1.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((p1.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (p1.class == 0) {
            // goto LABEL_41;
        }
        if (p1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (p1.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, p1.class, p1.c);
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
        if (p1.class == 0) {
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
        if (p1.class == 0) {
            // goto LABEL_41;
        }
        if (p1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, p1.class, p1.b);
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

    // native EA: 0x46ef3e73f130  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e73f5b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (p1.class == 0) {
            // goto LABEL_4;
        }
        if (p1.a == 0) {
            // goto LABEL_4;
        }
        v30 = p1.a(arg0);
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
                if (p1.class == 0) {
                    // goto LABEL_4;
                }
                if (p1.b == 0) {
                    // goto LABEL_4;
                }
                v30 = p1.b(v30);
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

    // native EA: 0x46ef3e73f990  ((JJ)Ljava/lang/reflect/Field;)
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

        if (p1.class == 0) {
            // goto LABEL_4;
        }
        if (p1.a == 0) {
            // goto LABEL_4;
        }
        v150 = p1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p1.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (p1.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= p1.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (p1.b[0] != 0) {
            v16 = p1.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (p1.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (p1.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < p1.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (p1.c[0] != 0) {
                        v150 = p1.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (p1.c[0] != 0) {
                            v150 = p1.c[0].substring(v151);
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
                            if (p1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (p1.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = p1.b(v150);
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
                            if (p1.c[0] != 0) {
                                v150 = p1.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (p1.c[0] != 0) {
                                    v150 = p1.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (p1.c[0] != 0) {
                                        v150 = p1.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = p1.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (p1.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = p1.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (p1.b == 0) {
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
                                                if (p1.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                p1.b[(int)v151] = v124;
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
                                                        if (p1.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (p1.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = p1.b(v150);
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
                                            if (p1.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = p1.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(24078, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 24078, v94);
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
                                                if (((int)(NativeSupport.raw(24079, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 24079, v148);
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
                                            if (p1.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = p1.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = p1.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (p1.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (p1.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = p1.b(&0x152559A5C1560);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = p1.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (p1.class == 0) {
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
        v108 = p1.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (p1.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = p1.b[0].getKey();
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

    // native EA: 0x46ef3e7419a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e742120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (p1.class == 0) {
            // goto LABEL_4;
        }
        if (p1.a == 0) {
            // goto LABEL_4;
        }
        v37 = p1.a(arg0);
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
                if (p1.class == 0) {
                    // goto LABEL_4;
                }
                if (p1.b == 0) {
                    // goto LABEL_4;
                }
                v37 = p1.b(v37);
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

    // native EA: 0x46ef3e742580  ((JJ)Ljava/lang/reflect/Method;)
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

        if (p1.class == 0) {
            // goto LABEL_4;
        }
        if (p1.a == 0) {
            // goto LABEL_4;
        }
        v315 = p1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p1.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (p1.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= p1.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((p1.b[0] == 0) || (v16 = p1.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = p1.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (p1.b[0] != 0) {
                v315 = p1.b[0].getKey();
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
        if (p1.class == 0) {
            // goto LABEL_4;
        }
        if (p1.b == 0) {
            // goto LABEL_4;
        }
        v315 = p1.b(v315);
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
                if (p1.class == 0) {
                    // goto LABEL_4;
                }
                if (p1.b == 0) {
                    // goto LABEL_4;
                }
                v315 = p1.b(v315);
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
        if (p1.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (p1.a == 0) {
                // goto LABEL_4;
            }
            v315 = p1.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(24080, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 24080, v105);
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
                v315 = p1.b(&0x152559A5C1560);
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
                            if (p1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (p1.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = p1.b(v315);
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
                        if (p1.b == 0) {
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
                        if (p1.b == 0) {
                            // goto LABEL_289;
                        }
                        p1.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(24081, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 24081, v172);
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
                        if (((int)(NativeSupport.raw(24082, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 24082, v197);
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
                        if (p1.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = p1.b[0].getName();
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
                        if (p1.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = p1.b[0].getName();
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
                                if (((int)(NativeSupport.raw(24084, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 24084, v223);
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
                        if (p1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (p1.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = p1.b(&0x152559A5C1560);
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
            if (p1.class == 0) {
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

    // native EA: 0x46ef3e745aa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 201)) > 0x34) || (, !(_bittest64(&0x10000000008001, (int)(v139 + 55))))) {
            if (((int)v139) != 98) {
                if (p1.class == 0) {
                    // goto LABEL_19;
                }
                if (p1.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (p1.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, p1.class, p1.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (p1.b == 0) {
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
                v139 = NativeSupport.raw(a1, p1.class, p1.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (p1.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, p1.class, p1.a, arg4);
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
                                    if (v139 == 196) {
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
        if (p1.class == 0) {
            // goto LABEL_19;
        }
        if (p1.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, p1.class, p1.c, arg4);
        v20 = env;
        if (p1.b == 0) {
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
        v139 = NativeSupport.raw(a1, p1.class, p1.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (p1.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, p1.class, p1.a, arg4);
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
                            case 98:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 201:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 253:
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
        if (((int)(NativeSupport.raw(24088, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 24088, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(24090, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 24090, v111);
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
        if (((int)(NativeSupport.raw(24091, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 24091, v114);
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

    // native EA: 0x46ef3e7478c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = p1.a(arg0);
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

    // native EA: 0x46ef3e747f70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (p1.class == 0) {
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
        if (p1.class == 0) {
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
        if (((int)(NativeSupport.raw(24085, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 24085, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(24086, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 24086, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(24087, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 24087, v79);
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
            super.<init>(v86, p1.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e749120  (()V)
    // lift confidence: low
    private static void _05b2d6786e1ff724b7182665af29890f() {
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
            long v75;
            long v76;
            long v78;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            int v99;
            int v110;
            int v112;
            int v114;
            long v116;
            int v117;
            long v119;
            int v120;
            long v122;
            int v123;
            long v125;
            int v126;
            int v128;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v154;
            long v159;
            long v161;
            int v165;
            long v167;
            long v168;
            long v170;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            int v190;
            long v191;
            long v193;
            long v195;
            long v201;
            long v206;
            long v211;
            long v219;
            long v220;
            long v221;
            long v222;
            long v237;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v274;
            Object[] v275 = new Object[2];
            Object[] v277 = new Object[2];
            Object[] v279 = new Object[4];
            Object[] v281 = new Object[4];
            Object[] v282 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v219 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v219 == 0) {
            // goto LABEL_236;
        }
        v219 = v219.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Qu == 0) {
            // goto LABEL_4;
        }
        v219 = odd.Qu(v219);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p1.class == 0) {
            // goto LABEL_4;
        }
        if (p1.a == 0) {
            // goto LABEL_4;
        }
        p1.a = v219;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v219 = 8;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v219 = new Object[(int)v219];
        if (v219 == 0) {
            // goto LABEL_4;
        }
        if (p1.b == 0) {
            // goto LABEL_4;
        }
        p1.b = v219;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v219 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v219 = new String[(int)v219];
        if (v219 == 0) {
            // goto LABEL_4;
        }
        if (p1.c == 0) {
            // goto LABEL_4;
        }
        p1.c = v219;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p1.a == 0) {
            // goto LABEL_4;
        }
        p1.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = p1.a ^ 0x20E6EE207B99;
        if (((int)(NativeSupport.raw(24092, v244))) != 0) {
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
            v244 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v244);
            v24 = sub_46EF4360ED20(env, 24092, v44);
        }
        v219 = Cipher.getInstance(v24);
        v220 = (int)(((int)(v219 >>> 32)) >>> 32);
        v220 = 2;
        if (((int)(NativeSupport.raw(24093, v243))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v243);
            v29 = sub_46EF4360ED20(env, 24093, v47);
        }
        v221.m256i_i64[0] = v29;
        v221.m256i_i64[0] = SecretKeyFactory.getInstance(v221);
        v221.m256i_i32[2] = 8;
        v33 = new byte[8];
        v221.m256i_i64[1] = v33;
        if (v33 != 0) {
            v221.m256i_i64[2] = v33;
            v221.m256i_i32[6] = 0;
            v35 = HIBYTE(p1.a);
            v222 = (int)(((int)(v35 >>> 32)) >>> 32);
            v222 = (byte)v35;
            if ((v221.m256i_i32[6] >= v33.length) || (v221.m256i_i32[6] < 0)) {
                // label LABEL_239:
                // label LABEL_237:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, v221.m256i_u32[6], 1, v222);
            do {
                v221.m256i_i64[2] = v221.m256i_i64[1];
                v221.m256i_i32[6] = 1;
                v222 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v221.m256i_i64[1] == 0) {
                    // goto LABEL_236;
                }
                v52 = v221.m256i_i64[1].length;
                if ((v221.m256i_i32[6] >= v52) || (v221.m256i_i32[6] < 0)) {
                    // goto LABEL_239;
                }
                NativeSupport.setByteArrayRegion(v221.m256i_i64[1], v221.m256i_u32[6], 1, v222);
                if (0 >= 0xFF) {
                    v274 = *v221.m256i_i8;
                    *v221.m256i_i8 = v274;
                } else {
                    v49 = 0 + 1;
                }
                v221.m256i_i32[4] = ++v39;
                v221.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v221.m256i_i64[2] = new DESKeySpec();
            if (v221.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v221.m256i_u64[2]) = *(v221.m256i_u64[1]);
            v221.m256i_i64[1] = v221.m256i_i64[3];
            v221.m256i_i64[2] = v221.m256i_i64[3];
            v221.m256i_i64[3] = v221.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v221.m256i_i64[2] == 0) {
                // goto LABEL_236;
            }
            super.<init>(v221.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v221.m256i_i64[0] == 0) {
                // goto LABEL_236;
            }
            v221.m256i_i64[0] = v221.m256i_i64[0].generateSecret(v221.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v221.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v221.m256i_i64[2] = v59;
            v221.m256i_i32[6] = 8;
            v221.m256i_i64[3] = new byte[8];
            if (v221.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v221.m256i_i64[2] == 0) {
                // goto LABEL_236;
            }
            super.<init>(v221.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v219 == 0) {
                // label LABEL_236:
                // goto LABEL_237;
            }
            v219.init(v220);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v219 = 4;
            v64 = new long[4];
            if (v64 == 0) {
                // goto LABEL_4;
            }
            v219 = 0;
            if (((int)(NativeSupport.raw(24094, v242))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v242 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v242);
                v66 = sub_46EF4360ED20(env, 24094, v193);
            }
            v219 = sub_46EF4360F510(env, v66);
            v220 = 0;
            v221.m256i_i32[0] = 8;
            // label LABEL_84:
            if (v66 == 0) {
                // goto LABEL_236;
            }
            v219 = v66.substring(v220);
            if (((int)(NativeSupport.raw(24095, v241))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v76 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v241 = v76.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v78 = NewGlobalRef(v241);
                v75 = sub_46EF4360ED20(env, 24095, v78);
            }
            if (v219 != 0) {
                v219 = v219.getBytes(v75);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v220 = 0;
                v221.m256i_i64[0] = v219;
                v221.m256i_i32[2] = 0;
                if (v219 != 0) {
                    if ((v221.m256i_i32[2] < v219.length) && (v221.m256i_i32[2] >= 0)) {
                        v82 = GetPrimitiveArrayCritical(v219, 0);
                        v221.m256i_i32[0] = *(v82 + v221.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v219, v82, 2);
                        v221.m256i_i64[0] = ((long)v221.m256i_u32[0]) << 56;
                        v221.m256i_i64[1] = v219;
                        v221.m256i_i32[4] = 1;
                        if ((v221.m256i_i32[4] < v219.length) && (v221.m256i_i32[4] >= 0)) {
                            v84 = GetPrimitiveArrayCritical(v219, 0);
                            v221.m256i_i32[2] = *(v84 + v221.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v219, v84, 2);
                            v221.m256i_i64[2] = 2;
                            v221.m256i_i64[0] = ((long)v221.m256i_u8[8]) << 48;
                            v221.m256i_i64[1] = v219;
                            if ((v221.m256i_i32[4] < v219.length) && (v221.m256i_i32[4] >= 0)) {
                                v86 = GetPrimitiveArrayCritical(v219, 0);
                                v221.m256i_i32[2] = *(v86 + v221.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v219, v86, 2);
                                v221.m256i_i64[2] = 3;
                                v221.m256i_i64[0] = ((long)v221.m256i_u8[8]) << 40;
                                v221.m256i_i64[1] = v219;
                                if ((v221.m256i_i32[4] < v219.length) && (v221.m256i_i32[4] >= 0)) {
                                    v88 = GetPrimitiveArrayCritical(v219, 0);
                                    v221.m256i_i32[2] = *(v88 + v221.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v219, v88, 2);
                                    v221.m256i_i64[2] = 4;
                                    v221.m256i_i64[0] = ((long)v221.m256i_u8[8]) << 32;
                                    v221.m256i_i64[1] = v219;
                                    if ((v221.m256i_i32[4] < v219.length) && (v221.m256i_i32[4] >= 0)) {
                                        v90 = GetPrimitiveArrayCritical(v219, 0);
                                        v221.m256i_i32[2] = *(v90 + v221.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v219, v90, 2);
                                        v221.m256i_i64[2] = 5;
                                        v221.m256i_i64[0] = (int)(v221.m256i_i32[2] << 24);
                                        v221.m256i_i64[1] = v219;
                                        if ((v221.m256i_i32[4] < v219.length) && (v221.m256i_i32[4] >= 0)) {
                                            v92 = GetPrimitiveArrayCritical(v219, 0);
                                            v221.m256i_i32[2] = *(v92 + v221.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v219, v92, 2);
                                            v221.m256i_i64[2] = 6;
                                            v221.m256i_i64[0] = v221.m256i_u8[8] << 16;
                                            v221.m256i_i64[1] = v219;
                                            if ((v221.m256i_i32[4] < v219.length) && (v221.m256i_i32[4] >= 0)) {
                                                v94 = GetPrimitiveArrayCritical(v219, 0);
                                                v221.m256i_i32[2] = *(v94 + v221.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v219, v94, 2);
                                                v221.m256i_i64[2] = 7;
                                                v221.m256i_i64[0] = (int)(v221.m256i_i16[4] << 8);
                                                v221.m256i_i64[1] = v219;
                                                if ((v221.m256i_i32[4] < v219.length) && (v221.m256i_i32[4] >= 0)) {
                                                    v96 = GetPrimitiveArrayCritical(v219, 0);
                                                    v221.m256i_i32[2] = *(v96 + v221.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v219, v96, 2);
                                                    v221.m256i_i64[0] = v221.m256i_u8[8];
                                                    v221.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v221.m256i_u64[1]) = *v221.m256i_i8;
                                                    v221.m256i_i64[0] = v221.m256i_i64[2];
                                                    v221.m256i_i32[2] = 8;
                                                    v98 = new byte[8];
                                                    v221.m256i_i64[1] = v98;
                                                    if (v98 != 0) {
                                                        v99 = 0 + 1;
                                                        while (1) {
                                                            v237 = v219;
                                                            v221.m256i_i64[2] = v98;
                                                            v221.m256i_i32[6] = 0;
                                                            v222 = (int)(SHIBYTE(v221.m256i_u64[1]));
                                                            v110 = jni_558(env);
                                                            if (v221.m256i_i32[6] >= v110) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v98, v221.m256i_u32[6], 1, v222, String.class);
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v221.m256i_i32[6] = 1;
                                                            v222 = (int)(SBYTE6(v221.m256i_u64[1]));
                                                            v112 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v112) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v221.m256i_i64[1], v221.m256i_u32[6], 1, v222);
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v221.m256i_i32[6] = 2;
                                                            v222 = (int)(SBYTE5(v221.m256i_u64[1]));
                                                            v114 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v114) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v221.m256i_i64[1], v221.m256i_u32[6], 1, v222);
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v221.m256i_i32[6] = 3;
                                                            v116 = (int)(v221.m256i_u64[1] >>> 32);
                                                            v116 = SBYTE4(v221.m256i_u64[1]);
                                                            v117 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v117) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v221.m256i_i64[1], v221.m256i_u32[6], 1, v116);
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v221.m256i_i32[6] = 4;
                                                            v119 = v221.m256i_u64[1] >> 24;
                                                            v119 = SBYTE3(v221.m256i_u64[1]);
                                                            v120 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v120) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v221.m256i_i64[1], v221.m256i_u32[6], 1, v119);
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v221.m256i_i32[6] = 5;
                                                            v122 = v221.m256i_u64[1] >> 16;
                                                            v122 = SBYTE2(v221.m256i_u64[1]);
                                                            v123 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v123) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v221.m256i_i64[1], v221.m256i_u32[6], 1, v122);
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v221.m256i_i32[6] = 6;
                                                            v125 = v221.m256i_u64[1] >> 8;
                                                            v125 = SBYTE1(v221.m256i_u64[1]);
                                                            v126 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v126) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v221.m256i_i64[1], v221.m256i_u32[6], 1, v125);
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v221.m256i_i32[6] = 7;
                                                            v222 = (int)(((int)(v221.m256i_u64[1] >>> 32)) >>> 32);
                                                            v222 = (byte)v221.m256i_u64[1];
                                                            v128 = v221.m256i_i64[1].length;
                                                            if ((v221.m256i_i32[6] >= v128) || (v221.m256i_i32[6] < 0)) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v221.m256i_i64[1], v221.m256i_u32[6], 1, v222);
                                                            v221.m256i_i64[1] = v219;
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v221.m256i_i64[1] == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            v221.m256i_i64[1] = v221.m256i_i64[1].doFinal(v221.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v221.m256i_i32[4] = 0;
                                                            if (v221.m256i_i64[1] == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            v132 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[4] >= v132) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v133 = GetPrimitiveArrayCritical(v221.m256i_i64[1], 0);
                                                            v221.m256i_i32[2] = *(v133 + v221.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v221.m256i_i64[1], v133, 2);
                                                            v221.m256i_i64[1] = ((long)v221.m256i_u32[2]) << 56;
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v221.m256i_i32[6] = 1;
                                                            v134 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v134) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v135 = GetPrimitiveArrayCritical(v221.m256i_i64[1], 0);
                                                            v221.m256i_i32[4] = *(v135 + v221.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v221.m256i_i64[1], v135, 2);
                                                            v221.m256i_i64[3] = 2;
                                                            v221.m256i_i64[1] = ((long)v221.m256i_u8[16]) << 48;
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v136 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v136) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v137 = GetPrimitiveArrayCritical(v221.m256i_i64[1], 0);
                                                            v221.m256i_i32[4] = *(v137 + v221.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v221.m256i_i64[1], v137, 2);
                                                            v221.m256i_i64[3] = 3;
                                                            v221.m256i_i64[1] = ((long)v221.m256i_u8[16]) << 40;
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v138 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v138) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v139 = GetPrimitiveArrayCritical(v221.m256i_i64[1], 0);
                                                            v221.m256i_i32[4] = *(v139 + v221.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v221.m256i_i64[1], v139, 2);
                                                            v221.m256i_i64[3] = 4;
                                                            v221.m256i_i64[1] = ((long)v221.m256i_u8[16]) << 32;
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v140 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v140) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v141 = GetPrimitiveArrayCritical(v221.m256i_i64[1], 0);
                                                            v221.m256i_i32[4] = *(v141 + v221.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v221.m256i_i64[1], v141, 2);
                                                            v221.m256i_i64[3] = 5;
                                                            v221.m256i_i64[1] = (int)(v221.m256i_i32[4] << 24);
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v142 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v142) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v221.m256i_i64[1], 0);
                                                            v221.m256i_i32[4] = *(v143 + v221.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v221.m256i_i64[1], v143, 2);
                                                            v221.m256i_i64[3] = 6;
                                                            v221.m256i_i64[1] = v221.m256i_u8[16] << 16;
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v144 = v221.m256i_i64[1].length;
                                                            if (v221.m256i_i32[6] >= v144) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v221.m256i_i64[1], 0);
                                                            v221.m256i_i32[4] = *(v145 + v221.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v221.m256i_i64[1], v145, 2);
                                                            v221.m256i_i64[3] = 7;
                                                            v221.m256i_i64[1] = (int)(v221.m256i_i16[8] << 8);
                                                            v221.m256i_i64[2] = v221.m256i_i64[1];
                                                            v146 = v221.m256i_i64[1].length;
                                                            if ((v221.m256i_i32[6] >= v146) || (v221.m256i_i32[6] < 0)) {
                                                                // goto LABEL_239;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v221.m256i_i64[1], 0);
                                                            v221.m256i_i32[4] = *(v147 + v221.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v221.m256i_i64[1], v147, 2);
                                                            v221.m256i_i64[3] = 255;
                                                            v221.m256i_i64[1] = v221.m256i_u8[16];
                                                            *(v221.m256i_u64[1]) = *v221.m256i_i8;
                                                            v221.m256i_i64[0] = v221.m256i_i64[2];
                                                            if (v49 >= 0xFF) {
                                                            } else {
                                                                v148 = v49 + 1;
                                                            }
                                                            if (v221.m256i_i32[2] != 0) {
                                                                if (v64 == 0) {
                                                                    // goto LABEL_236;
                                                                }
                                                                if ((((int)v220) >= v64.length) || (((int)v220) < 0)) {
                                                                    // goto LABEL_239;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v220, 1, v221.m256i_i64[0], Cipher.class);
                                                                v219 = 8;
                                                                v220 = v237;
                                                                if (8 < ((int)v237)) {
                                                                    if (v148 == 255) {
                                                                    } else {
                                                                        v49 = v148 + 1;
                                                                    }
                                                                    v220 = 8;
                                                                    v190 = 8 + 8;
                                                                    v221.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_84;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(24096, v240))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v159 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = v159.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v161 = NewGlobalRef(v240);
                                                                    v154 = sub_46EF4360ED20(env, 24096, v161);
                                                                }
                                                                v219 = sub_46EF4360F510(env, v154);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v219 == 0) {
                                                                    // goto LABEL_236;
                                                                }
                                                                if ((((int)v154) >= v219.length) || (((int)v154) < 0)) {
                                                                    // goto LABEL_239;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v154, 1, v221.m256i_i64[0], String.class);
                                                                v219 = 8;
                                                                v220 = v237;
                                                                if (8 >= ((int)v237)) {
                                                                    v221.m256i_i32[0] = 0;
                                                                    if (v64 == 0) {
                                                                        // goto LABEL_236;
                                                                    }
                                                                    if ((v221.m256i_i32[0] < v64.length) && (v221.m256i_i32[0] >= 0)) {
                                                                        v195 = GetPrimitiveArrayCritical(v64, 0);
                                                                        v220 = *(v195 + (8 * v221.m256i_i32[0]));
                                                                        ReleasePrimitiveArrayCritical(v64, v195, 2);
                                                                        if (p1.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (p1.N == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        p1.N = (int)v220;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v221.m256i_i32[0] = 1;
                                                                        if (v64 == 0) {
                                                                            // goto LABEL_236;
                                                                        }
                                                                        if ((v221.m256i_i32[0] < v64.length) && (v221.m256i_i32[0] >= 0)) {
                                                                            v201 = GetPrimitiveArrayCritical(v64, 0);
                                                                            v220 = *(v201 + (8 * v221.m256i_i32[0]));
                                                                            ReleasePrimitiveArrayCritical(v64, v201, 2);
                                                                            if (p1.P == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            p1.P = (int)v220;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v221.m256i_i32[0] = 2;
                                                                            if (v64 == 0) {
                                                                                // goto LABEL_236;
                                                                            }
                                                                            if ((v221.m256i_i32[0] < v64.length) && (v221.m256i_i32[0] >= 0)) {
                                                                                v206 = GetPrimitiveArrayCritical(v64, 0);
                                                                                v220 = *(v206 + (8 * v221.m256i_i32[0]));
                                                                                ReleasePrimitiveArrayCritical(v64, v206, 2);
                                                                                if (p1.q == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                p1.q = (int)v220;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v221.m256i_i32[0] = 3;
                                                                                if (v64 == 0) {
                                                                                    // goto LABEL_236;
                                                                                }
                                                                                if ((v221.m256i_i32[0] < v64.length) && (v221.m256i_i32[0] >= 0)) {
                                                                                    v211 = GetPrimitiveArrayCritical(v64, 0);
                                                                                    v220 = *(v211 + (8 * v221.m256i_i32[0]));
                                                                                    ReleasePrimitiveArrayCritical(v64, v211, 2);
                                                                                    p1.F = (int)v220;
                                                                                    // goto LABEL_4;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_239;
                                                                }
                                                                if (v148 == 255) {
                                                                    // goto LABEL_175;
                                                                }
                                                                ++v148;
                                                            }
                                                            // label LABEL_175:
                                                            v237 = 0;
                                                            v220 = 8;
                                                            v165 = 8 + 8;
                                                            v221.m256i_i32[0] = 8 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v66 == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            v219 = v66.substring(v220);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(24097, v239))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v168 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v239 = v168.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v170 = NewGlobalRef(v239);
                                                                v167 = sub_46EF4360ED20(env, 24097, v170);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v219 == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            v219 = v219.getBytes(v167);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v220 = v99;
                                                            v221.m256i_i64[0] = v219;
                                                            v221.m256i_i32[2] = 0;
                                                            if (v219 == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            if (v221.m256i_i32[2] >= v219.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[2] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v173 = GetPrimitiveArrayCritical(v219, 0);
                                                            v221.m256i_i32[0] = *(v173 + v221.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v219, v173, 2);
                                                            v221.m256i_i64[0] = ((long)v221.m256i_u32[0]) << 56;
                                                            v221.m256i_i64[1] = v219;
                                                            v221.m256i_i32[4] = 1;
                                                            if (v221.m256i_i32[4] >= v219.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v175 = GetPrimitiveArrayCritical(v219, 0);
                                                            v221.m256i_i32[2] = *(v175 + v221.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v219, v175, 2);
                                                            v221.m256i_i64[2] = 2;
                                                            v221.m256i_i64[0] = ((long)v221.m256i_u8[8]) << 48;
                                                            v221.m256i_i64[1] = v219;
                                                            if (v221.m256i_i32[4] >= v219.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v177 = GetPrimitiveArrayCritical(v219, 0);
                                                            v221.m256i_i32[2] = *(v177 + v221.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v219, v177, 2);
                                                            v221.m256i_i64[2] = 3;
                                                            v221.m256i_i64[0] = ((long)v221.m256i_u8[8]) << 40;
                                                            v221.m256i_i64[1] = v219;
                                                            if (v221.m256i_i32[4] >= v219.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v179 = GetPrimitiveArrayCritical(v219, 0);
                                                            v221.m256i_i32[2] = *(v179 + v221.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v219, v179, 2);
                                                            v221.m256i_i64[2] = 4;
                                                            v221.m256i_i64[0] = ((long)v221.m256i_u8[8]) << 32;
                                                            v221.m256i_i64[1] = v219;
                                                            if (v221.m256i_i32[4] >= v219.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v219, 0);
                                                            v221.m256i_i32[2] = *(v181 + v221.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v219, v181, 2);
                                                            v221.m256i_i64[2] = 5;
                                                            v221.m256i_i64[0] = (int)(v221.m256i_i32[2] << 24);
                                                            v221.m256i_i64[1] = v219;
                                                            if (v221.m256i_i32[4] >= v219.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v219, 0);
                                                            v221.m256i_i32[2] = *(v183 + v221.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v219, v183, 2);
                                                            v221.m256i_i64[2] = 6;
                                                            v221.m256i_i64[0] = v221.m256i_u8[8] << 16;
                                                            v221.m256i_i64[1] = v219;
                                                            if (v221.m256i_i32[4] >= v219.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v221.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v219, 0);
                                                            v221.m256i_i32[2] = *(v185 + v221.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v219, v185, 2);
                                                            v221.m256i_i64[2] = 7;
                                                            v221.m256i_i64[0] = (int)(v221.m256i_i16[4] << 8);
                                                            v221.m256i_i64[1] = v219;
                                                            if ((v221.m256i_i32[4] >= v219.length) || (v221.m256i_i32[4] < 0)) {
                                                                // goto LABEL_239;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v219, 0);
                                                            v221.m256i_i32[2] = *(v187 + v221.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v219, v187, 2);
                                                            *v221.m256i_i8 = v221.m256i_u8[8] | ((int)v221.m256i_u64[0]);
                                                            *(v221.m256i_u64[1]) = *v221.m256i_i8;
                                                            v221.m256i_i64[0] = v221.m256i_i64[2];
                                                            v221.m256i_i32[2] = 8;
                                                            v221.m256i_i64[1] = new byte[8];
                                                            v99 = v99 + 1;
                                                            if (v221.m256i_i64[1] == 0) {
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
                    // goto LABEL_239;
                }
            }
            // goto LABEL_236;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
