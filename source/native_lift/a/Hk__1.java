package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Hk
public class Hk {

    static int[] w; // [I
    static int[] M; // [I
    private static Object[] a; // [Ljava/lang/Object;
    private static String[] b; // [Ljava/lang/String;

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a411400  ((JJ)I)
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
        if (Hk.class == 0) {
            // goto LABEL_138;
        }
        if (Hk.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Hk.b == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Hk.b.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Hk.b[0] != 0) {
            // goto LABEL_7;
        }
        if (Hk.class == 0) {
            // goto LABEL_138;
        }
        if (Hk.a == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Hk.a == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Hk.a.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Hk.a[0] != 0) && ((Hk.a[0] instanceof String) != 0)) {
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
                    v62 = ((-34) + ((v5 >> 35) & 0x7F)) + ((((-34) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Hk.a[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Hk.a[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Hk.a[0].toCharArray();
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
                        if (Hk.class == 0) {
                            break;
                        }
                        if (Hk.b == 0) {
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
                        if (Hk.b == 0) {
                            // goto LABEL_135;
                        }
                        Hk.b[(int)v6] = v50;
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

    // native EA: 0x46ef3a412450  (()V)
    // lift confidence: low
    private static void a() {
            long v17;
            long v19;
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
            long v42;
            long v44;
            long v45;
            long v47;
            long v48;
            long v50;
            long v51;
            long v53;
            long v55;
            long v56;
            long v57;
            long v58;
            long v59;
            long v60;
            long v61;
            long v62;
            long v63;
            long v64;
            long v65;
            long v66;
            Object[] v87 = new Object[5];
            Object[] v90 = new Object[5];
            Object[] v111 = new Object[4];
            Object[] v112 = new Object[7];
            Object[] v114 = new Object[11];

        if (((int)(NativeSupport.raw(80918, v66))) != 0) {
            if (Hk.a != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v17 = NativeSupport.newString(&589911);
            v66 = v17.intern();
            v19 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 80918, v19);
            if (Hk.a != 0) {
                // label LABEL_7:
                Hk.a[0] = v66;
                if (((int)(NativeSupport.raw(80919, v65))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v21 = NativeSupport.newString(&0x2C00010034001A);
                    v65 = v21.intern();
                    v23 = NewGlobalRef(v65);
                    v65 = sub_46EF4360ED20(env, 80919, v23);
                }
                Hk.a[1] = v65;
                if (((int)(NativeSupport.raw(80920, v64))) != 0) {
                } else {
                    __rdtsc();
                    v24 = NativeSupport.newString(&0x68000C00250021);
                    v64 = v24.intern();
                    v26 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 80920, v26);
                }
                Hk.a[2] = v64;
                if (((int)(NativeSupport.raw(80921, v63))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v27 = NativeSupport.newString(&0x6005F005D0040);
                    v63 = v27.intern();
                    v29 = NewGlobalRef(v63);
                    v63 = sub_46EF4360ED20(env, 80921, v29);
                }
                Hk.a[3] = v63;
                if (((int)(NativeSupport.raw(80922, v62))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v30 = NativeSupport.newString(stack);
                    v62 = v30.intern();
                    v32 = NewGlobalRef(v62);
                    v62 = sub_46EF4360ED20(env, 80922, v32);
                }
                Hk.a[4] = v62;
                if (((int)(NativeSupport.raw(80923, v61))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(&0x3B003B0010002E);
                    v61 = v33.intern();
                    v35 = NewGlobalRef(v61);
                    v61 = sub_46EF4360ED20(env, 80923, v35);
                }
                Hk.a[5] = v61;
                if (((int)(NativeSupport.raw(80924, v60))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v36 = NativeSupport.newString(stack);
                    v60 = v36.intern();
                    v38 = NewGlobalRef(v60);
                    v60 = sub_46EF4360ED20(env, 80924, v38);
                }
                Hk.a[6] = v60;
                if (((int)(NativeSupport.raw(80925, v59))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v59 = v39.intern();
                    v41 = NewGlobalRef(v59);
                    v59 = sub_46EF4360ED20(env, 80925, v41);
                }
                Hk.a[7] = v59;
                if (((int)(NativeSupport.raw(80926, v58))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(&0xD001600480047);
                    v58 = v42.intern();
                    v44 = NewGlobalRef(v58);
                    v58 = sub_46EF4360ED20(env, 80926, v44);
                }
                Hk.a[8] = v58;
                if (((int)(NativeSupport.raw(80927, v57))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v57 = v45.intern();
                    v47 = NewGlobalRef(v57);
                    v57 = sub_46EF4360ED20(env, 80927, v47);
                }
                Hk.a[9] = v57;
                if (((int)(NativeSupport.raw(80928, v56))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x3B002000670025);
                    v56 = v48.intern();
                    v50 = NewGlobalRef(v56);
                    v56 = sub_46EF4360ED20(env, 80928, v50);
                }
                Hk.a[10] = v56;
                if (((int)(NativeSupport.raw(80929, v55))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v55 = v51.intern();
                    v53 = NewGlobalRef(v55);
                    v55 = sub_46EF4360ED20(env, 80929, v53);
                }
                Hk.a[11] = v55;
                return;
            }
        }
    }

    // native EA: 0x46ef3a4136f0  ((JJ)Ljava/lang/Class;)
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

        v53 = Hk.a(arg0);
        v54 = v53;
        if (Hk.a == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Hk.a.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Hk.a[0] == 0) || (v15 = Hk.a[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Hk.a[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Hk.class == 0) {
            // goto LABEL_41;
        }
        if (Hk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Hk.b == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Hk.class, Hk.b);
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
        if (Hk.class == 0) {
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
        if (Hk.class == 0) {
            // goto LABEL_41;
        }
        if (Hk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Hk.class, Hk.a);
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

    // native EA: 0x46ef3a413ed0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a414350  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Hk.class == 0) {
            // goto LABEL_4;
        }
        if (Hk.a == 0) {
            // goto LABEL_4;
        }
        v30 = Hk.a(arg0);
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
                if (Hk.class == 0) {
                    // goto LABEL_4;
                }
                if (Hk.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Hk.b(v30);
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

    // native EA: 0x46ef3a414730  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Hk.class == 0) {
            // goto LABEL_4;
        }
        if (Hk.a == 0) {
            // goto LABEL_4;
        }
        v150 = Hk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hk.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Hk.a == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Hk.a.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Hk.a[0] != 0) {
            v16 = Hk.a[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Hk.b == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Hk.b == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Hk.b.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Hk.b[0] != 0) {
                        v150 = Hk.b[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Hk.b[0] != 0) {
                            v150 = Hk.b[0].substring(v151);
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
                            if (Hk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Hk.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Hk.b(v150);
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
                            if (Hk.b[0] != 0) {
                                v150 = Hk.b[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Hk.b[0] != 0) {
                                    v150 = Hk.b[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Hk.b[0] != 0) {
                                        v150 = Hk.b[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Hk.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Hk.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Hk.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Hk.a == 0) {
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
                                                if (Hk.a == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Hk.a[(int)v151] = v124;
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
                                                        if (Hk.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Hk.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Hk.b(v150);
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
                                            if (Hk.b[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Hk.b[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(80930, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 80930, v94);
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
                                                if (((int)(NativeSupport.raw(80931, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 80931, v148);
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
                                            if (Hk.b[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Hk.b[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Hk.b[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Hk.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Hk.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Hk.b(&0x104C2E56E72B2);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Hk.b[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Hk.class == 0) {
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
        v108 = Hk.a[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Hk.a[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Hk.a[0].getKey();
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

    // native EA: 0x46ef3a416740  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a416ec0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Hk.class == 0) {
            // goto LABEL_4;
        }
        if (Hk.a == 0) {
            // goto LABEL_4;
        }
        v37 = Hk.a(arg0);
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
                if (Hk.class == 0) {
                    // goto LABEL_4;
                }
                if (Hk.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Hk.b(v37);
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

    // native EA: 0x46ef3a417320  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Hk.class == 0) {
            // goto LABEL_4;
        }
        if (Hk.a == 0) {
            // goto LABEL_4;
        }
        v315 = Hk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hk.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Hk.a == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Hk.a.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Hk.a[0] == 0) || (v16 = Hk.a[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Hk.a[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Hk.a[0] != 0) {
                v315 = Hk.a[0].getKey();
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
        if (Hk.class == 0) {
            // goto LABEL_4;
        }
        if (Hk.b == 0) {
            // goto LABEL_4;
        }
        v315 = Hk.b(v315);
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
                if (Hk.class == 0) {
                    // goto LABEL_4;
                }
                if (Hk.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Hk.b(v315);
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
        if (Hk.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Hk.a == 0) {
                // goto LABEL_4;
            }
            v315 = Hk.a(&AbstractMap.SimpleImmutableEntry.b[0]);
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
            if (((int)(NativeSupport.raw(80932, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 80932, v105);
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
                v315 = Hk.b(&0x104C2E56E72B2);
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
                            if (Hk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Hk.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Hk.b(v315);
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
                        if (Hk.a == 0) {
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
                        if (Hk.a == 0) {
                            // goto LABEL_289;
                        }
                        Hk.a[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(80933, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 80933, v172);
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
                        if (((int)(NativeSupport.raw(80934, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 80934, v197);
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
                        if (Hk.a[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Hk.a[0].getName();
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
                        if (Hk.a[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Hk.a[0].getName();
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
                                if (((int)(NativeSupport.raw(80935, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 80935, v223);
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
                        if (Hk.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Hk.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Hk.b(&0x104C2E56E72B2);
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
            if (Hk.class == 0) {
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

    // native EA: 0x46ef3a41a840  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 66)) > 0x33) || (, !(_bittest64(&0x8000000000201, (int)(v139 - 66))))) {
            if (((int)v139) != 202) {
                if (Hk.class == 0) {
                    // goto LABEL_19;
                }
                if (Hk.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Hk.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Hk.class, Hk.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Hk.a == 0) {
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
                v139 = NativeSupport.raw(a1, Hk.class, Hk.a);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Hk.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Hk.class, Hk.a, arg4);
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
                                    if (v139 == 245) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 195) {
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
        if (Hk.class == 0) {
            // goto LABEL_19;
        }
        if (Hk.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Hk.class, Hk.c, arg4);
        v20 = env;
        if (Hk.a == 0) {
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
        v139 = NativeSupport.raw(a1, Hk.class, Hk.a);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Hk.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Hk.class, Hk.a, arg4);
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
                            case 202:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 75:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 66:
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
        if (((int)(NativeSupport.raw(80937, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 80937, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(80940, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 80940, v111);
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
        if (((int)(NativeSupport.raw(80941, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 80941, v114);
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

    // native EA: 0x46ef3a41c680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Hk.a(arg0);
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

    // native EA: 0x46ef3a41cd30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Hk.class == 0) {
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
        if (Hk.class == 0) {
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
        if (((int)(NativeSupport.raw(80936, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 80936, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(80938, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 80938, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(80939, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 80939, v79);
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
            super.<init>(v86, Hk.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a41df10  (()V)
    // lift confidence: low
    private static void _92f87bfd7bbd4296375cb1557de0bc16() {
            long v9;
            long v20;
            long v25;
            long v26;
            long v30;
            int v31;
            long v38;
            long v39;
            long v42;
            long v46;
            long v47;
            long v50;
            long v52;
            long v59;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v86;
            long v87;
            long v93;
            long v94;
            long v98;
            long v103;
            long v105;
            long v112;
            long v114;
            long v118;
            long v124;
            long v127;
            long v129;
            long v135;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v154;
            long v156;
            long v157;
            long v164;
            long v166;
            long v170;
            long v173;
            long v174;
            long v176;
            long v178;
            long v180;
            long v186;
            long v187;
            long v195;
            long v200;
            long v201;
            long v205;
            int v206;
            long v213;
            long v215;
            long v217;
            long v218;
            long v224;
            long v226;
            long v230;
            long v235;
            long v238;
            long v240;
            long v246;
            long v248;
            long v254;
            long v255;
            long v259;
            long v265;
            long v267;
            long v274;
            long v279;
            long v285;
            long v288;
            long v290;
            long v296;
            long v300;
            long v310;
            long v312;
            long v314;
            long v315;
            long v321;
            long v323;
            long v327;
            long v332;
            long v335;
            long v337;
            long v343;
            long v345;
            long v351;
            long v352;
            long v356;
            long v360;
            long v369;
            long v371;
            long v373;
            long v374;
            long v381;
            long v383;
            long v387;
            long v392;
            long v395;
            long v397;
            long v403;
            long v405;
            long v411;
            long v412;
            long v416;
            long v420;
            long v427;
            long v428;
            long v430;
            long v432;
            long v433;
            Object[] v434 = new Object[4];
            Object[] v435 = new Object[4];
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;

        v444 = Object.lookup();
        if (v444 == 0) {
            // goto LABEL_260;
        }
        v444 = v444.lookupClass();
        v444 = odd.Mk(v444);
        v9 = v444 ^ 0x4EFE4B4B3E12;
        v444 = (int)(((v444 ^ 0x4EFE4B4B3E12) >> 32) >>> 32);
        v444 = 12;
        v444 = new Object[(int)v444];
        if (v444 == 0) {
            return;
        }
        Hk.a = v444;
        v444 = 12;
        v444 = new String[(int)v444];
        if (v444 == 0) {
            return;
        }
        Hk.b = v444;
        Hk.a();
        if (((int)(NativeSupport.raw(80943, v443))) == 0) {
            v50 = Object.lookup();
            return;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v442 = v50.findStatic();
            return;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "\u00f5";
            v75[2] = v73;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 80943, v81);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v30 == 0) {
            // goto LABEL_260;
        }
        v31 = jni_558(a1);
        v444 = v31;
        if (v31 < 0) {
            sub_46EF43746ED0(stack, (int)v444);
            if (v434[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            return;
        }
        v444 = new int[(int)v31];
        if (v444 == 0) {
            return;
        }
        Hk.M = v444;
        if (Hk.class == 0) {
            // goto LABEL_43;
        }
        if (Hk.class == 0) {
            // goto LABEL_43;
        }
        v38 = env;
        if (Hk.M == 0) {
            // goto LABEL_187;
        }
        v444 = NativeSupport.raw(a1, Hk.class, Hk.M);
        if (((int)(NativeSupport.raw(80945, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_43;
            }
            if (lookup == 0) {
                // goto LABEL_43;
            }
            v103 = Object.lookup();
            // goto LABEL_43;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_152;
            }
            v105 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, v105, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, v105, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_43;
            }
            v112 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            // goto LABEL_43;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_43;
            }
            v114 = env;
            if (self.findStatic == 0) {
                v39 = NativeSupport.raw(a1);
                // goto LABEL_44;
            }
            v427 = NativeSupport.raw(a1, "a");
            v442 = v103.findStatic();
            // goto LABEL_43;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_152;
            }
            v118 = NativeSupport.raw(a1, 2, Class.class, 0, v427, v112);
            if (Long.class == 0) {
                // goto LABEL_43;
            }
            v38 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_187;
            }
            v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_43;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            v86 = env;
            if (Object.class == 0) {
                // label LABEL_152:
                v39 = NativeSupport.raw(a1);
                // goto LABEL_44;
            }
            v129 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
            v129[0] = v103;
            v129[1] = "K";
            v129[2] = v127;
            if (InternalUtil.class == 0) {
                // goto LABEL_43;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_43;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_43;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            v135 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 80945, v135);
        }
        v86 = env;
        v87 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_43;
        }
        v93 = Long.valueOf();
        v87[0] = v93;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v94 = Long.valueOf();
        v87[1] = v94;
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
        v98 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (NN.class == 0) {
            // goto LABEL_43;
        }
        if (self.ordinal == 0) {
            // goto LABEL_43;
        }
        if (v98 == 0) {
            // goto LABEL_184;
        }
        v445 = v98.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v446 = 1;
        if (v444 != 0) {
            if ((((int)v445) < v444.length) && (((int)v445) >= 0)) {
                NativeSupport.setIntArrayRegion(v444, (int)v445, 1, v446);
                // goto LABEL_47;
            }
        } else {
            // label LABEL_184:
        }
        v38 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_43;
        // label LABEL_187:
        v39 = NativeSupport.raw(a1);
        // goto LABEL_44;
        // goto LABEL_152;
        // label LABEL_43:
        v39 = NativeSupport.exceptionOccurred();
        // label LABEL_44:
        v42 = env;
        if (NoSuchFieldError.class == 0) {
            // goto LABEL_432;
        }
        if ((NativeSupport.raw(a1, v39, NoSuchFieldError.class)) == 0) {
            // goto LABEL_433;
        }
        // label LABEL_47:
        if (Hk.class == 0) {
            // goto LABEL_190;
        }
        if (Hk.class == 0) {
            // goto LABEL_190;
        }
        v46 = env;
        if (Hk.M == 0) {
            // goto LABEL_298;
        }
        v444 = NativeSupport.raw(a1, Hk.class, Hk.M);
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (((int)(NativeSupport.raw(80947, v443))) != 0) {
            // label LABEL_133:
            v137 = env;
            if (Object.class == 0) {
                v187 = NativeSupport.raw(a1);
                // label LABEL_191:
                v42 = env;
                if (NoSuchFieldError.class == 0) {
                    // goto LABEL_432;
                }
                if ((NativeSupport.raw(a1, v187, NoSuchFieldError.class)) == 0) {
                    // goto LABEL_433;
                }
                // goto LABEL_193;
            }
            v138 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_190;
            }
            v144 = Long.valueOf();
            v138[0] = v144;
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
            v145 = Long.valueOf();
            v138[1] = v145;
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_190;
            }
            v149 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
            // label LABEL_190:
            v187 = NativeSupport.exceptionOccurred();
            // goto LABEL_191;
            if (v149 != 0) {
                v445 = v149.method();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                v446 = 2;
                if (v444 != 0) {
                    if ((((int)v445) < v444.length) && (((int)v445) >= 0)) {
                        NativeSupport.setIntArrayRegion(v444, (int)v445, 1, v446);
                        // goto LABEL_193;
                    }
                    v46 = env;
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    // goto LABEL_51;
                    // goto LABEL_298;
                }
            }
            v46 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_190;
            // label LABEL_298:
            v187 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        v154 = Object.lookup();
        v156 = env;
        if (Class.class == 0) {
            // goto LABEL_181;
        }
        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
        v156 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_181;
        }
        NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
        v156 = env;
        if (String.class == 0) {
            // goto LABEL_181;
        }
        NativeSupport.raw(a1, v157, 1, String.class);
        v156 = env;
        if (MethodType.class == 0) {
            // goto LABEL_181;
        }
        NativeSupport.raw(a1, v157, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_51;
        }
        v164 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        // goto LABEL_51;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_51;
        }
        v166 = env;
        if (self.findStatic == 0) {
            v47 = NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        v428 = NativeSupport.raw(a1, "a");
        v154.findStatic();
        // goto LABEL_51;
        v156 = env;
        if (Class.class == 0) {
            // goto LABEL_181;
        }
        v170 = NativeSupport.raw(a1, 2, Class.class, 0, v428, v164);
        if (Long.class == 0) {
            // goto LABEL_51;
        }
        v173 = env;
        if (Long.TYPE == 0) {
            v47 = NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v170[0] = v174;
        v176 = env;
        NativeSupport.raw(a1, v170, 1, Long.TYPE);
        if (MethodType.class == 0) {
            // goto LABEL_51;
        }
        v178 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        v156 = env;
        if (Object.class == 0) {
            // label LABEL_181:
            v47 = NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        v180 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
        v180[0] = v154;
        v180[1] = "K";
        v180[2] = v178;
        v443 = InternalUtil.invokeMethodHandle();
        v443 = InternalUtil.spreadOf();
        v186 = NewGlobalRef(v443);
        v443 = sub_46EF4360ED20(a1, 80947, v186);
        // goto LABEL_133;
        // label LABEL_51:
        v47 = NativeSupport.exceptionOccurred();
        // label LABEL_52:
        v42 = env;
        if (NoSuchFieldError.class == 0) {
            // goto LABEL_432;
        }
        if ((NativeSupport.raw(a1, v47, NoSuchFieldError.class)) == 0) {
            // goto LABEL_433;
        }
        // label LABEL_193:
        if (((int)(NativeSupport.raw(80948, v443))) == 0) {
            v265 = Object.lookup();
            return;
            v267 = new Class[3];
            v267[0] = MethodHandles.Lookup.class;
            v267[1] = String.class;
            v267[2] = MethodType.class;
            v274 = MethodType.methodType();
            return;
            v442 = v265.findStatic();
            return;
            v279 = new Class[2];
            v285 = GetStaticObjectField(Long.class);
            v279[0] = v285;
            v279[1] = Long.TYPE;
            v288 = MethodType.methodType();
            v290 = new Object[3];
            v290[0] = v265;
            v290[1] = "\u00f5";
            v290[2] = v288;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v296 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 80948, v296);
        }
        v195 = new Object[2];
        v200 = Long.valueOf();
        v195[0] = v200;
        v201 = Long.valueOf();
        v195[1] = v201;
        v205 = InternalUtil.invokeSpread();
        if (v205 == 0) {
            // label LABEL_260:
            return;
        }
        v206 = jni_558(a1);
        v444 = v206;
        if (v206 < 0) {
            sub_46EF43746ED0(stack, (int)v444);
            if (v435[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            return;
        }
        v444 = new int[(int)v206];
        if (v444 == 0) {
            return;
        }
        Hk.w = v444;
        if (Hk.class == 0) {
            // goto LABEL_304;
        }
        if (Hk.class == 0) {
            // goto LABEL_304;
        }
        v213 = env;
        if (Hk.w == 0) {
            // goto LABEL_360;
        }
        v444 = NativeSupport.raw(a1, Hk.class, Hk.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (((int)(NativeSupport.raw(80949, v443))) != 0) {
            // goto LABEL_241;
        }
        if (Object.class == 0) {
            // goto LABEL_304;
        }
        if (lookup == 0) {
            // goto LABEL_304;
        }
        v215 = Object.lookup();
        // goto LABEL_304;
        v217 = env;
        v218 = NativeSupport.raw(a1, 3, Class.class, 0);
        v217 = env;
        NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
        v217 = env;
        NativeSupport.raw(a1, v218, 1, String.class);
        v217 = env;
        NativeSupport.raw(a1, v218, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_304;
        }
        v224 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        // goto LABEL_304;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_304;
        }
        v226 = env;
        if (self.findStatic == 0) {
            v300 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        v430 = NativeSupport.raw(a1, "a");
        v442 = v215.findStatic();
        // goto LABEL_304;
        v217 = env;
        v230 = NativeSupport.raw(a1, 2, Class.class, 0, v430, v224);
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        v213 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_360;
        }
        v235 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v230[0] = v235;
        v230[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_304;
        }
        v238 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v217 = env;
        v240 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
        v240[0] = v215;
        v240[1] = "K";
        v240[2] = v238;
        if (InternalUtil.class == 0) {
            // goto LABEL_304;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_304;
        }
        v443 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_304;
        }
        v443 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v246 = NewGlobalRef(v443);
        v443 = sub_46EF4360ED20(a1, 80949, v246);
        // label LABEL_241:
        v217 = env;
        v248 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_304;
        }
        v254 = Long.valueOf();
        v248[0] = v254;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v255 = Long.valueOf();
        v248[1] = v255;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_304;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_304;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_304;
        }
        v259 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (x.class == 0) {
            // goto LABEL_304;
        }
        if (self.ordinal == 0) {
            // goto LABEL_304;
        }
        if (v259 == 0) {
            // goto LABEL_294;
        }
        v445 = v259.ordinal();
        v446 = 1;
        if (v444 != 0) {
            if ((((int)v445) < v444.length) && (((int)v445) >= 0)) {
                NativeSupport.setIntArrayRegion(v444, (int)v445, 1, v446);
                // goto LABEL_308;
            }
            // label LABEL_302:
            v213 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_304;
            // label LABEL_360:
            v300 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        // label LABEL_294:
        // goto LABEL_302;
        // label LABEL_304:
        v300 = NativeSupport.exceptionOccurred();
        // goto LABEL_305;
        v300 = NativeSupport.raw(a1);
        // label LABEL_305:
        v42 = env;
        if (NoSuchFieldError.class == 0) {
            // goto LABEL_432;
        }
        if ((NativeSupport.raw(a1, v300, NoSuchFieldError.class)) == 0) {
            // goto LABEL_433;
        }
        // label LABEL_308:
        if (Hk.class == 0) {
            // goto LABEL_366;
        }
        if (Hk.class == 0) {
            // goto LABEL_366;
        }
        v310 = env;
        if (Hk.w == 0) {
            // goto LABEL_421;
        }
        v444 = NativeSupport.raw(a1, Hk.class, Hk.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (((int)(NativeSupport.raw(80953, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_366;
            }
            if (lookup == 0) {
                // goto LABEL_366;
            }
            v312 = Object.lookup();
            // goto LABEL_366;
            v314 = env;
            if (Class.class == 0) {
                // goto LABEL_359;
            }
            v315 = NativeSupport.raw(a1, 3, Class.class, 0);
            v314 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
            v314 = env;
            if (String.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v315, 1, String.class);
            v314 = env;
            if (MethodType.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v315, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_366;
            }
            v321 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            // goto LABEL_366;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_366;
            }
            v323 = env;
            if (self.findStatic == 0) {
                v360 = NativeSupport.raw(a1);
                // goto LABEL_367;
            }
            v432 = NativeSupport.raw(a1, "a");
            v442 = v312.findStatic();
            // goto LABEL_366;
            v314 = env;
            if (Class.class == 0) {
                // goto LABEL_359;
            }
            v327 = NativeSupport.raw(a1, 2, Class.class, 0, v432, v321);
            if (Long.class == 0) {
                // goto LABEL_366;
            }
            v310 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_421;
            }
            v332 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v327[0] = v332;
            v327[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_366;
            }
            v335 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            v314 = env;
            if (Object.class == 0) {
                // label LABEL_359:
                v360 = NativeSupport.raw(a1);
                // goto LABEL_367;
            }
            v337 = NativeSupport.raw(a1, 3, Object.class, 0, v327);
            v337[0] = v312;
            v337[1] = "K";
            v337[2] = v335;
            if (InternalUtil.class == 0) {
                // goto LABEL_366;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_366;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_366;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            v343 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 80953, v343);
        }
        v314 = env;
        if (Object.class == 0) {
            // goto LABEL_359;
        }
        v345 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        if (Long.class == 0) {
            // goto LABEL_366;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_366;
        }
        v351 = Long.valueOf();
        v345[0] = v351;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        v352 = Long.valueOf();
        v345[1] = v352;
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_366;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_366;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_366;
        }
        v356 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (x.class == 0) {
            // goto LABEL_366;
        }
        if (self.ordinal == 0) {
            // goto LABEL_366;
        }
        if (v356 == 0) {
            // goto LABEL_361;
        }
        v445 = v356.ordinal();
        if (NativeSupport.hasException()) {
            // label LABEL_366:
            v360 = NativeSupport.exceptionOccurred();
            // goto LABEL_367;
        }
        v446 = 2;
        if (v444 == 0) {
            // label LABEL_361:
            // goto LABEL_364;
        }
        if ((((int)v445) >= v444.length) || (((int)v445) < 0)) {
            // label LABEL_364:
            v310 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_366;
            // label LABEL_421:
            v360 = NativeSupport.raw(a1);
            // label LABEL_367:
            v42 = env;
            if ((NativeSupport.raw(a1, v360, NoSuchFieldError.class)) != 0) {
                // goto LABEL_370;
            }
            // label LABEL_433:
            Throw(v360);
            return;
            // label LABEL_432:
            NativeSupport.raw(a1);
            // goto LABEL_433;
        }
        NativeSupport.setIntArrayRegion(v444, (int)v445, 1, v446);
        // label LABEL_370:
        if (Hk.class == 0) {
            // goto LABEL_428;
        }
        if (Hk.class == 0) {
            // goto LABEL_428;
        }
        v369 = env;
        if (Hk.w == 0) {
            // goto LABEL_434;
        }
        v444 = NativeSupport.raw(a1, Hk.class, Hk.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (((int)(NativeSupport.raw(80956, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_428;
            }
            if (lookup == 0) {
                // goto LABEL_428;
            }
            v371 = Object.lookup();
            // goto LABEL_428;
            v373 = env;
            if (Class.class == 0) {
                // goto LABEL_423;
            }
            v374 = NativeSupport.raw(a1, 3, Class.class, 0);
            v373 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_423;
            }
            NativeSupport.raw(a1, v374, 0, MethodHandles.Lookup.class);
            v373 = env;
            if (String.class == 0) {
                // goto LABEL_423;
            }
            NativeSupport.raw(a1, v374, 1, String.class);
            v373 = env;
            if (MethodType.class == 0) {
                // goto LABEL_423;
            }
            NativeSupport.raw(a1, v374, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_428;
            }
            v381 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            // goto LABEL_428;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_428;
            }
            v383 = env;
            if (self.findStatic == 0) {
                v420 = NativeSupport.raw(a1);
                // goto LABEL_429;
            }
            v433 = NativeSupport.raw(a1, "a");
            v442 = v371.findStatic();
            // goto LABEL_428;
            v373 = env;
            if (Class.class == 0) {
                // goto LABEL_423;
            }
            v387 = NativeSupport.raw(a1, 2, Class.class, 0, v433, v381);
            if (Long.class == 0) {
                // goto LABEL_428;
            }
            v369 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_434;
            }
            v392 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v387[0] = v392;
            v387[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_428;
            }
            v395 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            v373 = env;
            if (Object.class == 0) {
                // label LABEL_423:
                v420 = NativeSupport.raw(a1);
                // goto LABEL_429;
            }
            v397 = NativeSupport.raw(a1, 3, Object.class, 0, v387);
            v397[0] = v371;
            v397[1] = "K";
            v397[2] = v395;
            if (InternalUtil.class == 0) {
                // goto LABEL_428;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_428;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_428;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            v403 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 80956, v403);
        }
        v373 = env;
        if (Object.class == 0) {
            // goto LABEL_423;
        }
        v405 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_428;
        }
        if (Long.class == 0) {
            // goto LABEL_428;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_428;
        }
        v411 = Long.valueOf();
        v405[0] = v411;
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        v412 = Long.valueOf();
        v405[1] = v412;
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_428;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_428;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_428;
        }
        v416 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (x.class == 0) {
            // goto LABEL_428;
        }
        if (self.ordinal == 0) {
            // goto LABEL_428;
        }
        if (v416 == 0) {
            // goto LABEL_424;
        }
        v445 = v416.ordinal();
        if (NativeSupport.hasException()) {
            // label LABEL_428:
            v420 = NativeSupport.exceptionOccurred();
            // goto LABEL_429;
        }
        v446 = 3;
        if (v444 == 0) {
            // label LABEL_424:
            // goto LABEL_426;
        }
        if ((((int)v445) < v444.length) && (((int)v445) >= 0)) {
            NativeSupport.setIntArrayRegion(v444, (int)v445, 1, v446);
            return;
        }
        // label LABEL_426:
        v369 = env;
        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
        // goto LABEL_428;
        // label LABEL_434:
        v420 = NativeSupport.raw(a1);
        // label LABEL_429:
        v42 = env;
        if (NoSuchFieldError.class == 0) {
            // goto LABEL_432;
        }
        if ((NativeSupport.raw(a1, v420, NoSuchFieldError.class)) == 0) {
            // goto LABEL_433;
        }
    }

}
