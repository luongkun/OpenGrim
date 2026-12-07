package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNO
public class CNO extends Enum {

    public static CNO J; // La/CNO;
    public static CNO t; // La/CNO;
    public static CNO E; // La/CNO;
    private N9 M; // La/N9;
    private static CNO[] g; // [La/CNO;
    private static Object[] a; // [Ljava/lang/Object;
    private static String[] b; // [Ljava/lang/String;

    // native EA: 0x46ef379362c0  (()[La/CNO;)
    // lift confidence: medium
    public static CNO[] values() {
            long v7;

        if (CNO.g == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = CNO.g.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef37936480  ((Ljava/lang/String;)La/CNO;)
    // lift confidence: high
    public static CNO valueOf(String arg0) {
        if ((CNO.class != 0) && ((Enum.valueOf(CNO.class, arg0) instanceof CNO) == 0)) {
        }
            return null;
    }

    public CNO(String arg0, int arg1, N9 arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef379365d0  (()La/N9;)
    // lift confidence: high
    public N9 t() {
            return self.M;
    }

    // native EA: 0x46ef379366d0  (([Ljava/lang/Object;)[La/CNO;)
    // lift confidence: high
    private static CNO[] t(Object[] arg0) {
            long v4;

        v4 = new CNO[3];
        if (v4 != 0) {
            v4[0] = CNO.J;
            v4[1] = CNO.t;
            v4[2] = CNO.E;
        }
            return v4[2] = CNO.E;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37936a40  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack));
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

    // native EA: 0x46ef379371d0  ((JJ)I)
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
        if (CNO.class == 0) {
            // goto LABEL_138;
        }
        if (CNO.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNO.b == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CNO.b.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CNO.b[0] != 0) {
            // goto LABEL_7;
        }
        if (CNO.class == 0) {
            // goto LABEL_138;
        }
        if (CNO.a == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNO.a == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CNO.a.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CNO.a[0] != 0) && ((CNO.a[0] instanceof String) != 0)) {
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
                    v62 = ((-8) + ((v5 >> 35) & 0x7F)) + ((((-8) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CNO.a[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CNO.a[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CNO.a[0].toCharArray();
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
                        if (CNO.class == 0) {
                            break;
                        }
                        if (CNO.b == 0) {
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
                        if (CNO.b == 0) {
                            // goto LABEL_135;
                        }
                        CNO.b[(int)v6] = v50;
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

    // native EA: 0x46ef37938090  (()V)
    // lift confidence: medium
    private static void a() {
            long v9;
            long v11;
            long v13;
            long v15;
            long v16;
            long v18;
            long v19;
            long v21;
            long v23;
            long v24;
            long v25;
            long v26;
            Object[] v27 = new Object[5];
            Object[] v29 = new Object[4];
            Object[] v30 = new Object[11];

        if (((int)(NativeSupport.raw(88109, v26))) != 0) {
            if (CNO.a != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v9 = NativeSupport.newString(&0x7700100026001B);
            v26 = v9.intern();
            v11 = NewGlobalRef(v26);
            v26 = sub_46EF4360ED20(env, 88109, v11);
            if (CNO.a != 0) {
                // label LABEL_7:
                CNO.a[0] = v26;
                if (((int)(NativeSupport.raw(88110, v25))) != 0) {
                } else {
                    __rdtsc();
                    v13 = NativeSupport.newString(stack);
                    v25 = v13.intern();
                    v15 = NewGlobalRef(v25);
                    v25 = sub_46EF4360ED20(env, 88110, v15);
                }
                CNO.a[1] = v25;
                if (((int)(NativeSupport.raw(88111, v24))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v16 = NativeSupport.newString(stack);
                    v24 = v16.intern();
                    v18 = NewGlobalRef(v24);
                    v24 = sub_46EF4360ED20(env, 88111, v18);
                }
                CNO.a[2] = v24;
                if (((int)(NativeSupport.raw(88112, v23))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v19 = NativeSupport.newString(stack);
                    v23 = v19.intern();
                    v21 = NewGlobalRef(v23);
                    v23 = sub_46EF4360ED20(env, 88112, v21);
                }
                CNO.a[3] = v23;
                return;
            }
        }
    }

    // native EA: 0x46ef379386e0  ((JJ)Ljava/lang/Class;)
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

        v53 = CNO.a(arg0);
        v54 = v53;
        if (CNO.a == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CNO.a.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CNO.a[0] == 0) || (v15 = CNO.a[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CNO.a[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CNO.class == 0) {
            // goto LABEL_41;
        }
        if (CNO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CNO.b == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CNO.class, CNO.b);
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
        if (CNO.class == 0) {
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
        if (CNO.class == 0) {
            // goto LABEL_41;
        }
        if (CNO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CNO.class, CNO.a);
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

    // native EA: 0x46ef37938ec0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37939340  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CNO.class == 0) {
            // goto LABEL_4;
        }
        if (CNO.a == 0) {
            // goto LABEL_4;
        }
        v30 = CNO.a(arg0);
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
                if (CNO.class == 0) {
                    // goto LABEL_4;
                }
                if (CNO.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CNO.b(v30);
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

    // native EA: 0x46ef37939720  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CNO.class == 0) {
            // goto LABEL_4;
        }
        if (CNO.a == 0) {
            // goto LABEL_4;
        }
        v150 = CNO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNO.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CNO.a == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CNO.a.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CNO.a[0] != 0) {
            v16 = CNO.a[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CNO.b == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CNO.b == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CNO.b.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CNO.b[0] != 0) {
                        v150 = CNO.b[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CNO.b[0] != 0) {
                            v150 = CNO.b[0].substring(v151);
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
                            if (CNO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNO.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CNO.b(v150);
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
                            if (CNO.b[0] != 0) {
                                v150 = CNO.b[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CNO.b[0] != 0) {
                                    v150 = CNO.b[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CNO.b[0] != 0) {
                                        v150 = CNO.b[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CNO.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CNO.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CNO.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CNO.a == 0) {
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
                                                if (CNO.a == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CNO.a[(int)v151] = v124;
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
                                                        if (CNO.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CNO.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CNO.b(v150);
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
                                            if (CNO.b[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNO.b[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(88113, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 88113, v94);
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
                                                if (((int)(NativeSupport.raw(88114, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 88114, v148);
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
                                            if (CNO.b[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNO.b[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CNO.b[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CNO.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CNO.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CNO.b(&0xB4161A0790D1);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CNO.b[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CNO.class == 0) {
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
        v108 = CNO.a[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CNO.a[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CNO.a[0].getKey();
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

    // native EA: 0x46ef3793b730  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3793beb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CNO.class == 0) {
            // goto LABEL_4;
        }
        if (CNO.a == 0) {
            // goto LABEL_4;
        }
        v37 = CNO.a(arg0);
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
                if (CNO.class == 0) {
                    // goto LABEL_4;
                }
                if (CNO.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CNO.b(v37);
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

    // native EA: 0x46ef3793c310  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CNO.class == 0) {
            // goto LABEL_4;
        }
        if (CNO.a == 0) {
            // goto LABEL_4;
        }
        v315 = CNO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNO.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CNO.a == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CNO.a.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CNO.a[0] == 0) || (v16 = CNO.a[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CNO.a[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CNO.a[0] != 0) {
                v315 = CNO.a[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.b.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.b[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.b[0].substring(v316);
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
        if (CNO.class == 0) {
            // goto LABEL_4;
        }
        if (CNO.b == 0) {
            // goto LABEL_4;
        }
        v315 = CNO.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.b[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.b[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.b[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.b[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.b[0].substring(v316);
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
                if (CNO.class == 0) {
                    // goto LABEL_4;
                }
                if (CNO.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CNO.b(v315);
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
        if (CNO.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CNO.a == 0) {
                // goto LABEL_4;
            }
            v315 = CNO.a(&AbstractMap.SimpleImmutableEntry.b[0]);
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
            if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.b[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(88115, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 88115, v105);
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
            if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.b[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CNO.b(&0xB4161A0790D1);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.b[0].getInterfaces();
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
                            if (CNO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNO.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CNO.b(v315);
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
                        if (CNO.a == 0) {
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
                        if (CNO.a == 0) {
                            // goto LABEL_289;
                        }
                        CNO.a[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(88116, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 88116, v172);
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
                        if (((int)(NativeSupport.raw(88117, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 88117, v197);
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
                        if (CNO.a[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNO.a[0].getName();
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
                        if (CNO.a[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNO.a[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.b[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.b[0][0];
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
                                if (((int)(NativeSupport.raw(88118, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 88118, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.b[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.b[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.b[0].toString();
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
                        if (CNO.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CNO.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CNO.b(&0xB4161A0790D1);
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
            if (CNO.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.a == 0) {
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
        if (Class.a == 0) {
            // goto LABEL_289;
        }
        Class.a[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3793f830  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 78)) > 0x29) || (, !(_bittest64(&0x20040000001, (int)(v139 - 78))))) {
            if (((int)v139) != 216) {
                if (CNO.class == 0) {
                    // goto LABEL_19;
                }
                if (CNO.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CNO.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CNO.class, CNO.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CNO.a == 0) {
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
                v139 = NativeSupport.raw(a1, CNO.class, CNO.a);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CNO.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CNO.class, CNO.a, arg4);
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
                                    if (v139 == 164) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 235) {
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
        if (CNO.class == 0) {
            // goto LABEL_19;
        }
        if (CNO.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CNO.class, CNO.c, arg4);
        v20 = env;
        if (CNO.a == 0) {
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
        v139 = NativeSupport.raw(a1, CNO.class, CNO.a);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CNO.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CNO.class, CNO.a, arg4);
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
                            case 78:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 108:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 216:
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
        if (((int)(NativeSupport.raw(88123, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 88123, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(88125, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 88125, v111);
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
        if (((int)(NativeSupport.raw(88126, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 88126, v114);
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

    // native EA: 0x46ef37941670  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CNO.a(arg0);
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

    // native EA: 0x46ef37941d20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CNO.class == 0) {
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
        if (CNO.class == 0) {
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
        if (((int)(NativeSupport.raw(88119, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4E0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 88119, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(88120, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 88120, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(88121, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 88121, v79);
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
            super.<init>(v86, CNO.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37942f10  (()V)
    // lift confidence: low
    private static void _a26cc273f93666c4842bf86216385957() {
            long v10;
            long v20;
            long v25;
            long v29;
            long v31;
            int v34;
            long v37;
            long v39;
            long v40;
            long v42;
            int v44;
            int v46;
            long v53;
            long v60;
            long v62;
            int v66;
            int v67;
            long v69;
            long v72;
            long v73;
            long v75;
            int v91;
            int v92;
            int v97;
            long v100;
            long v102;
            long v103;
            long v104;
            long v106;
            long v111;
            long v112;
            long v114;
            long v118;
            long v121;
            int v122;
            int v123;
            int v132;
            long v142;
            long v147;
            long v149;
            long v150;
            long v152;
            long v165;
            long v166;
            long v168;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            int v201;
            int v203;
            long v205;
            int v206;
            long v208;
            int v209;
            long v211;
            int v212;
            long v214;
            int v215;
            int v217;
            int v221;
            long v222;
            int v223;
            long v224;
            int v225;
            long v226;
            int v227;
            long v228;
            int v229;
            long v230;
            int v231;
            long v232;
            int v233;
            long v234;
            int v235;
            long v236;
            int v237;
            long v239;
            int v253;
            long v254;
            long v256;
            int v257;
            long v259;
            long v260;
            long v262;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            int v285;
            int v288;
            long v294;
            long v297;
            long v298;
            long v300;
            int v302;
            long v304;
            int v306;
            long v308;
            int v310;
            long v312;
            int v314;
            long v316;
            int v318;
            long v320;
            int v322;
            long v324;
            long v326;
            int v328;
            long v330;
            long v332;
            int v334;
            long v336;
            long v338;
            int v340;
            long v342;
            long v344;
            int v346;
            long v348;
            long v350;
            int v352;
            long v354;
            long v356;
            long v362;
            long v368;
            long v377;
            long v379;
            long v385;
            long v387;
            long v392;
            long v393;
            long v397;
            long v403;
            int v404;
            long v406;
            long v407;
            long v409;
            int v411;
            long v413;
            int v415;
            long v417;
            int v419;
            long v421;
            int v423;
            long v425;
            int v427;
            long v429;
            int v431;
            long v433;
            long v435;
            int v437;
            long v439;
            long v441;
            int v443;
            long v445;
            long v447;
            int v449;
            long v451;
            long v453;
            int v455;
            long v457;
            long v459;
            int v461;
            long v463;
            long v465;
            int v467;
            long v469;
            long v471;
            int v473;
            long v475;
            long v477;
            int v479;
            long v481;
            long v483;
            long v489;
            long v495;
            long v504;
            long v506;
            long v512;
            long v514;
            long v519;
            long v520;
            long v524;
            long v530;
            int v531;
            long v532;
            long v534;
            int v536;
            long v538;
            int v540;
            long v542;
            int v544;
            long v546;
            int v548;
            long v550;
            long v552;
            long v558;
            long v563;
            long v572;
            long v574;
            long v580;
            long v582;
            long v587;
            long v588;
            long v592;
            Object[] v615 = new Object[38];
            Object[] v616 = new Object[14];
            Object[] v618 = new Object[6];
            Object[] v619 = new Object[4];
            Object[] v620 = new Object[4];
            Object[] v621 = new Object[4];
            Object[] v622 = new Object[4];
            Object[] v624 = new Object[2];
            Object[] v626 = new Object[2];
            Object[] v628 = new Object[2];
            int v632;
            int v639;
            long v722;
            long v723;
            long v724;
            long v725;
            long v726;
            long v727;
            long v728;
            long v729;
            long v730;
            long v731;
            int v733;
            long v734;
            long v735;
            long v749;
            long v750;
            long v751;
            long v752;
            long v753;
            long v754;
            long v755;
            long v756;
            long v757;
            long v758;
            long v759;
            long v760;

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v756 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v756 == 0) {
            // goto LABEL_612;
        }
        v756 = v756.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ff == 0) {
            // goto LABEL_4;
        }
        v756 = odd.Ff(v756);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v756 ^ 0x5F3FFF99B17C;
        v756 = (int)(((v756 ^ 0x5F3FFF99B17C) >> 32) >>> 32);
        v756 = 4;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v756 = new Object[(int)v756];
        if (v756 == 0) {
            // goto LABEL_4;
        }
        if (CNO.class == 0) {
            // goto LABEL_4;
        }
        if (CNO.a == 0) {
            // goto LABEL_4;
        }
        CNO.a = v756;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v756 = 4;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v756 = new String[(int)v756];
        if (v756 == 0) {
            // goto LABEL_4;
        }
        if (CNO.b == 0) {
            // goto LABEL_4;
        }
        CNO.b = v756;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNO.a == 0) {
            // goto LABEL_4;
        }
        CNO.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(88137, v722))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v37 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v722 = v37.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v39 = NewGlobalRef(v722);
            v20 = sub_46EF4360ED20(env, 88137, v39);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v756 = Cipher.getInstance(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v757 = (int)(((int)(v756 >>> 32)) >>> 32);
        v757 = 2;
        if (((int)(NativeSupport.raw(88138, v723))) != 0) {
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v723 = v40.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v42 = NewGlobalRef(v723);
            v25 = sub_46EF4360ED20(env, 88138, v42);
        }
        v758.m256i_i64[0] = v25;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[0] = SecretKeyFactory.getInstance(v758);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v758.m256i_i32[2] = 8;
        v29 = new byte[8];
        v758.m256i_i64[1] = v29;
        if (v29 == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[2] = v29;
        v758.m256i_i32[6] = 0;
        v760 = 56;
        v31 = HIBYTE(v756);
        v759 = (int)(((int)(v31 >>> 32)) >>> 32);
        v750 = (byte)v31;
        v759 = (byte)v31;
        if ((v758.m256i_i32[6] >= v29.length) || (v758.m256i_i32[6] < 0)) {
            // goto LABEL_615;
        }
        NativeSupport.setByteArrayRegion(v29, v758.m256i_u32[6], 1, v759);
        do {
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v758.m256i_i32[6] = 1;
            v760 = 56;
            v759 = (int)((byte)(((long)(v10 << 8)) >> 56));
            if (v758.m256i_i64[1] == 0) {
                // goto LABEL_612;
            }
            v46 = v758.m256i_i64[1].length;
            if ((v758.m256i_i32[6] >= v46) || (v758.m256i_i32[6] < 0)) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v758.m256i_i64[1], v758.m256i_u32[6], 1, v759);
            if (0 >= 0xFF) {
                v632 = *v758.m256i_i8;
                *v758.m256i_i8 = v632;
            } else {
                v44 = 0 + 1;
            }
            v758.m256i_i32[4] = ++v34;
            v758.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[2] = new DESKeySpec();
        if (v758.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v758.m256i_u64[2]) = *(v758.m256i_u64[1]);
        v758.m256i_i64[1] = v758.m256i_i64[3];
        v758.m256i_i64[2] = v758.m256i_i64[3];
        v758.m256i_i64[3] = v758.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v758.m256i_i64[2] == 0) {
            // goto LABEL_612;
        }
        super.<init>(v758.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v758.m256i_i64[0] == 0) {
            // goto LABEL_612;
        }
        v758.m256i_i64[0] = v758.m256i_i64[0].generateSecret(v758.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v53 = new IvParameterSpec();
        v758.m256i_i64[1] = v53;
        if (v53 == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[2] = v53;
        v758.m256i_i32[6] = 8;
        v758.m256i_i64[3] = new byte[8];
        if (v758.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v758.m256i_i64[2] == 0) {
            // goto LABEL_612;
        }
        super.<init>(v758.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v756 == 0) {
            // goto LABEL_612;
        }
        v756.init(v757);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v756 = 3;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v60 = new String[(int)v756];
        if (v60 == 0) {
            // goto LABEL_4;
        }
        v756 = 0;
        if (((int)(NativeSupport.raw(88140, v724))) != 0) {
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
            v100 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v724 = v100.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v102 = NewGlobalRef(v724);
            v62 = sub_46EF4360ED20(env, 88140, v102);
        }
        v756 = sub_46EF4360F510(env, v62);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v735 = v756;
        while (1) {
            v752 = v44;
            v754 = 0;
            v67 = (-1) + 1;
            v757 = (-1) + 1;
            v69 = (int)(((int)(v757 >>> 32)) >>> 32);
            v758.m256i_i32[2] = 24;
            v69 = (24 + (-1)) + 1;
            v758.m256i_i64[0] = v69;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v62 == 0) {
                // goto LABEL_612;
            }
            v756 = v62.substring(v757);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v757 = -1;
            if (((int)(NativeSupport.raw(88142, v725))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v73 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v725 = v73.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v75 = NewGlobalRef(v725);
                v72 = sub_46EF4360ED20(env, 88142, v75);
            }
            v758.m256i_i64[0] = v72;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v756 == 0) {
                // goto LABEL_612;
            }
            v757 = v756.getBytes(v758);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v758.m256i_i64[0] = v757;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v756 == 0) {
                // goto LABEL_612;
            }
            v757 = v756.doFinal(v758);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CNO.class == 0) {
                // goto LABEL_4;
            }
            if (CNO.a == 0) {
                // goto LABEL_4;
            }
            v757 = CNO.a(v757);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v757 == 0) {
                // goto LABEL_612;
            }
            v757 = v757.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v752) < 0xFF) {
                v91 = v752 + 1;
        }
            v753 = 0;
            v758.m256i_i32[0] = v754;
            v758.m256i_i64[0] = v757;
            if (v60 == 0) {
                // goto LABEL_612;
            }
            v60[(int)v754] = v757;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v756 = 24 + v67;
            v92 = 24 + v67;
            v757 = __PAIR64__((int)(v756 >>> 32), v735);
            if ((24 + v67) >= ((int)v735)) {
                break;
            }
            v757 = v92;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.charAt == 0) {
                // goto LABEL_4;
            }
            if (v62 == 0) {
                // goto LABEL_612;
            }
            v756 = v62.charAt(v757);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v753) == 255) {
            } else {
                v97 = v753 + 1;
            }
            v66 = v754 + 1;
        }
        if (((int)(NativeSupport.raw(88145, v726))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v104 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v726 = v104.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v106 = NewGlobalRef(v726);
            v103 = sub_46EF4360ED20(env, 88145, v106);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v756 = Cipher.getInstance(v103);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v757 = (int)(((int)(v756 >>> 32)) >>> 32);
        v757 = 2;
        if (((int)(NativeSupport.raw(88146, v727))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v727 = v112.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v114 = NewGlobalRef(v727);
            v111 = sub_46EF4360ED20(env, 88146, v114);
        }
        v758.m256i_i64[0] = v111;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[0] = SecretKeyFactory.getInstance(v758);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v758.m256i_i32[2] = 8;
        v118 = new byte[8];
        v758.m256i_i64[1] = v118;
        if (v118 == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[2] = v118;
        v758.m256i_i32[6] = 0;
        v760 = 56;
        v759 = __PAIR64__((int)(v31 >>> 32), v750);
        if ((v758.m256i_i32[6] >= v118.length) || (v758.m256i_i32[6] < 0)) {
            // goto LABEL_615;
        }
        NativeSupport.setByteArrayRegion(v118, v758.m256i_u32[6], 1, v759);
        do {
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v754 = 1;
            v758.m256i_i32[6] = 1;
            v760 = 56;
            v759 = (int)((byte)(((long)(v10 << 8)) >> 56));
            if (v758.m256i_i64[1] == 0) {
                // goto LABEL_612;
            }
            v132 = v758.m256i_i64[1].length;
            if ((v758.m256i_i32[6] >= v132) || (v758.m256i_i32[6] < 0)) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v758.m256i_i64[1], v758.m256i_u32[6], 1, v759);
            if (v753 >= 0xFF) {
                v639 = *v758.m256i_i8;
                *v758.m256i_i8 = v639;
            } else {
                v123 = v753 + 1;
            }
            v122 = v754 + 1;
            v758.m256i_i32[4] = v754 + 1;
            v758.m256i_i32[6] = 8;
            v121 = 8 + 8;
            v754 = v123;
        } while (v121 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[2] = new DESKeySpec();
        if (v758.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v758.m256i_u64[2]) = *(v758.m256i_u64[1]);
        v758.m256i_i64[1] = v758.m256i_i64[3];
        v758.m256i_i64[2] = v758.m256i_i64[3];
        v758.m256i_i64[3] = v758.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v758.m256i_i64[2] == 0) {
            // goto LABEL_612;
        }
        super.<init>(v758.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v758.m256i_i64[0] == 0) {
            // goto LABEL_612;
        }
        v758.m256i_i64[0] = v758.m256i_i64[0].generateSecret(v758.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v142 = new IvParameterSpec();
        v758.m256i_i64[1] = v142;
        if (v142 == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[2] = v142;
        v758.m256i_i32[6] = 8;
        v758.m256i_i64[3] = new byte[8];
        if (v758.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v758.m256i_i64[2] == 0) {
            // goto LABEL_612;
        }
        super.<init>(v758.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v756 == 0) {
            // goto LABEL_612;
        }
        v756.init(v757);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v756 = 21;
        v147 = new long[21];
        if (v147 == 0) {
            // goto LABEL_4;
        }
        v756 = 0;
        if (((int)(NativeSupport.raw(88148, v728))) != 0) {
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
            v150 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v728 = v150.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v152 = NewGlobalRef(v728);
            v149 = sub_46EF4360ED20(env, 88148, v152);
        }
        v756 = sub_46EF4360F510(env, v149);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v757 = 0;
        v758.m256i_i32[0] = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // label LABEL_181:
        v755 = v756;
        v754 = 8;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (v149 == 0) {
            // goto LABEL_612;
        }
        v756 = v149.substring(v757);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(88153, v729))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v166 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v729 = v166.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v168 = NewGlobalRef(v729);
            v165 = sub_46EF4360ED20(env, 88153, v168);
        }
        if (self.getBytes == 0) {
            // goto LABEL_4;
        }
        if (v756 == 0) {
            // goto LABEL_612;
        }
        v756 = v756.getBytes(v165);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v757 = 0;
        v758.m256i_i64[0] = v756;
        v758.m256i_i32[2] = 0;
        if (v756 == 0) {
            // label LABEL_612:
            // goto LABEL_613;
        }
        if (v758.m256i_i32[2] >= v756.length) {
            // goto LABEL_615;
        }
        if (v758.m256i_i32[2] < 0) {
            // goto LABEL_615;
        }
        v172 = GetPrimitiveArrayCritical(v756, 0);
        v758.m256i_i32[0] = *(v172 + v758.m256i_i32[2]);
        ReleasePrimitiveArrayCritical(v756, v172, 2);
        v758.m256i_i64[0] = ((long)v758.m256i_u32[0]) << 56;
        v758.m256i_i64[1] = v756;
        v758.m256i_i32[4] = 1;
        if (v758.m256i_i32[4] >= v756.length) {
            // goto LABEL_615;
        }
        if (v758.m256i_i32[4] < 0) {
            // goto LABEL_615;
        }
        v174 = GetPrimitiveArrayCritical(v756, 0);
        v758.m256i_i32[2] = *(v174 + v758.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v756, v174, 2);
        v758.m256i_i64[2] = 2;
        v758.m256i_i64[0] = ((long)v758.m256i_u8[8]) << 48;
        v758.m256i_i64[1] = v756;
        if (v758.m256i_i32[4] >= v756.length) {
            // goto LABEL_615;
        }
        if (v758.m256i_i32[4] < 0) {
            // goto LABEL_615;
        }
        v176 = GetPrimitiveArrayCritical(v756, 0);
        v758.m256i_i32[2] = *(v176 + v758.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v756, v176, 2);
        v758.m256i_i64[2] = 3;
        v758.m256i_i64[0] = ((long)v758.m256i_u8[8]) << 40;
        v758.m256i_i64[1] = v756;
        if (v758.m256i_i32[4] >= v756.length) {
            // goto LABEL_615;
        }
        if (v758.m256i_i32[4] < 0) {
            // goto LABEL_615;
        }
        v178 = GetPrimitiveArrayCritical(v756, 0);
        v758.m256i_i32[2] = *(v178 + v758.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v756, v178, 2);
        v758.m256i_i64[2] = 4;
        v758.m256i_i64[0] = ((long)v758.m256i_u8[8]) << 32;
        v758.m256i_i64[1] = v756;
        if (v758.m256i_i32[4] >= v756.length) {
            // goto LABEL_615;
        }
        if (v758.m256i_i32[4] < 0) {
            // goto LABEL_615;
        }
        v180 = GetPrimitiveArrayCritical(v756, 0);
        v758.m256i_i32[2] = *(v180 + v758.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v756, v180, 2);
        v758.m256i_i64[2] = 5;
        v758.m256i_i64[0] = (int)(v758.m256i_i32[2] << 24);
        v758.m256i_i64[1] = v756;
        if (v758.m256i_i32[4] >= v756.length) {
            // goto LABEL_615;
        }
        if (v758.m256i_i32[4] < 0) {
            // goto LABEL_615;
        }
        v182 = GetPrimitiveArrayCritical(v756, 0);
        v758.m256i_i32[2] = *(v182 + v758.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v756, v182, 2);
        v758.m256i_i64[2] = 6;
        v758.m256i_i64[0] = v758.m256i_u8[8] << 16;
        v758.m256i_i64[1] = v756;
        if (v758.m256i_i32[4] >= v756.length) {
            // goto LABEL_615;
        }
        if (v758.m256i_i32[4] < 0) {
            // goto LABEL_615;
        }
        v184 = GetPrimitiveArrayCritical(v756, 0);
        v758.m256i_i32[2] = *(v184 + v758.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v756, v184, 2);
        v758.m256i_i64[2] = 7;
        v758.m256i_i64[0] = (int)(v758.m256i_i16[4] << 8);
        v758.m256i_i64[1] = v756;
        if ((v758.m256i_i32[4] >= v756.length) || (v758.m256i_i32[4] < 0)) {
            // goto LABEL_615;
        }
        v186 = GetPrimitiveArrayCritical(v756, 0);
        v758.m256i_i32[2] = *(v186 + v758.m256i_i32[4]);
        ReleasePrimitiveArrayCritical(v756, v186, 2);
        v758.m256i_i64[0] = v758.m256i_u8[8];
        v758.m256i_i64[1] = 0xFFFFFFFF;
        *(v758.m256i_u64[1]) = *v758.m256i_i8;
        v758.m256i_i64[0] = v758.m256i_i64[2];
        v758.m256i_i32[2] = 8;
        v188 = new byte[8];
        v758.m256i_i64[1] = v188;
        if (v188 == 0) {
            // goto LABEL_4;
        }
        v733 = 0 + 1;
        while (1) {
            v758.m256i_i64[2] = v188;
            v758.m256i_i32[6] = 0;
            v760 = 56;
            v759 = (int)(SHIBYTE(v758.m256i_u64[1]));
            v753 = v754;
            v750 = v755;
            if (v758.m256i_i32[6] >= v188.length) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v188, v758.m256i_u32[6], 1, v759);
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v758.m256i_i32[6] = 1;
            v760 = 48;
            v759 = (int)(SBYTE6(v758.m256i_u64[1]));
            v201 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v201) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v758.m256i_i64[1], v758.m256i_u32[6], 1, v759);
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v758.m256i_i32[6] = 2;
            v760 = 40;
            v759 = (int)(SBYTE5(v758.m256i_u64[1]));
            v203 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v203) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v758.m256i_i64[1], v758.m256i_u32[6], 1, v759);
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v758.m256i_i32[6] = 3;
            v760 = 32;
            v205 = (int)(v758.m256i_u64[1] >>> 32);
            v205 = SBYTE4(v758.m256i_u64[1]);
            v206 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v206) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v758.m256i_i64[1], v758.m256i_u32[6], 1, v205);
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v758.m256i_i32[6] = 4;
            v760 = 24;
            v208 = v758.m256i_u64[1] >> 24;
            v208 = SBYTE3(v758.m256i_u64[1]);
            v209 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v209) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v758.m256i_i64[1], v758.m256i_u32[6], 1, v208);
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v758.m256i_i32[6] = 5;
            v760 = 16;
            v211 = v758.m256i_u64[1] >> 16;
            v211 = SBYTE2(v758.m256i_u64[1]);
            v212 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v212) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v758.m256i_i64[1], v758.m256i_u32[6], 1, v211);
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v758.m256i_i32[6] = 6;
            v760 = 8;
            v214 = v758.m256i_u64[1] >> 8;
            v214 = SBYTE1(v758.m256i_u64[1]);
            v215 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v215) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v758.m256i_i64[1], v758.m256i_u32[6], 1, v214);
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v758.m256i_i32[6] = 7;
            v759 = (int)(((int)(v758.m256i_u64[1] >>> 32)) >>> 32);
            v759 = (byte)v758.m256i_u64[1];
            v217 = v758.m256i_i64[1].length;
            if ((v758.m256i_i32[6] >= v217) || (v758.m256i_i32[6] < 0)) {
                // goto LABEL_615;
            }
            NativeSupport.setByteArrayRegion(v758.m256i_i64[1], v758.m256i_u32[6], 1, v759);
            v758.m256i_i64[1] = v756;
            v758.m256i_i64[2] = v758.m256i_i64[1];
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v758.m256i_i64[1] == 0) {
                // goto LABEL_612;
            }
            v758.m256i_i64[1] = v758.m256i_i64[1].doFinal(v758.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v758.m256i_i32[4] = 0;
            if (v758.m256i_i64[1] == 0) {
                // goto LABEL_612;
            }
            v221 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[4] >= v221) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[4] < 0) {
                // goto LABEL_615;
            }
            v222 = GetPrimitiveArrayCritical(v758.m256i_i64[1], 0);
            v758.m256i_i32[2] = *(v222 + v758.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v758.m256i_i64[1], v222, 2);
            v758.m256i_i64[1] = ((long)v758.m256i_u32[2]) << 56;
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v758.m256i_i32[6] = 1;
            v223 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v223) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            v224 = GetPrimitiveArrayCritical(v758.m256i_i64[1], 0);
            v758.m256i_i32[4] = *(v224 + v758.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v758.m256i_i64[1], v224, 2);
            v758.m256i_i64[3] = 2;
            v758.m256i_i64[1] = ((long)v758.m256i_u8[16]) << 48;
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v225 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v225) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            v226 = GetPrimitiveArrayCritical(v758.m256i_i64[1], 0);
            v758.m256i_i32[4] = *(v226 + v758.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v758.m256i_i64[1], v226, 2);
            v758.m256i_i64[3] = 3;
            v758.m256i_i64[1] = ((long)v758.m256i_u8[16]) << 40;
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v227 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v227) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            v228 = GetPrimitiveArrayCritical(v758.m256i_i64[1], 0);
            v758.m256i_i32[4] = *(v228 + v758.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v758.m256i_i64[1], v228, 2);
            v758.m256i_i64[3] = 4;
            v758.m256i_i64[1] = ((long)v758.m256i_u8[16]) << 32;
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v229 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v229) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            v230 = GetPrimitiveArrayCritical(v758.m256i_i64[1], 0);
            v758.m256i_i32[4] = *(v230 + v758.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v758.m256i_i64[1], v230, 2);
            v758.m256i_i64[3] = 5;
            v758.m256i_i64[1] = (int)(v758.m256i_i32[4] << 24);
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v231 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v231) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            v232 = GetPrimitiveArrayCritical(v758.m256i_i64[1], 0);
            v758.m256i_i32[4] = *(v232 + v758.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v758.m256i_i64[1], v232, 2);
            v758.m256i_i64[3] = 6;
            v758.m256i_i64[1] = v758.m256i_u8[16] << 16;
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v233 = v758.m256i_i64[1].length;
            if (v758.m256i_i32[6] >= v233) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[6] < 0) {
                // goto LABEL_615;
            }
            v234 = GetPrimitiveArrayCritical(v758.m256i_i64[1], 0);
            v758.m256i_i32[4] = *(v234 + v758.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v758.m256i_i64[1], v234, 2);
            v758.m256i_i64[3] = 7;
            v758.m256i_i64[1] = (int)(v758.m256i_i16[8] << 8);
            v758.m256i_i64[2] = v758.m256i_i64[1];
            v235 = v758.m256i_i64[1].length;
            if ((v758.m256i_i32[6] >= v235) || (v758.m256i_i32[6] < 0)) {
                // goto LABEL_615;
            }
            v236 = GetPrimitiveArrayCritical(v758.m256i_i64[1], 0);
            v758.m256i_i32[4] = *(v236 + v758.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v758.m256i_i64[1], v236, 2);
            v758.m256i_i64[3] = 255;
            v758.m256i_i64[1] = v758.m256i_u8[16];
            *(v758.m256i_u64[1]) = *v758.m256i_i8;
            v758.m256i_i64[0] = v758.m256i_i64[2];
            if (v754 >= 0xFF) {
            } else {
                v237 = v754 + 1;
            }
            v734 = v237;
            if (v758.m256i_i32[2] == 0) {
                break;
            }
            if (v147 == 0) {
                // goto LABEL_309;
            }
            if ((((int)v757) >= v147.length) || (((int)v757) < 0)) {
                // label LABEL_309:
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_310;
            }
            SetLongArrayRegion(v147, (int)v757, 1, v758.m256i_i64[0]);
            v756 = v753;
            v757 = v750;
            if (((int)v753) < ((int)v750)) {
                if (((int)v734) == 255) {
                } else {
                    v285 = v734 + 1;
                }
                v751 = v285;
                v757 = v753;
                v288 = v753 + 8;
                v758.m256i_i32[0] = v753 + 8;
                // goto LABEL_181;
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(88154, v730))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v254 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v730 = v254.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v256 = NewGlobalRef(v730);
                v239 = sub_46EF4360ED20(env, 88154, v256);
            }
            v756 = sub_46EF4360F510(env, v239);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // label LABEL_271:
            v751 = v734;
            v755 = v756;
            v757 = 0;
            v257 = 0 + 8;
            v758.m256i_i32[0] = 0 + 8;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v239 == 0) {
                // goto LABEL_612;
            }
            v756 = v239.substring(v757);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(88156, v731))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v260 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v731 = v260.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v262 = NewGlobalRef(v731);
                v259 = sub_46EF4360ED20(env, 88156, v262);
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v756 == 0) {
                // goto LABEL_612;
            }
            v756 = v756.getBytes(v259);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v757 = v733;
            v758.m256i_i64[0] = v756;
            v758.m256i_i32[2] = 0;
            if (v756 == 0) {
                // goto LABEL_612;
            }
            if (v758.m256i_i32[2] >= v756.length) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[2] < 0) {
                // goto LABEL_615;
            }
            v265 = GetPrimitiveArrayCritical(v756, 0);
            v758.m256i_i32[0] = *(v265 + v758.m256i_i32[2]);
            ReleasePrimitiveArrayCritical(v756, v265, 2);
            v758.m256i_i64[0] = ((long)v758.m256i_u32[0]) << 56;
            v758.m256i_i64[1] = v756;
            v758.m256i_i32[4] = 1;
            if (v758.m256i_i32[4] >= v756.length) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[4] < 0) {
                // goto LABEL_615;
            }
            v267 = GetPrimitiveArrayCritical(v756, 0);
            v758.m256i_i32[2] = *(v267 + v758.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v756, v267, 2);
            v758.m256i_i64[2] = 2;
            v758.m256i_i64[0] = ((long)v758.m256i_u8[8]) << 48;
            v758.m256i_i64[1] = v756;
            if (v758.m256i_i32[4] >= v756.length) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[4] < 0) {
                // goto LABEL_615;
            }
            v269 = GetPrimitiveArrayCritical(v756, 0);
            v758.m256i_i32[2] = *(v269 + v758.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v756, v269, 2);
            v758.m256i_i64[2] = 3;
            v758.m256i_i64[0] = ((long)v758.m256i_u8[8]) << 40;
            v758.m256i_i64[1] = v756;
            if (v758.m256i_i32[4] >= v756.length) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[4] < 0) {
                // goto LABEL_615;
            }
            v271 = GetPrimitiveArrayCritical(v756, 0);
            v758.m256i_i32[2] = *(v271 + v758.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v756, v271, 2);
            v758.m256i_i64[2] = 4;
            v758.m256i_i64[0] = ((long)v758.m256i_u8[8]) << 32;
            v758.m256i_i64[1] = v756;
            if (v758.m256i_i32[4] >= v756.length) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[4] < 0) {
                // goto LABEL_615;
            }
            v273 = GetPrimitiveArrayCritical(v756, 0);
            v758.m256i_i32[2] = *(v273 + v758.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v756, v273, 2);
            v758.m256i_i64[2] = 5;
            v758.m256i_i64[0] = (int)(v758.m256i_i32[2] << 24);
            v758.m256i_i64[1] = v756;
            if (v758.m256i_i32[4] >= v756.length) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[4] < 0) {
                // goto LABEL_615;
            }
            v275 = GetPrimitiveArrayCritical(v756, 0);
            v758.m256i_i32[2] = *(v275 + v758.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v756, v275, 2);
            v758.m256i_i64[2] = 6;
            v758.m256i_i64[0] = v758.m256i_u8[8] << 16;
            v758.m256i_i64[1] = v756;
            if (v758.m256i_i32[4] >= v756.length) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[4] < 0) {
                // goto LABEL_615;
            }
            v277 = GetPrimitiveArrayCritical(v756, 0);
            v758.m256i_i32[2] = *(v277 + v758.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v756, v277, 2);
            v758.m256i_i64[2] = 7;
            v758.m256i_i64[0] = (int)(v758.m256i_i16[4] << 8);
            v758.m256i_i64[1] = v756;
            if ((v758.m256i_i32[4] >= v756.length) || (v758.m256i_i32[4] < 0)) {
                // goto LABEL_615;
            }
            v279 = GetPrimitiveArrayCritical(v756, 0);
            v758.m256i_i32[2] = *(v279 + v758.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v756, v279, 2);
            *v758.m256i_i8 = v758.m256i_u8[8] | ((int)v758.m256i_u64[0]);
            *(v758.m256i_u64[1]) = *v758.m256i_i8;
            v758.m256i_i64[0] = v758.m256i_i64[2];
            v758.m256i_i32[2] = 8;
            v188 = new byte[8];
            v758.m256i_i64[1] = v188;
            ++v733;
            if (v188 == 0) {
                // goto LABEL_4;
            }
        }
        if (v147 == 0) {
            // goto LABEL_612;
        }
        if ((((int)v757) >= v147.length) || (((int)v757) < 0)) {
            // goto LABEL_615;
        }
        SetLongArrayRegion(v147, (int)v757, 1, v758.m256i_i64[0]);
        v756 = v62;
        v757 = v751;
        if (((int)v62) < ((int)v751)) {
            if (((int)v757) == 255) {
            } else {
                v253 = v757 + 1;
            }
            // goto LABEL_271;
        }
        if (CNO.class == 0) {
            // goto LABEL_4;
        }
        v294 = new CNO();
        if (v294 == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[0] = v755;
        v758.m256i_i32[2] = 2;
        if (v755 == 0) {
            // goto LABEL_612;
        }
        if ((v758.m256i_i32[2] >= v755.length) || (v758.m256i_i32[2] < 0)) {
            // goto LABEL_615;
        }
        v758.m256i_i64[0] = v755[0];
        v758.m256i_i32[2] = 0;
        v758.m256i_i64[2] = v147;
        v758.m256i_i32[6] = 7;
        if (v147 == 0) {
            // goto LABEL_612;
        }
        if ((v758.m256i_i32[6] >= v147.length) || (v758.m256i_i32[6] < 0)) {
            // goto LABEL_615;
        }
        v297 = GetPrimitiveArrayCritical(v147, 0);
        v758.m256i_i64[2] = *(v297 + (8 * v758.m256i_i32[6]));
        ReleasePrimitiveArrayCritical(v147, v297, 2);
        if (v758.m256i_i32[4] < 0) {
            sub_46EF43746ED0(stack, v758.m256i_u32[4]);
            if (v619[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        v298 = new int[0];
        v758.m256i_i64[2] = v298;
        if (v298 == 0) {
            // goto LABEL_4;
        }
        v758.m256i_i64[3] = v298;
        v759 = 0;
        if (16 >= v147.length) {
            // goto LABEL_615;
        }
        if (16 < 0) {
            // goto LABEL_615;
        }
        v300 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v300 + (8 * 16));
        ReleasePrimitiveArrayCritical(v147, v300, 2);
        v302 = v758.m256i_i64[3].length;
        if (((int)v759) >= v302) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v759 = 1;
        if (14 >= v147.length) {
            // goto LABEL_615;
        }
        if (14 < 0) {
            // goto LABEL_615;
        }
        v304 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v304 + (8 * 14));
        ReleasePrimitiveArrayCritical(v147, v304, 2);
        v306 = v758.m256i_i64[3].length;
        if (((int)v759) >= v306) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v759 = 2;
        if (11 >= v147.length) {
            // goto LABEL_615;
        }
        if (11 < 0) {
            // goto LABEL_615;
        }
        v308 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v308 + (8 * 11));
        ReleasePrimitiveArrayCritical(v147, v308, 2);
        v310 = v758.m256i_i64[3].length;
        if (((int)v759) >= v310) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v759 = 3;
        if (2 >= v147.length) {
            // goto LABEL_615;
        }
        if (2 < 0) {
            // goto LABEL_615;
        }
        v312 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v312 + (8 * 2));
        ReleasePrimitiveArrayCritical(v147, v312, 2);
        v314 = v758.m256i_i64[3].length;
        if (((int)v759) >= v314) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v759 = 4;
        if (9 >= v147.length) {
            // goto LABEL_615;
        }
        if (9 < 0) {
            // goto LABEL_615;
        }
        v316 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v316 + (8 * 9));
        ReleasePrimitiveArrayCritical(v147, v316, 2);
        v318 = v758.m256i_i64[3].length;
        if (((int)v759) >= v318) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v759 = 5;
        if (6 >= v147.length) {
            // goto LABEL_615;
        }
        if (6 < 0) {
            // goto LABEL_615;
        }
        v320 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v320 + (8 * 6));
        ReleasePrimitiveArrayCritical(v147, v320, 2);
        v322 = v758.m256i_i64[3].length;
        if (((int)v759) >= v322) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v760 = 8;
        if (((int)v760) >= v147.length) {
            // goto LABEL_615;
        }
        if (((int)v760) < 0) {
            // goto LABEL_615;
        }
        v324 = GetPrimitiveArrayCritical(v147, 0);
        v759 = *(v324 + (8 * ((int)v760)));
        ReleasePrimitiveArrayCritical(v147, v324, 2);
        if (14 >= v147.length) {
            // goto LABEL_615;
        }
        if (14 < 0) {
            // goto LABEL_615;
        }
        v326 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v326 + (8 * 14));
        ReleasePrimitiveArrayCritical(v147, v326, 2);
        v328 = v758.m256i_i64[3].length;
        if (((int)v759) >= v328) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v760 = 18;
        if (((int)v760) >= v147.length) {
            // goto LABEL_615;
        }
        if (((int)v760) < 0) {
            // goto LABEL_615;
        }
        v330 = GetPrimitiveArrayCritical(v147, 0);
        v759 = *(v330 + (8 * ((int)v760)));
        ReleasePrimitiveArrayCritical(v147, v330, 2);
        if (3 >= v147.length) {
            // goto LABEL_615;
        }
        if (3 < 0) {
            // goto LABEL_615;
        }
        v332 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v332 + (8 * 3));
        ReleasePrimitiveArrayCritical(v147, v332, 2);
        v334 = v758.m256i_i64[3].length;
        if (((int)v759) >= v334) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v760 = 5;
        if (((int)v760) >= v147.length) {
            // goto LABEL_615;
        }
        if (((int)v760) < 0) {
            // goto LABEL_615;
        }
        v336 = GetPrimitiveArrayCritical(v147, 0);
        v759 = *(v336 + (8 * ((int)v760)));
        ReleasePrimitiveArrayCritical(v147, v336, 2);
        if (2 >= v147.length) {
            // goto LABEL_615;
        }
        if (2 < 0) {
            // goto LABEL_615;
        }
        v338 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v338 + (8 * 2));
        ReleasePrimitiveArrayCritical(v147, v338, 2);
        v340 = v758.m256i_i64[3].length;
        if (((int)v759) >= v340) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v760 = 20;
        if (((int)v760) >= v147.length) {
            // goto LABEL_615;
        }
        if (((int)v760) < 0) {
            // goto LABEL_615;
        }
        v342 = GetPrimitiveArrayCritical(v147, 0);
        v759 = *(v342 + (8 * ((int)v760)));
        ReleasePrimitiveArrayCritical(v147, v342, 2);
        if (0 >= v147.length) {
            // goto LABEL_615;
        }
        if (0 < 0) {
            // goto LABEL_615;
        }
        v344 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v344 + (8 * 0));
        ReleasePrimitiveArrayCritical(v147, v344, 2);
        v346 = v758.m256i_i64[3].length;
        if (((int)v759) >= v346) {
            // goto LABEL_615;
        }
        if ((v759 & 0x80000000) != 0) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = v758.m256i_i64[2];
        v760 = 19;
        if (((int)v760) >= v147.length) {
            // goto LABEL_615;
        }
        if (((int)v760) < 0) {
            // goto LABEL_615;
        }
        v348 = GetPrimitiveArrayCritical(v147, 0);
        v759 = *(v348 + (8 * ((int)v760)));
        ReleasePrimitiveArrayCritical(v147, v348, 2);
        if (10 >= v147.length) {
            // goto LABEL_615;
        }
        if (10 < 0) {
            // goto LABEL_615;
        }
        v350 = GetPrimitiveArrayCritical(v147, 0);
        v760 = *(v350 + (8 * 10));
        ReleasePrimitiveArrayCritical(v147, v350, 2);
        v352 = v758.m256i_i64[3].length;
        if ((((int)v759) >= v352) || ((v759 & 0x80000000) != 0)) {
            // goto LABEL_615;
        }
        NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
        v758.m256i_i64[3] = 0xD4B1CDF0B0F156F9;
        if (((int)(NativeSupport.raw(88161, v749))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v354 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v356 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v356[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v356[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v356[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v362 = MethodType.methodType();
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
            v753 = v354.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v368 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v368[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v368[1] = Long.TYPE;
            v368[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v377 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v379 = new Object[3];
            v379[0] = v354;
            v379[1] = "\u00a4";
            v379[2] = v377;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v749 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v749 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v385 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(env, 88161, v385);
        }
        v387 = new Object[3];
        v387[0] = v758.m256i_i64[2];
        v392 = Long.valueOf();
        v387[1] = v392;
        v393 = Long.valueOf();
        v387[2] = v393;
        v397 = InternalUtil.invokeSpread();
        v758.m256i_i64[2] = v397;
        if (v294 == 0) {
            // goto LABEL_612;
        }
        super.<init>(v758);
        CNO.J = v294;
        v403 = new CNO();
        if (v403 != 0) {
            v758.m256i_i64[0] = v755;
            v758.m256i_i32[2] = 0;
            v404 = jni_558(env);
            if (v758.m256i_i32[2] >= v404) {
                // goto LABEL_615;
            }
            if (v758.m256i_i32[2] < 0) {
                // goto LABEL_615;
            }
            v758.m256i_i64[0] = v755[0];
            v758.m256i_i32[2] = 1;
            v758.m256i_i64[2] = v147;
            v758.m256i_i32[6] = 12;
            if ((v758.m256i_i32[6] >= v147.length) || (v758.m256i_i32[6] < 0)) {
                // goto LABEL_615;
            }
            v406 = GetPrimitiveArrayCritical(v147, 0);
            v758.m256i_i64[2] = *(v406 + (8 * v758.m256i_i32[6]));
            ReleasePrimitiveArrayCritical(v147, v406, 2);
            if (v758.m256i_i32[4] < 0) {
                sub_46EF43746ED0(stack, v758.m256i_u32[4]);
                if (v620[3] >= 0x10) {
                }
                NativeSupport.raw(stack);
                // goto LABEL_4;
            }
            v407 = new int[0];
            v758.m256i_i64[2] = v407;
            if (v407 == 0) {
                // goto LABEL_4;
            }
            v758.m256i_i64[3] = v407;
            v759 = 0;
            if (4 >= v147.length) {
                // goto LABEL_615;
            }
            if (4 < 0) {
                // goto LABEL_615;
            }
            v409 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v409 + (8 * 4));
            ReleasePrimitiveArrayCritical(v147, v409, 2);
            v411 = v758.m256i_i64[3].length;
            if (((int)v759) >= v411) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v759 = 1;
            if (14 >= v147.length) {
                // goto LABEL_615;
            }
            if (14 < 0) {
                // goto LABEL_615;
            }
            v413 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v413 + (8 * 14));
            ReleasePrimitiveArrayCritical(v147, v413, 2);
            v415 = v758.m256i_i64[3].length;
            if (((int)v759) >= v415) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v759 = 2;
            if (15 >= v147.length) {
                // goto LABEL_615;
            }
            if (15 < 0) {
                // goto LABEL_615;
            }
            v417 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v417 + (8 * 15));
            ReleasePrimitiveArrayCritical(v147, v417, 2);
            v419 = v758.m256i_i64[3].length;
            if (((int)v759) >= v419) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v759 = 3;
            if (10 >= v147.length) {
                // goto LABEL_615;
            }
            if (10 < 0) {
                // goto LABEL_615;
            }
            v421 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v421 + (8 * 10));
            ReleasePrimitiveArrayCritical(v147, v421, 2);
            v423 = v758.m256i_i64[3].length;
            if (((int)v759) >= v423) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v759 = 4;
            if (14 >= v147.length) {
                // goto LABEL_615;
            }
            if (14 < 0) {
                // goto LABEL_615;
            }
            v425 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v425 + (8 * 14));
            ReleasePrimitiveArrayCritical(v147, v425, 2);
            v427 = v758.m256i_i64[3].length;
            if (((int)v759) >= v427) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v759 = 5;
            if (11 >= v147.length) {
                // goto LABEL_615;
            }
            if (11 < 0) {
                // goto LABEL_615;
            }
            v429 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v429 + (8 * 11));
            ReleasePrimitiveArrayCritical(v147, v429, 2);
            v431 = v758.m256i_i64[3].length;
            if (((int)v759) >= v431) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v760 = 8;
            if (((int)v760) >= v147.length) {
                // goto LABEL_615;
            }
            if (((int)v760) < 0) {
                // goto LABEL_615;
            }
            v433 = GetPrimitiveArrayCritical(v147, 0);
            v759 = *(v433 + (8 * ((int)v760)));
            ReleasePrimitiveArrayCritical(v147, v433, 2);
            if (2 >= v147.length) {
                // goto LABEL_615;
            }
            if (2 < 0) {
                // goto LABEL_615;
            }
            v435 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v435 + (8 * 2));
            ReleasePrimitiveArrayCritical(v147, v435, 2);
            v437 = v758.m256i_i64[3].length;
            if (((int)v759) >= v437) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v760 = 18;
            if (((int)v760) >= v147.length) {
                // goto LABEL_615;
            }
            if (((int)v760) < 0) {
                // goto LABEL_615;
            }
            v439 = GetPrimitiveArrayCritical(v147, 0);
            v759 = *(v439 + (8 * ((int)v760)));
            ReleasePrimitiveArrayCritical(v147, v439, 2);
            if (9 >= v147.length) {
                // goto LABEL_615;
            }
            if (9 < 0) {
                // goto LABEL_615;
            }
            v441 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v441 + (8 * 9));
            ReleasePrimitiveArrayCritical(v147, v441, 2);
            v443 = v758.m256i_i64[3].length;
            if (((int)v759) >= v443) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v760 = 5;
            if (((int)v760) >= v147.length) {
                // goto LABEL_615;
            }
            if (((int)v760) < 0) {
                // goto LABEL_615;
            }
            v445 = GetPrimitiveArrayCritical(v147, 0);
            v759 = *(v445 + (8 * ((int)v760)));
            ReleasePrimitiveArrayCritical(v147, v445, 2);
            if (6 >= v147.length) {
                // goto LABEL_615;
            }
            if (6 < 0) {
                // goto LABEL_615;
            }
            v447 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v447 + (8 * 6));
            ReleasePrimitiveArrayCritical(v147, v447, 2);
            v449 = v758.m256i_i64[3].length;
            if (((int)v759) >= v449) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v760 = 20;
            if (((int)v760) >= v147.length) {
                // goto LABEL_615;
            }
            if (((int)v760) < 0) {
                // goto LABEL_615;
            }
            v451 = GetPrimitiveArrayCritical(v147, 0);
            v759 = *(v451 + (8 * ((int)v760)));
            ReleasePrimitiveArrayCritical(v147, v451, 2);
            if (14 >= v147.length) {
                // goto LABEL_615;
            }
            if (14 < 0) {
                // goto LABEL_615;
            }
            v453 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v453 + (8 * 14));
            ReleasePrimitiveArrayCritical(v147, v453, 2);
            v455 = v758.m256i_i64[3].length;
            if (((int)v759) >= v455) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v760 = 19;
            if (((int)v760) >= v147.length) {
                // goto LABEL_615;
            }
            if (((int)v760) < 0) {
                // goto LABEL_615;
            }
            v457 = GetPrimitiveArrayCritical(v147, 0);
            v759 = *(v457 + (8 * ((int)v760)));
            ReleasePrimitiveArrayCritical(v147, v457, 2);
            if (3 >= v147.length) {
                // goto LABEL_615;
            }
            if (3 < 0) {
                // goto LABEL_615;
            }
            v459 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v459 + (8 * 3));
            ReleasePrimitiveArrayCritical(v147, v459, 2);
            v461 = v758.m256i_i64[3].length;
            if (((int)v759) >= v461) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v760 = 7;
            if (((int)v760) >= v147.length) {
                // goto LABEL_615;
            }
            if (((int)v760) < 0) {
                // goto LABEL_615;
            }
            v463 = GetPrimitiveArrayCritical(v147, 0);
            v759 = *(v463 + (8 * ((int)v760)));
            ReleasePrimitiveArrayCritical(v147, v463, 2);
            if (2 >= v147.length) {
                // goto LABEL_615;
            }
            if (2 < 0) {
                // goto LABEL_615;
            }
            v465 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v465 + (8 * 2));
            ReleasePrimitiveArrayCritical(v147, v465, 2);
            v467 = v758.m256i_i64[3].length;
            if (((int)v759) >= v467) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v760 = 13;
            if (((int)v760) >= v147.length) {
                // goto LABEL_615;
            }
            if (((int)v760) < 0) {
                // goto LABEL_615;
            }
            v469 = GetPrimitiveArrayCritical(v147, 0);
            v759 = *(v469 + (8 * ((int)v760)));
            ReleasePrimitiveArrayCritical(v147, v469, 2);
            if (0 >= v147.length) {
                // goto LABEL_615;
            }
            if (0 < 0) {
                // goto LABEL_615;
            }
            v471 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v471 + (8 * 0));
            ReleasePrimitiveArrayCritical(v147, v471, 2);
            v473 = v758.m256i_i64[3].length;
            if (((int)v759) >= v473) {
                // goto LABEL_615;
            }
            if ((v759 & 0x80000000) != 0) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = v758.m256i_i64[2];
            v760 = 1;
            if (((int)v760) >= v147.length) {
                // goto LABEL_615;
            }
            if (((int)v760) < 0) {
                // goto LABEL_615;
            }
            v475 = GetPrimitiveArrayCritical(v147, 0);
            v759 = *(v475 + (8 * ((int)v760)));
            ReleasePrimitiveArrayCritical(v147, v475, 2);
            if (10 >= v147.length) {
                // goto LABEL_615;
            }
            if (10 < 0) {
                // goto LABEL_615;
            }
            v477 = GetPrimitiveArrayCritical(v147, 0);
            v760 = *(v477 + (8 * 10));
            ReleasePrimitiveArrayCritical(v147, v477, 2);
            v479 = v758.m256i_i64[3].length;
            if ((((int)v759) >= v479) || ((v759 & 0x80000000) != 0)) {
                // goto LABEL_615;
            }
            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
            v758.m256i_i64[3] = 0xD4B1CDF0B0F156F9;
            if (((int)(NativeSupport.raw(88162, v749))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v481 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v483 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v483[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v483[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v483[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v489 = MethodType.methodType();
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
                v753 = v481.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v495 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v495[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v495[1] = Long.TYPE;
                v495[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v504 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v506 = new Object[3];
                v506[0] = v481;
                v506[1] = "\u00a4";
                v506[2] = v504;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v749 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v749 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v512 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(env, 88162, v512);
            }
            v514 = new Object[3];
            v514[0] = v758.m256i_i64[2];
            v519 = Long.valueOf();
            v514[1] = v519;
            v520 = Long.valueOf();
            v514[2] = v520;
            v524 = InternalUtil.invokeSpread();
            v758.m256i_i64[2] = v524;
            if (v403 == 0) {
                // goto LABEL_612;
            }
            super.<init>(v758);
            CNO.t = v403;
            v530 = new CNO();
            if (v530 != 0) {
                v758.m256i_i64[0] = v755;
                v758.m256i_i32[2] = 1;
                v531 = jni_558(env);
                if ((v758.m256i_i32[2] < v531) && (v758.m256i_i32[2] >= 0)) {
                    v758.m256i_i64[0] = v755[0];
                    v758.m256i_i32[2] = 2;
                    v758.m256i_i32[4] = 4;
                    v532 = new int[4];
                    v758.m256i_i64[2] = v532;
                    if (v532 == 0) {
                        // goto LABEL_4;
                    }
                    v758.m256i_i64[3] = v532;
                    v759 = 0;
                    if ((17 < v147.length) && (17 >= 0)) {
                        v534 = GetPrimitiveArrayCritical(v147, 0);
                        v760 = *(v534 + (8 * 17));
                        ReleasePrimitiveArrayCritical(v147, v534, 2);
                        v536 = v758.m256i_i64[3].length;
                        if ((((int)v759) < v536) && ((v759 & 0x80000000) == 0)) {
                            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
                            v758.m256i_i64[3] = v758.m256i_i64[2];
                            v759 = 1;
                            if ((14 < v147.length) && (14 >= 0)) {
                                v538 = GetPrimitiveArrayCritical(v147, 0);
                                v760 = *(v538 + (8 * 14));
                                ReleasePrimitiveArrayCritical(v147, v538, 2);
                                v540 = v758.m256i_i64[3].length;
                                if ((((int)v759) < v540) && ((v759 & 0x80000000) == 0)) {
                                    NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
                                    v758.m256i_i64[3] = v758.m256i_i64[2];
                                    v759 = 2;
                                    if ((14 < v147.length) && (14 >= 0)) {
                                        v542 = GetPrimitiveArrayCritical(v147, 0);
                                        v760 = *(v542 + (8 * 14));
                                        ReleasePrimitiveArrayCritical(v147, v542, 2);
                                        v544 = v758.m256i_i64[3].length;
                                        if ((((int)v759) < v544) && ((v759 & 0x80000000) == 0)) {
                                            NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
                                            v758.m256i_i64[3] = v758.m256i_i64[2];
                                            v759 = 3;
                                            if ((2 < v147.length) && (2 >= 0)) {
                                                v546 = GetPrimitiveArrayCritical(v147, 0);
                                                v760 = *(v546 + (8 * 2));
                                                ReleasePrimitiveArrayCritical(v147, v546, 2);
                                                v548 = v758.m256i_i64[3].length;
                                                if ((((int)v759) < v548) && ((v759 & 0x80000000) == 0)) {
                                                    NativeSupport.setIntArrayRegion(v758.m256i_i64[3], (int)v759, 1, v760);
                                                    v758.m256i_i64[3] = 0xD4B1CDF0B0F156F9;
                                                    if (((int)(NativeSupport.raw(88163, v749))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v550 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v552 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v552[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v552[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v552[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v558 = MethodType.methodType();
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
                                                        v550.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v563 = new Class[3];
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v563[0] = Object.class;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v563[1] = Long.TYPE;
                                                        v563[2] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v572 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v574 = new Object[3];
                                                        v574[0] = v550;
                                                        v574[1] = "\u00a4";
                                                        v574[2] = v572;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v749 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v749 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v580 = NewGlobalRef(v749);
                                                        v749 = sub_46EF4360ED20(env, 88163, v580);
                                                    }
                                                    v582 = new Object[3];
                                                    v582[0] = v758.m256i_i64[2];
                                                    v587 = Long.valueOf();
                                                    v582[1] = v587;
                                                    v588 = Long.valueOf();
                                                    v582[2] = v588;
                                                    v592 = InternalUtil.invokeSpread();
                                                    v758.m256i_i64[2] = v592;
                                                    if (v530 == 0) {
                                                        // goto LABEL_612;
                                                    }
                                                    super.<init>(v758);
                                                    CNO.E = v530;
                                                    v756 = 0;
                                                    v756 = new Object[(int)v756];
                                                    if (v756 != 0) {
                                                        v756 = CNO.t(v756);
                                                        CNO.g = v756;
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
                }
                // label LABEL_615:
                // label LABEL_613:
                // label LABEL_310:
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
