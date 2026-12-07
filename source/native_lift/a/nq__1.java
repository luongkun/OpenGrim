package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nq
public class nq {

    static int[] b; // [I
    private static Object[] a; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d438430  ((JJ)I)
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
        if (nq.class == 0) {
            // goto LABEL_138;
        }
        if (nq.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nq.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= nq.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (nq.c[0] != 0) {
            // goto LABEL_7;
        }
        if (nq.class == 0) {
            // goto LABEL_138;
        }
        if (nq.a == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nq.a == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= nq.a.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((nq.a[0] != 0) && ((nq.a[0] instanceof String) != 0)) {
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
                        v26 = nq.a[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (nq.a[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = nq.a[0].toCharArray();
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
                        if (nq.class == 0) {
                            break;
                        }
                        if (nq.c == 0) {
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
                        if (nq.c == 0) {
                            // goto LABEL_135;
                        }
                        nq.c[(int)v6] = v50;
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

    // native EA: 0x46ef3d439480  (()V)
    // lift confidence: low
    private static void a() {
            long v15;
            long v17;
            long v19;
            long v21;
            long v22;
            long v24;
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
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            long v54;
            long v55;
            long v56;
            Object[] v67 = new Object[2];
            Object[] v69 = new Object[3];
            Object[] v71 = new Object[5];
            Object[] v74 = new Object[6];
            Object[] v77 = new Object[6];
            Object[] v80 = new Object[4];
            Object[] v81 = new Object[6];
            Object[] v83 = new Object[6];
            Object[] v85 = new Object[6];
            Object[] v86 = new Object[11];

        if (((int)(NativeSupport.raw(27441, v56))) != 0) {
            if (nq.a != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v15 = NativeSupport.newString(stack);
            v56 = v15.intern();
            v17 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 27441, v17);
            if (nq.a != 0) {
                // label LABEL_7:
                nq.a[0] = v56;
                if (((int)(NativeSupport.raw(27442, v55))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v19 = NativeSupport.newString(stack);
                    v55 = v19.intern();
                    v21 = NewGlobalRef(v55);
                    v55 = sub_46EF4360ED20(env, 27442, v21);
                }
                nq.a[1] = v55;
                if (((int)(NativeSupport.raw(27443, v54))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v22 = NativeSupport.newString(stack);
                    v54 = v22.intern();
                    v24 = NewGlobalRef(v54);
                    v54 = sub_46EF4360ED20(env, 27443, v24);
                }
                nq.a[2] = v54;
                if (((int)(NativeSupport.raw(27444, v53))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v53 = v25.intern();
                    v27 = NewGlobalRef(v53);
                    v53 = sub_46EF4360ED20(env, 27444, v27);
                }
                nq.a[3] = v53;
                if (((int)(NativeSupport.raw(27445, v52))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v28 = NativeSupport.newString(stack);
                    v52 = v28.intern();
                    v30 = NewGlobalRef(v52);
                    v52 = sub_46EF4360ED20(env, 27445, v30);
                }
                nq.a[4] = v52;
                if (((int)(NativeSupport.raw(27446, v51))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(stack);
                    v51 = v31.intern();
                    v33 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 27446, v33);
                }
                nq.a[5] = v51;
                if (((int)(NativeSupport.raw(27447, v50))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v34 = NativeSupport.newString(stack);
                    v50 = v34.intern();
                    v36 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 27447, v36);
                }
                nq.a[6] = v50;
                if (((int)(NativeSupport.raw(27448, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v37 = NativeSupport.newString(stack);
                    v49 = v37.intern();
                    v39 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 27448, v39);
                }
                nq.a[7] = v49;
                if (((int)(NativeSupport.raw(27449, v48))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v40 = NativeSupport.newString(stack);
                    v48 = v40.intern();
                    v42 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 27449, v42);
                }
                nq.a[8] = v48;
                if (((int)(NativeSupport.raw(27450, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v47 = v43.intern();
                    v45 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 27450, v45);
                }
                nq.a[9] = v47;
                return;
            }
        }
    }

    // native EA: 0x46ef3d43a540  ((JJ)Ljava/lang/Class;)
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

        v53 = nq.a(arg0);
        v54 = v53;
        if (nq.a == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= nq.a.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((nq.a[0] == 0) || (v15 = nq.a[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((nq.a[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (nq.class == 0) {
            // goto LABEL_41;
        }
        if (nq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (nq.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, nq.class, nq.c);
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
        if (nq.class == 0) {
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
        if (nq.class == 0) {
            // goto LABEL_41;
        }
        if (nq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, nq.class, nq.a);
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

    // native EA: 0x46ef3d43ad20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d43b1a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (nq.class == 0) {
            // goto LABEL_4;
        }
        if (nq.a == 0) {
            // goto LABEL_4;
        }
        v30 = nq.a(arg0);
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
                if (nq.class == 0) {
                    // goto LABEL_4;
                }
                if (nq.b == 0) {
                    // goto LABEL_4;
                }
                v30 = nq.b(v30);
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

    // native EA: 0x46ef3d43b580  ((JJ)Ljava/lang/reflect/Field;)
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

        if (nq.class == 0) {
            // goto LABEL_4;
        }
        if (nq.a == 0) {
            // goto LABEL_4;
        }
        v150 = nq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nq.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (nq.a == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= nq.a.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (nq.a[0] != 0) {
            v16 = nq.a[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (nq.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (nq.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < nq.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (nq.c[0] != 0) {
                        v150 = nq.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (nq.c[0] != 0) {
                            v150 = nq.c[0].substring(v151);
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
                            if (nq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nq.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = nq.b(v150);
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
                            if (nq.c[0] != 0) {
                                v150 = nq.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (nq.c[0] != 0) {
                                    v150 = nq.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (nq.c[0] != 0) {
                                        v150 = nq.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = nq.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (nq.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = nq.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (nq.a == 0) {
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
                                                if (nq.a == 0) {
                                                    // goto LABEL_182;
                                                }
                                                nq.a[(int)v151] = v124;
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
                                                        if (nq.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (nq.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = nq.b(v150);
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
                                            if (nq.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nq.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(27451, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 27451, v94);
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
                                                if (((int)(NativeSupport.raw(27452, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 27452, v148);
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
                                            if (nq.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nq.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = nq.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (nq.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (nq.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = nq.b(&0x93F806987B22);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = nq.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (nq.class == 0) {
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
        v108 = nq.a[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (nq.a[0] == 0) {
            // goto LABEL_182;
        }
        v150 = nq.a[0].getKey();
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

    // native EA: 0x46ef3d43d590  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d43dd10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (nq.class == 0) {
            // goto LABEL_4;
        }
        if (nq.a == 0) {
            // goto LABEL_4;
        }
        v37 = nq.a(arg0);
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
                if (nq.class == 0) {
                    // goto LABEL_4;
                }
                if (nq.b == 0) {
                    // goto LABEL_4;
                }
                v37 = nq.b(v37);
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

    // native EA: 0x46ef3d43e170  ((JJ)Ljava/lang/reflect/Method;)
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

        if (nq.class == 0) {
            // goto LABEL_4;
        }
        if (nq.a == 0) {
            // goto LABEL_4;
        }
        v315 = nq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nq.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (nq.a == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= nq.a.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((nq.a[0] == 0) || (v16 = nq.a[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = nq.a[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (nq.a[0] != 0) {
                v315 = nq.a[0].getKey();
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
        if (nq.class == 0) {
            // goto LABEL_4;
        }
        if (nq.b == 0) {
            // goto LABEL_4;
        }
        v315 = nq.b(v315);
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
                if (nq.class == 0) {
                    // goto LABEL_4;
                }
                if (nq.b == 0) {
                    // goto LABEL_4;
                }
                v315 = nq.b(v315);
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
        if (nq.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (nq.a == 0) {
                // goto LABEL_4;
            }
            v315 = nq.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(27453, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 27453, v105);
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
                v315 = nq.b(&0x93F806987B22);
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
                            if (nq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nq.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = nq.b(v315);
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
                        if (nq.a == 0) {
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
                        if (nq.a == 0) {
                            // goto LABEL_289;
                        }
                        nq.a[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(27454, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 27454, v172);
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
                        if (((int)(NativeSupport.raw(27455, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 27455, v197);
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
                        if (nq.a[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nq.a[0].getName();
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
                        if (nq.a[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nq.a[0].getName();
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
                                if (((int)(NativeSupport.raw(27456, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 27456, v223);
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
                        if (nq.class == 0) {
                            // goto LABEL_4;
                        }
                        if (nq.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = nq.b(&0x93F806987B22);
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
            if (nq.class == 0) {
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

    // native EA: 0x46ef3d441690  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 227)) > 0xE) || (, !(_bittest(&17409, (int)(v139 + 29))))) {
            if (((int)v139) != 115) {
                if (nq.class == 0) {
                    // goto LABEL_19;
                }
                if (nq.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (nq.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, nq.class, nq.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (nq.a == 0) {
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
                v139 = NativeSupport.raw(a1, nq.class, nq.a);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (nq.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, nq.class, nq.a, arg4);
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
                                    if (v139 == 69) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 109) {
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
        if (nq.class == 0) {
            // goto LABEL_19;
        }
        if (nq.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, nq.class, nq.c, arg4);
        v20 = env;
        if (nq.a == 0) {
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
        v139 = NativeSupport.raw(a1, nq.class, nq.a);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (nq.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, nq.class, nq.a, arg4);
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
                            case 115:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 241:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 227:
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
        if (((int)(NativeSupport.raw(27457, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 27457, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(27458, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 27458, v111);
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
        if (((int)(NativeSupport.raw(27459, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 27459, v114);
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

    // native EA: 0x46ef3d4434d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = nq.a(arg0);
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

    // native EA: 0x46ef3d443b80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nq.class == 0) {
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
        if (nq.class == 0) {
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
        if (((int)(NativeSupport.raw(27460, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 27460, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(27461, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 27461, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(27462, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 27462, v79);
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
            super.<init>(v86, nq.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d444d60  (()V)
    // lift confidence: low
    private static void _4dfd8ad70350bc06f4e138c035c4e738() {
            long v9;
            long v10;
            long v20;
            long v24;
            long v25;
            long v29;
            long v31;
            long v38;
            long v40;
            long v41;
            long v43;
            int v45;
            long v55;
            long v61;
            long v69;
            long v72;
            long v75;
            long v78;
            long v84;
            int v85;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v103;
            long v105;
            long v111;
            long v116;
            long v124;
            long v126;
            long v132;
            long v134;
            long v139;
            long v140;
            long v144;
            int v145;
            long v152;
            long v154;
            long v156;
            long v157;
            long v163;
            long v165;
            long v169;
            long v174;
            long v177;
            long v179;
            long v180;
            long v185;
            long v187;
            long v193;
            long v194;
            long v198;
            long v206;
            long v216;
            long v220;
            long v222;
            long v224;
            long v225;
            long v231;
            long v233;
            long v237;
            long v242;
            long v245;
            long v247;
            long v248;
            long v253;
            long v255;
            long v261;
            long v262;
            long v266;
            long v270;
            long v279;
            long v281;
            long v283;
            long v284;
            long v290;
            long v292;
            long v296;
            long v301;
            long v304;
            long v306;
            long v307;
            long v312;
            long v314;
            long v320;
            long v321;
            long v325;
            long v329;
            long v338;
            long v340;
            long v342;
            long v343;
            long v349;
            long v351;
            long v355;
            long v360;
            long v363;
            long v365;
            long v366;
            long v371;
            long v373;
            long v379;
            long v380;
            long v384;
            long v388;
            long v397;
            long v399;
            long v401;
            long v402;
            long v408;
            long v410;
            long v414;
            long v419;
            long v422;
            long v424;
            long v425;
            long v430;
            long v432;
            long v438;
            long v439;
            long v443;
            long v445;
            int v446;
            long v447;
            long v456;
            long v458;
            long v460;
            long v461;
            long v468;
            long v470;
            long v474;
            long v479;
            long v482;
            long v484;
            long v485;
            long v490;
            long v492;
            long v498;
            long v499;
            long v503;
            long v505;
            int v506;
            long v507;
            long v514;
            long v515;
            long v516;
            long v517;
            long v518;
            long v519;
            Object[] v520 = new Object[4];
            Object[] v521 = new Object[4];
            long v525;
            int v526;
            long v538;
            long v539;
            long v542;
            byte v545;
            byte v546;
            byte v547;
            long v553;
            long v555;

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // label LABEL_208:
            // goto LABEL_209;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Af == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = odd.Af(Object.lookup().lookupClass());
        v10 = (odd.Af(Object.lookup().lookupClass())) ^ 0x31A0AA04ADCE;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (nq.class == 0) {
            // goto LABEL_4;
        }
        if (nq.a == 0) {
            // goto LABEL_4;
        }
        nq.a = new Object[(int)10];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (nq.c == 0) {
            // goto LABEL_4;
        }
        nq.c = new String[(int)10];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nq.a == 0) {
            // goto LABEL_4;
        }
        nq.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(27463, v538))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v538 = v38.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v40 = NewGlobalRef(v538);
            v20 = sub_46EF4360ED20(a1, 27463, v40);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v24 = Cipher.getInstance(v20);
        if (((int)(NativeSupport.raw(27465, v539))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v539 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v539);
            v25 = sub_46EF4360ED20(a1, 27465, v43);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = new byte[8];
        if (v29 == 0) {
            // goto LABEL_4;
        }
        v31 = HIBYTE(v9);
        v555 = (int)(((int)(v31 >>> 32)) >>> 32);
        v555 = (byte)v31;
        if ((((int)0) >= v29.length) || (((int)0) < 0)) {
            // goto LABEL_211;
        }
        NativeSupport.setByteArrayRegion(v29, (int)0, 1, v555);
        do {
            v555 = (int)((byte)(((long)(v10 << 8)) >> 56));
            if (v29 == 0) {
                // goto LABEL_208;
            }
            if ((((int)1) >= v29.length) || (((int)1) < 0)) {
                // goto LABEL_211;
            }
            NativeSupport.setByteArrayRegion(v29, (int)1, 1, v555);
            if (0 >= 0xFF) {
                v525 = Cipher.getInstance(v20);
                v526 = SecretKeyFactory.getInstance(v25);
                SecretKeyFactory.getInstance(v25) = v526;
            } else {
                v45 = 0 + 1;
            }
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v29 == 0) {
            // goto LABEL_208;
        }
        super.<init>(v29);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if ((SecretKeyFactory.getInstance(v25)) == 0) {
            // goto LABEL_208;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v55 = new IvParameterSpec();
        if (v55 == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v55 == 0) {
            // goto LABEL_208;
        }
        super.<init>(new byte[8]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v525 == 0) {
            // goto LABEL_208;
        }
        v525.init(2, SecretKeyFactory.getInstance(v25).generateSecret(v29), v55);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v61 = new byte[8];
        if (v61 == 0) {
            // goto LABEL_4;
        }
        if (((int)0) >= v61.length) {
            // goto LABEL_211;
        }
        if (((int)0) < 0) {
            // goto LABEL_211;
        }
        v545 = (int)(SHIBYTE(0x4D34E0F0E856173D));
        NativeSupport.setByteArrayRegion(v61, (int)0, 1, v545);
        if (((int)1) >= v61.length) {
            // goto LABEL_211;
        }
        if (((int)1) < 0) {
            // goto LABEL_211;
        }
        v546 = (int)(SBYTE6(0x4D34E0F0E856173D));
        NativeSupport.setByteArrayRegion(v61, (int)1, 1, v546);
        if (((int)2) >= v61.length) {
            // goto LABEL_211;
        }
        if (((int)2) < 0) {
            // goto LABEL_211;
        }
        v547 = (int)(SBYTE5(0x4D34E0F0E856173D));
        NativeSupport.setByteArrayRegion(v61, (int)2, 1, v547);
        v69 = (int)(0x4D34E0F0E856173D >>> 32);
        v69 = SBYTE4(0x4D34E0F0E856173D);
        if (((int)3) >= v61.length) {
            // goto LABEL_211;
        }
        if (((int)3) < 0) {
            // goto LABEL_211;
        }
        NativeSupport.setByteArrayRegion(v61, (int)3, 1, v69);
        v72 = 0x4D34E0F0E856173D >> 24;
        v72 = SBYTE3(0x4D34E0F0E856173D);
        if (((int)4) >= v61.length) {
            // goto LABEL_211;
        }
        if (((int)4) < 0) {
            // goto LABEL_211;
        }
        NativeSupport.setByteArrayRegion(v61, (int)4, 1, v72);
        v75 = 0x4D34E0F0E856173D >> 16;
        v75 = SBYTE2(0x4D34E0F0E856173D);
        if (((int)5) >= v61.length) {
            // goto LABEL_211;
        }
        if (((int)5) < 0) {
            // goto LABEL_211;
        }
        NativeSupport.setByteArrayRegion(v61, (int)5, 1, v75);
        v78 = 0x4D34E0F0E856173D >> 8;
        v78 = SBYTE1(0x4D34E0F0E856173D);
        if (((int)6) >= v61.length) {
            // goto LABEL_211;
        }
        if (((int)6) < 0) {
            // goto LABEL_211;
        }
        NativeSupport.setByteArrayRegion(v61, (int)6, 1, v78);
        if ((((int)7) >= v61.length) || (((int)7) < 0)) {
            // goto LABEL_211;
        }
        NativeSupport.setByteArrayRegion(v61, (int)7, 1, &0x4D34E0F0E856173D);
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.doFinal == 0) {
            // goto LABEL_4;
        }
        if (v24 == 0) {
            // goto LABEL_208;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v84 = v24.doFinal(v61);
        if ((v24.doFinal(v61)) == 0) {
            // goto LABEL_208;
        }
        v85 = v24.doFinal(v61).length;
        if (((int)0) >= v85) {
            // goto LABEL_211;
        }
        if (((int)0) < 0) {
            // goto LABEL_211;
        }
        v86 = GetPrimitiveArrayCritical(v84, 0);
        ReleasePrimitiveArrayCritical(v84, v86, 2);
        if (((int)1) >= v84.length) {
            // goto LABEL_211;
        }
        if (((int)1) < 0) {
            // goto LABEL_211;
        }
        v88 = GetPrimitiveArrayCritical(v84, 0);
        ReleasePrimitiveArrayCritical(v84, v88, 2);
        if (((int)2) >= v84.length) {
            // goto LABEL_211;
        }
        if (((int)2) < 0) {
            // goto LABEL_211;
        }
        v90 = GetPrimitiveArrayCritical(v84, 0);
        ReleasePrimitiveArrayCritical(v84, v90, 2);
        if (((int)3) >= v84.length) {
            // goto LABEL_211;
        }
        if (((int)3) < 0) {
            // goto LABEL_211;
        }
        v92 = GetPrimitiveArrayCritical(v84, 0);
        ReleasePrimitiveArrayCritical(v84, v92, 2);
        if (((int)4) >= v84.length) {
            // goto LABEL_211;
        }
        if (((int)4) < 0) {
            // goto LABEL_211;
        }
        v94 = GetPrimitiveArrayCritical(v84, 0);
        ReleasePrimitiveArrayCritical(v84, v94, 2);
        if ((((((int)5) >= v84.length) || (((int)5) < 0)) || (v96 = GetPrimitiveArrayCritical(v84, 0), , ReleasePrimitiveArrayCritical(v84, v96, 2), , , , , ((int)6) >= v84.length)) || (((int)6) < 0)) {
            // label LABEL_211:
            // label LABEL_209:
            // goto LABEL_4;
        }
        v98 = GetPrimitiveArrayCritical(v84, 0);
        ReleasePrimitiveArrayCritical(v84, v98, 2);
        if ((((int)7) >= v84.length) || (((int)7) < 0)) {
            // goto LABEL_209;
        }
        v100 = GetPrimitiveArrayCritical(v84, 0);
        ReleasePrimitiveArrayCritical(v84, v100, 2);
        if ((v45 - 255) <= 0xFFFFFEFF) {
        }
        if (((int)(NativeSupport.raw(27467, v553))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v103 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v105 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v105[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v105[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v105[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v111 = MethodType.methodType();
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
            v542 = v103.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v116 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v116[0] = Long.TYPE;
            v116[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v126 = new Object[3];
            v126[0] = v103;
            v126[1] = "E";
            v126[2] = v124;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v553 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v553 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v132 = NewGlobalRef(v553);
            v553 = sub_46EF4360ED20(a1, 27467, v132);
        }
        v134 = new Object[2];
        v139 = Long.valueOf();
        v134[0] = v139;
        v140 = Long.valueOf();
        v134[1] = v140;
        v144 = InternalUtil.invokeSpread();
        if (v144 == 0) {
            // goto LABEL_209;
        }
        v145 = jni_558(a1);
        if (v145 < 0) {
            sub_46EF43746ED0(stack, (int)v145);
            if (v520[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            nq.b = new int[(int)v145];
            if (nq.class == 0) {
                // goto LABEL_224;
            }
            if (nq.class == 0) {
                // goto LABEL_224;
            }
            v152 = env;
            if (nq.b == 0) {
                // goto LABEL_280;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (((int)(NativeSupport.raw(27468, v553))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_224;
                }
                if (lookup == 0) {
                    // goto LABEL_224;
                }
                v154 = Object.lookup();
                // goto LABEL_224;
                v156 = env;
                if (Class.class == 0) {
                    // goto LABEL_212;
                }
                v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                v156 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
                v156 = env;
                if (String.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v157, 1, String.class);
                v156 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v157, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_224;
                }
                v163 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                // goto LABEL_224;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_224;
                }
                v165 = env;
                if (self.findStatic == 0) {
                    v206 = NativeSupport.raw(a1);
                    // goto LABEL_225;
                }
                v514 = NativeSupport.raw(a1, "a");
                v542 = v154.findStatic();
                // goto LABEL_224;
                v156 = env;
                if (Class.class == 0) {
                    // goto LABEL_212;
                }
                v169 = NativeSupport.raw(a1, 2, Class.class, 0, v514, v163);
                if (Long.class == 0) {
                    // goto LABEL_224;
                }
                v152 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_280;
                }
                v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v169[0] = v174;
                v169[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_224;
                }
                v177 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                v156 = env;
                if (Object.class == 0) {
                    // label LABEL_212:
                    v206 = NativeSupport.raw(a1);
                    // label LABEL_225:
                    v216 = env;
                    if (NoSuchFieldError.class == 0) {
                        // goto LABEL_539;
                    }
                    if ((NativeSupport.raw(a1, v206, NoSuchFieldError.class)) == 0) {
                        // goto LABEL_540;
                    }
                    // label LABEL_228:
                    if (nq.class == 0) {
                        // goto LABEL_286;
                    }
                    if (nq.class == 0) {
                        // goto LABEL_286;
                    }
                    v220 = env;
                    if (nq.b == 0) {
                        // goto LABEL_342;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_286;
                    }
                    if (((int)(NativeSupport.raw(27470, v553))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_286;
                        }
                        if (lookup == 0) {
                            // goto LABEL_286;
                        }
                        v222 = Object.lookup();
                        // goto LABEL_286;
                        v224 = env;
                        if (Class.class == 0) {
                            // goto LABEL_279;
                        }
                        v225 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v224 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_279;
                        }
                        NativeSupport.raw(a1, v225, 0, MethodHandles.Lookup.class);
                        v224 = env;
                        if (String.class == 0) {
                            // goto LABEL_279;
                        }
                        NativeSupport.raw(a1, v225, 1, String.class);
                        v224 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_279;
                        }
                        NativeSupport.raw(a1, v225, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_286;
                        }
                        v231 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_286;
                        }
                        // goto LABEL_286;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_286;
                        }
                        v233 = env;
                        if (self.findStatic == 0) {
                            v270 = NativeSupport.raw(a1);
                            // goto LABEL_287;
                        }
                        v515 = NativeSupport.raw(a1, "a");
                        v542 = v222.findStatic();
                        // goto LABEL_286;
                        v224 = env;
                        if (Class.class == 0) {
                            // goto LABEL_279;
                        }
                        v237 = NativeSupport.raw(a1, 2, Class.class, 0, v515, v231);
                        if (Long.class == 0) {
                            // goto LABEL_286;
                        }
                        v220 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_342;
                        }
                        v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v237[0] = v242;
                        v237[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_286;
                        }
                        v245 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_286;
                        }
                        v224 = env;
                        if (Object.class == 0) {
                            // label LABEL_279:
                            v270 = NativeSupport.raw(a1);
                            // label LABEL_287:
                            v216 = env;
                            if (NoSuchFieldError.class == 0) {
                                // goto LABEL_539;
                            }
                            if ((NativeSupport.raw(a1, v270, NoSuchFieldError.class)) == 0) {
                                // goto LABEL_540;
                            }
                            // label LABEL_290:
                            if (nq.class == 0) {
                                // goto LABEL_348;
                            }
                            if (nq.class == 0) {
                                // goto LABEL_348;
                            }
                            v279 = env;
                            if (nq.b == 0) {
                                // goto LABEL_404;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_348;
                            }
                            if (((int)(NativeSupport.raw(27473, v553))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_348;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_348;
                                }
                                v281 = Object.lookup();
                                // goto LABEL_348;
                                v283 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_341;
                                }
                                v284 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v283 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_341;
                                }
                                NativeSupport.raw(a1, v284, 0, MethodHandles.Lookup.class);
                                v283 = env;
                                if (String.class == 0) {
                                    // goto LABEL_341;
                                }
                                NativeSupport.raw(a1, v284, 1, String.class);
                                v283 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_341;
                                }
                                NativeSupport.raw(a1, v284, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_348;
                                }
                                v290 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_348;
                                }
                                // goto LABEL_348;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_348;
                                }
                                v292 = env;
                                if (self.findStatic == 0) {
                                    v329 = NativeSupport.raw(a1);
                                    // goto LABEL_349;
                                }
                                v516 = NativeSupport.raw(a1, "a");
                                v542 = v281.findStatic();
                                // goto LABEL_348;
                                v283 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_341;
                                }
                                v296 = NativeSupport.raw(a1, 2, Class.class, 0, v516, v290);
                                if (Long.class == 0) {
                                    // goto LABEL_348;
                                }
                                v279 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_404;
                                }
                                v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v296[0] = v301;
                                v296[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_348;
                                }
                                v304 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_348;
                                }
                                v283 = env;
                                if (Object.class == 0) {
                                    // label LABEL_341:
                                    v329 = NativeSupport.raw(a1);
                                    // label LABEL_349:
                                    v216 = env;
                                    if (NoSuchFieldError.class == 0) {
                                        // goto LABEL_539;
                                    }
                                    if ((NativeSupport.raw(a1, v329, NoSuchFieldError.class)) == 0) {
                                        // goto LABEL_540;
                                    }
                                    // label LABEL_352:
                                    if (nq.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (nq.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    v338 = env;
                                    if (nq.b == 0) {
                                        // goto LABEL_466;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_410;
                                    }
                                    if (((int)(NativeSupport.raw(27475, v553))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_410;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_410;
                                        }
                                        v340 = Object.lookup();
                                        // goto LABEL_410;
                                        v342 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_403;
                                        }
                                        v343 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v342 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_403;
                                        }
                                        NativeSupport.raw(a1, v343, 0, MethodHandles.Lookup.class);
                                        v342 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_403;
                                        }
                                        NativeSupport.raw(a1, v343, 1, String.class);
                                        v342 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_403;
                                        }
                                        NativeSupport.raw(a1, v343, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_410;
                                        }
                                        v349 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_410;
                                        }
                                        // goto LABEL_410;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_410;
                                        }
                                        v351 = env;
                                        if (self.findStatic == 0) {
                                            v388 = NativeSupport.raw(a1);
                                            // goto LABEL_411;
                                        }
                                        v517 = NativeSupport.raw(a1, "a");
                                        v542 = v340.findStatic();
                                        // goto LABEL_410;
                                        v342 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_403;
                                        }
                                        v355 = NativeSupport.raw(a1, 2, Class.class, 0, v517, v349);
                                        if (Long.class == 0) {
                                            // goto LABEL_410;
                                        }
                                        v338 = env;
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_466;
                                        }
                                        v360 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v355[0] = v360;
                                        v355[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_410;
                                        }
                                        v363 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_410;
                                        }
                                        v342 = env;
                                        if (Object.class == 0) {
                                            // label LABEL_403:
                                            v388 = NativeSupport.raw(a1);
                                            // label LABEL_411:
                                            v216 = env;
                                            if (NoSuchFieldError.class == 0) {
                                                // goto LABEL_539;
                                            }
                                            if ((NativeSupport.raw(a1, v388, NoSuchFieldError.class)) == 0) {
                                                // goto LABEL_540;
                                            }
                                            // label LABEL_414:
                                            if (nq.class == 0) {
                                                // goto LABEL_472;
                                            }
                                            if (nq.class == 0) {
                                                // goto LABEL_472;
                                            }
                                            v397 = env;
                                            if (nq.b == 0) {
                                                // goto LABEL_528;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_472;
                                            }
                                            if (((int)(NativeSupport.raw(27477, v553))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_472;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_472;
                                                }
                                                v399 = Object.lookup();
                                                // goto LABEL_472;
                                                v401 = env;
                                                if (Class.class == 0) {
                                                    // goto LABEL_465;
                                                }
                                                v402 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                v401 = env;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_465;
                                                }
                                                NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
                                                v401 = env;
                                                if (String.class == 0) {
                                                    // goto LABEL_465;
                                                }
                                                NativeSupport.raw(a1, v402, 1, String.class);
                                                v401 = env;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_465;
                                                }
                                                NativeSupport.raw(a1, v402, 2, MethodType.class);
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_472;
                                                }
                                                v408 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_472;
                                                }
                                                // goto LABEL_472;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_472;
                                                }
                                                v410 = env;
                                                if (self.findStatic == 0) {
                                                    v447 = NativeSupport.raw(a1);
                                                    // goto LABEL_473;
                                                }
                                                v518 = NativeSupport.raw(a1, "a");
                                                v542 = v399.findStatic();
                                                // goto LABEL_472;
                                                v401 = env;
                                                if (Class.class == 0) {
                                                    // goto LABEL_465;
                                                }
                                                v414 = NativeSupport.raw(a1, 2, Class.class, 0, v518, v408);
                                                if (Long.class == 0) {
                                                    // goto LABEL_472;
                                                }
                                                v397 = env;
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_528;
                                                }
                                                v419 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                v414[0] = v419;
                                                v414[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_472;
                                                }
                                                v422 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_472;
                                                }
                                                v401 = env;
                                                if (Object.class == 0) {
                                                    // goto LABEL_465;
                                                }
                                                v424 = NativeSupport.raw(a1, 3, Object.class, 0, v414);
                                                v424[0] = v399;
                                                v425 = &aBxes[3];
                                                v424[1] = v425;
                                                v424[2] = v422;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_472;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_472;
                                                }
                                                v553 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_472;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_472;
                                                }
                                                v553 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_472;
                                                }
                                                v430 = NewGlobalRef(v553);
                                                v553 = sub_46EF4360ED20(a1, 27477, v430);
                                            }
                                            v401 = env;
                                            v432 = NativeSupport.raw(a1, 2, Object.class, 0);
                                            if (Long.class == 0) {
                                                // goto LABEL_472;
                                            }
                                            if (Long.class == 0) {
                                                // goto LABEL_472;
                                            }
                                            if (Long.valueOf == 0) {
                                                // goto LABEL_472;
                                            }
                                            v438 = Long.valueOf();
                                            v432[0] = v438;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_472;
                                            }
                                            v439 = Long.valueOf();
                                            v432[1] = v439;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_472;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_472;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_472;
                                            }
                                            if (InternalUtil.invokeSpread == 0) {
                                                // goto LABEL_472;
                                            }
                                            v443 = InternalUtil.invokeSpread();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_472;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_472;
                                            }
                                            if (Priority.class == 0) {
                                                // goto LABEL_472;
                                            }
                                            if (self.ordinal == 0) {
                                                // goto LABEL_472;
                                            }
                                            if (v443 == 0) {
                                                // goto LABEL_467;
                                            }
                                            v445 = NativeSupport.raw(a1, nq.class, nq.b);
                                            if ((NativeSupport.raw(a1, nq.class, nq.b)) != 0) {
                                                v446 = NativeSupport.raw(a1, nq.class, nq.b).length;
                                                if ((((int)(v443.ordinal())) < v446) && (((int)(v443.ordinal())) >= 0)) {
                                                    NativeSupport.setIntArrayRegion(v445, (int)(v443.ordinal()), 1, &5);
                                                    // label LABEL_476:
                                                    if (nq.class == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (nq.class == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    v456 = env;
                                                    if (nq.b == 0) {
                                                        // goto LABEL_538;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (((int)(NativeSupport.raw(27478, v553))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_534;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_534;
                                                        }
                                                        v458 = Object.lookup();
                                                        // goto LABEL_534;
                                                        v460 = env;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_527;
                                                        }
                                                        v461 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                        v460 = env;
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_527;
                                                        }
                                                        NativeSupport.raw(a1, v461, 0, MethodHandles.Lookup.class);
                                                        v460 = env;
                                                        if (String.class == 0) {
                                                            // goto LABEL_527;
                                                        }
                                                        NativeSupport.raw(a1, v461, 1, String.class);
                                                        v460 = env;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_527;
                                                        }
                                                        NativeSupport.raw(a1, v461, 2, MethodType.class);
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_534;
                                                        }
                                                        v468 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_534;
                                                        }
                                                        // goto LABEL_534;
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_534;
                                                        }
                                                        v470 = env;
                                                        if (self.findStatic == 0) {
                                                            v507 = NativeSupport.raw(a1);
                                                            // goto LABEL_535;
                                                        }
                                                        v519 = NativeSupport.raw(a1, "a");
                                                        v542 = v458.findStatic();
                                                        // goto LABEL_534;
                                                        v460 = env;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_527;
                                                        }
                                                        v474 = NativeSupport.raw(a1, 2, Class.class, 0, v519, v468);
                                                        if (Long.class == 0) {
                                                            // goto LABEL_534;
                                                        }
                                                        v456 = env;
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_538;
                                                        }
                                                        v479 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                        v474[0] = v479;
                                                        v474[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_534;
                                                        }
                                                        v482 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_534;
                                                        }
                                                        v460 = env;
                                                        if (Object.class == 0) {
                                                            // goto LABEL_527;
                                                        }
                                                        v484 = NativeSupport.raw(a1, 3, Object.class, 0, v474);
                                                        v484[0] = v458;
                                                        v485 = &aBxes[3];
                                                        v484[1] = v485;
                                                        v484[2] = v482;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_534;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_534;
                                                        }
                                                        v553 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_534;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_534;
                                                        }
                                                        v553 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_534;
                                                        }
                                                        v490 = NewGlobalRef(v553);
                                                        v553 = sub_46EF4360ED20(a1, 27478, v490);
                                                    }
                                                    v460 = env;
                                                    v492 = NativeSupport.raw(a1, 2, Object.class, 0);
                                                    if (Long.class == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (Long.class == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (Long.valueOf == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    v498 = Long.valueOf();
                                                    v492[0] = v498;
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_534;
                                                    }
                                                    v499 = Long.valueOf();
                                                    v492[1] = v499;
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (InternalUtil.invokeSpread == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    v503 = InternalUtil.invokeSpread();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (Priority.class == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (self.ordinal == 0) {
                                                        // goto LABEL_534;
                                                    }
                                                    if (v503 == 0) {
                                                        // goto LABEL_529;
                                                    }
                                                    v505 = NativeSupport.raw(a1, nq.class, nq.b);
                                                    if ((NativeSupport.raw(a1, nq.class, nq.b)) != 0) {
                                                        v506 = NativeSupport.raw(a1, nq.class, nq.b).length;
                                                        if ((((int)(v503.ordinal())) < v506) && (((int)(v503.ordinal())) >= 0)) {
                                                            NativeSupport.setIntArrayRegion(v505, (int)(v503.ordinal()), 1, &0x4D34E0F0E856173D);
                                                            // goto LABEL_4;
                                                        }
                                                        // label LABEL_532:
                                                        v456 = env;
                                                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                                                        // goto LABEL_534;
                                                        // label LABEL_538:
                                                        v507 = NativeSupport.raw(a1);
                                                        // label LABEL_535:
                                                        v216 = env;
                                                        if ((NativeSupport.raw(a1, v507, NoSuchFieldError.class)) != 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_540;
                                                        // goto LABEL_539;
                                                    }
                                                    // label LABEL_529:
                                                    // goto LABEL_532;
                                                    // label LABEL_534:
                                                    v507 = NativeSupport.exceptionOccurred();
                                                    // goto LABEL_535;
                                                    // label LABEL_527:
                                                    v507 = NativeSupport.raw(a1);
                                                    // goto LABEL_535;
                                                }
                                                // label LABEL_470:
                                                v397 = env;
                                                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                                                // goto LABEL_472;
                                                // label LABEL_528:
                                                v447 = NativeSupport.raw(a1);
                                                // label LABEL_473:
                                                v216 = env;
                                                if ((NativeSupport.raw(a1, v447, NoSuchFieldError.class)) != 0) {
                                                    // goto LABEL_476;
                                                }
                                                // label LABEL_540:
                                                Throw(v447);
                                                // goto LABEL_4;
                                                // label LABEL_539:
                                                NativeSupport.raw(a1);
                                                // goto LABEL_540;
                                            }
                                            // label LABEL_467:
                                            // goto LABEL_470;
                                            // label LABEL_472:
                                            v447 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_473;
                                            // label LABEL_465:
                                            v447 = NativeSupport.raw(a1);
                                            // goto LABEL_473;
                                        }
                                        v365 = NativeSupport.raw(a1, 3, Object.class, 0, v355);
                                        v365[0] = v340;
                                        v366 = &aBxes[3];
                                        v365[1] = v366;
                                        v365[2] = v363;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_410;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_410;
                                        }
                                        v553 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_410;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_410;
                                        }
                                        v553 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_410;
                                        }
                                        v371 = NewGlobalRef(v553);
                                        v553 = sub_46EF4360ED20(a1, 27475, v371);
                                    }
                                    v342 = env;
                                    v373 = NativeSupport.raw(a1, 2, Object.class, 0);
                                    if (Long.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_410;
                                    }
                                    v379 = Long.valueOf();
                                    v373[0] = v379;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_410;
                                    }
                                    v380 = Long.valueOf();
                                    v373[1] = v380;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_410;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_410;
                                    }
                                    v384 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_410;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_410;
                                    }
                                    if (Priority.class == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (self.ordinal == 0) {
                                        // goto LABEL_410;
                                    }
                                    if (v384 == 0) {
                                        // goto LABEL_405;
                                    }
                                    if (v447 != 0) {
                                        if ((((int)(v384.ordinal())) < v447.length) && (((int)(v384.ordinal())) >= 0)) {
                                            NativeSupport.setIntArrayRegion(v447, (int)(v384.ordinal()), 1, &4);
                                            // goto LABEL_414;
                                        }
                                        // label LABEL_408:
                                        v338 = env;
                                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                                        // goto LABEL_410;
                                        // label LABEL_466:
                                        v388 = NativeSupport.raw(a1);
                                        // goto LABEL_411;
                                    }
                                    // label LABEL_405:
                                    // goto LABEL_408;
                                    // label LABEL_410:
                                    v388 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_411;
                                    // goto LABEL_403;
                                }
                                v306 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
                                v306[0] = v281;
                                v307 = &aBxes[3];
                                v306[1] = v307;
                                v306[2] = v304;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_348;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_348;
                                }
                                v553 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_348;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_348;
                                }
                                v553 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_348;
                                }
                                v312 = NewGlobalRef(v553);
                                v553 = sub_46EF4360ED20(a1, 27473, v312);
                            }
                            v283 = env;
                            v314 = NativeSupport.raw(a1, 2, Object.class, 0);
                            if (Long.class == 0) {
                                // goto LABEL_348;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_348;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_348;
                            }
                            v320 = Long.valueOf();
                            v314[0] = v320;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_348;
                            }
                            v321 = Long.valueOf();
                            v314[1] = v321;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_348;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_348;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_348;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_348;
                            }
                            v325 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_348;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_348;
                            }
                            if (Priority.class == 0) {
                                // goto LABEL_348;
                            }
                            if (self.ordinal == 0) {
                                // goto LABEL_348;
                            }
                            if (v325 == 0) {
                                // goto LABEL_343;
                            }
                            if (v447 != 0) {
                                if ((((int)(v325.ordinal())) < v447.length) && (((int)(v325.ordinal())) >= 0)) {
                                    NativeSupport.setIntArrayRegion(v447, (int)(v325.ordinal()), 1, &3);
                                    // goto LABEL_352;
                                }
                                // label LABEL_346:
                                v279 = env;
                                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                                // goto LABEL_348;
                                // label LABEL_404:
                                v329 = NativeSupport.raw(a1);
                                // goto LABEL_349;
                            }
                            // label LABEL_343:
                            // goto LABEL_346;
                            // label LABEL_348:
                            v329 = NativeSupport.exceptionOccurred();
                            // goto LABEL_349;
                            // goto LABEL_341;
                        }
                        v247 = NativeSupport.raw(a1, 3, Object.class, 0, v237);
                        v247[0] = v222;
                        v248 = &aBxes[3];
                        v247[1] = v248;
                        v247[2] = v245;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_286;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_286;
                        }
                        v553 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_286;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_286;
                        }
                        v553 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_286;
                        }
                        v253 = NewGlobalRef(v553);
                        v553 = sub_46EF4360ED20(a1, 27470, v253);
                    }
                    v224 = env;
                    v255 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_286;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_286;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_286;
                    }
                    v261 = Long.valueOf();
                    v255[0] = v261;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_286;
                    }
                    v262 = Long.valueOf();
                    v255[1] = v262;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_286;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_286;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_286;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_286;
                    }
                    v266 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_286;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_286;
                    }
                    if (Priority.class == 0) {
                        // goto LABEL_286;
                    }
                    if (self.ordinal == 0) {
                        // goto LABEL_286;
                    }
                    if (v266 == 0) {
                        // goto LABEL_281;
                    }
                    if (v447 != 0) {
                        if ((((int)(v266.ordinal())) < v447.length) && (((int)(v266.ordinal())) >= 0)) {
                            NativeSupport.setIntArrayRegion(v447, (int)(v266.ordinal()), 1, &2);
                            // goto LABEL_290;
                        }
                        // label LABEL_284:
                        v220 = env;
                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                        // goto LABEL_286;
                        // label LABEL_342:
                        v270 = NativeSupport.raw(a1);
                        // goto LABEL_287;
                    }
                    // label LABEL_281:
                    // goto LABEL_284;
                    // label LABEL_286:
                    v270 = NativeSupport.exceptionOccurred();
                    // goto LABEL_287;
                    // goto LABEL_279;
                }
                v179 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
                v179[0] = v154;
                v180 = &aBxes[3];
                v179[1] = v180;
                v179[2] = v177;
                if (InternalUtil.class == 0) {
                    // goto LABEL_224;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_224;
                }
                v553 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_224;
                }
                v553 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                v185 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(a1, 27468, v185);
            }
            v156 = env;
            v187 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_224;
            }
            if (Long.class == 0) {
                // goto LABEL_224;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_224;
            }
            v193 = Long.valueOf();
            v187[0] = v193;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            v194 = Long.valueOf();
            v187[1] = v194;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_224;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_224;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_224;
            }
            v198 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (Priority.class == 0) {
                // goto LABEL_224;
            }
            if (self.ordinal == 0) {
                // goto LABEL_224;
            }
            if (v198 == 0) {
                // goto LABEL_213;
            }
            if (v447 != 0) {
                if ((((int)(v198.ordinal())) < v447.length) && (((int)(v198.ordinal())) >= 0)) {
                    NativeSupport.setIntArrayRegion(v447, (int)(v198.ordinal()), 1, &1);
                    // goto LABEL_228;
                }
                // label LABEL_222:
                v152 = env;
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                // goto LABEL_224;
                // label LABEL_280:
                v206 = NativeSupport.raw(a1);
                // goto LABEL_225;
            }
            // label LABEL_213:
            // goto LABEL_222;
            // label LABEL_224:
            v206 = NativeSupport.exceptionOccurred();
            // goto LABEL_225;
            // goto LABEL_212;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
