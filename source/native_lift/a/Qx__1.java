package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Qx
public class Qx {

    private static int W; // I
    private static String v; // Ljava/lang/String;
    private Supplier B; // Ljava/util/function/Supplier;
    private Supplier O; // Ljava/util/function/Supplier;
    private Consumer m; // Ljava/util/function/Consumer;
    private LongSupplier r; // Ljava/util/function/LongSupplier;
     LM t; // La/LM;
     LA h; // La/LA;
     HO e; // La/HO;
     LA y; // La/LA;
    private List A; // Ljava/util/List;
    private long o; // J
    private String c; // Ljava/lang/String;
    private static String[] J; // [Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap i; // Ljava/util/concurrent/ConcurrentMap;
    private static Map j; // Ljava/util/Map;
    private static long[] k; // [J
    private static ConcurrentMap l; // Ljava/util/concurrent/ConcurrentMap;
    private static Map n; // Ljava/util/Map;
    private static Object[] p; // [Ljava/lang/Object;
    private static String[] q; // [Ljava/lang/String;

    public Qx(Uj arg0, Supplier arg1, Supplier arg2, Consumer arg3, LongSupplier arg4) {
        // non-native constructor; body in original jar
    }

    public void w() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3f8e3f00  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void W(Object[] arg0) {
            byte v10;
            long v20;

        if (self == 0) {
        }
        if (arg0 == 0) {
            // label LABEL_20:
            // goto LABEL_23;
        }
        if (arg0.length <= 0) {
            // goto LABEL_23;
        }
        v10 = arg0[0] instanceof sd;
        if (v10 == 0) {
            // label LABEL_23:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_20;
        }
        v20 = arg0[0].By();
        if (self.m != 0) {
            self.m.accept(v20);
            return;
        }
        // goto LABEL_20;
    }

    // native EA: 0x46ef3f8e4240  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void Z(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v46;
            long v48;
            long v55;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v87;
            long v95;
            long v103;
            long v106;
            long v108;
            long v114;
            long v119;
            long v120;

