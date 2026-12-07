package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/zX
public class zX {

    static int[] r; // [I
    private static Object[] a; // [Ljava/lang/Object;
    private static String[] b; // [Ljava/lang/String;

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef43527ba0  ((JJ)I)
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
        if (zX.class == 0) {
            // goto LABEL_138;
        }
        if (zX.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (zX.b == 0) {
            // goto LABEL_135;
        }
        if (v6 >= zX.b.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (zX.b[0] != 0) {
            // goto LABEL_7;
        }
        if (zX.class == 0) {
            // goto LABEL_138;
        }
        if (zX.a == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (zX.a == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= zX.a.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((zX.a[0] != 0) && ((zX.a[0] instanceof String) != 0)) {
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
                    v62 = ((-23) + ((v5 >> 35) & 0x7F)) + ((((-23) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = zX.a[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (zX.a[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = zX.a[0].toCharArray();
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
                        if (zX.class == 0) {
                            break;
                        }
                        if (zX.b == 0) {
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
                        if (zX.b == 0) {
                            // goto LABEL_135;
                        }
                        zX.b[(int)v6] = v50;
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

    // native EA: 0x46ef43528bf0  (()V)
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
            Object[] v89 = new Object[6];
            Object[] v98 = new Object[7];

        if (((int)(NativeSupport.raw(873, v51))) != 0) {
            if (zX.a != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v14 = NativeSupport.newString(&0x2B001D000A0043);
            v51 = v14.intern();
            v16 = NewGlobalRef(v51);
            v51 = sub_46EF4360ED20(env, 873, v16);
            if (zX.a != 0) {
                // label LABEL_7:
                zX.a[0] = v51;
                if (((int)(NativeSupport.raw(874, v50))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v18 = NativeSupport.newString(&0x25004D00310072);
                    v50 = v18.intern();
                    v20 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 874, v20);
                }
                zX.a[1] = v50;
                if (((int)(NativeSupport.raw(875, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v21 = NativeSupport.newString(stack);
                    v49 = v21.intern();
                    v23 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 875, v23);
                }
                zX.a[2] = v49;
                if (((int)(NativeSupport.raw(876, v48))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v24 = NativeSupport.newString(&0x10007300470004);
                    v48 = v24.intern();
                    v26 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 876, v26);
                }
                zX.a[3] = v48;
                if (((int)(NativeSupport.raw(877, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v27 = NativeSupport.newString(stack);
                    v47 = v27.intern();
                    v29 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 877, v29);
                }
                zX.a[4] = v47;
                if (((int)(NativeSupport.raw(878, v46))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v30 = NativeSupport.newString(&0xC000D00350076);
                    v46 = v30.intern();
                    v32 = NewGlobalRef(v46);
                    v46 = sub_46EF4360ED20(env, 878, v32);
                }
                zX.a[5] = v46;
                if (((int)(NativeSupport.raw(879, v45))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(&0x15005B007F0078);
                    v45 = v33.intern();
                    v35 = NewGlobalRef(v45);
                    v45 = sub_46EF4360ED20(env, 879, v35);
                }
                zX.a[6] = v45;
                if (((int)(NativeSupport.raw(880, v44))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v36 = NativeSupport.newString(&0x1A001C007A0064);
                    v44 = v36.intern();
                    v38 = NewGlobalRef(v44);
                    v44 = sub_46EF4360ED20(env, 880, v38);
                }
                zX.a[7] = v44;
                if (((int)(NativeSupport.raw(881, v43))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x48003C001F0017);
                    v43 = v39.intern();
                    v41 = NewGlobalRef(v43);
                    v43 = sub_46EF4360ED20(env, 881, v41);
                }
                zX.a[8] = v43;
                return;
            }
        }
    }

    // native EA: 0x46ef435299f0  ((JJ)Ljava/lang/Class;)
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

        v53 = zX.a(arg0);
        v54 = v53;
        if (zX.a == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= zX.a.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((zX.a[0] == 0) || (v15 = zX.a[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((zX.a[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (zX.class == 0) {
            // goto LABEL_41;
        }
        if (zX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (zX.b == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, zX.class, zX.b);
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
        if (zX.class == 0) {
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
        if (zX.class == 0) {
            // goto LABEL_41;
        }
        if (zX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, zX.class, zX.a);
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

    // native EA: 0x46ef4352a1d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4352a650  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (zX.class == 0) {
            // goto LABEL_4;
        }
        if (zX.a == 0) {
            // goto LABEL_4;
        }
        v30 = zX.a(arg0);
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
                if (zX.class == 0) {
                    // goto LABEL_4;
                }
                if (zX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = zX.b(v30);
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

    // native EA: 0x46ef4352aa30  ((JJ)Ljava/lang/reflect/Field;)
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

        if (zX.class == 0) {
            // goto LABEL_4;
        }
        if (zX.a == 0) {
            // goto LABEL_4;
        }
        v150 = zX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zX.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (zX.a == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= zX.a.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (zX.a[0] != 0) {
            v16 = zX.a[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (zX.b == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (zX.b == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < zX.b.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (zX.b[0] != 0) {
                        v150 = zX.b[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (zX.b[0] != 0) {
                            v150 = zX.b[0].substring(v151);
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
                            if (zX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (zX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = zX.b(v150);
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
                            if (zX.b[0] != 0) {
                                v150 = zX.b[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (zX.b[0] != 0) {
                                    v150 = zX.b[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (zX.b[0] != 0) {
                                        v150 = zX.b[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = zX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (zX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = zX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (zX.a == 0) {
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
                                                if (zX.a == 0) {
                                                    // goto LABEL_182;
                                                }
                                                zX.a[(int)v151] = v124;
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
                                                        if (zX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (zX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = zX.b(v150);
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
                                            if (zX.b[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = zX.b[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(883, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 883, v94);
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
                                                if (((int)(NativeSupport.raw(884, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 884, v148);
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
                                            if (zX.b[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = zX.b[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = zX.b[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (zX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (zX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = zX.b(&0x86F878A3C821);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = zX.b[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (zX.class == 0) {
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
        v108 = zX.a[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (zX.a[0] == 0) {
            // goto LABEL_182;
        }
        v150 = zX.a[0].getKey();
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

    // native EA: 0x46ef4352ca40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4352d1c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (zX.class == 0) {
            // goto LABEL_4;
        }
        if (zX.a == 0) {
            // goto LABEL_4;
        }
        v37 = zX.a(arg0);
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
                if (zX.class == 0) {
                    // goto LABEL_4;
                }
                if (zX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = zX.b(v37);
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

    // native EA: 0x46ef4352d620  ((JJ)Ljava/lang/reflect/Method;)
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

        if (zX.class == 0) {
            // goto LABEL_4;
        }
        if (zX.a == 0) {
            // goto LABEL_4;
        }
        v315 = zX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zX.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (zX.a == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= zX.a.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((zX.a[0] == 0) || (v16 = zX.a[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = zX.a[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (zX.a[0] != 0) {
                v315 = zX.a[0].getKey();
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
        if (zX.class == 0) {
            // goto LABEL_4;
        }
        if (zX.b == 0) {
            // goto LABEL_4;
        }
        v315 = zX.b(v315);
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
                if (zX.class == 0) {
                    // goto LABEL_4;
                }
                if (zX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = zX.b(v315);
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
        if (zX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (zX.a == 0) {
                // goto LABEL_4;
            }
            v315 = zX.a(&AbstractMap.SimpleImmutableEntry.b[0]);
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
            if (((int)(NativeSupport.raw(886, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 886, v105);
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
                v315 = zX.b(&0x86F878A3C821);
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
                            if (zX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (zX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = zX.b(v315);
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
                        if (zX.a == 0) {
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
                        if (zX.a == 0) {
                            // goto LABEL_289;
                        }
                        zX.a[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(887, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 887, v172);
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
                        if (((int)(NativeSupport.raw(888, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 888, v197);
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
                        if (zX.a[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = zX.a[0].getName();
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
                        if (zX.a[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = zX.a[0].getName();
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
                                if (((int)(NativeSupport.raw(889, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 889, v223);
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
                        if (zX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (zX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = zX.b(&0x86F878A3C821);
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
            if (zX.class == 0) {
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

    // native EA: 0x46ef43530b40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 205) {
            if ((((int)v138) != 82) && (((int)v138) != 121)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 236) || (((int)v138) == 206)) {
            // label LABEL_11:
            if (zX.class == 0) {
                // goto LABEL_22;
            }
            if (zX.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (zX.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, zX.class, zX.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (zX.a == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, zX.class, zX.a);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (zX.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, zX.class, zX.a, arg4);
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
                        case 236:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 206:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 82:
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
        if (zX.class == 0) {
            // goto LABEL_22;
        }
        if (zX.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, zX.class, zX.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (zX.a == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, zX.class, zX.a);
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
        if (zX.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, zX.class, zX.a, arg4);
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
                                if (v138 == 211) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 246) {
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
        if (((int)(NativeSupport.raw(890, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 890, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(891, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 891, v110);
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
        if (((int)(NativeSupport.raw(892, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 892, v113);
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

    // native EA: 0x46ef43533b70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = zX.a(arg0);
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

    // native EA: 0x46ef43532990  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (zX.class == 0) {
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
        if (zX.class == 0) {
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
        if (((int)(NativeSupport.raw(893, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 893, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(894, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 894, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(895, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 895, v79);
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
            super.<init>(v86, zX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef43534220  (()V)
    // lift confidence: low
    private static void _58f4f0623eb91c87fb5a78a3285e7424() {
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
            long v52;
            long v53;
            long v58;
            long v59;
            long v64;
            long v65;
            long v69;
            long v71;
            long v78;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v122;
            long v124;
            long v131;
            long v133;
            long v137;
            long v143;
            long v146;
            long v148;
            long v154;
            long v156;
            long v157;
            long v163;
            long v164;
            long v168;
            long v173;
            long v175;
            long v182;
            long v184;
            long v188;
            long v191;
            long v193;
            long v195;
            long v197;
            long v203;
            long v205;
            long v206;
            long v212;
            long v213;
            long v217;
            long v222;
            long v224;
            long v231;
            long v233;
            long v237;
            long v242;
            long v245;
            long v247;
            long v253;
            long v255;
            long v256;
            long v262;
            long v263;
            long v267;
            long v272;
            long v274;
            long v281;
            long v283;
            long v287;
            long v292;
            long v295;
            long v297;
            long v303;
            long v305;
            long v306;
            long v312;
            long v313;
            long v317;
            long v322;
            long v324;
            long v331;
            long v333;
            long v337;
            long v342;
            long v345;
            long v347;
            long v353;
            long v375;
            long v376;
            long v378;
            long v379;
            long v380;
            Object[] v381 = new Object[4];
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;

        v390 = Object.lookup();
        if (v390 == 0) {
            // goto LABEL_79;
        }
        v390 = v390.lookupClass();
        v390 = odd.Li(v390);
        v9 = v390 ^ 0x1E52DCCF7DBD;
        v390 = (int)(((v390 ^ 0x1E52DCCF7DBD) >> 32) >>> 32);
        v390 = 9;
        v390 = new Object[(int)v390];
        if (v390 == 0) {
            return;
        }
        zX.a = v390;
        v390 = 9;
        v390 = new String[(int)v390];
        if (v390 == 0) {
            return;
        }
        zX.b = v390;
        zX.a();
        if (((int)(NativeSupport.raw(896, v389))) == 0) {
            v69 = Object.lookup();
            return;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v78 = MethodType.methodType();
            v388 = v69.findStatic();
            return;
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v69;
            v94[1] = "\u00d3";
            v94[2] = v92;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 896, v100);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v30 == 0) {
            // label LABEL_79:
            return;
        }
        v31 = jni_558(a1);
        v390 = v31;
        if (v31 < 0) {
            sub_46EF43746ED0(stack, (int)v390);
            if (v381[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            return;
        }
        v390 = new int[(int)v31];
        if (v390 == 0) {
            return;
        }
        zX.r = v390;
        if (zX.class == 0) {
            // goto LABEL_43;
        }
        if (zX.class == 0) {
            // goto LABEL_43;
        }
        v38 = env;
        if (zX.r == 0) {
            // goto LABEL_358;
        }
        v390 = NativeSupport.raw(a1, zX.class, zX.r);
        if (((int)(NativeSupport.raw(898, v389))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_43;
            }
            if (lookup == 0) {
                // goto LABEL_43;
            }
            v122 = Object.lookup();
            // goto LABEL_43;
            v105 = env;
            if (Class.class == 0) {
                // goto LABEL_180;
            }
            v124 = NativeSupport.raw(a1, 3, Class.class, 0);
            v105 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_180;
            }
            NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
            v105 = env;
            if (String.class == 0) {
                // goto LABEL_180;
            }
            NativeSupport.raw(a1, v124, 1, String.class);
            v105 = env;
            if (MethodType.class == 0) {
                // goto LABEL_180;
            }
            NativeSupport.raw(a1, v124, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_43;
            }
            v131 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            // goto LABEL_43;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_43;
            }
            v133 = env;
            if (self.findStatic == 0) {
                v39 = NativeSupport.raw(a1);
                // goto LABEL_44;
            }
            v375 = NativeSupport.raw(a1, "a");
            v388 = v122.findStatic();
            // goto LABEL_43;
            v105 = env;
            if (Class.class == 0) {
                // goto LABEL_180;
            }
            v137 = NativeSupport.raw(a1, 2, Class.class, 0, v375, v131);
            if (Long.class == 0) {
                // goto LABEL_43;
            }
            v38 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_358;
            }
            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v137[0] = v143;
            v137[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_43;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            v105 = env;
            if (Object.class == 0) {
                // label LABEL_180:
                v39 = NativeSupport.raw(a1);
                // goto LABEL_44;
            }
            v148 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
            v148[0] = v122;
            v148[1] = "\u00ce";
            v148[2] = v146;
            if (InternalUtil.class == 0) {
                // goto LABEL_43;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_43;
            }
            v389 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_43;
            }
            v389 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            v154 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 898, v154);
        }
        v105 = env;
        v106 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_43;
        }
        v112 = Long.valueOf();
        v106[0] = v112;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v113 = Long.valueOf();
        v106[1] = v113;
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
        v117 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (Zu.class == 0) {
            // goto LABEL_43;
        }
        if (self.ordinal == 0) {
            // goto LABEL_43;
        }
        if (v117 == 0) {
            // goto LABEL_355;
        }
        v391 = v117.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v392 = 1;
        if (v390 != 0) {
            if ((((int)v391) < v390.length) && (((int)v391) >= 0)) {
                NativeSupport.setIntArrayRegion(v390, (int)v391, 1, v392);
                // goto LABEL_47;
            }
        } else {
            // label LABEL_355:
        }
        v38 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_43;
        // label LABEL_358:
        v39 = NativeSupport.raw(a1);
        // goto LABEL_44;
        // goto LABEL_180;
        // label LABEL_43:
        v39 = NativeSupport.exceptionOccurred();
        // label LABEL_44:
        v42 = env;
        if (NoSuchFieldError.class == 0) {
            // label LABEL_111:
            NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        if ((NativeSupport.raw(a1, v39, NoSuchFieldError.class)) == 0) {
            // label LABEL_112:
            Throw(v39);
            return;
        }
        // label LABEL_47:
        if (zX.class == 0) {
            // goto LABEL_51;
        }
        if (zX.class == 0) {
            // goto LABEL_51;
        }
        v46 = env;
        v390 = NativeSupport.raw(a1, zX.class, zX.r);
        if (NativeSupport.hasException()) {
            // label LABEL_51:
            v47 = NativeSupport.exceptionOccurred();
            // goto LABEL_52;
        }
        if (((int)(NativeSupport.raw(900, v389))) != 0) {
            // label LABEL_161:
            v156 = env;
            v157 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_51;
            }
            if (Long.class == 0) {
                // goto LABEL_51;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_51;
            }
            v163 = Long.valueOf();
            v157[0] = v163;
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
            v164 = Long.valueOf();
            v157[1] = v164;
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_51;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_51;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_51;
            }
            v168 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
            if (Zu.class == 0) {
                // goto LABEL_51;
            }
            if (self.ordinal == 0) {
                // goto LABEL_51;
            }
            if (v168 == 0) {
                // goto LABEL_360;
            }
            v391 = v168.ordinal();
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
            v392 = 2;
            if (v390 != 0) {
                if ((((int)v391) < v390.length) && (((int)v391) >= 0)) {
                    NativeSupport.setIntArrayRegion(v390, (int)v391, 1, v392);
                    // goto LABEL_55;
                }
            } else {
                // label LABEL_360:
            }
            v46 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_51;
            // goto LABEL_367;
            // label LABEL_228:
            v47 = NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        if (Object.class == 0) {
            // goto LABEL_51;
        }
        if (lookup == 0) {
            // goto LABEL_51;
        }
        v173 = Object.lookup();
        // goto LABEL_51;
        v156 = env;
        if (Class.class == 0) {
            // goto LABEL_228;
        }
        v175 = NativeSupport.raw(a1, 3, Class.class, 0);
        v156 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
        v156 = env;
        if (String.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v175, 1, String.class);
        v156 = env;
        if (MethodType.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v175, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_51;
        }
        v182 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        // goto LABEL_51;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_51;
        }
        v184 = env;
        if (self.findStatic == 0) {
            v47 = NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        v376 = NativeSupport.raw(a1, "a");
        v173.findStatic();
        // goto LABEL_51;
        v156 = env;
        if (Class.class == 0) {
            // goto LABEL_228;
        }
        v188 = NativeSupport.raw(a1, 2, Class.class, 0, v376, v182);
        if (Long.class == 0) {
            // goto LABEL_51;
        }
        v46 = env;
        v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v188[0] = v191;
        v193 = env;
        NativeSupport.raw(a1, v188, 1, Long.TYPE);
        if (MethodType.class == 0) {
            // goto LABEL_51;
        }
        v195 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        v156 = env;
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        v197 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
        v197[0] = v173;
        v197[1] = "\u00ce";
        v197[2] = v195;
        if (InternalUtil.class == 0) {
            // goto LABEL_51;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_51;
        }
        v389 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_51;
        }
        v389 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        v203 = NewGlobalRef(v389);
        v389 = sub_46EF4360ED20(a1, 900, v203);
        // goto LABEL_161;
        // label LABEL_367:
        v47 = NativeSupport.raw(a1);
        // label LABEL_52:
        v42 = env;
        if (NoSuchFieldError.class == 0) {
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1, v47, NoSuchFieldError.class)) == 0) {
            // goto LABEL_112;
        }
        // label LABEL_55:
        if (zX.class == 0) {
            // goto LABEL_59;
        }
        if (zX.class == 0) {
            // goto LABEL_59;
        }
        v52 = env;
        v390 = NativeSupport.raw(a1, zX.class, zX.r);
        if (NativeSupport.hasException()) {
            // label LABEL_59:
            v53 = NativeSupport.exceptionOccurred();
            // goto LABEL_60;
        }
        if (((int)(NativeSupport.raw(903, v389))) != 0) {
            // label LABEL_209:
            v205 = env;
            v206 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_59;
            }
            v212 = Long.valueOf();
            v206[0] = v212;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v213 = Long.valueOf();
            v206[1] = v213;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v217 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (Zu.class == 0) {
                // goto LABEL_59;
            }
            if (self.ordinal == 0) {
                // goto LABEL_59;
            }
            if (v217 == 0) {
                // goto LABEL_361;
            }
            v391 = v217.ordinal();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v392 = 3;
            if (v390 != 0) {
                if ((((int)v391) < v390.length) && (((int)v391) >= 0)) {
                    NativeSupport.setIntArrayRegion(v390, (int)v391, 1, v392);
                    // goto LABEL_63;
                }
            } else {
                // label LABEL_361:
            }
            v52 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_59;
            // goto LABEL_371;
            // label LABEL_276:
            v53 = NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        if (Object.class == 0) {
            // goto LABEL_59;
        }
        if (lookup == 0) {
            // goto LABEL_59;
        }
        v222 = Object.lookup();
        // goto LABEL_59;
        v205 = env;
        if (Class.class == 0) {
            // goto LABEL_276;
        }
        v224 = NativeSupport.raw(a1, 3, Class.class, 0);
        v205 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_276;
        }
        NativeSupport.raw(a1, v224, 0, MethodHandles.Lookup.class);
        v205 = env;
        if (String.class == 0) {
            // goto LABEL_276;
        }
        NativeSupport.raw(a1, v224, 1, String.class);
        v205 = env;
        if (MethodType.class == 0) {
            // goto LABEL_276;
        }
        NativeSupport.raw(a1, v224, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_59;
        }
        v231 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        // goto LABEL_59;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_59;
        }
        v233 = env;
        if (self.findStatic == 0) {
            v53 = NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        v378 = NativeSupport.raw(a1, "a");
        v388 = v222.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (Zu.class == 0) {
            // goto LABEL_59;
        }
        v205 = env;
        if (Class.class == 0) {
            // goto LABEL_276;
        }
        v237 = NativeSupport.raw(a1, 2, Class.class, 0, v378, v231);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        v52 = env;
        v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v237[0] = v242;
        v237[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_59;
        }
        v245 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v205 = env;
        if (Object.class == 0) {
            // goto LABEL_276;
        }
        v247 = NativeSupport.raw(a1, 3, Object.class, 0, v237);
        v247[0] = v222;
        v247[1] = "\u00ce";
        v247[2] = v245;
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_59;
        }
        v389 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_59;
        }
        v389 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v253 = NewGlobalRef(v389);
        v389 = sub_46EF4360ED20(a1, 903, v253);
        // goto LABEL_209;
        // label LABEL_371:
        v53 = NativeSupport.raw(a1);
        // label LABEL_60:
        v42 = env;
        if (NoSuchFieldError.class == 0) {
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1, v53, NoSuchFieldError.class)) == 0) {
            // goto LABEL_112;
        }
        // label LABEL_63:
        if (zX.class == 0) {
            // goto LABEL_67;
        }
        if (zX.class == 0) {
            // goto LABEL_67;
        }
        v58 = env;
        if (zX.r == 0) {
            // goto LABEL_375;
        }
        v390 = NativeSupport.raw(a1, zX.class, zX.r);
        if (NativeSupport.hasException()) {
            // label LABEL_67:
            v59 = NativeSupport.exceptionOccurred();
            // goto LABEL_68;
        }
        if (((int)(NativeSupport.raw(905, v389))) != 0) {
            // label LABEL_257:
            v255 = env;
            v256 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_67;
            }
            if (Long.class == 0) {
                // goto LABEL_67;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_67;
            }
            v262 = Long.valueOf();
            v256[0] = v262;
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            v263 = Long.valueOf();
            v256[1] = v263;
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_67;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_67;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_67;
            }
            v267 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            if (Zu.class == 0) {
                // goto LABEL_67;
            }
            if (self.ordinal == 0) {
                // goto LABEL_67;
            }
            if (v267 == 0) {
                // goto LABEL_362;
            }
            v391 = v267.ordinal();
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            v392 = 4;
            if (v390 != 0) {
                if ((((int)v391) < v390.length) && (((int)v391) >= 0)) {
                    NativeSupport.setIntArrayRegion(v390, (int)v391, 1, v392);
                    // goto LABEL_71;
                }
            } else {
                // label LABEL_362:
            }
            v58 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_67;
            // goto LABEL_375;
            // label LABEL_324:
            v59 = NativeSupport.raw(a1);
            // goto LABEL_68;
        }
        if (Object.class == 0) {
            // goto LABEL_67;
        }
        if (lookup == 0) {
            // goto LABEL_67;
        }
        v272 = Object.lookup();
        // goto LABEL_67;
        v255 = env;
        if (Class.class == 0) {
            // goto LABEL_324;
        }
        v274 = NativeSupport.raw(a1, 3, Class.class, 0);
        v255 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v274, 0, MethodHandles.Lookup.class);
        v255 = env;
        if (String.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v274, 1, String.class);
        v255 = env;
        if (MethodType.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v274, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_67;
        }
        v281 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        // goto LABEL_67;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_67;
        }
        v283 = env;
        v379 = NativeSupport.raw(a1, "a");
        v388 = v272.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (Zu.class == 0) {
            // goto LABEL_67;
        }
        v255 = env;
        if (Class.class == 0) {
            // goto LABEL_324;
        }
        v287 = NativeSupport.raw(a1, 2, Class.class, 0, v379, v281);
        if (Long.class == 0) {
            // goto LABEL_67;
        }
        v58 = env;
        v292 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v287[0] = v292;
        v287[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_67;
        }
        v295 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        v255 = env;
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        v297 = NativeSupport.raw(a1, 3, Object.class, 0, v287);
        v297[0] = v272;
        v297[1] = "\u00ce";
        v297[2] = v295;
        if (InternalUtil.class == 0) {
            // goto LABEL_67;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_67;
        }
        v389 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_67;
        }
        v389 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        v303 = NewGlobalRef(v389);
        v389 = sub_46EF4360ED20(a1, 905, v303);
        // goto LABEL_257;
        // label LABEL_375:
        v59 = NativeSupport.raw(a1);
        // goto LABEL_68;
        v59 = NativeSupport.raw(a1);
        // label LABEL_68:
        v42 = env;
        if (NoSuchFieldError.class == 0) {
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1, v59, NoSuchFieldError.class)) == 0) {
            // goto LABEL_112;
        }
        // label LABEL_71:
        if (zX.class == 0) {
            // goto LABEL_75;
        }
        if (zX.class == 0) {
            // goto LABEL_75;
        }
        v64 = env;
        if (zX.r == 0) {
            // goto LABEL_381;
        }
        v390 = NativeSupport.raw(a1, zX.class, zX.r);
        if (NativeSupport.hasException()) {
            // label LABEL_75:
            v65 = NativeSupport.exceptionOccurred();
            // goto LABEL_76;
        }
        if (((int)(NativeSupport.raw(907, v389))) != 0) {
            // label LABEL_305:
            v305 = env;
            v306 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_75;
            }
            if (Long.class == 0) {
                // goto LABEL_75;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_75;
            }
            v312 = Long.valueOf();
            v306[0] = v312;
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            v313 = Long.valueOf();
            v306[1] = v313;
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_75;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_75;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_75;
            }
            v317 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (Zu.class == 0) {
                // goto LABEL_75;
            }
            if (self.ordinal == 0) {
                // goto LABEL_75;
            }
            if (v317 == 0) {
                // goto LABEL_377;
            }
            v391 = v317.ordinal();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            v392 = 5;
            if (v390 != 0) {
                if ((((int)v391) < v390.length) && (((int)v391) >= 0)) {
                    NativeSupport.setIntArrayRegion(v390, (int)v391, 1, v392);
                    return;
                }
            } else {
                // label LABEL_377:
            }
            v64 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_75;
            // goto LABEL_381;
            // label LABEL_352:
            v65 = NativeSupport.raw(a1);
            // goto LABEL_76;
        }
        if (Object.class == 0) {
            // goto LABEL_75;
        }
        if (lookup == 0) {
            // goto LABEL_75;
        }
        v322 = Object.lookup();
        // goto LABEL_75;
        v305 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v324 = NativeSupport.raw(a1, 3, Class.class, 0);
        v305 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v324, 0, MethodHandles.Lookup.class);
        v305 = env;
        if (String.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v324, 1, String.class);
        v305 = env;
        if (MethodType.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v324, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_75;
        }
        v331 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        // goto LABEL_75;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_75;
        }
        v333 = env;
        v380 = NativeSupport.raw(a1, "a");
        v388 = v322.findStatic();
        // goto LABEL_75;
        v305 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v337 = NativeSupport.raw(a1, 2, Class.class, 0, v380, v331);
        if (Long.class == 0) {
            // goto LABEL_75;
        }
        v64 = env;
        v342 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v337[0] = v342;
        v337[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_75;
        }
        v345 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        v305 = env;
        if (Object.class == 0) {
            // goto LABEL_352;
        }
        v347 = NativeSupport.raw(a1, 3, Object.class, 0, v337);
        v347[0] = v322;
        v347[1] = "\u00ce";
        v347[2] = v345;
        if (InternalUtil.class == 0) {
            // goto LABEL_75;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_75;
        }
        v389 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_75;
        }
        v389 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        v353 = NewGlobalRef(v389);
        v389 = sub_46EF4360ED20(a1, 907, v353);
        // goto LABEL_305;
        // label LABEL_381:
        v65 = NativeSupport.raw(a1);
        // goto LABEL_76;
        v65 = NativeSupport.raw(a1);
        // label LABEL_76:
        v42 = env;
        if (NoSuchFieldError.class == 0) {
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1, v65, NoSuchFieldError.class)) == 0) {
            // goto LABEL_112;
        }
    }

}
