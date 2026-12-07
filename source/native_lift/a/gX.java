package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/gX
public class gX extends Enum {

    public static gX Z; // La/gX;
    public static gX M; // La/gX;
    public static gX D; // La/gX;
    public static gX c; // La/gX;
    private Function W; // Ljava/util/function/Function;
    private static gX[] s; // [La/gX;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    // native EA: 0x46ef393cd330  (()[La/gX;)
    // lift confidence: medium
    public static gX[] values() {
            long v7;

        if (gX.s == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = gX.s.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef393cd1e0  ((Ljava/lang/String;)La/gX;)
    // lift confidence: high
    public static gX valueOf(String arg0) {
        if ((gX.class != 0) && ((Enum.valueOf(gX.class, arg0) instanceof gX) == 0)) {
        }
            return null;
    }

    // native EA: 0x46ef393cd4f0  ((La/p;La/Pg;)I)
    // lift confidence: low
    public int s(p arg0, Pg arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v31;
            long v34;
            long v42;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v69;
            long v70;
            long v73;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            long v89;
            long v90;
            long v95;
            long v102;
            long v104;
            long v109;
            long v110;
            long v115;
            long v117;
            long v121;
            long v122;
            long v126;
            long v131;
            long v132;
            long v136;
            long v137;
            long v141;
            long v143;
            long v150;
            long v155;
            long v164;
            long v166;
            long v172;
            long v174;
            long v176;
            long v182;
            long v186;
            long v190;
            long v192;
            long v193;
            long v196;

        v11 = gX.a ^ 0xACC00816F6C;
        if (((int)(NativeSupport.raw(50296, v190))) == 0) {
            v31 = Object.lookup();
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v42 = MethodType.methodType();
            v196 = v31.findStatic();
            return 0;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v31;
            v57[1] = "\u00df";
            v57[2] = v55;
            v190 = InternalUtil.invokeMethodHandle();
            v190 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 50296, v63);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (self.W == 0) {
            // label LABEL_124:
            // label LABEL_125:
            return 0;
        }
        v193 = self.W.apply(arg0);
        if ((v193 instanceof List) == 0) {
            // goto LABEL_125;
        }
        if (v193 != 0) {
            v192 = (int)(v193.isEmpty());
            if ((v23 == 0) && (((int)v192) == 0)) {
                v192 = P.Y(arg1);
            }
            return 0;
        } else {
            v69 = env;
            if (NullPointerException.class == 0) {
                v70 = NativeSupport.raw(a1);
                // label LABEL_64:
                v73 = env;
                if (Pl.class == 0) {
                    // goto LABEL_127;
                }
                if ((NativeSupport.raw(a1, v70, Pl.class)) == 0) {
                    // goto LABEL_128;
                }
                if (((int)(NativeSupport.raw(50297, v190))) != 0) {
                    // label LABEL_67:
                    v75 = env;
                    v76 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v76[0] = v70;
                    if (Long.class == 0) {
                        // goto LABEL_83;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_83;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_83;
                    }
                    v82 = Long.valueOf();
                    v76[1] = v82;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_83;
                    }
                    v83 = Long.valueOf();
                    v76[2] = v83;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_83;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_83;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_83;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_83;
                    }
                    v87 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_83;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_83;
                    }
                    if (v87 != 0) {
                        Throw();
                        // label LABEL_83:
                        v90 = NativeSupport.exceptionOccurred();
                        // goto LABEL_109;
                    }
                    v174 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_83;
                    v90 = NativeSupport.raw(a1);
                    // label LABEL_109:
                    v73 = env;
                    if ((NativeSupport.raw(a1, v90, Pl.class)) != 0) {
                        // goto LABEL_112;
                    }
                    // label LABEL_128:
                    v137 = env;
                    // goto LABEL_129;
                    // label LABEL_127:
                    NativeSupport.raw(a1);
                    // goto LABEL_128;
                    // label LABEL_108:
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_109;
                }
                if (Object.class == 0) {
                    // goto LABEL_83;
                }
                if (lookup == 0) {
                    // goto LABEL_83;
                }
                v89 = Object.lookup();
                // goto LABEL_83;
                v75 = env;
                if (Class.class == 0) {
                    // goto LABEL_108;
                }
                v95 = NativeSupport.raw(a1, 3, Class.class, 0);
                v75 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
                v75 = env;
                if (String.class == 0) {
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, v95, 1, String.class);
                v75 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, v95, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_83;
                }
                v102 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                // goto LABEL_83;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_83;
                }
                v104 = env;
                if (self.findStatic == 0) {
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_109;
                }
                v186 = NativeSupport.raw(a1, "a");
                v89.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                if (Pl.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_128;
                }
                v109 = env;
                v110 = NativeSupport.raw(a1, 3, Class.class, 0, v186, v102);
                v109 = env;
                NativeSupport.raw(a1, v110, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_107;
                }
                v115 = env;
                if (Long.TYPE == 0) {
                    v122 = NativeSupport.raw(a1);
                    // goto LABEL_172;
                }
                v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v110[1] = v117;
                v110[2] = Long.TYPE;
                // label LABEL_107:
                // label LABEL_172:
                if ((v122 instanceof Pl) == 0) {
                    v137 = env;
                    // goto LABEL_129;
                }
                // label LABEL_112:
                if (((int)(NativeSupport.raw(50298, v190))) == 0) {
                    v141 = Object.lookup();
                    return 0;
                    v143 = new Class[3];
                    v143[0] = MethodHandles.Lookup.class;
                    v143[1] = String.class;
                    v143[2] = MethodType.class;
                    v150 = MethodType.methodType();
                    return 0;
                    v141.findStatic();
                    return 0;
                    v155 = new Class[3];
                    v155[0] = Object.class;
                    v155[1] = Long.TYPE;
                    v155[2] = Long.TYPE;
                    v164 = MethodType.methodType();
                    v166 = new Object[3];
                    v166[0] = v141;
                    v166[1] = "\u00df";
                    v166[2] = v164;
                    v190 = InternalUtil.invokeMethodHandle();
                    v190 = InternalUtil.spreadOf();
                    v172 = NewGlobalRef(v190);
                    v190 = sub_46EF4360ED20(a1, 50298, v172);
                }
                v126 = new Object[3];
                v126[0] = v122;
                v131 = Long.valueOf();
                v126[1] = v131;
                v132 = Long.valueOf();
                v126[2] = v132;
                v136 = InternalUtil.invokeSpread();
                if (v136 != 0) {
                    v137 = env;
                    // label LABEL_129:
                    NativeSupport.raw(a1);
                    return 0;
                }
                // goto LABEL_124;
                v109 = env;
                v176 = NativeSupport.raw(a1, 3, Object.class, 0, v110);
                v176[0] = v89;
                v176[1] = "\u00df";
                v176[2] = v121;
                v190 = InternalUtil.invokeMethodHandle();
                v190 = InternalUtil.spreadOf();
                v182 = NewGlobalRef(v190);
                v190 = sub_46EF4360ED20(a1, 50297, v182);
                // goto LABEL_67;
                // goto LABEL_107;
                v122 = NativeSupport.raw(a1);
                // goto LABEL_172;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v70 = NativeSupport.exceptionOccurred();
        // goto LABEL_64;
    }

    public gX(String arg0, int arg1, Function arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef393cf550  (([Ljava/lang/Object;)[La/gX;)
    // lift confidence: high
    private static gX[] k(Object[] arg0) {
            long v4;

        v4 = new gX[4];
        if (v4 != 0) {
            v4[0] = gX.Z;
            v4[1] = gX.M;
            v4[2] = gX.D;
            v4[3] = gX.c;
        }
            return v4[3] = gX.c;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef393cf950  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef393cf960  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef393d00f0  ((JJ)I)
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
        if (gX.class == 0) {
            // goto LABEL_138;
        }
        if (gX.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gX.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= gX.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (gX.d[0] != 0) {
            // goto LABEL_7;
        }
        if (gX.class == 0) {
            // goto LABEL_138;
        }
        if (gX.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gX.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= gX.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((gX.b[0] != 0) && ((gX.b[0] instanceof String) != 0)) {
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
                    v62 = ((-11) + ((v5 >> 35) & 0x7F)) + ((((-11) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = gX.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (gX.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = gX.b[0].toCharArray();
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
                        if (gX.class == 0) {
                            break;
                        }
                        if (gX.d == 0) {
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
                        if (gX.d == 0) {
                            // goto LABEL_135;
                        }
                        gX.d[(int)v6] = v50;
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

    // native EA: 0x46ef393d0fb0  (()V)
    // lift confidence: low
    private static void a() {
            long v12;
            long v14;
            long v16;
            long v18;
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
            long v35;
            long v36;
            long v37;
            long v38;
            long v39;
            long v40;
            long v41;
            Object[] v52 = new Object[4];
            Object[] v55 = new Object[7];
            Object[] v58 = new Object[4];
            Object[] v59 = new Object[9];

        if (((int)(NativeSupport.raw(50299, v41))) != 0) {
            if (gX.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x33005500080011);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 50299, v14);
            if (gX.b != 0) {
                // label LABEL_7:
                gX.b[0] = v41;
                if (((int)(NativeSupport.raw(50300, v40))) != 0) {
                } else {
                    __rdtsc();
                    v16 = NativeSupport.newString(&0x5D0047000C0030);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 50300, v18);
                }
                gX.b[1] = v40;
                if (((int)(NativeSupport.raw(50301, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x62000000480042);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 50301, v21);
                }
                gX.b[2] = v39;
                if (((int)(NativeSupport.raw(50302, v38))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v22 = NativeSupport.newString(stack);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 50302, v24);
                }
                gX.b[3] = v38;
                if (((int)(NativeSupport.raw(50303, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 50303, v27);
                }
                gX.b[4] = v37;
                if (((int)(NativeSupport.raw(50304, v36))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 50304, v30);
                }
                gX.b[5] = v36;
                if (((int)(NativeSupport.raw(50305, v35))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 50305, v33);
                }
                gX.b[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef393d1a80  ((JJ)Ljava/lang/Class;)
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

        v53 = gX.a(arg0);
        v54 = v53;
        if (gX.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= gX.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((gX.b[0] == 0) || (v15 = gX.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((gX.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (gX.class == 0) {
            // goto LABEL_41;
        }
        if (gX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (gX.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, gX.class, gX.d);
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
        if (gX.class == 0) {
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
        if (gX.class == 0) {
            // goto LABEL_41;
        }
        if (gX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, gX.class, gX.b);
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

    // native EA: 0x46ef393d2260  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef393d26e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (gX.class == 0) {
            // goto LABEL_4;
        }
        if (gX.a == 0) {
            // goto LABEL_4;
        }
        v30 = gX.a(arg0);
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
                if (gX.class == 0) {
                    // goto LABEL_4;
                }
                if (gX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = gX.b(v30);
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

    // native EA: 0x46ef393d2ac0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (gX.class == 0) {
            // goto LABEL_4;
        }
        if (gX.a == 0) {
            // goto LABEL_4;
        }
        v150 = gX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (gX.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= gX.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (gX.b[0] != 0) {
            v16 = gX.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (gX.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (gX.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < gX.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (gX.d[0] != 0) {
                        v150 = gX.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (gX.d[0] != 0) {
                            v150 = gX.d[0].substring(v151);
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
                            if (gX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = gX.b(v150);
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
                            if (gX.d[0] != 0) {
                                v150 = gX.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (gX.d[0] != 0) {
                                    v150 = gX.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (gX.d[0] != 0) {
                                        v150 = gX.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = gX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (gX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = gX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (gX.b == 0) {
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
                                                if (gX.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                gX.b[(int)v151] = v124;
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
                                                        if (gX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (gX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = gX.b(v150);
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
                                            if (gX.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gX.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(50306, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 50306, v94);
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
                                                if (((int)(NativeSupport.raw(50307, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 50307, v148);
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
                                            if (gX.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gX.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = gX.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (gX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (gX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = gX.b(&0x1356CA66847B9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = gX.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (gX.class == 0) {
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
        v108 = gX.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (gX.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = gX.b[0].getKey();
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

    // native EA: 0x46ef393d4ad0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef393d5250  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (gX.class == 0) {
            // goto LABEL_4;
        }
        if (gX.a == 0) {
            // goto LABEL_4;
        }
        v37 = gX.a(arg0);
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
                if (gX.class == 0) {
                    // goto LABEL_4;
                }
                if (gX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = gX.b(v37);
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

    // native EA: 0x46ef393d74f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (gX.class == 0) {
            // goto LABEL_4;
        }
        if (gX.a == 0) {
            // goto LABEL_4;
        }
        v315 = gX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (gX.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= gX.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((gX.b[0] == 0) || (v16 = gX.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = gX.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (gX.b[0] != 0) {
                v315 = gX.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (gX.class == 0) {
            // goto LABEL_4;
        }
        if (gX.b == 0) {
            // goto LABEL_4;
        }
        v315 = gX.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (gX.class == 0) {
                    // goto LABEL_4;
                }
                if (gX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = gX.b(v315);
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
        if (gX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (gX.a == 0) {
                // goto LABEL_4;
            }
            v315 = gX.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(50314, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 50314, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = gX.b(&0x1356CA66847B9);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (gX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = gX.b(v315);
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
                        if (gX.b == 0) {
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
                        if (gX.b == 0) {
                            // goto LABEL_289;
                        }
                        gX.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(50315, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 50315, v172);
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
                        if (((int)(NativeSupport.raw(50316, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 50316, v197);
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
                        if (gX.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gX.b[0].getName();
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
                        if (gX.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gX.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(50317, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 50317, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (gX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (gX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = gX.b(&0x1356CA66847B9);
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
            if (gX.class == 0) {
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

    // native EA: 0x46ef393d56b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 204)) > 0x18) || (, !(_bittest(&25169921, (int)(v139 + 52))))) {
            if (gX.class == 0) {
                // goto LABEL_18;
            }
            if (gX.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (gX.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, gX.class, gX.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (gX.b == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, gX.class, gX.b);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (gX.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, gX.class, gX.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 223) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 253) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (gX.class == 0) {
            // goto LABEL_18;
        }
        if (gX.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, gX.class, gX.c, arg4);
        v20 = env;
        if (gX.b == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, gX.class, gX.b);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (gX.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, gX.class, gX.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 204:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 227:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 216:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(50308, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 50308, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(50309, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 50309, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(50310, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 50310, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef393daa10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = gX.a(arg0);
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

    // native EA: 0x46ef393db0c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (gX.class == 0) {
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
        if (gX.class == 0) {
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
        if (((int)(NativeSupport.raw(50311, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 50311, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(50312, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 50312, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(50313, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 50313, v79);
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
            super.<init>(v86, gX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef393dc270  (()V)
    // lift confidence: low
    private static void _f39bc911dd0d7ccdd2b7528f9f8dde26() {
            long v14;
            long v23;
            long v28;
            long v32;
            long v34;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v47;
            int v50;
            long v57;
            long v64;
            long v66;
            int v71;
            int v74;
            int v80;
            long v81;
            int v87;
            long v93;
            long v94;
            long v96;
            long v105;
            int v110;
            long v111;
            long v121;
            long v123;
            int v127;
            long v128;
            int v133;
            long v135;
            long v137;
            long v139;
            int v140;
            long v145;
            int v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v173;
            long v179;
            long v183;
            long v189;
            long v194;
            long v200;
            int v201;
            long v206;
            int v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v234;
            long v240;
            long v244;
            long v250;
            long v255;
            long v261;
            int v262;
            long v267;
            int v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v295;
            long v301;
            long v305;
            long v311;
            long v316;
            long v322;
            int v323;
            long v328;
            int v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v356;
            long v362;
            long v366;
            long v372;
            long v377;
            long v392;
            long v394;
            long v395;
            long v397;
            long v398;
            long v400;
            long v401;
            long v403;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;
            long v419;
            long v421;
            long v422;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            int v452;
            Object[] v453 = new Object[2];
            Object[] v455 = new Object[6];
            Object[] v457 = new Object[6];
            Object[] v459 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v411 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v411 == 0) {
            // goto LABEL_384;
        }
        v411 = v411.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Se == 0) {
            // goto LABEL_4;
        }
        v411 = odd.Se(v411);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gX.class == 0) {
            // goto LABEL_4;
        }
        if (gX.a == 0) {
            // goto LABEL_4;
        }
        gX.a = v411;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = gX.a ^ 0x7948559FA6F5;
        v411 = (int)(((gX.a ^ 0x7948559FA6F5) >> 32) >>> 32);
        v411 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v411 = new Object[(int)v411];
        if (v411 == 0) {
            // goto LABEL_4;
        }
        if (gX.b == 0) {
            // goto LABEL_4;
        }
        gX.b = v411;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v411 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v411 = new String[(int)v411];
        if (v411 == 0) {
            // goto LABEL_4;
        }
        if (gX.d == 0) {
            // goto LABEL_4;
        }
        gX.d = v411;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gX.a == 0) {
            // goto LABEL_4;
        }
        gX.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(50318, v428))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v428 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v428);
            v23 = sub_46EF4360ED20(env, 50318, v43);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v411 = Cipher.getInstance(v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v412 = (int)(((int)(v411 >>> 32)) >>> 32);
        v412 = 2;
        if (((int)(NativeSupport.raw(50319, v427))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v427 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v427);
            v28 = sub_46EF4360ED20(env, 50319, v46);
        }
        v413.m256i_i64[0] = v28;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v413.m256i_i64[0] = SecretKeyFactory.getInstance(v413);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v413.m256i_i32[2] = 8;
        v32 = new byte[8];
        v413.m256i_i64[1] = v32;
        if (v32 == 0) {
            // goto LABEL_4;
        }
        v413.m256i_i64[2] = v32;
        v413.m256i_i32[6] = 0;
        v34 = HIBYTE(gX.a);
        v414 = (int)(((int)(v34 >>> 32)) >>> 32);
        v414 = (byte)v34;
        if ((v413.m256i_i32[6] >= v32.length) || (v413.m256i_i32[6] < 0)) {
            // label LABEL_387:
            // label LABEL_385:
            // goto LABEL_4;
        }
        NativeSupport.setByteArrayRegion(v32, v413.m256i_u32[6], 1, v414);
        do {
            v413.m256i_i64[2] = v413.m256i_i64[1];
            v413.m256i_i32[6] = 1;
            v414 = (int)((byte)(((long)(v14 << 8)) >> 56));
            if (v413.m256i_i64[1] == 0) {
                // goto LABEL_384;
            }
            v50 = v413.m256i_i64[1].length;
            if ((v413.m256i_i32[6] >= v50) || (v413.m256i_i32[6] < 0)) {
                // goto LABEL_387;
            }
            NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v414);
            if (0 < 0xFF) {
                v47 = 0 + 1;
            } else {
                v452 = *v413.m256i_i8;
                *v413.m256i_i8 = v452;
            }
            v413.m256i_i32[4] = ++v38;
            v413.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v413.m256i_i64[2] = new DESKeySpec();
        if (v413.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v413.m256i_u64[2]) = *(v413.m256i_u64[1]);
        v413.m256i_i64[1] = v413.m256i_i64[3];
        v413.m256i_i64[2] = v413.m256i_i64[3];
        v413.m256i_i64[3] = v413.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v413.m256i_i64[2] == 0) {
            // goto LABEL_384;
        }
        super.<init>(v413.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v413.m256i_i64[0] == 0) {
            // goto LABEL_384;
        }
        v413.m256i_i64[0] = v413.m256i_i64[0].generateSecret(v413.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v57 = new IvParameterSpec();
        v413.m256i_i64[1] = v57;
        if (v57 == 0) {
            // goto LABEL_4;
        }
        v413.m256i_i64[2] = v57;
        v413.m256i_i32[6] = 8;
        v413.m256i_i64[3] = new byte[8];
        if (v413.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v413.m256i_i64[2] == 0) {
            // goto LABEL_384;
        }
        super.<init>(v413.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v411 == 0) {
            // label LABEL_384:
            // goto LABEL_385;
        }
        v411.init(v412);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v411 = 4;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v64 = new String[(int)v411];
        if (v64 == 0) {
            // goto LABEL_4;
        }
        v411 = 0;
        if (((int)(NativeSupport.raw(50320, v426))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v135 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v426 = v135.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v137 = NewGlobalRef(v426);
            v66 = sub_46EF4360ED20(env, 50320, v137);
        }
        v411 = sub_46EF4360F510(env, v66);
        while (2) {
            v410 = 0;
            v80 = (-1) + 1;
            v412 = (-1) + 1;
            v81 = (int)(((int)(v412 >>> 32)) >>> 32);
            v413.m256i_i32[2] = 8;
            v81 = (8 + (-1)) + 1;
            v413.m256i_i64[0] = v81;
            if (v66 != 0) {
                v411 = v66.substring(v412);
                while (1) {
                    v421 = 0;
                    v422 = v80;
                    v412 = -1;
                    if (((int)(NativeSupport.raw(50322, v424))) != 0) {
                    } else {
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
                        v424 = v94.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v96 = NewGlobalRef(v424);
                        v93 = sub_46EF4360ED20(env, 50322, v96);
                    }
                    v413.m256i_i64[0] = v93;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v411 == 0) {
                        // goto LABEL_384;
                    }
                    v412 = v411.getBytes(v413);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v413.m256i_i64[0] = v412;
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v411 == 0) {
                        // goto LABEL_384;
                    }
                    v412 = v411.doFinal(v413);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (gX.class == 0) {
                        // goto LABEL_4;
                    }
                    if (gX.a == 0) {
                        // goto LABEL_4;
                    }
                    v412 = gX.a(v412);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    if (v412 == 0) {
                        // goto LABEL_384;
                    }
                    v412 = v412.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v410 >= 0xFF) {
                        v105 = v412;
                    } else {
                        v110 = v410 + 1;
                    }
                    v413.m256i_i32[0] = v421;
                    v413.m256i_i64[0] = v412;
                    if (((int)v105) != 0) {
                        break;
                    }
                    if (v64 == 0) {
                        // goto LABEL_384;
                    }
                    v64[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v411 = v422 + 8;
                    v412 = __PAIR64__((int)(v411 >>> 32), v411);
                    if ((((int)v422) + 8) >= v411) {
                        v139 = new gX();
                        if (v139 != 0) {
                            v413.m256i_i64[0] = v64;
                            v413.m256i_i32[2] = 2;
                            v140 = jni_558(env);
                            if ((v413.m256i_i32[2] >= v140) || (v413.m256i_i32[2] < 0)) {
                                // goto LABEL_387;
                            }
                            v413.m256i_i64[0] = v64[0];
                            v413.m256i_i32[2] = 0;
                            if (((int)(NativeSupport.raw(50323, v409))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v419 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v145 = new Class[1];
                                v145[0] = Object.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v421 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (p.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (MethodHandleNatives.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v157 = ((long)(new Class[0])) >> 32;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v392 = (int)(v157 >>> 32);
                                v159 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                v392 = 5;
                                v422 = MethodHandleNatives.linkMethodHandleConstant();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v161 = new Class[1];
                                v161[0] = p.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v163 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v165 = new Class[6];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v165[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v165[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v165[2] = MethodType.class;
                                v165[3] = MethodType.class;
                                if (MethodHandle.class == 0) {
                                    // goto LABEL_4;
                                }
                                v165[4] = MethodHandle.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v165[5] = MethodType.class;
                                v173 = MethodType.methodType();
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
                                v419.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v394 = new Class[0];
                                v179 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v183 = new Object[6];
                                v183[0] = v419;
                                v183[1] = "apply";
                                v183[2] = v179;
                                v183[3] = v421;
                                v183[4] = v422;
                                v183[5] = v163;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v409 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v409 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v189 = NewGlobalRef(v409);
                                v409 = sub_46EF4360ED20(env, 50323, v189);
                            }
                            new Object[0];
                            v194 = InternalUtil.invokeSpread();
                            v413.m256i_i64[2] = v194;
                            if (v139 == 0) {
                                // goto LABEL_384;
                            }
                            super.<init>(v413);
                            gX.Z = v139;
                            v200 = new gX();
                            if (v200 != 0) {
                                v413.m256i_i64[0] = v64;
                                v413.m256i_i32[2] = 1;
                                v201 = jni_558(env);
                                if ((v413.m256i_i32[2] >= v201) || (v413.m256i_i32[2] < 0)) {
                                    // goto LABEL_387;
                                }
                                v413.m256i_i64[0] = v64[0];
                                v413.m256i_i32[2] = 1;
                                if (((int)(NativeSupport.raw(50324, v409))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v419 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v206 = new Class[1];
                                    v206[0] = Object.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v421 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (p.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (MethodHandleNatives.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v218 = ((long)(new Class[0])) >> 32;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v395 = (int)(v218 >>> 32);
                                    v220 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    v395 = 5;
                                    v422 = MethodHandleNatives.linkMethodHandleConstant();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v222 = new Class[1];
                                    v222[0] = p.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v224 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v226 = new Class[6];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v226[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v226[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v226[2] = MethodType.class;
                                    v226[3] = MethodType.class;
                                    if (MethodHandle.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v226[4] = MethodHandle.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v226[5] = MethodType.class;
                                    v234 = MethodType.methodType();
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
                                    v419.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v397 = new Class[0];
                                    v240 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v244 = new Object[6];
                                    v244[0] = v419;
                                    v244[1] = "apply";
                                    v244[2] = v240;
                                    v244[3] = v421;
                                    v244[4] = v422;
                                    v244[5] = v224;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v409 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v409 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v250 = NewGlobalRef(v409);
                                    v409 = sub_46EF4360ED20(env, 50324, v250);
                                }
                                new Object[0];
                                v255 = InternalUtil.invokeSpread();
                                v413.m256i_i64[2] = v255;
                                if (v200 == 0) {
                                    // goto LABEL_384;
                                }
                                super.<init>(v413);
                                gX.M = v200;
                                v261 = new gX();
                                if (v261 != 0) {
                                    v413.m256i_i64[0] = v64;
                                    v413.m256i_i32[2] = 3;
                                    v262 = jni_558(env);
                                    if ((v413.m256i_i32[2] >= v262) || (v413.m256i_i32[2] < 0)) {
                                        // goto LABEL_387;
                                    }
                                    v413.m256i_i64[0] = v64[0];
                                    v413.m256i_i32[2] = 2;
                                    if (((int)(NativeSupport.raw(50325, v409))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v419 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v267 = new Class[1];
                                        v267[0] = Object.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v421 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (p.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (MethodHandleNatives.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v279 = ((long)(new Class[0])) >> 32;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v398 = (int)(v279 >>> 32);
                                        v281 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        v398 = 5;
                                        v422 = MethodHandleNatives.linkMethodHandleConstant();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v283 = new Class[1];
                                        v283[0] = p.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v285 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v287 = new Class[6];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v287[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v287[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v287[2] = MethodType.class;
                                        v287[3] = MethodType.class;
                                        if (MethodHandle.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v287[4] = MethodHandle.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v287[5] = MethodType.class;
                                        v295 = MethodType.methodType();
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
                                        v419.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v400 = new Class[0];
                                        v301 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v305 = new Object[6];
                                        v305[0] = v419;
                                        v305[1] = "apply";
                                        v305[2] = v301;
                                        v305[3] = v421;
                                        v305[4] = v422;
                                        v305[5] = v285;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v409 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v409 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v311 = NewGlobalRef(v409);
                                        v409 = sub_46EF4360ED20(env, 50325, v311);
                                    }
                                    new Object[0];
                                    v316 = InternalUtil.invokeSpread();
                                    v413.m256i_i64[2] = v316;
                                    if (v261 == 0) {
                                        // goto LABEL_384;
                                    }
                                    super.<init>(v413);
                                    gX.D = v261;
                                    v322 = new gX();
                                    if (v322 != 0) {
                                        v413.m256i_i64[0] = v64;
                                        v413.m256i_i32[2] = 0;
                                        v323 = jni_558(env);
                                        if ((v413.m256i_i32[2] >= v323) || (v413.m256i_i32[2] < 0)) {
                                            // goto LABEL_387;
                                        }
                                        v413.m256i_i64[0] = v64[0];
                                        v413.m256i_i32[2] = 3;
                                        if (((int)(NativeSupport.raw(50326, v409))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v421 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v328 = new Class[1];
                                            v328[0] = Object.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v410 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (p.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (MethodHandleNatives.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v340 = ((long)(new Class[0])) >> 32;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v401 = (int)(v340 >>> 32);
                                            v342 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            v401 = 5;
                                            v419 = MethodHandleNatives.linkMethodHandleConstant();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v344 = new Class[1];
                                            v344[0] = p.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v346 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v348 = new Class[6];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v348[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v348[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v348[2] = MethodType.class;
                                            v348[3] = MethodType.class;
                                            if (MethodHandle.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v348[4] = MethodHandle.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v348[5] = MethodType.class;
                                            v356 = MethodType.methodType();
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
                                            v421.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v403 = new Class[0];
                                            v362 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v366 = new Object[6];
                                            v366[0] = v421;
                                            v366[1] = "apply";
                                            v366[2] = v362;
                                            v366[3] = v410;
                                            v366[4] = v419;
                                            v366[5] = v346;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v409 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v409 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v372 = NewGlobalRef(v409);
                                            v409 = sub_46EF4360ED20(env, 50326, v372);
                                        }
                                        new Object[0];
                                        v377 = InternalUtil.invokeSpread();
                                        v413.m256i_i64[2] = v377;
                                        if (v322 == 0) {
                                            // goto LABEL_384;
                                        }
                                        super.<init>(v413);
                                        gX.c = v322;
                                        v411 = 0;
                                        v411 = new Object[(int)v411];
                                        if (v411 != 0) {
                                            v411 = gX.k(v411);
                                            gX.s = v411;
                                        }
                                    }
                                }
                            }
                        }
                        // goto LABEL_4;
                    }
                    v412 = v422 + 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v66 == 0) {
                        // goto LABEL_384;
                    }
                    v411 = v66.charAt(v412);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v110 != 255) {
                        ++v110;
                        // label LABEL_134:
                        // goto LABEL_135;
                    }
                    // label LABEL_135:
                    v127 = v411 + 1;
                    v412 = v411 + 1;
                    v128 = (int)(((int)(v412 >>> 32)) >>> 32);
                    v413.m256i_i32[2] = v411;
                    v128 = (v411 + v411) + 1;
                    v413.m256i_i64[0] = v128;
                    if (v66 == 0) {
                        // goto LABEL_384;
                    }
                    v411 = v66.substring(v412);
                    v87 = v421 + 1;
                    continue;
                    // goto LABEL_4;
                }
                if (v410 == 0) {
                    // goto LABEL_384;
                }
                v410[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                v411 = v422 + 8;
                v412 = __PAIR64__((int)(v411 >>> 32), v411);
                if ((((int)v422) + 8) < v411) {
                    v412 = v422 + 8;
                    if (v66 == 0) {
                        // goto LABEL_384;
                    }
                    v411 = v66.charAt(v412);
                    v133 = v421 + 1;
                    v71 = v110 + 1;
                    v74 = v421 + 1;
                    if (v110 == 255) {
                    }
                    continue;
                    break;
                }
                if (((int)(NativeSupport.raw(50321, v425))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v121 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v425 = v121.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v123 = NewGlobalRef(v425);
                    v111 = sub_46EF4360ED20(env, 50321, v123);
                }
                v411 = sub_46EF4360F510(env, v111);
                if (NativeSupport.hasException()) {
                    break;
                }
                // goto LABEL_134;
                break;
            }
            // goto LABEL_384;
            break;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