        if (arg0 == 0) {
            // goto LABEL_38;
        }
        if (arg0.length <= 0) {
            // goto LABEL_38;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_38:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(66115, v119))) == 0) {
                v46 = Object.lookup();
                return;
                v48 = new Class[3];
                v48[0] = MethodHandles.Lookup.class;
                v48[1] = String.class;
                v48[2] = MethodType.class;
                v55 = MethodType.methodType();
                v120 = v46.findStatic();
                return;
                v60 = new Class[2];
                v66 = GetStaticObjectField(Long.class);
                v60[0] = v66;
                v60[1] = Long.TYPE;
                v69 = MethodType.methodType();
                v71 = new Object[3];
                v71[0] = v46;
                v71[1] = "\u00f5";
                v71[2] = v69;
                v119 = InternalUtil.invokeMethodHandle();
                v119 = InternalUtil.spreadOf();
                v77 = NewGlobalRef(v119);
                v119 = sub_46EF4360ED20(env, 66115, v77);
            }
            v14 = new Object[2];
            v19 = Long.valueOf();
            v14[0] = v19;
            v20 = Long.valueOf();
            v14[1] = v20;
            v24 = InternalUtil.invokeSpread();
            v28 = rt.J();
            if (((int)(NativeSupport.raw(66119, v119))) == 0) {
                v79 = Object.lookup();
                return;
                v81 = new Class[3];
                v81[0] = MethodHandles.Lookup.class;
                v81[1] = String.class;
                v81[2] = MethodType.class;
                v87 = MethodType.methodType();
                return;
                v79.findStatic();
                v95 = new Class[4];
                v95[0] = Object.class;
                v95[1] = Object.class;
                v103 = GetStaticObjectField(Long.class);
                v95[2] = v103;
                v95[3] = Long.TYPE;
                v106 = MethodType.methodType();
                v108 = new Object[3];
                v108[0] = v79;
                v108[1] = "\u00ed";
                v108[2] = v106;
                v119 = InternalUtil.invokeMethodHandle();
                v119 = InternalUtil.spreadOf();
                v114 = NewGlobalRef(v119);
                v119 = sub_46EF4360ED20(env, 66119, v114);
            }
            v31 = new Object[4];
            v31[0] = v24;
            v31[1] = v28;
            v36 = Long.valueOf();
            v31[2] = v36;
            v37 = Long.valueOf();
            v31[3] = v37;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3f8e5640  (([Ljava/lang/Object;)La/sd;)
    // lift confidence: low
    private sd F(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v12;
            long v22;
            long v27;
            long v34;
            long v38;
            long v42;
            long v46;
            int v49;
            long v51;
            long v52;
            long v56;
            long v59;
            long v64;
            long v71;
            long v79;
            long v81;
            long v87;
            long v88;
            long v89;
            long v101;
            long v105;
            long v107;
            long v112;
            long v113;
            long v117;
            long v118;
            long v122;
            long v124;
            long v131;
            long v136;
            long v145;
            long v147;
            long v153;
            long v154;
            long v158;
            long v160;
            long v161;
            long v163;
            long v164;
            long v167;
            long v168;

        if (arg0 == 0) {
            // goto LABEL_130;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_131;
        }
        if ((arg0[1] instanceof String) == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_59;
        }
        if (arg0[0] == 0) {
            // goto LABEL_130;
        }
        if (arg0 == 0) {
            // goto LABEL_130;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof String) == 0) {
            // label LABEL_58:
            // label LABEL_59:
            // goto LABEL_131;
        }
        v22 = Qx.a ^ (*(arg0 + 1));
        return null;
        v27 = Long.valueOf(v22 ^ 0x142BBE51BDAF);
        // [invalid target] v22 ^ 0x142BBE51BDAF[0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_130;
        }
        arg0[1][0] = /*value unresolved*/ null;
        v168 = Qx.t(arg0[1]);
        if (((int)(NativeSupport.raw(66120, v158))) == 0) {
            v167 = Object.lookup();
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v64 = MethodType.methodType();
            v163 = v167.findStatic();
            v71 = new Class[2];
            v71[0] = Integer.TYPE;
            v71[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v167;
            v81[1] = "c";
            v81[2] = v79;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 66120, v87);
        }
        v34 = new Object[2];
        v38 = Integer.valueOf();
        v34[0] = v38;
        v42 = Long.valueOf();
        v34[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (arg0[1] == 0) {
            // goto LABEL_130;
        }
        v49 = arg0[1].lastIndexOf(v46.intValue());
        v51 = env;
        if (sd.class == 0) {
            v88 = NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        v52 = NativeSupport.raw(a1, sd.class);
        if (v52 == 0) {
            // label LABEL_115:
            v88 = NativeSupport.exceptionOccurred();
            // label LABEL_116:
            v105 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(66122, v158))) == 0) {
                        v122 = Object.lookup();
                        return null;
                        v124 = new Class[3];
                        v124[0] = MethodHandles.Lookup.class;
                        v124[1] = String.class;
                        v124[2] = MethodType.class;
                        v131 = MethodType.methodType();
                        return null;
                        v122.findStatic();
                        return null;
                        v136 = new Class[3];
                        v136[0] = Object.class;
                        v136[1] = Long.TYPE;
                        v136[2] = Long.TYPE;
                        v145 = MethodType.methodType();
                        v147 = new Object[3];
                        v147[0] = v122;
                        v147[1] = "\u00f5";
                        v147[2] = v145;
                        v158 = InternalUtil.invokeMethodHandle();
                        v158 = InternalUtil.spreadOf();
                        v153 = NewGlobalRef(v158);
                        v158 = sub_46EF4360ED20(a1, 66122, v153);
                    }
                    v107 = new Object[3];
                    v107[0] = v88;
                    v112 = Long.valueOf();
                    v107[1] = v112;
                    v113 = Long.valueOf();
                    v107[2] = v113;
                    v117 = InternalUtil.invokeSpread();
                    if (v117 == 0) {
                        // goto LABEL_130;
                    }
                    v118 = env;
                    // label LABEL_136:
                    NativeSupport.raw(a1);
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v118 = env;
            // goto LABEL_136;
        }
        if (v49 <= 0) {
            if (((int)(NativeSupport.raw(66121, v164))) != 0) {
                // label LABEL_91:
                // goto LABEL_92;
            }
            v101 = NativeSupport.newString(0);
            v164 = v101.intern();
            v154 = NewGlobalRef(v164);
            v89 = sub_46EF4360ED20(a1, 66121, v154);
            // goto LABEL_91;
            // goto LABEL_115;
        }
        v160 = v49;
        if (arg0[1] == 0) {
            // goto LABEL_130;
        }
        // label LABEL_92:
        if (arg0[2] == 0) {
            // label LABEL_107:
            // goto LABEL_108;
        }
        if (v168 == 0) {
            // goto LABEL_130;
        }
        v160 = v168.toLowerCase(&Locale.ROOT);
        if (arg0[2] == 0) {
            // goto LABEL_130;
        }
        v161 = arg0[2].toLowerCase(&Locale.ROOT);
        if (v160 == 0) {
            // label LABEL_130:
            // label LABEL_131:
            return null;
        }
        v160 = v160.equals(v161);
        if (((int)v160) == 0) {
            // goto LABEL_107;
        }
        // label LABEL_108:
        v160 = 1;
        if (v52 != 0) {
            super.<init>(arg0[1], v168, arg0[1].substring(v160), stack[5]);
            return null;
        }
        // goto LABEL_130;
    }

    // native EA: 0x46ef3f8e75f0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    static String t(Object[] arg0) {
            byte v12;
            long v15;
            long v21;
            long v25;
            long v29;
            long v33;
            long v40;
            long v42;
            long v45;
            long v50;
            long v58;
            long v65;
            long v67;
            long v73;
            long v76;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;

        v81 = 0;
        if (arg0 == 0) {
            // goto LABEL_41;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_42;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_8:
            // goto LABEL_42;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_41;
        }
        v15 = arg0[1].longValue();
        v80 = (int)(((int)(v15 >>> 32)) >>> 32);
        v80 = 618;
        v82 = v15 ^ Qx.a;
        v81 = (v15 ^ Qx.a) ^ 0x6ADA362FB5013F8;
        if (((int)(NativeSupport.raw(66123, v76))) == 0) {
            v40 = Object.lookup();
            return null;
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v83 = v40.findStatic();
            v58 = new Class[2];
            v58[0] = Integer.TYPE;
            v58[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v40;
            v67[1] = "c";
            v67[2] = v65;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 66123, v73);
        }
        v21 = new Object[2];
        v25 = Integer.valueOf();
        v21[0] = v25;
        v29 = Long.valueOf();
        v21[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v80 = v33.intValue();
        if (arg0[0] == 0) {
            // label LABEL_41:
            // label LABEL_42:
            return null;
        }
        v79 = arg0[0].lastIndexOf(v80);
        if (((int)v79) > 0) {
            v80 = 0;
            v81 = v79;
            if (arg0[0] != 0) {
                v79 = arg0[0].substring(v80);
                return null;
            }
            // goto LABEL_41;
        }
    }

    public static void H(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] v() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f8e8370  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f8e8380  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef3f8e8b10  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x419A;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Qx.class == 0) {
            // goto LABEL_186;
        }
        if (Qx.d == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (Qx.d == 0) {
            // goto LABEL_183;
        }
        v129 = Qx.d.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Qx.class == 0) {
            // goto LABEL_23;
        }
        if (Qx.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Qx.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Qx.class, Qx.f);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(66132, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 66132, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(66135, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 66135, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, Qx.class, Qx.f);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (Qx.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Qx.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(66139, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 66139, v112);
                                    }
                                    if (Qx.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Qx.b[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = Qx.a(v129);
                                    if (Qx.d == 0) {
                                        break;
                                    }
                                    v129 = Qx.d.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(66137, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x780051002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 66137, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f8ea810  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3f8ea910  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = Qx.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef3f8eb450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (Qx.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (Qx.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(66131, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 66131, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(66133, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 66133, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(66134, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 66134, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, Qx.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3f8ec600  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x43BF;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Qx.i == 0) {
            // goto LABEL_206;
        }
        v158 = Qx.i.get(v9);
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
        if (Qx.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Qx.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Qx.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Qx.g, v40, 2);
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
        if (Qx.j == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Qx.j.get(v158);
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
            if (((int)(NativeSupport.raw(66136, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 66136, v119);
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
            if (((int)(NativeSupport.raw(66138, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 66138, v125);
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
                        if (((int)(NativeSupport.raw(66142, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x780051002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 66142, v155);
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
            if (Qx.class == 0) {
                // goto LABEL_185;
            }
            if (Qx.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Qx.j == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Qx.class, Qx.j);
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
        if (Qx.i == 0) {
            // goto LABEL_206;
        }
        v158 = Qx.i.putIfAbsent(v9);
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

    // native EA: 0x46ef3f8ee8e0  ((IJIIJ)I)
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

    // native EA: 0x46ef3f8ee9b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = Qx.b(v73);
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

    // native EA: 0x46ef3f8ef5b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Qx.class == 0) {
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
        if (((int)(NativeSupport.raw(66140, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 66140, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(66141, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 66141, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(66143, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 66143, v86);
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

    // native EA: 0x46ef3f8f0820  ((IJ)J)
    // lift confidence: low
    private static long c(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3083;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (Qx.l == 0) {
            // goto LABEL_214;
        }
        v166 = Qx.l.get(v9);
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
        if (Qx.k == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= Qx.k.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(Qx.k, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(Qx.k, v40, 2);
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
        if (Qx.n == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = Qx.n.get(v166);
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
            if (((int)(NativeSupport.raw(66144, v191))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 66144, v127);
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
            if (((int)(NativeSupport.raw(66147, v190))) != 0) {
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
                v130 = sub_46EF4360ED20(a1, 66147, v133);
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
                        if (((int)(NativeSupport.raw(66152, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x780051002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 66152, v163);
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
            if (Qx.class == 0) {
                // goto LABEL_193;
            }
            if (Qx.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (Qx.n == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, Qx.class, Qx.n);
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
        if (Qx.l == 0) {
            // goto LABEL_214;
        }
        v166 = Qx.l.putIfAbsent(v9);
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

    // native EA: 0x46ef3f8f2d00  ((IJJIJ)J)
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

    // native EA: 0x46ef3f8f2dd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = Qx.c(v73);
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

    // native EA: 0x46ef3f8f39d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (Qx.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(66145, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 66145, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(66146, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 66146, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(66148, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 66148, v86);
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

    // native EA: 0x46ef3f8f4c40  ((JJ)I)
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
        if (Qx.class == 0) {
            // goto LABEL_138;
        }
        if (Qx.q == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Qx.q == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Qx.q.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Qx.q[0] != 0) {
            // goto LABEL_7;
        }
        if (Qx.class == 0) {
            // goto LABEL_138;
        }
        if (Qx.p == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Qx.p == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Qx.p.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Qx.p[0] != 0) && ((Qx.p[0] instanceof String) != 0)) {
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
                    v62 = ((-33) + ((v5 >> 35) & 0x7F)) + ((((-33) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Qx.p[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Qx.p[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Qx.p[0].toCharArray();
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
                        if (Qx.class == 0) {
                            break;
                        }
                        if (Qx.q == 0) {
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
                        if (Qx.q == 0) {
                            // goto LABEL_135;
                        }
                        Qx.q[(int)v6] = v50;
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

    // native EA: 0x46ef3f8f5b00  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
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
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v107;
            long v109;
            long v111;
            long v113;
            long v115;
            long v117;
            long v119;
            long v121;
            long v123;
            long v125;
            long v127;
            long v129;
            long v131;
            long v133;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            Object[] v254 = new Object[4];
            Object[] v257 = new Object[4];
            Object[] v260 = new Object[3];
            Object[] v262 = new Object[3];
            Object[] v264 = new Object[3];
            Object[] v266 = new Object[4];
            Object[] v268 = new Object[4];
            Object[] v270 = new Object[5];
            Object[] v273 = new Object[5];
            Object[] v276 = new Object[6];
            Object[] v279 = new Object[4];
            Object[] v281 = new Object[5];
            Object[] v283 = new Object[8];
            Object[] v286 = new Object[8];
            Object[] v289 = new Object[8];
            Object[] v292 = new Object[8];
            Object[] v295 = new Object[8];
            Object[] v298 = new Object[8];
            Object[] v301 = new Object[8];
            Object[] v304 = new Object[4];
            Object[] v305 = new Object[8];
            Object[] v307 = new Object[6];
            Object[] v308 = new Object[6];
            Object[] v309 = new Object[11];
            Object[] v311 = new Object[8];
            Object[] v312 = new Object[14];

        if (((int)(NativeSupport.raw(66149, v209))) != 0) {
            if (Qx.p != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x3500090023006A);
            v209 = v39.intern();
            v41 = NewGlobalRef(v209);
            v209 = sub_46EF4360ED20(env, 66149, v41);
            if (Qx.p != 0) {
                // label LABEL_7:
                Qx.p[0] = v209;
                if (((int)(NativeSupport.raw(66150, v208))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x35004F0036000B);
                    v208 = v43.intern();
                    v45 = NewGlobalRef(v208);
                    v208 = sub_46EF4360ED20(env, 66150, v45);
                }
                Qx.p[1] = v208;
                if (((int)(NativeSupport.raw(66151, v207))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x7B0025006B0054);
                    v207 = v46.intern();
                    v48 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(env, 66151, v48);
                }
                Qx.p[2] = v207;
                if (((int)(NativeSupport.raw(66153, v206))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v206 = v49.intern();
                    v51 = NewGlobalRef(v206);
                    v206 = sub_46EF4360ED20(env, 66153, v51);
                }
                Qx.p[3] = v206;
                Qx.p[4] = Void.TYPE;
                if (((int)(NativeSupport.raw(66154, v205))) != 0) {
                    if (Qx.q != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v205 = v52.intern();
                    v54 = NewGlobalRef(v205);
                    v205 = sub_46EF4360ED20(env, 66154, v54);
                    if (Qx.q != 0) {
                        // label LABEL_26:
                        Qx.q[4] = v205;
                        if (((int)(NativeSupport.raw(66155, v204))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v55 = NativeSupport.newString(stack);
                            v204 = v55.intern();
                            v57 = NewGlobalRef(v204);
                            v204 = sub_46EF4360ED20(env, 66155, v57);
                        }
                        Qx.p[5] = v204;
                        if (((int)(NativeSupport.raw(66156, v203))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v58 = NativeSupport.newString(stack);
                            v203 = v58.intern();
                            v60 = NewGlobalRef(v203);
                            v203 = sub_46EF4360ED20(env, 66156, v60);
                        }
                        Qx.p[6] = v203;
                        if (((int)(NativeSupport.raw(66157, v202))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0xD003C00320008);
                            v202 = v61.intern();
                            v63 = NewGlobalRef(v202);
                            v202 = sub_46EF4360ED20(env, 66157, v63);
                        }
                        Qx.p[7] = v202;
                        Qx.p[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(66158, v201))) != 0) {
                            if (Qx.q != 0) {
                                // goto LABEL_45;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(stack);
                            v201 = v64.intern();
                            v66 = NewGlobalRef(v201);
                            v201 = sub_46EF4360ED20(env, 66158, v66);
                            if (Qx.q != 0) {
                                // label LABEL_45:
                                Qx.q[8] = v201;
                                if (((int)(NativeSupport.raw(66159, v200))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x18007D005E000B);
                                    v200 = v67.intern();
                                    v69 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 66159, v69);
                                }
                                Qx.p[9] = v200;
                                if (((int)(NativeSupport.raw(66160, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    v70 = NativeSupport.newString(&0x13007A0032005D);
                                    v199 = v70.intern();
                                    v72 = NewGlobalRef(v199);
                                    v199 = sub_46EF4360ED20(env, 66160, v72);
                                }
                                Qx.p[10] = v199;
                                Qx.p[11] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(66161, v198))) != 0) {
                                    if (Qx.q != 0) {
                                        // label LABEL_61:
                                        Qx.q[11] = v198;
                                        if (((int)(NativeSupport.raw(66162, v197))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x7C0039002F002A);
                                            v197 = v76.intern();
                                            v78 = NewGlobalRef(v197);
                                            v197 = sub_46EF4360ED20(env, 66162, v78);
                                        }
                                        Qx.p[12] = v197;
                                        if (((int)(NativeSupport.raw(66163, v196))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x71006F003E004B);
                                            v196 = v80.intern();
                                            v82 = NewGlobalRef(v196);
                                            v196 = sub_46EF4360ED20(env, 66163, v82);
                                        }
                                        Qx.p[13] = v196;
                                        if (((int)(NativeSupport.raw(66164, v195))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v195 = v84.intern();
                                            v86 = NewGlobalRef(v195);
                                            v195 = sub_46EF4360ED20(env, 66164, v86);
                                        }
                                        Qx.p[14] = v195;
                                        if (((int)(NativeSupport.raw(66166, v194))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            v194 = v88.intern();
                                            v90 = NewGlobalRef(v194);
                                            v194 = sub_46EF4360ED20(env, 66166, v90);
                                        }
                                        Qx.p[15] = v194;
                                        if (((int)(NativeSupport.raw(66168, v193))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v92 = NativeSupport.newString(stack);
                                            v193 = v92.intern();
                                            v94 = NewGlobalRef(v193);
                                            v193 = sub_46EF4360ED20(env, 66168, v94);
                                        }
                                        Qx.p[16] = v193;
                                        if (((int)(NativeSupport.raw(66169, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x5005100630060);
                                            v192 = v96.intern();
                                            v98 = NewGlobalRef(v192);
                                            v192 = sub_46EF4360ED20(env, 66169, v98);
                                        }
                                        Qx.p[17] = v192;
                                        Qx.p[18] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(66170, v191))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v107 = NativeSupport.newString(stack);
                                            v191 = v107.intern();
                                            v109 = NewGlobalRef(v191);
                                            v191 = sub_46EF4360ED20(env, 66170, v109);
                                        }
                                        if (Qx.q != 0) {
                                            Qx.q[18] = v191;
                                            if (((int)(NativeSupport.raw(66171, v190))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v190 = v111.intern();
                                                v113 = NewGlobalRef(v190);
                                                v190 = sub_46EF4360ED20(env, 66171, v113);
                                            }
                                            Qx.p[19] = v190;
                                            if (((int)(NativeSupport.raw(66172, v189))) != 0) {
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
                                                v115 = NativeSupport.newString(stack);
                                                v189 = v115.intern();
                                                v117 = NewGlobalRef(v189);
                                                v189 = sub_46EF4360ED20(env, 66172, v117);
                                            }
                                            Qx.p[20] = v189;
                                            if (((int)(NativeSupport.raw(66174, v188))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v188 = v119.intern();
                                                v121 = NewGlobalRef(v188);
                                                v188 = sub_46EF4360ED20(env, 66174, v121);
                                            }
                                            Qx.p[21] = v188;
                                            if (((int)(NativeSupport.raw(66175, v187))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v187 = v123.intern();
                                                v125 = NewGlobalRef(v187);
                                                v187 = sub_46EF4360ED20(env, 66175, v125);
                                            }
                                            Qx.p[22] = v187;
                                            if (((int)(NativeSupport.raw(66176, v186))) != 0) {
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
                                                v127 = NativeSupport.newString(stack);
                                                v186 = v127.intern();
                                                v129 = NewGlobalRef(v186);
                                                v186 = sub_46EF4360ED20(env, 66176, v129);
                                            }
                                            Qx.p[23] = v186;
                                            if (((int)(NativeSupport.raw(66178, v185))) != 0) {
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
                                                v131 = NativeSupport.newString(stack);
                                                v185 = v131.intern();
                                                v133 = NewGlobalRef(v185);
                                                v185 = sub_46EF4360ED20(env, 66178, v133);
                                            }
                                            Qx.p[24] = v185;
                                            if (((int)(NativeSupport.raw(66180, v184))) != 0) {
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
                                                v135 = NativeSupport.newString(stack);
                                                v184 = v135.intern();
                                                v137 = NewGlobalRef(v184);
                                                v184 = sub_46EF4360ED20(env, 66180, v137);
                                            }
                                            Qx.p[25] = v184;
                                            if (((int)(NativeSupport.raw(66182, v183))) != 0) {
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
                                                v139 = NativeSupport.newString(stack);
                                                v183 = v139.intern();
                                                v141 = NewGlobalRef(v183);
                                                v183 = sub_46EF4360ED20(env, 66182, v141);
                                            }
                                            Qx.p[26] = v183;
                                            if (((int)(NativeSupport.raw(66183, v182))) != 0) {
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
                                                v143 = NativeSupport.newString(stack);
                                                v182 = v143.intern();
                                                v145 = NewGlobalRef(v182);
                                                v182 = sub_46EF4360ED20(env, 66183, v145);
                                            }
                                            Qx.p[27] = v182;
                                            if (((int)(NativeSupport.raw(66184, v181))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v181 = v147.intern();
                                                v149 = NewGlobalRef(v181);
                                                v181 = sub_46EF4360ED20(env, 66184, v149);
                                            }
                                            Qx.p[28] = v181;
                                            if (((int)(NativeSupport.raw(66186, v180))) != 0) {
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
                                                v151 = NativeSupport.newString(stack);
                                                v180 = v151.intern();
                                                v153 = NewGlobalRef(v180);
                                                v180 = sub_46EF4360ED20(env, 66186, v153);
                                            }
                                            Qx.p[29] = v180;
                                            if (((int)(NativeSupport.raw(66189, v179))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v179 = v155.intern();
                                                v157 = NewGlobalRef(v179);
                                                v179 = sub_46EF4360ED20(env, 66189, v157);
                                            }
                                            Qx.p[30] = v179;
                                            if (((int)(NativeSupport.raw(66190, v178))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v178 = v159.intern();
                                                v161 = NewGlobalRef(v178);
                                                v178 = sub_46EF4360ED20(env, 66190, v161);
                                            }
                                            Qx.p[31] = v178;
                                            if (((int)(NativeSupport.raw(66192, v177))) != 0) {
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
                                                v163 = NativeSupport.newString(stack);
                                                v177 = v163.intern();
                                                v165 = NewGlobalRef(v177);
                                                v177 = sub_46EF4360ED20(env, 66192, v165);
                                            }
                                            Qx.p[32] = v177;
                                            if (((int)(NativeSupport.raw(66195, v176))) != 0) {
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
                                                v167 = NativeSupport.newString(stack);
                                                v176 = v167.intern();
                                                v169 = NewGlobalRef(v176);
                                                v176 = sub_46EF4360ED20(env, 66195, v169);
                                            }
                                            Qx.p[33] = v176;
                                            if (((int)(NativeSupport.raw(66196, v175))) != 0) {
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
                                                v171 = NativeSupport.newString(stack);
                                                v175 = v171.intern();
                                                v173 = NewGlobalRef(v175);
                                                v175 = sub_46EF4360ED20(env, 66196, v173);
                                            }
                                            Qx.p[34] = v175;
                                            return;
                                        }
                                        // label LABEL_177:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v198 = v73.intern();
                                    v75 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 66161, v75);
                                    if (Qx.q != 0) {
                                        // goto LABEL_61;
                                    }
                                }
                                // goto LABEL_177;
                            }
                        }
                        // goto LABEL_177;
                    }
                }
                // goto LABEL_177;
            }
        }
        // goto LABEL_177;
    }

    // native EA: 0x46ef3f8f9a00  ((JJ)Ljava/lang/Class;)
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

        v53 = Qx.a(arg0);
        v54 = v53;
        if (Qx.p == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Qx.p.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Qx.p[0] == 0) || (v15 = Qx.p[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Qx.p[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Qx.class == 0) {
            // goto LABEL_41;
        }
        if (Qx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Qx.q == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Qx.class, Qx.q);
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
        if (Qx.class == 0) {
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
        if (Qx.class == 0) {
            // goto LABEL_41;
        }
        if (Qx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Qx.class, Qx.p);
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

    // native EA: 0x46ef3f8fa1e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f8fa660  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Qx.class == 0) {
            // goto LABEL_4;
        }
        if (Qx.a == 0) {
            // goto LABEL_4;
        }
        v30 = Qx.a(arg0);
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
                if (Qx.class == 0) {
                    // goto LABEL_4;
                }
                if (Qx.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Qx.b(v30);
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

    // native EA: 0x46ef3f8faa40  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Qx.class == 0) {
            // goto LABEL_4;
        }
        if (Qx.a == 0) {
            // goto LABEL_4;
        }
        v150 = Qx.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qx.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Qx.p == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Qx.p.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Qx.p[0] != 0) {
            v16 = Qx.p[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Qx.q == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Qx.q == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Qx.q.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Qx.q[0] != 0) {
                        v150 = Qx.q[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Qx.q[0] != 0) {
                            v150 = Qx.q[0].substring(v151);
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
                            if (Qx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Qx.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Qx.b(v150);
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
                            if (Qx.q[0] != 0) {
                                v150 = Qx.q[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Qx.q[0] != 0) {
                                    v150 = Qx.q[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Qx.q[0] != 0) {
                                        v150 = Qx.q[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Qx.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Qx.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Qx.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Qx.p == 0) {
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
                                                if (Qx.p == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Qx.p[(int)v151] = v124;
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
                                                        if (Qx.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Qx.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Qx.b(v150);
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
                                            if (Qx.q[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Qx.q[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(66165, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 66165, v94);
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
                                                if (((int)(NativeSupport.raw(66167, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 66167, v148);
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
                                            if (Qx.q[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Qx.q[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Qx.q[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Qx.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Qx.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Qx.b(&0x4FE158F4942ED);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Qx.q[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Qx.class == 0) {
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
        v108 = Qx.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Qx.p[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Qx.p[0].getKey();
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

    // native EA: 0x46ef3f8fca20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f8fd1a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Qx.class == 0) {
            // goto LABEL_4;
        }
        if (Qx.a == 0) {
            // goto LABEL_4;
        }
        v37 = Qx.a(arg0);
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
                if (Qx.class == 0) {
                    // goto LABEL_4;
                }
                if (Qx.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Qx.b(v37);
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

    // native EA: 0x46ef3f8fd600  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Qx.class == 0) {
            // goto LABEL_4;
        }
        if (Qx.a == 0) {
            // goto LABEL_4;
        }
        v315 = Qx.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qx.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Qx.p == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Qx.p.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Qx.p[0] == 0) || (v16 = Qx.p[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Qx.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Qx.p[0] != 0) {
                v315 = Qx.p[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.q == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.q == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.q.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.q[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.q[0].substring(v316);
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
        if (Qx.class == 0) {
            // goto LABEL_4;
        }
        if (Qx.b == 0) {
            // goto LABEL_4;
        }
        v315 = Qx.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.q[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.q[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.q[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.q[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.q[0].substring(v316);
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
                if (Qx.class == 0) {
                    // goto LABEL_4;
                }
                if (Qx.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Qx.b(v315);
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
        if (Qx.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Qx.a == 0) {
                // goto LABEL_4;
            }
            v315 = Qx.a(&AbstractMap.SimpleImmutableEntry.q[0]);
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
            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.q[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(66173, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 66173, v105);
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
            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.q[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Qx.b(&0x4FE158F4942ED);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.q[0].getInterfaces();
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
                            if (Qx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Qx.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Qx.b(v315);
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
                        if (Qx.p == 0) {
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
                        if (Qx.p == 0) {
                            // goto LABEL_289;
                        }
                        Qx.p[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(66177, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 66177, v172);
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
                        if (((int)(NativeSupport.raw(66179, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 66179, v197);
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
                        if (Qx.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Qx.p[0].getName();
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
                        if (Qx.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Qx.p[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.q[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.q[0][0];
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
                                if (((int)(NativeSupport.raw(66181, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 66181, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.q[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.q[0].toString();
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
                        if (Qx.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Qx.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Qx.b(&0x4FE158F4942ED);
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
            if (Qx.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.p == 0) {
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
        if (Class.p == 0) {
            // goto LABEL_289;
        }
        Class.p[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3f900b20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 195) {
            if ((((int)v138) != 89) && (((int)v138) != 102)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 234) || (((int)v138) == 196)) {
            // label LABEL_11:
            if (Qx.class == 0) {
                // goto LABEL_22;
            }
            if (Qx.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Qx.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Qx.class, Qx.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Qx.p == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Qx.class, Qx.p);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Qx.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Qx.class, Qx.a, arg4);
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
                        case 102:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 234:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 196:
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
        if (Qx.class == 0) {
            // goto LABEL_22;
        }
        if (Qx.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Qx.class, Qx.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Qx.p == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Qx.class, Qx.p);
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
        if (Qx.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Qx.class, Qx.a, arg4);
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
                                if (v138 == 245) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 237) {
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
        if (((int)(NativeSupport.raw(66185, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 66185, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(66187, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 66187, v110);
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
        if (((int)(NativeSupport.raw(66188, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 66188, v113);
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

    // native EA: 0x46ef3f902940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Qx.a(arg0);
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

    // native EA: 0x46ef3f902fc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (Qx.class == 0) {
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
        if (Qx.class == 0) {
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
        if (((int)(NativeSupport.raw(66191, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 66191, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(66193, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 66193, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(66194, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 66194, v79);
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
            super.<init>(v86, Qx.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f904170  (()V)
    // lift confidence: low
    private static void _1358d3bf11a6c8de2e44880b04f3d1d7() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v54;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v85;
            long v87;
            long v93;
            long v94;
            long v96;
            long v97;
            long v99;
            int v101;
            long v104;
            int v105;
            long v112;
            long v119;
            long v120;
            long v122;
            int i;
            int v129;
            long v130;
            long v133;
            long v134;
            long v136;
            int v150;
            long v160;
            long v167;
            long v173;
            long v179;
            long v189;
            long v191;
            long v197;
            long v199;
            long v203;
            long v207;
            long v211;
            long v217;
            long v222;
            long v223;
            long v225;
            long v230;
            long v231;
            long v233;
            long v237;
            long v241;
            int v242;
            int v243;
            long v250;
            int v252;
            long v264;
            long v269;
            long v271;
            long v272;
            long v274;
            long v284;
            long v285;
            long v287;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            int v322;
            int v324;
            long v326;
            int v327;
            long v329;
            int v330;
            long v332;
            int v333;
            long v335;
            int v336;
            int v338;
            int v342;
            long v343;
            int v344;
            long v345;
            int v346;
            long v347;
            int v348;
            long v349;
            int v350;
            long v351;
            int v352;
            long v353;
            int v354;
            long v355;
            int v356;
            long v357;
            int v358;
            long v368;
            int v378;
            long v379;
            long v381;
            long v383;
            long v384;
            long v386;
            long v389;
            long v391;
            long v393;
            long v395;
            long v397;
            long v399;
            long v401;
            long v403;
            int v411;
            int v414;
            long v420;
            long v426;
            long v428;
            long v434;
            long v444;
            long v451;
            long v453;
            long v459;
            long v461;
            long v465;
            long v469;
            long v473;
            long v480;
            long v485;
            long v486;
            long v488;
            long v493;
            long v494;
            long v496;
            long v500;
            long v504;
            int v514;
            int v521;
            int v522;
            long v534;
            long v539;
            long v541;
            long v542;
            long v544;
            int v555;
            long v558;
            long v559;
            long v561;
            long v565;
            long v567;
            long v569;
            long v571;
            long v573;
            long v575;
            long v577;
            long v579;
            long v581;
            int v585;
            int v587;
            long v589;
            int v590;
            long v592;
            int v593;
            long v595;
            int v596;
            long v598;
            int v599;
            int v601;
            int v605;
            long v606;
            int v607;
            long v608;
            int v609;
            long v610;
            int v611;
            long v612;
            int v613;
            long v614;
            int v615;
            long v616;
            int v617;
            long v618;
            int v619;
            long v620;
            int v633;
            int v645;
            int v646;
            long v655;
            long v666;
            long v667;
            long v668;
            long v669;
            long v673;
            long v674;
            long v675;
            long v676;
            long v677;
            long v678;
            long v680;
            long v681;
            long v682;
            long v683;
            long v684;
            long v707;
            long v710;
            long v711;
            long v712;
            long v713;
            long v714;
            long v715;
            long v716;
            long v717;
            long v718;
            long v719;
            long v720;
            long v721;
            long v722;
            long v723;
            long v724;
            int v809;
            int v834;
            int v837;
            Object[] v838 = new Object[2];
            Object[] v840 = new Object[2];
            Object[] v842 = new Object[2];
            Object[] v844 = new Object[2];
            Object[] v846 = new Object[4];
            Object[] v848 = new Object[4];
            Object[] v850 = new Object[4];
            Object[] v851 = new Object[4];
            Object[] v852 = new Object[6];
            Object[] v853 = new Object[16];
            Object[] v854 = new Object[46];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v666 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v666 == 0) {
            // goto LABEL_630;
        }
        v666 = v666.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.rK == 0) {
            // goto LABEL_4;
        }
        v666 = odd.rK(v666);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qx.class == 0) {
            // goto LABEL_4;
        }
        if (Qx.a == 0) {
            // goto LABEL_4;
        }
        Qx.a = v666;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Qx.a ^ 0x5898679E4AA;
        v666 = (int)(((Qx.a ^ 0x5898679E4AA) >> 32) >>> 32);
        v666 = 35;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v666 = new Object[(int)v666];
        if (v666 == 0) {
            // goto LABEL_4;
        }
        if (Qx.p == 0) {
            // goto LABEL_4;
        }
        Qx.p = v666;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v666 = 35;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v666 = new String[(int)v666];
        if (v666 == 0) {
            // goto LABEL_4;
        }
        if (Qx.q == 0) {
            // goto LABEL_4;
        }
        Qx.q = v666;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qx.a == 0) {
            // goto LABEL_4;
        }
        Qx.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v668.m256i_i64[0] = v25;
        v668.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v668.m256i_i64[0] == 0) {
            // goto LABEL_630;
        }
        super.<init>(v668.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qx.class == 0) {
            // goto LABEL_4;
        }
        if (Qx.f == 0) {
            // goto LABEL_4;
        }
        Qx.f = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v668.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(66200, v683))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v707 = v59.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v76[1] = Long.TYPE;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00f5";
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v683 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v683 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v93 = NewGlobalRef(v683);
            v683 = sub_46EF4360ED20(a1, 66200, v93);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66201, v724))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v94 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v724 = v94.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v96 = NewGlobalRef(v724);
            v41 = sub_46EF4360ED20(a1, 66201, v96);
        }
        v666 = Cipher.getInstance(v41);
        v667 = (int)(((int)(v666 >>> 32)) >>> 32);
        v667 = 2;
        if (((int)(NativeSupport.raw(66202, v723))) != 0) {
        } else {
            __rdtsc();
            v97 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v723 = v97.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v723);
            v46 = sub_46EF4360ED20(a1, 66202, v99);
        }
        v668.m256i_i64[0] = v46;
        v668.m256i_i64[0] = SecretKeyFactory.getInstance(v668);
        v668.m256i_i32[2] = 8;
        v50 = new byte[8];
        v668.m256i_i64[1] = v50;
        if (v50 != 0) {
            v668.m256i_i64[2] = v50;
            v668.m256i_i32[6] = 0;
            v680 = HIBYTE(Qx.a);
            v707 = SHIBYTE(Qx.a);
            v669 = (int)(SHIBYTE(Qx.a));
            if ((v668.m256i_i32[6] >= v50.length) || (v668.m256i_i32[6] < 0)) {
                // label LABEL_618:
                // goto LABEL_631;
            }
            NativeSupport.setByteArrayRegion(v50, v668.m256i_u32[6], 1, v669);
            while (1) {
                v668.m256i_i64[2] = v668.m256i_i64[1];
                v668.m256i_i32[6] = 1;
                v104 = ((long)(v14 << 8)) >> 56;
                v669 = (int)(((int)(v104 >>> 32)) >>> 32);
                v669 = (byte)v104;
                if (v668.m256i_i64[1] == 0) {
                    break;
                }
                v105 = v668.m256i_i64[1].length;
                if ((v668.m256i_i32[6] >= v105) || (v668.m256i_i32[6] < 0)) {
                    // goto LABEL_618;
                }
                NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v669);
                if (0 >= 0xFF) {
                    v837 = *v668.m256i_i8;
                    *v668.m256i_i8 = v837;
                } else {
                    v101 = 0 + 1;
                }
                v668.m256i_i32[4] = ++v55;
                v668.m256i_i32[6] = 8;
                v54 = 8 + 8;
                if (8 == 56) {
                    v668.m256i_i64[2] = new DESKeySpec();
                    if (v668.m256i_i64[2] != 0) {
                        *(v668.m256i_u64[2]) = *(v668.m256i_u64[1]);
                        v668.m256i_i64[1] = v668.m256i_i64[3];
                        v668.m256i_i64[2] = v668.m256i_i64[3];
                        v668.m256i_i64[3] = v668.m256i_i64[2];
                        if (v668.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v668.m256i_u64[3]);
                        if (v668.m256i_i64[0] == 0) {
                            break;
                        }
                        v668.m256i_i64[0] = v668.m256i_i64[0].generateSecret(v668.m256i_u64[1]);
                        v112 = new IvParameterSpec();
                        v668.m256i_i64[1] = v112;
                        if (v112 != 0) {
                            v668.m256i_i64[2] = v112;
                            v668.m256i_i32[6] = 8;
                            v668.m256i_i64[3] = new byte[8];
                            if (v668.m256i_i64[3] != 0) {
                                if (v668.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v668.m256i_u64[3]);
                                if (v666 == 0) {
                                    break;
                                }
                                v666.init(v667);
                                v666 = 2;
                                v666 = new String[(int)v666];
                                if (v666 != 0) {
                                    v666 = 0;
                                    if (((int)(NativeSupport.raw(66203, v722))) != 0) {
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
                                        v120 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v722 = v120.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v122 = NewGlobalRef(v722);
                                        v119 = sub_46EF4360ED20(a1, 66203, v122);
                                    }
                                    v666 = sub_46EF4360F510(a1, v119);
                                    v678 = v666;
                                    // [for] for ( i = 0; ; i = v677 + 1 )                                                                           {                                                                             LODWORD(v673) = v1
                                    v673 = v101;
                                    v677 = i;
                                    v129 = (-1) + 1;
                                    v667 = (-1) + 1;
                                    v130 = (int)(((int)(v667 >>> 32)) >>> 32);
                                    v668.m256i_i32[2] = 88;
                                    v682 = 88;
                                    v130 = (88 + (-1)) + 1;
                                    v668.m256i_i64[0] = v130;
                                    if (String.class == 0) {
                                        break;
                                    }
                                    if (self.substring == 0) {
                                        break;
                                    }
                                    if (v119 == 0) {
                                        // goto LABEL_630;
                                    }
                                    v666 = v119.substring(v667);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    v667 = -1;
                                    if (((int)(NativeSupport.raw(66205, v721))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v134 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v721 = v134.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v136 = NewGlobalRef(v721);
                                        v133 = sub_46EF4360ED20(a1, 66205, v136);
                                    }
                                    v668.m256i_i64[0] = v133;
                                    if (String.class == 0) {
                                        break;
                                    }
                                    if (self.getBytes == 0) {
                                        break;
                                    }
                                    if (v666 == 0) {
                                        // goto LABEL_630;
                                    }
                                    v667 = v666.getBytes(v668);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    v668.m256i_i64[0] = v667;
                                    if (Cipher.class == 0) {
                                        break;
                                    }
                                    if (self.doFinal == 0) {
                                        break;
                                    }
                                    if (v666 == 0) {
                                        // goto LABEL_630;
                                    }
                                    v667 = v666.doFinal(v668);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (Qx.class == 0) {
                                        break;
                                    }
                                    if (Qx.a == 0) {
                                        break;
                                    }
                                    v667 = Qx.a(v667);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (String.class == 0) {
                                        break;
                                    }
                                    if (self.intern == 0) {
                                        break;
                                    }
                                    if (v667 == 0) {
                                        // goto LABEL_630;
                                    }
                                    v667 = v667.intern();
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (((int)v673) < 0xFF) {
                                        v150 = v673 + 1;
        }
                                    v675 = 0;
                                    v668.m256i_i32[0] = v677;
                                    v668.m256i_i64[0] = v667;
                                    if (v666 == 0) {
                                        // goto LABEL_630;
                                    }
                                    v666[(int)v677] = v667;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v666 = v682 + v129;
                                    v667 = __PAIR64__((int)(v666 >>> 32), v678);
                                    if ((((int)v682) + v129) >= ((int)v678)) {
                                        Qx.b = v666;
                                        v160 = new ConcurrentHashMap();
                                        if (v160 != 0) {
                                            if (v160 == 0) {
                                                // goto LABEL_630;
                                            }
                                            super.<init>();
                                            Qx.d = v160;
                                            v666 = 5849;
                                            v668.m256i_i64[0] = v14;
                                            v667 = Qx.a ^ 0x7D52E6B22EAF22CB;
                                            if (((int)(NativeSupport.raw(66204, v683))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v677 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v167 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v167[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v167[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v167[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v173 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v677 = v677.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v179 = new Class[2];
                                                if (Integer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Integer.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v179[0] = Integer.TYPE;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v179[1] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v189 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v191 = new Object[3];
                                                v191[0] = v677;
                                                v191[1] = "a";
                                                v191[2] = v189;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v683 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v683 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v197 = NewGlobalRef(v683);
                                                v683 = sub_46EF4360ED20(a1, 66204, v197);
                                            }
                                            v199 = new Object[2];
                                            v203 = Integer.valueOf();
                                            v199[0] = v203;
                                            v207 = Long.valueOf();
                                            v199[1] = v207;
                                            v211 = InternalUtil.invokeSpread();
                                            Qx.v = v211;
                                            v217 = new HashMap();
                                            if (v217 != 0) {
                                                v668.m256i_i32[0] = 13;
                                                if (v217 == 0) {
                                                    // goto LABEL_630;
                                                }
                                                super.<init>(v668);
                                                Qx.j = v217;
                                                if (((int)(NativeSupport.raw(66206, v720))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v223 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v720 = v223.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v225 = NewGlobalRef(v720);
                                                    v222 = sub_46EF4360ED20(a1, 66206, v225);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v666 = Cipher.getInstance(v222);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v667 = (int)(((int)(v666 >>> 32)) >>> 32);
                                                v667 = 2;
                                                if (((int)(NativeSupport.raw(66207, v719))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v231 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v719 = v231.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v233 = NewGlobalRef(v719);
                                                    v230 = sub_46EF4360ED20(a1, 66207, v233);
                                                }
                                                v668.m256i_i64[0] = v230;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v668.m256i_i64[0] = SecretKeyFactory.getInstance(v668);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v668.m256i_i32[2] = 8;
                                                v237 = new byte[8];
                                                v668.m256i_i64[1] = v237;
                                                if (v237 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v668.m256i_i64[2] = v237;
                                                v668.m256i_i32[6] = 0;
                                                v669 = __PAIR64__((int)(v680 >>> 32), v707);
                                                if ((v668.m256i_i32[6] >= v237.length) || (v668.m256i_i32[6] < 0)) {
                                                    // goto LABEL_618;
                                                }
                                                NativeSupport.setByteArrayRegion(v237, v668.m256i_u32[6], 1, v669);
                                                while (1) {
                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                    v676 = 1;
                                                    v668.m256i_i32[6] = 1;
                                                    v250 = ((long)(v14 << 8)) >> 56;
                                                    v669 = (int)(((int)(v250 >>> 32)) >>> 32);
                                                    v669 = (byte)v250;
                                                    if (v668.m256i_i64[1] == 0) {
                                                        // goto LABEL_630;
                                                    }
                                                    v252 = v668.m256i_i64[1].length;
                                                    if ((v668.m256i_i32[6] >= v252) || (v668.m256i_i32[6] < 0)) {
                                                        // goto LABEL_618;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v669);
                                                    if (v675 >= 0xFF) {
                                                        v834 = *v668.m256i_i8;
                                                        *v668.m256i_i8 = v834;
                                                    } else {
                                                        ++v243;
                                                    }
                                                    v242 = v676 + 1;
                                                    v668.m256i_i32[4] = v676 + 1;
                                                    v668.m256i_i32[6] = 8;
                                                    v241 = 8 + 8;
                                                    v674 = 0;
                                                    if (v241 == 64) {
                                                        if (DESKeySpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v668.m256i_i64[2] = new DESKeySpec();
                                                        if (v668.m256i_i64[2] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        *(v668.m256i_u64[2]) = *(v668.m256i_u64[1]);
                                                        v668.m256i_i64[1] = v668.m256i_i64[3];
                                                        v668.m256i_i64[2] = v668.m256i_i64[3];
                                                        v668.m256i_i64[3] = v668.m256i_i64[2];
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v668.m256i_i64[2] == 0) {
                                                            // goto LABEL_630;
                                                        }
                                                        super.<init>(v668.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SecretKeyFactory.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.generateSecret == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v668.m256i_i64[0] == 0) {
                                                            // goto LABEL_630;
                                                        }
                                                        v668.m256i_i64[0] = v668.m256i_i64[0].generateSecret(v668.m256i_u64[1]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v264 = new IvParameterSpec();
                                                        v668.m256i_i64[1] = v264;
                                                        if (v264 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v668.m256i_i64[2] = v264;
                                                        v668.m256i_i32[6] = 8;
                                                        v668.m256i_i64[3] = new byte[8];
                                                        if (v668.m256i_i64[3] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v668.m256i_i64[2] == 0) {
                                                            // goto LABEL_630;
                                                        }
                                                        super.<init>(v668.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cipher.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.init == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v666 == 0) {
                                                            // goto LABEL_630;
                                                        }
                                                        v666.init(v667);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v666 = 10;
                                                        v269 = new long[10];
                                                        if (v269 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v666 = 0;
                                                        if (((int)(NativeSupport.raw(66208, v718))) != 0) {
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
                                                            v272 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v718 = v272.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v274 = NewGlobalRef(v718);
                                                            v271 = sub_46EF4360ED20(a1, 66208, v274);
                                                        }
                                                        v666 = sub_46EF4360F510(a1, v271);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v667 = 0;
                                                        v668.m256i_i32[0] = 8;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        // label LABEL_292:
                                                        v673 = v666;
                                                        v710 = v674;
                                                        v674 = 8;
                                                        if (self.substring == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v271 == 0) {
                                                            // goto LABEL_630;
                                                        }
                                                        v666 = v271.substring(v667);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(66209, v717))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v285 = NativeSupport.newString(stack);
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v717 = v285.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v287 = NewGlobalRef(v717);
                                                            v284 = sub_46EF4360ED20(a1, 66209, v287);
                                                        }
                                                        if (self.getBytes == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v666 != 0) {
                                                            v666 = v666.getBytes(v284);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v667 = 0;
                                                            v668.m256i_i64[0] = v666;
                                                            v668.m256i_i32[2] = 0;
                                                            if (v666 != 0) {
                                                                if ((v668.m256i_i32[2] < v666.length) && (v668.m256i_i32[2] >= 0)) {
                                                                    v291 = GetPrimitiveArrayCritical(v666, 0);
                                                                    v668.m256i_i32[0] = *(v291 + v668.m256i_i32[2]);
                                                                    ReleasePrimitiveArrayCritical(v666, v291, 2);
                                                                    v668.m256i_i64[0] = ((long)v668.m256i_u32[0]) << 56;
                                                                    v668.m256i_i64[1] = v666;
                                                                    v668.m256i_i32[4] = 1;
                                                                    if ((v668.m256i_i32[4] < v666.length) && (v668.m256i_i32[4] >= 0)) {
                                                                        v293 = GetPrimitiveArrayCritical(v666, 0);
                                                                        v668.m256i_i32[2] = *(v293 + v668.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v666, v293, 2);
                                                                        v668.m256i_i64[2] = 2;
                                                                        v668.m256i_i64[0] = ((long)v668.m256i_u8[8]) << 48;
                                                                        v668.m256i_i64[1] = v666;
                                                                        if ((v668.m256i_i32[4] < v666.length) && (v668.m256i_i32[4] >= 0)) {
                                                                            v295 = GetPrimitiveArrayCritical(v666, 0);
                                                                            v668.m256i_i32[2] = *(v295 + v668.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v666, v295, 2);
                                                                            v668.m256i_i64[2] = 3;
                                                                            v668.m256i_i64[0] = ((long)v668.m256i_u8[8]) << 40;
                                                                            v668.m256i_i64[1] = v666;
                                                                            if ((v668.m256i_i32[4] < v666.length) && (v668.m256i_i32[4] >= 0)) {
                                                                                v297 = GetPrimitiveArrayCritical(v666, 0);
                                                                                v668.m256i_i32[2] = *(v297 + v668.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v666, v297, 2);
                                                                                v668.m256i_i64[2] = 4;
                                                                                v668.m256i_i64[0] = ((long)v668.m256i_u8[8]) << 32;
                                                                                v668.m256i_i64[1] = v666;
                                                                                if ((v668.m256i_i32[4] < v666.length) && (v668.m256i_i32[4] >= 0)) {
                                                                                    v299 = GetPrimitiveArrayCritical(v666, 0);
                                                                                    v668.m256i_i32[2] = *(v299 + v668.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v666, v299, 2);
                                                                                    v668.m256i_i64[2] = 5;
                                                                                    v668.m256i_i64[0] = (int)(v668.m256i_i32[2] << 24);
                                                                                    v668.m256i_i64[1] = v666;
                                                                                    if ((v668.m256i_i32[4] < v666.length) && (v668.m256i_i32[4] >= 0)) {
                                                                                        v301 = GetPrimitiveArrayCritical(v666, 0);
                                                                                        v668.m256i_i32[2] = *(v301 + v668.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v666, v301, 2);
                                                                                        v668.m256i_i64[2] = 6;
                                                                                        v668.m256i_i64[0] = v668.m256i_u8[8] << 16;
                                                                                        v668.m256i_i64[1] = v666;
                                                                                        if ((v668.m256i_i32[4] < v666.length) && (v668.m256i_i32[4] >= 0)) {
                                                                                            v303 = GetPrimitiveArrayCritical(v666, 0);
                                                                                            v668.m256i_i32[2] = *(v303 + v668.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v666, v303, 2);
                                                                                            v668.m256i_i64[2] = 7;
                                                                                            v668.m256i_i64[0] = (int)(v668.m256i_i16[4] << 8);
                                                                                            v668.m256i_i64[1] = v666;
                                                                                            if ((v668.m256i_i32[4] < v666.length) && (v668.m256i_i32[4] >= 0)) {
                                                                                                v305 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                v668.m256i_i32[2] = *(v305 + v668.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v666, v305, 2);
                                                                                                v668.m256i_i64[0] = v668.m256i_u8[8];
                                                                                                v668.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                *(v668.m256i_u64[1]) = *v668.m256i_i8;
                                                                                                v668.m256i_i64[0] = v668.m256i_i64[2];
                                                                                                v668.m256i_i32[2] = 8;
                                                                                                v307 = new byte[8];
                                                                                                v668.m256i_i64[1] = v307;
                                                                                                if (v307 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v682 = 0 + 1;
                                                                                                while (1) {
                                                                                                    v684 = v674;
                                                                                                    v681 = v673;
                                                                                                    v710 = v682;
                                                                                                    v668.m256i_i64[2] = v307;
                                                                                                    v668.m256i_i32[6] = 0;
                                                                                                    v669 = (int)(SHIBYTE(v668.m256i_i64[1]));
                                                                                                    if (v668.m256i_i32[6] >= v307.length) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v307, v668.m256i_u32[6], 1, v669);
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v668.m256i_i32[6] = 1;
                                                                                                    v669 = (int)(SBYTE6(v668.m256i_i64[1]));
                                                                                                    v322 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v322) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v669);
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v668.m256i_i32[6] = 2;
                                                                                                    v669 = (int)(SBYTE5(v668.m256i_i64[1]));
                                                                                                    v324 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v324) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v669);
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v668.m256i_i32[6] = 3;
                                                                                                    v326 = (int)(v668.m256i_i64[1] >>> 32);
                                                                                                    v326 = SBYTE4(v668.m256i_i64[1]);
                                                                                                    v327 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v327) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v326);
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v668.m256i_i32[6] = 4;
                                                                                                    v329 = v668.m256i_i64[1] >> 24;
                                                                                                    v329 = SBYTE3(v668.m256i_i64[1]);
                                                                                                    v330 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v330) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v329);
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v668.m256i_i32[6] = 5;
                                                                                                    v332 = v668.m256i_i64[1] >> 16;
                                                                                                    v332 = SBYTE2(v668.m256i_i64[1]);
                                                                                                    v333 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v333) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v332);
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v668.m256i_i32[6] = 6;
                                                                                                    v335 = v668.m256i_i64[1] >> 8;
                                                                                                    v335 = SBYTE1(v668.m256i_i64[1]);
                                                                                                    v336 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v336) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v335);
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v668.m256i_i32[6] = 7;
                                                                                                    v669 = (int)(((int)(v668.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                    v669 = (byte)v668.m256i_i64[1];
                                                                                                    v338 = v668.m256i_i64[1].length;
                                                                                                    if ((v668.m256i_i32[6] >= v338) || (v668.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v669);
                                                                                                    v668.m256i_i64[1] = v666;
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    if (Cipher.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.doFinal == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v668.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_630;
                                                                                                    }
                                                                                                    v668.m256i_i64[1] = v668.m256i_i64[1].doFinal(v668.m256i_u64[2]);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v668.m256i_i32[4] = 0;
                                                                                                    if (v668.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_630;
                                                                                                    }
                                                                                                    v342 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[4] >= v342) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[4] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v343 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                    v668.m256i_i32[2] = *(v343 + v668.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v343, 2);
                                                                                                    v668.m256i_i64[1] = ((long)v668.m256i_u32[2]) << 56;
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v668.m256i_i32[6] = 1;
                                                                                                    v344 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v344) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v345 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                    v668.m256i_i32[4] = *(v345 + v668.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v345, 2);
                                                                                                    v668.m256i_i64[3] = 2;
                                                                                                    v668.m256i_i64[1] = ((long)v668.m256i_u8[16]) << 48;
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v346 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v346) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v347 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                    v668.m256i_i32[4] = *(v347 + v668.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v347, 2);
                                                                                                    v668.m256i_i64[3] = 3;
                                                                                                    v668.m256i_i64[1] = ((long)v668.m256i_u8[16]) << 40;
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v348 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v348) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v349 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                    v668.m256i_i32[4] = *(v349 + v668.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v349, 2);
                                                                                                    v668.m256i_i64[3] = 4;
                                                                                                    v668.m256i_i64[1] = ((long)v668.m256i_u8[16]) << 32;
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v350 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v350) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v351 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                    v668.m256i_i32[4] = *(v351 + v668.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v351, 2);
                                                                                                    v668.m256i_i64[3] = 5;
                                                                                                    v668.m256i_i64[1] = (int)(v668.m256i_i32[4] << 24);
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v352 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v352) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v353 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                    v668.m256i_i32[4] = *(v353 + v668.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v353, 2);
                                                                                                    v668.m256i_i64[3] = 6;
                                                                                                    v668.m256i_i64[1] = v668.m256i_u8[16] << 16;
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v354 = v668.m256i_i64[1].length;
                                                                                                    if (v668.m256i_i32[6] >= v354) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v355 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                    v668.m256i_i32[4] = *(v355 + v668.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v355, 2);
                                                                                                    v668.m256i_i64[3] = 7;
                                                                                                    v668.m256i_i64[1] = (int)(v668.m256i_i16[8] << 8);
                                                                                                    v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                    v356 = v668.m256i_i64[1].length;
                                                                                                    if ((v668.m256i_i32[6] >= v356) || (v668.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v357 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                    v668.m256i_i32[4] = *(v357 + v668.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v357, 2);
                                                                                                    v668.m256i_i64[3] = 255;
                                                                                                    v668.m256i_i64[1] = v668.m256i_u8[16];
                                                                                                    *(v668.m256i_u64[1]) = *v668.m256i_i8;
                                                                                                    v668.m256i_i64[0] = v668.m256i_i64[2];
                                                                                                    if (v710 >= 0xFF) {
                                                                                                    } else {
                                                                                                        v358 = v710 + 1;
                                                                                                    }
                                                                                                    v678 = v358;
                                                                                                    if (v668.m256i_i32[2] != 0) {
                                                                                                        if (v269 == 0) {
                                                                                                            // goto LABEL_630;
                                                                                                        }
                                                                                                        if ((((int)v667) >= v269.length) || (((int)v667) < 0)) {
                                                                                                            // goto LABEL_618;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v269, (int)v667, 1, v668.m256i_i64[0]);
                                                                                                        v666 = v684;
                                                                                                        v667 = v681;
                                                                                                        if (((int)v684) < ((int)v681)) {
                                                                                                            if (((int)v678) == 255) {
                                                                                                            } else {
                                                                                                                v411 = v678 + 1;
                                                                                                            }
                                                                                                            v674 = v411;
                                                                                                            v667 = v684;
                                                                                                            v414 = v684 + 8;
                                                                                                            v668.m256i_i32[0] = v684 + 8;
                                                                                                            // goto LABEL_292;
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)(NativeSupport.raw(66210, v716))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v379 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v716 = v379.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v381 = NewGlobalRef(v716);
                                                                                                            v368 = sub_46EF4360ED20(a1, 66210, v381);
                                                                                                        }
                                                                                                        v666 = sub_46EF4360F510(a1, v368);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (v666 == 0) {
                                                                                                            // goto LABEL_630;
                                                                                                        }
                                                                                                        if ((((int)v368) >= v666.length) || (((int)v368) < 0)) {
                                                                                                            // goto LABEL_618;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v269, (int)v368, 1, v668.m256i_i64[0]);
                                                                                                        v666 = v684;
                                                                                                        v667 = v681;
                                                                                                        if (((int)v684) >= ((int)v681)) {
                                                                                                            Qx.g = v269;
                                                                                                            v420 = new ConcurrentHashMap();
                                                                                                            if (v420 != 0) {
                                                                                                                if (v420 == 0) {
                                                                                                                    // goto LABEL_630;
                                                                                                                }
                                                                                                                super.<init>();
                                                                                                                Qx.i = v420;
                                                                                                                v666 = 16564;
                                                                                                                v668.m256i_i64[0] = 0x3DC02801B06D922E;
                                                                                                                v667 = Qx.a ^ 0x3DC02D8836147684;
                                                                                                                if (((int)(NativeSupport.raw(66212, v683))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v426 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v428 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v428[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v428[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v428[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v434 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.findStatic == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v426.findStatic();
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
                                                                                                                    v444 = new Class[2];
                                                                                                                    v444[0] = Integer.TYPE;
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v444[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v451 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v453 = new Object[3];
                                                                                                                    v453[0] = v426;
                                                                                                                    v453[1] = "c";
                                                                                                                    v453[2] = v451;
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v683 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v683 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v459 = NewGlobalRef(v683);
                                                                                                                    v683 = sub_46EF4360ED20(a1, 66212, v459);
                                                                                                                }
                                                                                                                v461 = new Object[2];
                                                                                                                v465 = Integer.valueOf();
                                                                                                                v461[0] = v465;
                                                                                                                v469 = Long.valueOf();
                                                                                                                v461[1] = v469;
                                                                                                                v473 = InternalUtil.invokeSpread();
                                                                                                                v666 = v473.intValue();
                                                                                                                Qx.W = (int)v666;
                                                                                                                v480 = new HashMap();
                                                                                                                if (v480 != 0) {
                                                                                                                    v668.m256i_i32[0] = 13;
                                                                                                                    if (v480 == 0) {
                                                                                                                        // goto LABEL_630;
                                                                                                                    }
                                                                                                                    super.<init>(v668);
                                                                                                                    Qx.n = v480;
                                                                                                                    if (((int)(NativeSupport.raw(66213, v714))) != 0) {
                                                                                                                    } else {
                                                                                                                        __rdtsc();
                                                                                                                        __rdtsc();
                                                                                                                        __rdtsc();
                                                                                                                        __rdtsc();
                                                                                                                        __rdtsc();
                                                                                                                        v486 = NativeSupport.newString(stack);
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (self.intern == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v714 = v486.intern();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v488 = NewGlobalRef(v714);
                                                                                                                        v485 = sub_46EF4360ED20(a1, 66213, v488);
                                                                                                                    }
                                                                                                                    if (Cipher.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Cipher.getInstance == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v666 = Cipher.getInstance(v485);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v667 = (int)(((int)(v666 >>> 32)) >>> 32);
                                                                                                                    v667 = 2;
                                                                                                                    if (((int)(NativeSupport.raw(66214, v713))) != 0) {
                                                                                                                    } else {
                                                                                                                        __rdtsc();
                                                                                                                        v494 = NativeSupport.newString(&4522052);
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (self.intern == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v713 = v494.intern();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v496 = NewGlobalRef(v713);
                                                                                                                        v493 = sub_46EF4360ED20(a1, 66214, v496);
                                                                                                                    }
                                                                                                                    v668.m256i_i64[0] = v493;
                                                                                                                    if (SecretKeyFactory.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (SecretKeyFactory.getInstance == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v668.m256i_i64[0] = SecretKeyFactory.getInstance(v668);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v668.m256i_i32[2] = 8;
                                                                                                                    v500 = new byte[8];
                                                                                                                    v668.m256i_i64[1] = v500;
                                                                                                                    if (v500 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v668.m256i_i64[2] = v500;
                                                                                                                    v668.m256i_i32[6] = 0;
                                                                                                                    v669 = __PAIR64__((int)(v680 >>> 32), v707);
                                                                                                                    if ((v668.m256i_i32[6] >= v500.length) || (v668.m256i_i32[6] < 0)) {
                                                                                                                        // goto LABEL_618;
                                                                                                                    }
                                                                                                                    NativeSupport.setByteArrayRegion(v500, v668.m256i_u32[6], 1, v669);
                                                                                                                    v707 = v678;
                                                                                                                    while (1) {
                                                                                                                        v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                        v681 = 1;
                                                                                                                        v668.m256i_i32[6] = 1;
                                                                                                                        v669 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                                                                        if (v668.m256i_i64[1] == 0) {
                                                                                                                            // goto LABEL_630;
                                                                                                                        }
                                                                                                                        v521 = v668.m256i_i64[1].length;
                                                                                                                        if ((v668.m256i_i32[6] >= v521) || (v668.m256i_i32[6] < 0)) {
                                                                                                                            // goto LABEL_618;
                                                                                                                        }
                                                                                                                        NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v669);
                                                                                                                        if (v707 >= 0xFF) {
                                                                                                                            v809 = *v668.m256i_i8;
                                                                                                                            *v668.m256i_i8 = v809;
                                                                                                                        } else {
                                                                                                                            v522 = v707 + 1;
                                                                                                                        }
                                                                                                                        v680 = v522;
                                                                                                                        v514 = v681 + 1;
                                                                                                                        v668.m256i_i32[4] = v681 + 1;
                                                                                                                        v668.m256i_i32[6] = 8;
                                                                                                                        v504 = 8 + 8;
                                                                                                                        v707 = v680;
                                                                                                                        if (v504 == 64) {
                                                                                                                            v668.m256i_i64[2] = new DESKeySpec();
                                                                                                                            if (v668.m256i_i64[2] != 0) {
                                                                                                                                *(v668.m256i_u64[2]) = *(v668.m256i_u64[1]);
                                                                                                                                v668.m256i_i64[1] = v668.m256i_i64[3];
                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[3];
                                                                                                                                v668.m256i_i64[3] = v668.m256i_i64[2];
                                                                                                                                if (v668.m256i_i64[2] == 0) {
                                                                                                                                    // goto LABEL_630;
                                                                                                                                }
                                                                                                                                super.<init>(v668.m256i_u64[3]);
                                                                                                                                if (v668.m256i_i64[0] == 0) {
                                                                                                                                    // goto LABEL_630;
                                                                                                                                }
                                                                                                                                v668.m256i_i64[0] = v668.m256i_i64[0].generateSecret(v668.m256i_u64[1]);
                                                                                                                                v534 = new IvParameterSpec();
                                                                                                                                v668.m256i_i64[1] = v534;
                                                                                                                                if (v534 != 0) {
                                                                                                                                    v668.m256i_i64[2] = v534;
                                                                                                                                    v668.m256i_i32[6] = 8;
                                                                                                                                    v668.m256i_i64[3] = new byte[8];
                                                                                                                                    if (v668.m256i_i64[3] != 0) {
                                                                                                                                        if (v668.m256i_i64[2] == 0) {
                                                                                                                                            // goto LABEL_630;
                                                                                                                                        }
                                                                                                                                        super.<init>(v668.m256i_u64[3]);
                                                                                                                                        if (v666 == 0) {
                                                                                                                                            // goto LABEL_630;
                                                                                                                                        }
                                                                                                                                        v666.init(v667);
                                                                                                                                        v666 = 2;
                                                                                                                                        v539 = new long[2];
                                                                                                                                        if (v539 != 0) {
                                                                                                                                            v666 = 0;
                                                                                                                                            if (((int)(NativeSupport.raw(66215, v712))) != 0) {
                                                                                                                                            } else {
                                                                                                                                                __rdtsc();
                                                                                                                                                __rdtsc();
                                                                                                                                                __rdtsc();
                                                                                                                                                __rdtsc();
                                                                                                                                                v542 = NativeSupport.newString(stack);
                                                                                                                                                if (String.class == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if (self.intern == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v712 = v542.intern();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v544 = NewGlobalRef(v712);
                                                                                                                                                v541 = sub_46EF4360ED20(a1, 66215, v544);
                                                                                                                                            }
                                                                                                                                            v666 = sub_46EF4360F510(a1, v541);
                                                                                                                                            v667 = 0;
                                                                                                                                            v668.m256i_i32[0] = 8;
                                                                                                                                            v674 = v680;
                                                                                                                                            while (1) {
                                                                                                                                                v707 = 0;
                                                                                                                                                v674 = 8;
                                                                                                                                                if (self.substring == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (v541 == 0) {
                                                                                                                                                    // goto LABEL_630;
                                                                                                                                                }
                                                                                                                                                v666 = v541.substring(v667);
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (((int)(NativeSupport.raw(66216, v711))) != 0) {
                                                                                                                                                } else {
                                                                                                                                                    __rdtsc();
                                                                                                                                                    __rdtsc();
                                                                                                                                                    __rdtsc();
                                                                                                                                                    v559 = NativeSupport.newString(stack);
                                                                                                                                                    if (self.intern == 0) {
                                                                                                                                                        // goto LABEL_4;
                                                                                                                                                    }
                                                                                                                                                    v711 = v559.intern();
                                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                                        // goto LABEL_4;
                                                                                                                                                    }
                                                                                                                                                    v561 = NewGlobalRef(v711);
                                                                                                                                                    v558 = sub_46EF4360ED20(a1, 66216, v561);
                                                                                                                                                }
                                                                                                                                                if (self.getBytes == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if (v666 == 0) {
                                                                                                                                                    // goto LABEL_630;
                                                                                                                                                }
                                                                                                                                                v666 = v666.getBytes(v558);
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v667 = v707;
                                                                                                                                                v668.m256i_i64[0] = v666;
                                                                                                                                                v668.m256i_i32[2] = 0;
                                                                                                                                                if (v666 == 0) {
                                                                                                                                                    // goto LABEL_630;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[2] >= v666.length) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[2] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v565 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                                                                v668.m256i_i32[0] = *(v565 + v668.m256i_i32[2]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v666, v565, 2);
                                                                                                                                                v668.m256i_i64[0] = ((long)v668.m256i_u32[0]) << 56;
                                                                                                                                                v668.m256i_i64[1] = v666;
                                                                                                                                                v668.m256i_i32[4] = 1;
                                                                                                                                                if (v668.m256i_i32[4] >= v666.length) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[4] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v567 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                                                                v668.m256i_i32[2] = *(v567 + v668.m256i_i32[4]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v666, v567, 2);
                                                                                                                                                v668.m256i_i64[2] = 2;
                                                                                                                                                v668.m256i_i64[0] = ((long)v668.m256i_u8[8]) << 48;
                                                                                                                                                v668.m256i_i64[1] = v666;
                                                                                                                                                if (v668.m256i_i32[4] >= v666.length) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[4] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v569 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                                                                v668.m256i_i32[2] = *(v569 + v668.m256i_i32[4]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v666, v569, 2);
                                                                                                                                                v668.m256i_i64[2] = 3;
                                                                                                                                                v668.m256i_i64[0] = ((long)v668.m256i_u8[8]) << 40;
                                                                                                                                                v668.m256i_i64[1] = v666;
                                                                                                                                                if (v668.m256i_i32[4] >= v666.length) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[4] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v571 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                                                                v668.m256i_i32[2] = *(v571 + v668.m256i_i32[4]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v666, v571, 2);
                                                                                                                                                v668.m256i_i64[2] = 4;
                                                                                                                                                v668.m256i_i64[0] = ((long)v668.m256i_u8[8]) << 32;
                                                                                                                                                v668.m256i_i64[1] = v666;
                                                                                                                                                if (v668.m256i_i32[4] >= v666.length) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[4] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v573 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                                                                v668.m256i_i32[2] = *(v573 + v668.m256i_i32[4]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v666, v573, 2);
                                                                                                                                                v668.m256i_i64[2] = 5;
                                                                                                                                                v668.m256i_i64[0] = (int)(v668.m256i_i32[2] << 24);
                                                                                                                                                v668.m256i_i64[1] = v666;
                                                                                                                                                if (v668.m256i_i32[4] >= v666.length) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[4] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v575 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                                                                v668.m256i_i32[2] = *(v575 + v668.m256i_i32[4]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v666, v575, 2);
                                                                                                                                                v668.m256i_i64[2] = 6;
                                                                                                                                                v668.m256i_i64[0] = v668.m256i_u8[8] << 16;
                                                                                                                                                v668.m256i_i64[1] = v666;
                                                                                                                                                if (v668.m256i_i32[4] >= v666.length) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[4] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v577 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                                                                v668.m256i_i32[2] = *(v577 + v668.m256i_i32[4]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v666, v577, 2);
                                                                                                                                                v668.m256i_i64[2] = 7;
                                                                                                                                                v668.m256i_i64[0] = (int)(v668.m256i_i16[4] << 8);
                                                                                                                                                v668.m256i_i64[1] = v666;
                                                                                                                                                if ((v668.m256i_i32[4] >= v666.length) || (v668.m256i_i32[4] < 0)) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v579 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                                                                v668.m256i_i32[2] = *(v579 + v668.m256i_i32[4]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v666, v579, 2);
                                                                                                                                                v668.m256i_i64[0] = v668.m256i_u8[8];
                                                                                                                                                v668.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                                                                *(v668.m256i_u64[1]) = *v668.m256i_i8;
                                                                                                                                                v668.m256i_i64[0] = v668.m256i_i64[2];
                                                                                                                                                v668.m256i_i32[2] = 8;
                                                                                                                                                v581 = new byte[8];
                                                                                                                                                v668.m256i_i64[1] = v581;
                                                                                                                                                if (v581 == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v668.m256i_i64[2] = v581;
                                                                                                                                                v668.m256i_i32[6] = 0;
                                                                                                                                                v669 = (int)(SHIBYTE(v668.m256i_u64[1]));
                                                                                                                                                if (v668.m256i_i32[6] >= v581.length) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                NativeSupport.setByteArrayRegion(v581, v668.m256i_u32[6], 1, v669);
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v668.m256i_i32[6] = 1;
                                                                                                                                                v669 = (int)(SBYTE6(v668.m256i_u64[1]));
                                                                                                                                                v585 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v585) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v669);
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v668.m256i_i32[6] = 2;
                                                                                                                                                v669 = (int)(SBYTE5(v668.m256i_u64[1]));
                                                                                                                                                v587 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v587) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v669);
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v668.m256i_i32[6] = 3;
                                                                                                                                                v589 = (int)(v668.m256i_u64[1] >>> 32);
                                                                                                                                                v589 = SBYTE4(v668.m256i_u64[1]);
                                                                                                                                                v590 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v590) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v589);
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v668.m256i_i32[6] = 4;
                                                                                                                                                v592 = v668.m256i_u64[1] >> 24;
                                                                                                                                                v592 = SBYTE3(v668.m256i_u64[1]);
                                                                                                                                                v593 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v593) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v592);
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v668.m256i_i32[6] = 5;
                                                                                                                                                v595 = v668.m256i_u64[1] >> 16;
                                                                                                                                                v595 = SBYTE2(v668.m256i_u64[1]);
                                                                                                                                                v596 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v596) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v595);
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v668.m256i_i32[6] = 6;
                                                                                                                                                v598 = v668.m256i_u64[1] >> 8;
                                                                                                                                                v598 = SBYTE1(v668.m256i_u64[1]);
                                                                                                                                                v599 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v599) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v598);
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v668.m256i_i32[6] = 7;
                                                                                                                                                v669 = (int)(((int)(v668.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                                                                v669 = (byte)v668.m256i_u64[1];
                                                                                                                                                v601 = v668.m256i_i64[1].length;
                                                                                                                                                if ((v668.m256i_i32[6] >= v601) || (v668.m256i_i32[6] < 0)) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                NativeSupport.setByteArrayRegion(v668.m256i_i64[1], v668.m256i_u32[6], 1, v669);
                                                                                                                                                v668.m256i_i64[1] = v666;
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                if (Cipher.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (self.doFinal == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i64[1] == 0) {
                                                                                                                                                    // goto LABEL_630;
                                                                                                                                                }
                                                                                                                                                v668.m256i_i64[1] = v668.m256i_i64[1].doFinal(v668.m256i_u64[2]);
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v668.m256i_i32[4] = 0;
                                                                                                                                                if (v668.m256i_i64[1] == 0) {
                                                                                                                                                    // goto LABEL_630;
                                                                                                                                                }
                                                                                                                                                v605 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[4] >= v605) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[4] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v606 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                                                                v668.m256i_i32[2] = *(v606 + v668.m256i_i32[4]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v606, 2);
                                                                                                                                                v668.m256i_i64[1] = ((long)v668.m256i_u32[2]) << 56;
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v668.m256i_i32[6] = 1;
                                                                                                                                                v607 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v607) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v608 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                                                                v668.m256i_i32[4] = *(v608 + v668.m256i_i32[6]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v608, 2);
                                                                                                                                                v668.m256i_i64[3] = 2;
                                                                                                                                                v668.m256i_i64[1] = ((long)v668.m256i_u8[16]) << 48;
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v609 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v609) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v610 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                                                                v668.m256i_i32[4] = *(v610 + v668.m256i_i32[6]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v610, 2);
                                                                                                                                                v668.m256i_i64[3] = 3;
                                                                                                                                                v668.m256i_i64[1] = ((long)v668.m256i_u8[16]) << 40;
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v611 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v611) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v612 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                                                                v668.m256i_i32[4] = *(v612 + v668.m256i_i32[6]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v612, 2);
                                                                                                                                                v668.m256i_i64[3] = 4;
                                                                                                                                                v668.m256i_i64[1] = ((long)v668.m256i_u8[16]) << 32;
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v613 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v613) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v614 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                                                                v668.m256i_i32[4] = *(v614 + v668.m256i_i32[6]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v614, 2);
                                                                                                                                                v668.m256i_i64[3] = 5;
                                                                                                                                                v668.m256i_i64[1] = (int)(v668.m256i_i32[4] << 24);
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v615 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v615) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v616 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                                                                v668.m256i_i32[4] = *(v616 + v668.m256i_i32[6]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v616, 2);
                                                                                                                                                v668.m256i_i64[3] = 6;
                                                                                                                                                v668.m256i_i64[1] = v668.m256i_u8[16] << 16;
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v617 = v668.m256i_i64[1].length;
                                                                                                                                                if (v668.m256i_i32[6] >= v617) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                if (v668.m256i_i32[6] < 0) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v618 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                                                                v668.m256i_i32[4] = *(v618 + v668.m256i_i32[6]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v618, 2);
                                                                                                                                                v668.m256i_i64[3] = 7;
                                                                                                                                                v668.m256i_i64[1] = (int)(v668.m256i_i16[8] << 8);
                                                                                                                                                v668.m256i_i64[2] = v668.m256i_i64[1];
                                                                                                                                                v619 = v668.m256i_i64[1].length;
                                                                                                                                                if ((v668.m256i_i32[6] >= v619) || (v668.m256i_i32[6] < 0)) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                v620 = GetPrimitiveArrayCritical(v668.m256i_i64[1], 0);
                                                                                                                                                v668.m256i_i32[4] = *(v620 + v668.m256i_i32[6]);
                                                                                                                                                ReleasePrimitiveArrayCritical(v668.m256i_i64[1], v620, 2);
                                                                                                                                                v668.m256i_i64[3] = 255;
                                                                                                                                                v668.m256i_i64[1] = v668.m256i_u8[16];
                                                                                                                                                *(v668.m256i_u64[1]) = *v668.m256i_i8;
                                                                                                                                                v668.m256i_i64[0] = v668.m256i_i64[2];
                                                                                                                                                if (v674 < 0xFF) {
                                                                                                                                                    v633 = v674 + 1;
        }
                                                                                                                                                if (v539 == 0) {
                                                                                                                                                    // goto LABEL_630;
                                                                                                                                                }
                                                                                                                                                if ((((int)v667) >= v539.length) || (((int)v667) < 0)) {
                                                                                                                                                    // goto LABEL_618;
                                                                                                                                                }
                                                                                                                                                SetLongArrayRegion(v539, (int)v667, 1, v668.m256i_i64[0]);
                                                                                                                                                v666 = v674;
                                                                                                                                                v667 = v666;
                                                                                                                                                if (((int)v674) >= v666) {
                                                                                                                                                    Qx.k = v539;
                                                                                                                                                    v655 = new ConcurrentHashMap();
                                                                                                                                                    if (v655 != 0) {
                                                                                                                                                        if (v655 == 0) {
                                                                                                                                                            // goto LABEL_630;
                                                                                                                                                        }
                                                                                                                                                        super.<init>();
                                                                                                                                                        Qx.l = v655;
                                                                                                                                                    }
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                if (0 == 255) {
                                                                                                                                                } else {
                                                                                                                                                    v645 = 0 + 1;
                                                                                                                                                }
                                                                                                                                                v684 = v645;
                                                                                                                                                v667 = v674;
                                                                                                                                                v646 = v674 + 8;
                                                                                                                                                v668.m256i_i32[0] = v674 + 8;
                                                                                                                                                v555 = v707 + 1;
                                                                                                                                                v674 = v684;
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
                                                                                                                }
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)v667) == 255) {
                                                                                                        } else {
                                                                                                            v378 = v667 + 1;
                                                                                                        }
                                                                                                    }
                                                                                                    v681 = v378;
                                                                                                    v674 = v674;
                                                                                                    v667 = v666;
                                                                                                    v684 = v666 + 8;
                                                                                                    v668.m256i_i32[0] = v666 + 8;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.substring == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v666 == 0) {
                                                                                                        // goto LABEL_630;
                                                                                                    }
                                                                                                    v666 = v666.substring(v667);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(66211, v715))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v384 = NativeSupport.newString(stack);
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v715 = v384.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v386 = NewGlobalRef(v715);
                                                                                                        v383 = sub_46EF4360ED20(a1, 66211, v386);
                                                                                                    }
                                                                                                    if (self.getBytes == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v666 == 0) {
                                                                                                        // goto LABEL_630;
                                                                                                    }
                                                                                                    v666 = v666.getBytes(v383);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v667 = v668.m256i_i64[1];
                                                                                                    v668.m256i_i64[0] = v666;
                                                                                                    v668.m256i_i32[2] = 0;
                                                                                                    if (v666 == 0) {
                                                                                                        // goto LABEL_630;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[2] >= v666.length) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[2] < 0) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    v389 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                    v668.m256i_i32[0] = *(v389 + v668.m256i_i32[2]);
                                                                                                    ReleasePrimitiveArrayCritical(v666, v389, 2);
                                                                                                    v668.m256i_i64[0] = ((long)v668.m256i_u32[0]) << 56;
                                                                                                    v668.m256i_i64[1] = v666;
                                                                                                    v668.m256i_i32[4] = 1;
                                                                                                    if (v668.m256i_i32[4] >= v666.length) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    v391 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                    v668.m256i_i32[2] = *(v391 + v668.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v666, v391, 2);
                                                                                                    v668.m256i_i64[2] = 2;
                                                                                                    v668.m256i_i64[0] = ((long)v668.m256i_u8[8]) << 48;
                                                                                                    v668.m256i_i64[1] = v666;
                                                                                                    if (v668.m256i_i32[4] >= v666.length) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    v393 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                    v668.m256i_i32[2] = *(v393 + v668.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v666, v393, 2);
                                                                                                    v668.m256i_i64[2] = 3;
                                                                                                    v668.m256i_i64[0] = ((long)v668.m256i_u8[8]) << 40;
                                                                                                    v668.m256i_i64[1] = v666;
                                                                                                    if (v668.m256i_i32[4] >= v666.length) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    v395 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                    v668.m256i_i32[2] = *(v395 + v668.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v666, v395, 2);
                                                                                                    v668.m256i_i64[2] = 4;
                                                                                                    v668.m256i_i64[0] = ((long)v668.m256i_u8[8]) << 32;
                                                                                                    v668.m256i_i64[1] = v666;
                                                                                                    if (v668.m256i_i32[4] >= v666.length) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    v397 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                    v668.m256i_i32[2] = *(v397 + v668.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v666, v397, 2);
                                                                                                    v668.m256i_i64[2] = 5;
                                                                                                    v668.m256i_i64[0] = (int)(v668.m256i_i32[2] << 24);
                                                                                                    v668.m256i_i64[1] = v666;
                                                                                                    if (v668.m256i_i32[4] >= v666.length) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    v399 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                    v668.m256i_i32[2] = *(v399 + v668.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v666, v399, 2);
                                                                                                    v668.m256i_i64[2] = 6;
                                                                                                    v668.m256i_i64[0] = v668.m256i_u8[8] << 16;
                                                                                                    v668.m256i_i64[1] = v666;
                                                                                                    if (v668.m256i_i32[4] >= v666.length) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    if (v668.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    v401 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                    v668.m256i_i32[2] = *(v401 + v668.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v666, v401, 2);
                                                                                                    v668.m256i_i64[2] = 7;
                                                                                                    v668.m256i_i64[0] = (int)(v668.m256i_i16[4] << 8);
                                                                                                    v668.m256i_i64[1] = v666;
                                                                                                    if ((v668.m256i_i32[4] >= v666.length) || (v668.m256i_i32[4] < 0)) {
                                                                                                        // goto LABEL_618;
                                                                                                    }
                                                                                                    v403 = GetPrimitiveArrayCritical(v666, 0);
                                                                                                    v668.m256i_i32[2] = *(v403 + v668.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v666, v403, 2);
                                                                                                    *v668.m256i_i8 = v668.m256i_u8[8] | ((int)v668.m256i_u64[0]);
                                                                                                    *(v668.m256i_u64[1]) = *v668.m256i_i8;
                                                                                                    v668.m256i_i64[0] = v668.m256i_i64[2];
                                                                                                    v668.m256i_i32[2] = 8;
                                                                                                    v668.m256i_i64[1] = new byte[8];
                                                                                                    v682 = v668.m256i_i64[1] + 1;
                                                                                                    v710 = v681;
                                                                                                    if (v668.m256i_i64[1] == 0) {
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
                                                                // goto LABEL_618;
                                                            }
                                                        }
                                                        // goto LABEL_630;
                                                    }
                                                }
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                    v667 = v682 + v129;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v674 == 0) {
                                        // goto LABEL_630;
                                    }
                                    v666 = v674.charAt(v667);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)v666) == 255) {
                                    } else {
                                        v101 = v666 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_630:
            // label LABEL_631:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
