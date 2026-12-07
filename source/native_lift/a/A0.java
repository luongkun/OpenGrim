package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/A0
public class A0 {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public A0() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef35cccf00  (([Ljava/lang/Object;)V)
    // lift confidence: low
    static void S(Object[] arg0) {
            byte v7;
            long v14;
            long v15;
            long v21;
            long v22;
            long v26;
            byte v28;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v46;
            long v51;
            long v52;
            long v54;
            long v56;
            long v62;
            long v63;
            long v67;
            long v68;
            long v73;
            long v75;
            long v82;
            long v87;
            long v90;
            long v98;
            long v100;
            long v106;
            long v108;
            long v110;
            long v117;
            long v119;
            long v125;
            long v127;
            long v132;
            long v135;
            long v137;
            long v143;
            long v145;
            long v147;
            long v154;
            long v159;
            long v164;
            long v167;
            long v169;
            long v175;
            long v178;
            long v184;
            long v185;
            long v191;
            long v193;
            long v196;
            long v200;
            long v208;
            long v214;
            long v218;
            long v220;
            long v226;
            long v230;
            long v235;
            long v236;

        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if (arg0.length <= 0) {
            // goto LABEL_42;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_42:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_62:
            return;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(96432, v235))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_47;
            }
            if (lookup == 0) {
                // goto LABEL_47;
            }
            v51 = Object.lookup();
            // goto LABEL_47;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_196;
            }
            v110 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_196;
            }
            NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
            v30 = env;
            if (String.class == 0) {
                // goto LABEL_196;
            }
            NativeSupport.raw(a1, v110, 1, String.class);
            v30 = env;
            if (MethodType.class == 0) {
                // goto LABEL_196;
            }
            NativeSupport.raw(a1, v110, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_47;
            }
            v117 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            // goto LABEL_47;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_47;
            }
            v119 = env;
            if (self.findStatic == 0) {
                // goto LABEL_197;
            }
            NativeSupport.raw(a1, "a");
            v51.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (Boolean.class == 0) {
                // goto LABEL_47;
            }
            v125 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_198;
            }
            v236 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_196;
            }
            v127 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_47;
            }
            v125 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_198;
            }
            v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v127[0] = v132;
            v127[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_47;
            }
            v135 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_196;
            }
            v137 = NativeSupport.raw(a1, 3, Object.class, 0, v127, v117);
            v137[0] = v51;
            v137[1] = "\u00fc";
            v137[2] = v135;
            if (InternalUtil.class == 0) {
                // goto LABEL_47;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_47;
            }
            v235 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_47;
            }
            v235 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            v143 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 96432, v143);
        }
        v14 = env;
        if (Object.class == 0) {
            v52 = NativeSupport.raw(a1);
            v108 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v52, Pl.class)) != 0) {
                    // goto LABEL_50;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v68 = env;
            // goto LABEL_125;
        }
        v15 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_47;
        }
        if (Long.class == 0) {
            // goto LABEL_47;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_47;
        }
        v21 = Long.valueOf();
        v15[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        v22 = Long.valueOf();
        v15[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_47;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_47;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_47;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (Boolean.class == 0) {
            // goto LABEL_47;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_47;
        }
        v28 = v26.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (v28 != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(96433, v235))) != 0) {
            // goto LABEL_28;
        }
        if (Object.class == 0) {
            // goto LABEL_47;
        }
        if (lookup == 0) {
            // goto LABEL_47;
        }
        v145 = Object.lookup();
        // goto LABEL_47;
        v30 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v147 = NativeSupport.raw(a1, 3, Class.class, 0);
        v30 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
        v30 = env;
        if (String.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v147, 1, String.class);
        v30 = env;
        if (MethodType.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v147, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_47;
        }
        v154 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        // goto LABEL_47;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_47;
        }
        v119 = env;
        if (self.findStatic == 0) {
            // goto LABEL_197;
        }
        v230 = NativeSupport.raw(a1, "a");
        v236 = v145.findStatic();
        // goto LABEL_47;
        v30 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v159 = NativeSupport.raw(a1, 2, Class.class, 0, v230, v154);
        if (Long.class == 0) {
            // goto LABEL_47;
        }
        v125 = env;
        v164 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v159[0] = v164;
        v159[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_47;
        }
        v167 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_196;
        }
        v169 = NativeSupport.raw(a1, 3, Object.class, 0, v159);
        v169[0] = v145;
        v169[1] = "\u00fc";
        v169[2] = v167;
        if (InternalUtil.class == 0) {
            // goto LABEL_47;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_47;
        }
        v235 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_47;
        }
        v235 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        v175 = NewGlobalRef(v235);
        v235 = sub_46EF4360ED20(a1, 96433, v175);
        // label LABEL_28:
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_196;
        }
        v31 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_47;
        }
        if (Long.class == 0) {
            // goto LABEL_47;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_47;
        }
        v37 = Long.valueOf();
        v31[0] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        v38 = Long.valueOf();
        v31[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_47;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_47;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_47;
        }
        v42 = InternalUtil.invokeSpread();
        v44 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_38:
            v46 = NativeSupport.raw(a1);
            // goto LABEL_48;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_47;
        }
        if (((int)(NativeSupport.raw(96434, v235))) != 0) {
            // label LABEL_155:
            v30 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0, v31);
            v178[0] = v42;
            v184 = Long.valueOf();
            v178[1] = v184;
            v185 = Long.valueOf();
            v178[2] = v185;
            InternalUtil.invokeSpread();
            v44 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_47;
            // goto LABEL_196;
        }
        // label LABEL_47:
        v46 = NativeSupport.exceptionOccurred();
        // goto LABEL_48;
        v30 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v193 = NativeSupport.raw(a1, 3, Class.class, 0);
        v30 = env;
        // label LABEL_196:
        v46 = NativeSupport.raw(a1);
        // goto LABEL_48;
        NativeSupport.raw(a1, v193, 2, v196);
        if (methodType == 0) {
            // goto LABEL_47;
        }
        v200 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        // goto LABEL_47;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_47;
        }
        v119 = env;
        NativeSupport.raw(a1, "a");
        v191.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (Void.class == 0) {
            // goto LABEL_47;
        }
        v125 = env;
        v236 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v30 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v208 = NativeSupport.raw(a1, 3, Class.class, 0);
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v208, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_47;
        }
        v125 = env;
        v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v208[1] = v214;
        v208[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_47;
        }
        v218 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        v30 = env;
        v220 = NativeSupport.raw(a1, 3, Object.class, 0, v208, v200);
        v220[0] = v191;
        v220[1] = "\u00fc";
        v220[2] = v218;
        v235 = InternalUtil.invokeMethodHandle();
        v235 = InternalUtil.spreadOf();
        v226 = NewGlobalRef(v235);
        v235 = sub_46EF4360ED20(a1, 96434, v226);
        // goto LABEL_155;
        // goto LABEL_47;
        // goto LABEL_196;
        // goto LABEL_198;
        // label LABEL_197:
        v46 = NativeSupport.raw(a1);
        // goto LABEL_48;
        // label LABEL_198:
        v46 = NativeSupport.raw(a1);
        // label LABEL_48:
        v54 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_66;
        }
        if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
            // label LABEL_66:
            Throw(v46);
            return;
        }
        // label LABEL_50:
        if (((int)(NativeSupport.raw(96435, v235))) == 0) {
            v73 = Object.lookup();
            return;
            v75 = new Class[3];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v82 = MethodType.methodType();
            return;
            v73.findStatic();
            return;
            v87 = new Class[3];
            v90 = env;
            NativeSupport.raw(a1, v87, 0, Object.class);
            v87[1] = Long.TYPE;
            v87[2] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v73;
            v100[1] = "\u00fc";
            v100[2] = v98;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 96435, v106);
        }
        v56 = new Object[3];
        v56[0] = v46;
        v62 = Long.valueOf();
        v56[1] = v62;
        v63 = Long.valueOf();
        v56[2] = v63;
        v67 = InternalUtil.invokeSpread();
        if (v67 != 0) {
            v68 = env;
            // label LABEL_125:
            NativeSupport.raw(a1, v67);
            return;
        }
        // goto LABEL_62;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef35ccf630  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef35ccf640  ((JJ)I)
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
        if (A0.class == 0) {
            // goto LABEL_138;
        }
        if (A0.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (A0.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= A0.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (A0.c[0] != 0) {
            // goto LABEL_7;
        }
        if (A0.class == 0) {
            // goto LABEL_138;
        }
        if (A0.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (A0.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= A0.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((A0.b[0] != 0) && ((A0.b[0] instanceof String) != 0)) {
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
                    v62 = ((-53) + ((v5 >> 35) & 0x7F)) + ((((-53) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = A0.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (A0.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = A0.b[0].toCharArray();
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
                        if (A0.class == 0) {
                            break;
                        }
                        if (A0.c == 0) {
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
                        if (A0.c == 0) {
                            // goto LABEL_135;
                        }
                        A0.c[(int)v6] = v50;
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

    // native EA: 0x46ef35cd0660  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            Object[] v97 = new Object[3];
            Object[] v99 = new Object[4];
            Object[] v101 = new Object[5];
            Object[] v103 = new Object[8];
            Object[] v106 = new Object[4];
            Object[] v107 = new Object[7];
            Object[] v109 = new Object[8];
            Object[] v111 = new Object[11];

        if (((int)(NativeSupport.raw(96436, v80))) != 0) {
            if (A0.b == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x53005900030031);
            v80 = v31.intern();
            v33 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 96436, v33);
            if (A0.b == 0) {
                // goto LABEL_59;
            }
        }
        A0.b[0] = v80;
        A0.b[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(96437, v79))) != 0) {
            if (A0.c == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(stack);
            v79 = v35.intern();
            v37 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 96437, v37);
            if (A0.c == 0) {
                // goto LABEL_59;
            }
        }
        A0.c[1] = v79;
        if (((int)(NativeSupport.raw(96438, v78))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x110022003C0076);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 96438, v40);
        }
        A0.b[2] = v78;
        if (((int)(NativeSupport.raw(96439, v77))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v77 = v41.intern();
            v43 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 96439, v43);
        }
        A0.b[3] = v77;
        if (((int)(NativeSupport.raw(96440, v76))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x7B00770029001E);
            v76 = v44.intern();
            v46 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 96440, v46);
        }
        A0.b[4] = v76;
        if (((int)(NativeSupport.raw(96441, v75))) != 0) {
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x2D004E0000000D);
            v75 = v47.intern();
            v49 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 96441, v49);
        }
        A0.b[5] = v75;
        A0.b[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(96442, v74))) != 0) {
            if (A0.c != 0) {
                // goto LABEL_39;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(stack);
            v74 = v50.intern();
            v52 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 96442, v52);
            if (A0.c != 0) {
                // label LABEL_39:
                A0.c[6] = v74;
                if (((int)(NativeSupport.raw(96443, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v73 = v53.intern();
                    v55 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 96443, v55);
                }
                A0.b[7] = v73;
                if (((int)(NativeSupport.raw(96444, v72))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v72 = v56.intern();
                    v58 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 96444, v58);
                }
                A0.b[8] = v72;
                if (((int)(NativeSupport.raw(96445, v71))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v71 = v59.intern();
                    v61 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 96445, v61);
                }
                A0.b[9] = v71;
                if (((int)(NativeSupport.raw(96446, v70))) != 0) {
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
                    v62 = NativeSupport.newString(stack);
                    v70 = v62.intern();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 96446, v64);
                }
                A0.b[10] = v70;
                if (((int)(NativeSupport.raw(96447, v69))) != 0) {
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
                    v65 = NativeSupport.newString(stack);
                    v69 = v65.intern();
                    v67 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 96447, v67);
                }
                A0.b[11] = v69;
                return;
            }
        }
        // label LABEL_59:
    }

    // native EA: 0x46ef35cd1bd0  ((JJ)Ljava/lang/Class;)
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

        v53 = A0.a(arg0);
        v54 = v53;
        if (A0.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= A0.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((A0.b[0] == 0) || (v15 = A0.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((A0.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (A0.class == 0) {
            // goto LABEL_41;
        }
        if (A0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (A0.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, A0.class, A0.c);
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
        if (A0.class == 0) {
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
        if (A0.class == 0) {
            // goto LABEL_41;
        }
        if (A0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, A0.class, A0.b);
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

    // native EA: 0x46ef35cd23b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef35cd2830  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (A0.class == 0) {
            // goto LABEL_4;
        }
        if (A0.a == 0) {
            // goto LABEL_4;
        }
        v30 = A0.a(arg0);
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
                if (A0.class == 0) {
                    // goto LABEL_4;
                }
                if (A0.b == 0) {
                    // goto LABEL_4;
                }
                v30 = A0.b(v30);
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

    // native EA: 0x46ef35cd2c10  ((JJ)Ljava/lang/reflect/Field;)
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

        if (A0.class == 0) {
            // goto LABEL_4;
        }
        if (A0.a == 0) {
            // goto LABEL_4;
        }
        v150 = A0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (A0.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (A0.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= A0.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (A0.b[0] != 0) {
            v16 = A0.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (A0.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (A0.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < A0.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (A0.c[0] != 0) {
                        v150 = A0.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (A0.c[0] != 0) {
                            v150 = A0.c[0].substring(v151);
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
                            if (A0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (A0.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = A0.b(v150);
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
                            if (A0.c[0] != 0) {
                                v150 = A0.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (A0.c[0] != 0) {
                                    v150 = A0.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (A0.c[0] != 0) {
                                        v150 = A0.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = A0.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (A0.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = A0.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (A0.b == 0) {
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
                                                if (A0.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                A0.b[(int)v151] = v124;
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
                                                        if (A0.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (A0.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = A0.b(v150);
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
                                            if (A0.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = A0.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(96448, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 96448, v94);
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
                                                if (((int)(NativeSupport.raw(96449, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 96449, v148);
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
                                            if (A0.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = A0.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = A0.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (A0.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (A0.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = A0.b(&0x1C156E729C8E7);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = A0.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (A0.class == 0) {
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
        v108 = A0.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (A0.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = A0.b[0].getKey();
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

    // native EA: 0x46ef35cd4c20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef35cd53a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (A0.class == 0) {
            // goto LABEL_4;
        }
        if (A0.a == 0) {
            // goto LABEL_4;
        }
        v37 = A0.a(arg0);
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
                if (A0.class == 0) {
                    // goto LABEL_4;
                }
                if (A0.b == 0) {
                    // goto LABEL_4;
                }
                v37 = A0.b(v37);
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

    // native EA: 0x46ef35cd5800  ((JJ)Ljava/lang/reflect/Method;)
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

        if (A0.class == 0) {
            // goto LABEL_4;
        }
        if (A0.a == 0) {
            // goto LABEL_4;
        }
        v315 = A0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (A0.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (A0.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= A0.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((A0.b[0] == 0) || (v16 = A0.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = A0.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (A0.b[0] != 0) {
                v315 = A0.b[0].getKey();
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
        if (A0.class == 0) {
            // goto LABEL_4;
        }
        if (A0.b == 0) {
            // goto LABEL_4;
        }
        v315 = A0.b(v315);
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
                if (A0.class == 0) {
                    // goto LABEL_4;
                }
                if (A0.b == 0) {
                    // goto LABEL_4;
                }
                v315 = A0.b(v315);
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
        if (A0.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (A0.a == 0) {
                // goto LABEL_4;
            }
            v315 = A0.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(96450, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 96450, v105);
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
                v315 = A0.b(&0x1C156E729C8E7);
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
                            if (A0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (A0.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = A0.b(v315);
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
                        if (A0.b == 0) {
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
                        if (A0.b == 0) {
                            // goto LABEL_289;
                        }
                        A0.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(96451, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 96451, v172);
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
                        if (((int)(NativeSupport.raw(96452, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 96452, v197);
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
                        if (A0.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = A0.b[0].getName();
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
                        if (A0.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = A0.b[0].getName();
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
                                if (((int)(NativeSupport.raw(96453, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 96453, v223);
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
                        if (A0.class == 0) {
                            // goto LABEL_4;
                        }
                        if (A0.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = A0.b(&0x1C156E729C8E7);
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
            if (A0.class == 0) {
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

    // native EA: 0x46ef35cd8d20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((((int)(v138 - 229)) >= 2) && (((int)v138) != 74)) && (((int)v138) != 65)) {
            if (A0.class == 0) {
                // goto LABEL_19;
            }
            if (A0.class == 0) {
                // goto LABEL_19;
            }
            v15 = env;
            if (A0.d == 0) {
                // goto LABEL_45;
            }
            v138 = NativeSupport.raw(a1, A0.class, A0.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v45 = env;
            if (A0.b == 0) {
                // label LABEL_219:
                v46 = NativeSupport.raw(a1);
                // label LABEL_220:
                v27 = env;
                if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                    // goto LABEL_24;
                }
                // goto LABEL_224;
                // goto LABEL_223;
            }
            v138 = NativeSupport.raw(a1, A0.class, A0.b);
            if (NativeSupport.hasException()) {
                // label LABEL_48:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
            v66 = env;
            if (A0.a == 0) {
                // goto LABEL_106;
            }
            v139 = NativeSupport.raw(a1, A0.class, A0.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (v138 == 0) {
                // goto LABEL_216;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_217;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_48;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                if (self.getValue == 0) {
                    // goto LABEL_48;
                }
                if (v138 == 0) {
                    // goto LABEL_216;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (Class.class == 0) {
                    // goto LABEL_48;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_48;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_48;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_48;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_48;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (v138 == 252) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_48;
                                    }
                                } else {
                                    if (v138 == 204) {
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
                                v138 = arg0.findSpecial(v138);
                                // goto LABEL_176;
                                // goto LABEL_48;
                                // goto LABEL_216;
                                // label LABEL_106:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_220;
                            }
                        }
                    }
                    // label LABEL_216:
                    // label LABEL_217:
                    v45 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_48;
                    // goto LABEL_219;
                }
        }
            // goto LABEL_217;
        }
        if (A0.class == 0) {
            // goto LABEL_19;
        }
        if (A0.class == 0) {
            // goto LABEL_19;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, A0.class, A0.c, arg4);
        v19 = env;
        if (A0.b == 0) {
            // label LABEL_197:
            v20 = NativeSupport.raw(a1);
            // label LABEL_198:
            v27 = env;
            if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v105 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v20);
            return null;
            // goto LABEL_223;
        }
        v138 = NativeSupport.raw(a1, A0.class, A0.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v49 = env;
        if (A0.a == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v139 = NativeSupport.raw(a1, A0.class, A0.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v138 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
            // goto LABEL_195;
        }
        v138 = v138[v139];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
        if (v53 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v138 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v138 = v138.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v138 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v138 != 0) {
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v138 != 0) {
                        v138 = v138.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v138) {
                            case 65:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 74:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 230:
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
                        v138 = arg0.findStaticSetter(v138);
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
                            v139 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v139 = v139 - 2;
                            v140 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v119 = new Class[(int)v140];
                            if (v119 == 0) {
                                // goto LABEL_203;
                            }
                            v142 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v123 = env;
                            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v119[(int)v142] = v143;
                            v142 = 1;
                            v119[(int)v142] = Long.TYPE;
                            v129 = env;
                            v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                            return null;
                            // goto LABEL_203;
                            v133 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v27 = env;
                            if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v133 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v123 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v24 = NativeSupport.raw(a1);
        // label LABEL_20:
        v27 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(96454, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 96454, v92);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(96455, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 96455, v110);
                }
                // goto LABEL_129;
            }
        }
        if (v93 == 0) {
            // goto LABEL_156;
        }
        v139 = v93.toString();
        // label LABEL_129:
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(96456, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 96456, v113);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_156;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef35cdab60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = A0.a(arg0);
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

    // native EA: 0x46ef35cdb1e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (A0.class == 0) {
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
        if (A0.class == 0) {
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
        if (((int)(NativeSupport.raw(96457, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 96457, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(96458, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 96458, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(96459, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 96459, v79);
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
            super.<init>(v86, A0.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef35cdc390  (()V)
    // lift confidence: high
    private static void _521911c3a9a3fc766d4377f7a87da021() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            A0.a = odd.FM(v5.lookupClass());
            A0.b = new Object[(int)12];
            A0.c = new String[(int)12];
            A0.a();
        }
    }

}
