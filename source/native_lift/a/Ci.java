package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Ci
public class Ci {

    private static Set o; // Ljava/util/Set;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public Ci() {
        // non-native constructor; body in original jar
    }

    public static String l(sG arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static boolean a(String arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static Optional lambda$mob$1(sG arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Optional lambda$mob$0(sG arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    private static Pl a(Pl arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static String a(byte[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static String a(int arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static int a(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static void a() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef37585d90  ((JJ)Ljava/lang/Class;)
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

        v53 = Ci.a(arg0);
        v54 = v53;
        if (Ci.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Ci.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Ci.e[0] == 0) || (v15 = Ci.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Ci.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Ci.class == 0) {
            // goto LABEL_41;
        }
        if (Ci.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Ci.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Ci.class, Ci.f);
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
        if (Ci.class == 0) {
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
        if (Ci.class == 0) {
            // goto LABEL_41;
        }
        if (Ci.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Ci.class, Ci.e);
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

    private static Field a(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef375865a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Ci.class == 0) {
            // goto LABEL_4;
        }
        if (Ci.a == 0) {
            // goto LABEL_4;
        }
        v30 = Ci.a(arg0);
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
                if (Ci.class == 0) {
                    // goto LABEL_4;
                }
                if (Ci.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Ci.b(v30);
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

    // native EA: 0x46ef37586980  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Ci.class == 0) {
            // goto LABEL_4;
        }
        if (Ci.a == 0) {
            // goto LABEL_4;
        }
        v150 = Ci.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ci.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Ci.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Ci.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Ci.e[0] != 0) {
            v16 = Ci.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Ci.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Ci.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Ci.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Ci.f[0] != 0) {
                        v150 = Ci.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Ci.f[0] != 0) {
                            v150 = Ci.f[0].substring(v151);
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
                            if (Ci.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Ci.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Ci.b(v150);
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
                            if (Ci.f[0] != 0) {
                                v150 = Ci.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Ci.f[0] != 0) {
                                    v150 = Ci.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Ci.f[0] != 0) {
                                        v150 = Ci.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Ci.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Ci.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Ci.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Ci.e == 0) {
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
                                                if (Ci.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Ci.e[(int)v151] = v124;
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
                                                        if (Ci.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Ci.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Ci.b(v150);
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
                                            if (Ci.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Ci.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(86271, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 86271, v94);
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
                                                if (((int)(NativeSupport.raw(86272, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 86272, v148);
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
                                            if (Ci.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Ci.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Ci.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Ci.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Ci.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Ci.b(&0x1C4A4B7C47829);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Ci.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Ci.class == 0) {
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
        v108 = Ci.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Ci.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Ci.e[0].getKey();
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

    private static Method a(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37588990  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Ci.class == 0) {
            // goto LABEL_4;
        }
        if (Ci.a == 0) {
            // goto LABEL_4;
        }
        v37 = Ci.a(arg0);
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
                if (Ci.class == 0) {
                    // goto LABEL_4;
                }
                if (Ci.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Ci.b(v37);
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

    // native EA: 0x46ef37588df0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Ci.class == 0) {
            // goto LABEL_4;
        }
        if (Ci.a == 0) {
            // goto LABEL_4;
        }
        v315 = Ci.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ci.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Ci.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Ci.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Ci.e[0] == 0) || (v16 = Ci.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Ci.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Ci.e[0] != 0) {
                v315 = Ci.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (Ci.class == 0) {
            // goto LABEL_4;
        }
        if (Ci.b == 0) {
            // goto LABEL_4;
        }
        v315 = Ci.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (Ci.class == 0) {
                    // goto LABEL_4;
                }
                if (Ci.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Ci.b(v315);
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
        if (Ci.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Ci.a == 0) {
                // goto LABEL_4;
            }
            v315 = Ci.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(86273, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 86273, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Ci.b(&0x1C4A4B7C47829);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (Ci.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Ci.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Ci.b(v315);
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
                        if (Ci.e == 0) {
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
                        if (Ci.e == 0) {
                            // goto LABEL_289;
                        }
                        Ci.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(86276, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 86276, v172);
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
                        if (((int)(NativeSupport.raw(86278, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 86278, v197);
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
                        if (Ci.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Ci.e[0].getName();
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
                        if (Ci.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Ci.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(86279, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 86279, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (Ci.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Ci.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Ci.b(&0x1C4A4B7C47829);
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
            if (Ci.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3758c470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Ci.class == 0) {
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
        if (Ci.class == 0) {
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
        if (((int)(NativeSupport.raw(86274, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 86274, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(86275, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 86275, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(86277, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 86277, v79);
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
            super.<init>(v86, Ci.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3758d680  (()V)
    // lift confidence: low
    private static void _44c0207ea22d413f5626ba8730567127() {
            long v23;
            long v28;
            long v33;
            long v37;
            long v45;
            long v47;
            long v48;
            long v50;
            int v52;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v82;
            int v85;
            int v90;
            long v91;
            long v101;
            long v102;
            long v104;
            long v106;
            long v108;
            long v113;
            long v114;
            int v115;
            long v118;
            int v124;
            long v125;
            long v127;
            int v131;
            long v132;
            int v137;
            long v144;
            long v150;
            long v152;
            long v159;
            long v164;
            long v174;
            long v176;
            long v182;
            long v184;
            long v188;
            long v192;
            long v196;
            long v198;
            long v200;
            long v207;
            long v212;
            long v222;
            long v224;
            long v228;
            long v230;
            long v234;
            long v238;
            long v242;
            long v244;
            long v246;
            long v253;
            long v258;
            long v268;
            long v270;
            long v274;
            long v276;
            long v280;
            long v284;
            long v288;
            long v290;
            long v292;
            long v299;
            long v304;
            long v314;
            long v316;
            long v320;
            long v322;
            long v326;
            long v330;
            long v334;
            long v336;
            long v338;
            long v345;
            long v350;
            long v360;
            long v362;
            long v366;
            long v368;
            long v372;
            long v376;
            long v380;
            long v382;
            long v384;
            long v391;
            long v396;
            long v406;
            long v408;
            long v412;
            long v414;
            long v418;
            long v422;
            long v426;
            long v428;
            long v430;
            long v437;
            long v442;
            long v452;
            long v454;
            long v458;
            long v460;
            long v464;
            long v468;
            long v472;
            long v494;
            long v496;
            byte v498;
            byte v499;
            int v503;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;
            int v535;
            Object[] v536 = new Object[2];
            Object[] v538 = new Object[6];
            Object[] v539 = new Object[20];
            Object[] v541 = new Object[69];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v496 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v496 == 0) {
            // goto LABEL_455;
        }
        v496 = v496.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.fh == 0) {
            // goto LABEL_4;
        }
        v496 = odd.fh(v496);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ci.class == 0) {
            // goto LABEL_4;
        }
        if (Ci.a == 0) {
            // goto LABEL_4;
        }
        Ci.a = v496;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v503 = Ci.a;
        *((v503) + 1) = Ci.a ^ 0x1936A4A28B27;
        v496 = (int)(((Ci.a ^ 0x1936A4A28B27) >> 32) >>> 32);
        v496 = 12;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v496 = new Object[(int)v496];
        if (v496 == 0) {
            // goto LABEL_4;
        }
        if (Ci.e == 0) {
            // goto LABEL_4;
        }
        Ci.e = v496;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v496 = 12;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v496 = new String[(int)v496];
        if (v496 == 0) {
            // goto LABEL_4;
        }
        if (Ci.f == 0) {
            // goto LABEL_4;
        }
        Ci.f = v496;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ci.a == 0) {
            // goto LABEL_4;
        }
        Ci.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v23 = new HashMap();
        if (v23 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v23 == 0) {
            // goto LABEL_455;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ci.class == 0) {
            // goto LABEL_4;
        }
        if (Ci.d == 0) {
            // goto LABEL_4;
        }
        Ci.d = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(86280, v511))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v511 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v511);
            v28 = sub_46EF4360ED20(env, 86280, v47);
        }
        v496 = Cipher.getInstance(v28);
        if (((int)(NativeSupport.raw(86282, v510))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v510 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v510);
            v33 = sub_46EF4360ED20(env, 86282, v50);
        }
        v37 = new byte[8];
        if (v37 != 0) {
            if ((((int)0) >= v37.length) || (((int)0) < 0)) {
                // label LABEL_65:
                // goto LABEL_456;
            }
            v499 = (int)(SBYTE7(v503));
            NativeSupport.setByteArrayRegion(v37, (int)0, 1, v499);
            while (1) {
                if (v37 == 0) {
                    break;
                }
                if ((((int)1) >= v37.length) || (((int)1) < 0)) {
                    // goto LABEL_65;
                }
                v498 = (int)((byte)(((*((v503) + 1)) << 8) >> 56));
                NativeSupport.setByteArrayRegion(v37, (int)1, 1, v498);
                if (0 < 0xFF) {
                    v52 = 0 + 1;
                } else {
                    v535 = SecretKeyFactory.getInstance(v33);
                    SecretKeyFactory.getInstance(v33) = v535;
                }
                if (8 == 64) {
                    if (v37 == 0) {
                        break;
                    }
                    super.<init>(v37);
                    if ((SecretKeyFactory.getInstance(v33)) == 0) {
                        break;
                    }
                    v65 = new IvParameterSpec();
                    if (v65 != 0) {
                        if (v65 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v496 == 0) {
                            break;
                        }
                        v496.init(2, SecretKeyFactory.getInstance(v33).generateSecret(v37), v65);
                        v496 = 10;
                        v72 = new String[(int)v496];
                        if (v72 != 0) {
                            v496 = 0;
                            if (((int)(NativeSupport.raw(86284, v509))) != 0) {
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
                                v75 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v509 = v75.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v77 = NewGlobalRef(v509);
                                v74 = sub_46EF4360ED20(env, 86284, v77);
                            }
                            v496 = sub_46EF4360F510(env, v74);
                            // label LABEL_95:
                            v90 = (-1) + 1;
                            v91 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v91 = (32 + (-1)) + 1;
                            if (v74 == 0) {
                                break;
                            }
                            v496 = v74.substring((-1) + 1, v91);
                            while (1) {
                                if (((int)(NativeSupport.raw(86293, v507))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v102 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v507 = v102.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v104 = NewGlobalRef(v507);
                                    v101 = sub_46EF4360ED20(env, 86293, v104);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v496 == 0) {
                                    // goto LABEL_455;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v106 = v496.getBytes(v101);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v496 == 0) {
                                    // goto LABEL_455;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v108 = v496.doFinal(v106);
                                if (Ci.class == 0) {
                                    break;
                                }
                                if (Ci.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((Ci.a(v496.doFinal(v106))) == 0) {
                                    // goto LABEL_455;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v114 = Ci.a(v496.doFinal(v106)).intern();
                                v496 = Ci.a(v496.doFinal(v106)).intern();
                                if (0 >= 0xFF) {
                                    v113 = -1;
                                } else {
                                    v115 = 0 + 1;
                                }
                                if (((int)v113) != 0) {
                                    if (v72 == 0) {
                                        // goto LABEL_455;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v496 = v90 + 32;
                                    if ((v90 + 32) < v496) {
                                        if (v74 == 0) {
                                            // goto LABEL_455;
                                        }
                                        v496 = v74.charAt(v90 + 32);
                                        v137 = 0 + 1;
                                        v82 = v115 + 1;
                                        v85 = 0 + 1;
                                        if (v115 == 255) {
                                        }
                                        // goto LABEL_95;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(86290, v508))) != 0) {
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
                                        v125 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v508 = v125.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v127 = NewGlobalRef(v508);
                                        v118 = sub_46EF4360ED20(env, 86290, v127);
                                    }
                                    v496 = sub_46EF4360F510(env, v118);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                } else {
                                    if (v72 == 0) {
                                        // goto LABEL_455;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v496 = v90 + 32;
                                    if ((v90 + 32) >= v496) {
                                        Ci.b = v72;
                                        v144 = new ConcurrentHashMap();
                                        if (v144 != 0) {
                                            if (v144 == 0) {
                                                // goto LABEL_455;
                                            }
                                            super.<init>();
                                            Ci.c = v144;
                                            v496 = 6545;
                                            v144 = v503 ^ 0x467F163CAA738650;
                                            if (((int)(NativeSupport.raw(86295, v494))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v152 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v152[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v152[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v152[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v159 = MethodType.methodType();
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
                                                v150.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v164 = new Class[2];
                                                if (Integer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Integer.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v164[0] = Integer.TYPE;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v164[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v174 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v176 = new Object[3];
                                                v176[0] = v150;
                                                v176[1] = "n";
                                                v176[2] = v174;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v182 = NewGlobalRef(v494);
                                                v494 = sub_46EF4360ED20(env, 86295, v182);
                                            }
                                            v184 = new Object[2];
                                            v188 = Integer.valueOf();
                                            v184[0] = v188;
                                            v192 = Long.valueOf();
                                            v184[1] = v192;
                                            v196 = InternalUtil.invokeSpread();
                                            v114 = v503 ^ 0x170BB39A6445756D;
                                            if (((int)(NativeSupport.raw(86296, v494))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v198 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v200 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v200[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v200[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v200[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v207 = MethodType.methodType();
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
                                                v198.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v212 = new Class[2];
                                                if (Integer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Integer.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v212[0] = Integer.TYPE;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v212[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v222 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v224 = new Object[3];
                                                v224[0] = v198;
                                                v224[1] = "n";
                                                v224[2] = v222;
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v228 = NewGlobalRef(v494);
                                                v494 = sub_46EF4360ED20(env, 86296, v228);
                                            }
                                            v230 = new Object[2];
                                            v234 = Integer.valueOf();
                                            v230[0] = v234;
                                            v238 = Long.valueOf();
                                            v230[1] = v238;
                                            v242 = InternalUtil.invokeSpread();
                                            32 = v503 ^ 0x1C0CAE5C372334AF;
                                            if (((int)(NativeSupport.raw(86298, v494))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v244 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v246 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v246[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v246[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v246[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v253 = MethodType.methodType();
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
                                                v244.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v258 = new Class[2];
                                                if (Integer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Integer.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v258[0] = Integer.TYPE;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v258[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v268 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v270 = new Object[3];
                                                v270[0] = v244;
                                                v270[1] = "n";
                                                v270[2] = v268;
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v274 = NewGlobalRef(v494);
                                                v494 = sub_46EF4360ED20(env, 86298, v274);
                                            }
                                            v276 = new Object[2];
                                            v280 = Integer.valueOf();
                                            v276[0] = v280;
                                            v284 = Long.valueOf();
                                            v276[1] = v284;
                                            v288 = InternalUtil.invokeSpread();
                                            v65 = v503 ^ 0x4B1E296AA1A2B51F;
                                            if (((int)(NativeSupport.raw(86300, v494))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v290 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v292 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v292[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v292[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v292[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v299 = MethodType.methodType();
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
                                                v290.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v304 = new Class[2];
                                                if (Integer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Integer.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v304[0] = Integer.TYPE;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v304[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v314 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316 = new Object[3];
                                                v316[0] = v290;
                                                v316[1] = "n";
                                                v316[2] = v314;
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v320 = NewGlobalRef(v494);
                                                v494 = sub_46EF4360ED20(env, 86300, v320);
                                            }
                                            v322 = new Object[2];
                                            v326 = Integer.valueOf();
                                            v322[0] = v326;
                                            v330 = Long.valueOf();
                                            v322[1] = v330;
                                            v334 = InternalUtil.invokeSpread();
        // [invalid target] new byte[8] = v503 ^ 0x68FA354D4A039A5F;
                                            if (((int)(NativeSupport.raw(86303, v494))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v336 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v338 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v338[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v338[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v338[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v345 = MethodType.methodType();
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
                                                v336.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v350 = new Class[2];
                                                if (Integer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Integer.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v350[0] = Integer.TYPE;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v350[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v360 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v362 = new Object[3];
                                                v362[0] = v336;
                                                v362[1] = "n";
                                                v362[2] = v360;
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v366 = NewGlobalRef(v494);
                                                v494 = sub_46EF4360ED20(env, 86303, v366);
                                            }
                                            v368 = new Object[2];
                                            v372 = Integer.valueOf();
                                            v368[0] = v372;
                                            v376 = Long.valueOf();
                                            v368[1] = v376;
                                            v380 = InternalUtil.invokeSpread();
        // [invalid target] (int)((byte)(((*((v503) + 1)) << 8) >> 56)) = v503 ^ 0x3FEE546E9C4DF094;
                                            if (((int)(NativeSupport.raw(86304, v494))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v382 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v384 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v384[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v384[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v384[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v391 = MethodType.methodType();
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
                                                v382.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v396 = new Class[2];
                                                if (Integer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Integer.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v396[0] = Integer.TYPE;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v396[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v406 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v408 = new Object[3];
                                                v408[0] = v382;
                                                v408[1] = "n";
                                                v408[2] = v406;
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v412 = NewGlobalRef(v494);
                                                v494 = sub_46EF4360ED20(env, 86304, v412);
                                            }
                                            v414 = new Object[2];
                                            v418 = Integer.valueOf();
                                            v414[0] = v418;
                                            v422 = Long.valueOf();
                                            v414[1] = v422;
                                            v426 = InternalUtil.invokeSpread();
                                            56 = v503 ^ 0x5DC9AC4F18A54C5;
                                            if (((int)(NativeSupport.raw(86306, v494))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v428 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v430 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v430[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v430[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v430[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v437 = MethodType.methodType();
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
                                                v428.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v442 = new Class[2];
                                                if (Integer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Integer.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v442[0] = Integer.TYPE;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v442[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v452 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v454 = new Object[3];
                                                v454[0] = v428;
                                                v454[1] = "n";
                                                v454[2] = v452;
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v494 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v458 = NewGlobalRef(v494);
                                                v494 = sub_46EF4360ED20(env, 86306, v458);
                                            }
                                            v460 = new Object[2];
                                            v464 = Integer.valueOf();
                                            v460[0] = v464;
                                            v468 = Long.valueOf();
                                            v460[1] = v468;
                                            v472 = InternalUtil.invokeSpread();
                                            v496 = Set.of(v196);
                                            Ci.o = v496;
                                        }
                                        // goto LABEL_4;
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v74 == 0) {
                                        // goto LABEL_455;
                                    }
                                    v496 = v74.charAt(v90 + 32);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (v115 == 255) {
                                    } else {
                                        v124 = v115 + 1;
                                    }
                                }
                                v131 = v496 + 1;
                                v132 = (int)(((int)(v131 >>> 32)) >>> 32);
                                v132 = v496 + v131;
                                if (v74 == 0) {
                                    // goto LABEL_455;
                                }
                                v496 = v74.substring(v131, v132);
                                v85 = 0 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_455:
            // label LABEL_456:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
