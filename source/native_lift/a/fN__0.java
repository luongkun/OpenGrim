package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/fN
public class fN {

    static double R; // D
    private static int a; // I
    private static int Y; // I
    private static int X; // I
    private static double C; // D
    private wg K; // La/wg;
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public fN() {
        // non-native constructor; body in original jar
    }

     void L(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef38a203a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Z(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x116, ExceptionClear x128, ExceptionOccurred x149, GetArrayLength x6, GetObjectArrayElement x6, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x25, IsInstanceOf x128, NewGlobalRef x10, NewObjectArray x40, NewStringUTF x20, PopLocalFrame x1, SetObjectArrayElement x132, Throw x5, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    private static double lambda$around$0(long arg0, mz arg1, mz arg2) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38a29bb0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef38a29bc0  ((JJ)I)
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
        if (fN.class == 0) {
            // goto LABEL_138;
        }
        if (fN.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fN.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= fN.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (fN.d[0] != 0) {
            // goto LABEL_7;
        }
        if (fN.class == 0) {
            // goto LABEL_138;
        }
        if (fN.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fN.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= fN.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((fN.c[0] != 0) && ((fN.c[0] instanceof String) != 0)) {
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
                    v62 = ((-45) + ((v5 >> 35) & 0x7F)) + ((((-45) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = fN.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (fN.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = fN.c[0].toCharArray();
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
                        if (fN.class == 0) {
                            break;
                        }
                        if (fN.d == 0) {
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
                        if (fN.d == 0) {
                            // goto LABEL_135;
                        }
                        fN.d[(int)v6] = v50;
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

    // native EA: 0x46ef38a2abe0  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
            long v42;
            long v44;
            long v45;
            long v47;
            long v48;
            long v50;
            long v51;
            long v53;
            long v54;
            long v56;
            long v57;
            long v59;
            long v60;
            long v62;
            long v63;
            long v65;
            long v66;
            long v68;
            long v69;
            long v71;
            long v72;
            long v74;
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
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            Object[] v218 = new Object[4];
            Object[] v221 = new Object[4];
            Object[] v223 = new Object[4];
            Object[] v225 = new Object[5];
            Object[] v227 = new Object[5];
            Object[] v229 = new Object[5];
            Object[] v231 = new Object[8];
            Object[] v234 = new Object[8];
            Object[] v237 = new Object[4];
            Object[] v238 = new Object[4];
            Object[] v239 = new Object[8];
            Object[] v241 = new Object[6];
            Object[] v242 = new Object[6];
            Object[] v243 = new Object[6];
            Object[] v244 = new Object[6];
            Object[] v245 = new Object[6];
            Object[] v246 = new Object[11];
            Object[] v256 = new Object[14];
            Object[] v258 = new Object[15];

        if (((int)(NativeSupport.raw(53258, v177))) != 0) {
            if (fN.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x510052004E001D);
            v177 = v38.intern();
            v40 = NewGlobalRef(v177);
            v177 = sub_46EF4360ED20(env, 53258, v40);
            if (fN.c != 0) {
                // label LABEL_7:
                fN.c[0] = v177;
                fN.c[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(53259, v176))) != 0) {
                    if (fN.d == 0) {
                        // goto LABEL_71;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v176 = v42.intern();
                    v44 = NewGlobalRef(v176);
                    v176 = sub_46EF4360ED20(env, 53259, v44);
                    if (fN.d == 0) {
                        // goto LABEL_71;
                    }
                }
                fN.d[1] = v176;
                if (((int)(NativeSupport.raw(53261, v175))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x470059005C006F);
                    v175 = v45.intern();
                    v47 = NewGlobalRef(v175);
                    v175 = sub_46EF4360ED20(env, 53261, v47);
                }
                fN.c[2] = v175;
                fN.c[3] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(53262, v174))) != 0) {
                    if (fN.d != 0) {
                        // goto LABEL_30;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v174 = v48.intern();
                    v50 = NewGlobalRef(v174);
                    v174 = sub_46EF4360ED20(env, 53262, v50);
                    if (fN.d != 0) {
                        // label LABEL_30:
                        fN.d[3] = v174;
                        if (((int)(NativeSupport.raw(53264, v173))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0xC0019002A0045);
                            v173 = v51.intern();
                            v53 = NewGlobalRef(v173);
                            v173 = sub_46EF4360ED20(env, 53264, v53);
                        }
                        fN.c[4] = v173;
                        if (((int)(NativeSupport.raw(53266, v172))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x2E0036006D004D);
                            v172 = v54.intern();
                            v56 = NewGlobalRef(v172);
                            v172 = sub_46EF4360ED20(env, 53266, v56);
                        }
                        fN.c[5] = v172;
                        if (((int)(NativeSupport.raw(53267, v171))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x3D001500510063);
                            v171 = v57.intern();
                            v59 = NewGlobalRef(v171);
                            v171 = sub_46EF4360ED20(env, 53267, v59);
                        }
                        fN.c[6] = v171;
                        if (((int)(NativeSupport.raw(53268, v170))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x4A006100310064);
                            v170 = v60.intern();
                            v62 = NewGlobalRef(v170);
                            v170 = sub_46EF4360ED20(env, 53268, v62);
                        }
                        fN.c[7] = v170;
                        fN.c[8] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(53270, v169))) != 0) {
                            if (fN.d != 0) {
                                // goto LABEL_52;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v169 = v63.intern();
                            v65 = NewGlobalRef(v169);
                            v169 = sub_46EF4360ED20(env, 53270, v65);
                            if (fN.d != 0) {
                                // label LABEL_52:
                                fN.d[8] = v169;
                                if (((int)(NativeSupport.raw(53272, v168))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v168 = v66.intern();
                                    v68 = NewGlobalRef(v168);
                                    v168 = sub_46EF4360ED20(env, 53272, v68);
                                }
                                fN.c[9] = v168;
                                if (((int)(NativeSupport.raw(53273, v167))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x1B0060001E0051);
                                    v167 = v69.intern();
                                    v71 = NewGlobalRef(v167);
                                    v167 = sub_46EF4360ED20(env, 53273, v71);
                                }
                                fN.c[10] = v167;
                                if (((int)(NativeSupport.raw(53275, v166))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x6500340037006C);
                                    v166 = v72.intern();
                                    v74 = NewGlobalRef(v166);
                                    v166 = sub_46EF4360ED20(env, 53275, v74);
                                }
                                fN.c[11] = v166;
                                if (((int)(NativeSupport.raw(53276, v165))) != 0) {
                                } else {
                                    __rdtsc();
                                    v76 = NativeSupport.newString(&0x510037001A005D);
                                    v165 = v76.intern();
                                    v78 = NewGlobalRef(v165);
                                    v165 = sub_46EF4360ED20(env, 53276, v78);
                                }
                                fN.c[12] = v165;
                                if (((int)(NativeSupport.raw(53277, v164))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v80 = NativeSupport.newString(stack);
                                    v164 = v80.intern();
                                    v82 = NewGlobalRef(v164);
                                    v164 = sub_46EF4360ED20(env, 53277, v82);
                                }
                                fN.c[13] = v164;
                                if (((int)(NativeSupport.raw(53279, v163))) != 0) {
                                } else {
                                    __rdtsc();
                                    v84 = NativeSupport.newString(&0x18004D00440075);
                                    v163 = v84.intern();
                                    v86 = NewGlobalRef(v163);
                                    v163 = sub_46EF4360ED20(env, 53279, v86);
                                }
                                fN.c[14] = v163;
                                if (((int)(NativeSupport.raw(53280, v162))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v88 = NativeSupport.newString(stack);
                                    v162 = v88.intern();
                                    v90 = NewGlobalRef(v162);
                                    v162 = sub_46EF4360ED20(env, 53280, v90);
                                }
                                fN.c[15] = v162;
                                if (((int)(NativeSupport.raw(53282, v161))) != 0) {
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
                                    v92 = NativeSupport.newString(stack);
                                    v161 = v92.intern();
                                    v94 = NewGlobalRef(v161);
                                    v161 = sub_46EF4360ED20(env, 53282, v94);
                                }
                                fN.c[16] = v161;
                                if (((int)(NativeSupport.raw(53284, v160))) != 0) {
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
                                    v96 = NativeSupport.newString(stack);
                                    v160 = v96.intern();
                                    v98 = NewGlobalRef(v160);
                                    v160 = sub_46EF4360ED20(env, 53284, v98);
                                }
                                fN.c[17] = v160;
                                if (((int)(NativeSupport.raw(53287, v159))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v100 = NativeSupport.newString(&0x29006E006A0049);
                                    v159 = v100.intern();
                                    v102 = NewGlobalRef(v159);
                                    v159 = sub_46EF4360ED20(env, 53287, v102);
                                }
                                fN.c[18] = v159;
                                if (((int)(NativeSupport.raw(53290, v158))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v104 = NativeSupport.newString(stack);
                                    v158 = v104.intern();
                                    v106 = NewGlobalRef(v158);
                                    v158 = sub_46EF4360ED20(env, 53290, v106);
                                }
                                fN.c[19] = v158;
                                if (((int)(NativeSupport.raw(53291, v157))) != 0) {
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
                                    v108 = NativeSupport.newString(stack);
                                    v157 = v108.intern();
                                    v110 = NewGlobalRef(v157);
                                    v157 = sub_46EF4360ED20(env, 53291, v110);
                                }
                                fN.c[20] = v157;
                                if (((int)(NativeSupport.raw(53293, v156))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v112 = NativeSupport.newString(stack);
                                    v156 = v112.intern();
                                    v114 = NewGlobalRef(v156);
                                    v156 = sub_46EF4360ED20(env, 53293, v114);
                                }
                                fN.c[21] = v156;
                                if (((int)(NativeSupport.raw(53295, v155))) != 0) {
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
                                    v116 = NativeSupport.newString(stack);
                                    v155 = v116.intern();
                                    v118 = NewGlobalRef(v155);
                                    v155 = sub_46EF4360ED20(env, 53295, v118);
                                }
                                fN.c[22] = v155;
                                if (((int)(NativeSupport.raw(53298, v154))) != 0) {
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
                                    v120 = NativeSupport.newString(stack);
                                    v154 = v120.intern();
                                    v122 = NewGlobalRef(v154);
                                    v154 = sub_46EF4360ED20(env, 53298, v122);
                                }
                                fN.c[23] = v154;
                                if (((int)(NativeSupport.raw(53301, v153))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v124 = NativeSupport.newString(stack);
                                    v153 = v124.intern();
                                    v126 = NewGlobalRef(v153);
                                    v153 = sub_46EF4360ED20(env, 53301, v126);
                                }
                                fN.c[24] = v153;
                                if (((int)(NativeSupport.raw(53302, v152))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v128 = NativeSupport.newString(stack);
                                    v152 = v128.intern();
                                    v130 = NewGlobalRef(v152);
                                    v152 = sub_46EF4360ED20(env, 53302, v130);
                                }
                                fN.c[25] = v152;
                                if (((int)(NativeSupport.raw(53304, v151))) != 0) {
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
                                    v132 = NativeSupport.newString(stack);
                                    v151 = v132.intern();
                                    v134 = NewGlobalRef(v151);
                                    v151 = sub_46EF4360ED20(env, 53304, v134);
                                }
                                fN.c[26] = v151;
                                if (((int)(NativeSupport.raw(53307, v150))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v136 = NativeSupport.newString(stack);
                                    v150 = v136.intern();
                                    v138 = NewGlobalRef(v150);
                                    v150 = sub_46EF4360ED20(env, 53307, v138);
                                }
                                fN.c[27] = v150;
                                if (((int)(NativeSupport.raw(53309, v149))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v140 = NativeSupport.newString(stack);
                                    v149 = v140.intern();
                                    v142 = NewGlobalRef(v149);
                                    v149 = sub_46EF4360ED20(env, 53309, v142);
                                }
                                fN.c[28] = v149;
                                if (((int)(NativeSupport.raw(53312, v148))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v144 = NativeSupport.newString(stack);
                                    v148 = v144.intern();
                                    v146 = NewGlobalRef(v148);
                                    v148 = sub_46EF4360ED20(env, 53312, v146);
                                }
                                fN.c[29] = v148;
                                return;
                            }
                        }
                    }
                }
                // label LABEL_71:
                // label LABEL_66:
                return;
            }
        }
        // goto LABEL_66;
    }

    // native EA: 0x46ef38a2df90  ((JJ)Ljava/lang/Class;)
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

        v53 = fN.a(arg0);
        v54 = v53;
        if (fN.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= fN.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((fN.c[0] == 0) || (v15 = fN.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((fN.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (fN.class == 0) {
            // goto LABEL_41;
        }
        if (fN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (fN.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, fN.class, fN.d);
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
        if (fN.class == 0) {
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
        if (fN.class == 0) {
            // goto LABEL_41;
        }
        if (fN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, fN.class, fN.c);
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

    // native EA: 0x46ef38a2e770  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38a2ebf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (fN.class == 0) {
            // goto LABEL_4;
        }
        if (fN.a == 0) {
            // goto LABEL_4;
        }
        v30 = fN.a(arg0);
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
                if (fN.class == 0) {
                    // goto LABEL_4;
                }
                if (fN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = fN.b(v30);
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

    // native EA: 0x46ef38a2efd0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (fN.class == 0) {
            // goto LABEL_4;
        }
        if (fN.a == 0) {
            // goto LABEL_4;
        }
        v150 = fN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fN.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (fN.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= fN.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (fN.c[0] != 0) {
            v16 = fN.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (fN.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (fN.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < fN.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (fN.d[0] != 0) {
                        v150 = fN.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (fN.d[0] != 0) {
                            v150 = fN.d[0].substring(v151);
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
                            if (fN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = fN.b(v150);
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
                            if (fN.d[0] != 0) {
                                v150 = fN.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (fN.d[0] != 0) {
                                    v150 = fN.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (fN.d[0] != 0) {
                                        v150 = fN.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = fN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (fN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = fN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (fN.c == 0) {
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
                                                if (fN.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                fN.c[(int)v151] = v124;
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
                                                        if (fN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (fN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = fN.b(v150);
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
                                            if (fN.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fN.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(53286, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 53286, v94);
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
                                                if (((int)(NativeSupport.raw(53288, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 53288, v148);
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
                                            if (fN.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fN.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = fN.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (fN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (fN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = fN.b(&0x254BB775CE0F1);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = fN.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (fN.class == 0) {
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
        v108 = fN.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (fN.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = fN.c[0].getKey();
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

    // native EA: 0x46ef38a30fe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38a31760  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (fN.class == 0) {
            // goto LABEL_4;
        }
        if (fN.a == 0) {
            // goto LABEL_4;
        }
        v37 = fN.a(arg0);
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
                if (fN.class == 0) {
                    // goto LABEL_4;
                }
                if (fN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = fN.b(v37);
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

    // native EA: 0x46ef38a31bc0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (fN.class == 0) {
            // goto LABEL_4;
        }
        if (fN.a == 0) {
            // goto LABEL_4;
        }
        v315 = fN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fN.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (fN.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= fN.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((fN.c[0] == 0) || (v16 = fN.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = fN.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (fN.c[0] != 0) {
                v315 = fN.c[0].getKey();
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
        if (fN.class == 0) {
            // goto LABEL_4;
        }
        if (fN.b == 0) {
            // goto LABEL_4;
        }
        v315 = fN.b(v315);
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
                if (fN.class == 0) {
                    // goto LABEL_4;
                }
                if (fN.b == 0) {
                    // goto LABEL_4;
                }
                v315 = fN.b(v315);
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
        if (fN.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (fN.a == 0) {
                // goto LABEL_4;
            }
            v315 = fN.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(53308, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 53308, v105);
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
                v315 = fN.b(&0x254BB775CE0F1);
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
                            if (fN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fN.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = fN.b(v315);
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
                        if (fN.c == 0) {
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
                        if (fN.c == 0) {
                            // goto LABEL_289;
                        }
                        fN.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(53311, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 53311, v172);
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
                        if (((int)(NativeSupport.raw(53314, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 53314, v197);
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
                        if (fN.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fN.c[0].getName();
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
                        if (fN.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fN.c[0].getName();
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
                                if (((int)(NativeSupport.raw(53316, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 53316, v223);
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
                        if (fN.class == 0) {
                            // goto LABEL_4;
                        }
                        if (fN.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = fN.b(&0x254BB775CE0F1);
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
            if (fN.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef38a350e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 207) {
            if ((((int)v138) != 77) && (((int)v138) != 105)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 235) || (((int)v138) == 208)) {
            // label LABEL_11:
            if (fN.class == 0) {
                // goto LABEL_22;
            }
            if (fN.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (fN.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, fN.class, fN.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (fN.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, fN.class, fN.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (fN.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, fN.class, fN.a, arg4);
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
                        case 77:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 235:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 208:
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
        if (fN.class == 0) {
            // goto LABEL_22;
        }
        if (fN.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, fN.class, fN.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (fN.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, fN.class, fN.c);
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
        if (fN.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, fN.class, fN.a, arg4);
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
                                if (v138 == 239) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 234) {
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
        if (((int)(NativeSupport.raw(53323, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 53323, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(53324, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 53324, v110);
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
        if (((int)(NativeSupport.raw(53326, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 53326, v113);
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

    // native EA: 0x46ef38a36f00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = fN.a(arg0);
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

    // native EA: 0x46ef38a37580  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fN.class == 0) {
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
        if (fN.class == 0) {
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
        if (((int)(NativeSupport.raw(53317, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 53317, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(53318, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 53318, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(53319, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 53319, v79);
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
            super.<init>(v86, fN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38a38730  (()V)
    // lift confidence: low
    private static void _c79b47ef937a67d3d3ff5f364049d600() {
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
            long v173;
            long v174;
            long v175;
            long v176;
            long v192;
            long v193;
            long v194;
            long v195;
            int v217;
            Object[] v218 = new Object[2];
            Object[] v220 = new Object[4];
            Object[] v222 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v173 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v173 == 0) {
            // goto LABEL_182;
        }
        v173 = v173.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.tl == 0) {
            // goto LABEL_4;
        }
        v173 = odd.tl(v173);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fN.class == 0) {
            // goto LABEL_4;
        }
        if (fN.b == 0) {
            // goto LABEL_4;
        }
        fN.b = v173;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v173 = 30;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v173 = new Object[(int)v173];
        if (v173 == 0) {
            // goto LABEL_4;
        }
        if (fN.c == 0) {
            // goto LABEL_4;
        }
        fN.c = v173;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v173 = 30;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v173 = new String[(int)v173];
        if (v173 == 0) {
            // goto LABEL_4;
        }
        if (fN.d == 0) {
            // goto LABEL_4;
        }
        fN.d = v173;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fN.a == 0) {
            // goto LABEL_4;
        }
        fN.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fN.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = fN.b ^ 0x74B8BBF90DB3;
        if (((int)(NativeSupport.raw(53320, v195))) != 0) {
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
            v195 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v195);
            v24 = sub_46EF4360ED20(env, 53320, v44);
        }
        v173 = Cipher.getInstance(v24);
        v174 = (int)(((int)(v173 >>> 32)) >>> 32);
        v174 = 2;
        if (((int)(NativeSupport.raw(53321, v194))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v194 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v194);
            v29 = sub_46EF4360ED20(env, 53321, v47);
        }
        v175.m256i_i64[0] = v29;
        v175.m256i_i64[0] = SecretKeyFactory.getInstance(v175);
        v175.m256i_i32[2] = 8;
        v33 = new byte[8];
        v175.m256i_i64[1] = v33;
        if (v33 != 0) {
            v175.m256i_i64[2] = v33;
            v175.m256i_i32[6] = 0;
            v35 = HIBYTE(fN.b);
            v176 = (int)(((int)(v35 >>> 32)) >>> 32);
            v176 = (byte)v35;
            if ((v175.m256i_i32[6] >= v33.length) || (v175.m256i_i32[6] < 0)) {
                // label LABEL_185:
                // label LABEL_183:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, v175.m256i_u32[6], 1, v176);
            while (1) {
                v175.m256i_i64[2] = v175.m256i_i64[1];
                v175.m256i_i32[6] = 1;
                v176 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v175.m256i_i64[1] == 0) {
                    break;
                }
                v52 = v175.m256i_i64[1].length;
                if ((v175.m256i_i32[6] >= v52) || (v175.m256i_i32[6] < 0)) {
                    // goto LABEL_185;
                }
                NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v176);
                if (0 >= 0xFF) {
                    v217 = *v175.m256i_i8;
                    *v175.m256i_i8 = v217;
                } else {
                    v49 = 0 + 1;
                }
                v175.m256i_i32[4] = ++v39;
                v175.m256i_i32[6] = 8;
                if (8 == 64) {
                    v175.m256i_i64[2] = new DESKeySpec();
                    if (v175.m256i_i64[2] != 0) {
                        *(v175.m256i_u64[2]) = *(v175.m256i_u64[1]);
                        v175.m256i_i64[1] = v175.m256i_i64[3];
                        v175.m256i_i64[2] = v175.m256i_i64[3];
                        v175.m256i_i64[3] = v175.m256i_i64[2];
                        if (v175.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v175.m256i_u64[3]);
                        if (v175.m256i_i64[0] == 0) {
                            break;
                        }
                        v175.m256i_i64[0] = v175.m256i_i64[0].generateSecret(v175.m256i_u64[1]);
                        v59 = new IvParameterSpec();
                        v175.m256i_i64[1] = v59;
                        if (v59 != 0) {
                            v175.m256i_i64[2] = v59;
                            v175.m256i_i32[6] = 8;
                            v175.m256i_i64[3] = new byte[8];
                            if (v175.m256i_i64[3] != 0) {
                                if (v175.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v175.m256i_u64[3]);
                                if (v173 == 0) {
                                    break;
                                }
                                v173.init(v174);
                                v173 = 2;
                                v64 = new long[2];
                                if (v64 != 0) {
                                    v173 = 0;
                                    if (((int)(NativeSupport.raw(53322, v193))) != 0) {
                                    } else {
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
                                        v193 = v150.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v152 = NewGlobalRef(v193);
                                        v66 = sub_46EF4360ED20(env, 53322, v152);
                                    }
                                    v173 = sub_46EF4360F510(env, v66);
                                    v174 = 0;
                                    v175.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v66 == 0) {
                                            // goto LABEL_182;
                                        }
                                        v173 = v66.substring(v174);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(53325, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v75 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v192 = v75.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v77 = NewGlobalRef(v192);
                                            v74 = sub_46EF4360ED20(env, 53325, v77);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v173 == 0) {
                                            // goto LABEL_182;
                                        }
                                        v173 = v173.getBytes(v74);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v174 = 0;
                                        v175.m256i_i64[0] = v173;
                                        v175.m256i_i32[2] = 0;
                                        if (v173 == 0) {
                                            // goto LABEL_182;
                                        }
                                        if (v175.m256i_i32[2] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[2] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v81 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[0] = *(v81 + v175.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v173, v81, 2);
                                        v175.m256i_i64[0] = ((long)v175.m256i_u32[0]) << 56;
                                        v175.m256i_i64[1] = v173;
                                        v175.m256i_i32[4] = 1;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v83 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v83 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v83, 2);
                                        v175.m256i_i64[2] = 2;
                                        v175.m256i_i64[0] = ((long)v175.m256i_u8[8]) << 48;
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v85 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v85 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v85, 2);
                                        v175.m256i_i64[2] = 3;
                                        v175.m256i_i64[0] = ((long)v175.m256i_u8[8]) << 40;
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v87 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v87 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v87, 2);
                                        v175.m256i_i64[2] = 4;
                                        v175.m256i_i64[0] = ((long)v175.m256i_u8[8]) << 32;
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v89 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v89 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v89, 2);
                                        v175.m256i_i64[2] = 5;
                                        v175.m256i_i64[0] = (int)(v175.m256i_i32[2] << 24);
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v91 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v91 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v91, 2);
                                        v175.m256i_i64[2] = 6;
                                        v175.m256i_i64[0] = v175.m256i_u8[8] << 16;
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v93 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v93 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v93, 2);
                                        v175.m256i_i64[2] = 7;
                                        v175.m256i_i64[0] = (int)(v175.m256i_i16[4] << 8);
                                        v175.m256i_i64[1] = v173;
                                        if ((v175.m256i_i32[4] >= v173.length) || (v175.m256i_i32[4] < 0)) {
                                            // goto LABEL_185;
                                        }
                                        v95 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v95 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v95, 2);
                                        v175.m256i_i64[0] = v175.m256i_u8[8];
                                        v175.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v175.m256i_u64[1]) = *v175.m256i_i8;
                                        v175.m256i_i64[0] = v175.m256i_i64[2];
                                        v175.m256i_i32[2] = 8;
                                        v97 = new byte[8];
                                        v175.m256i_i64[1] = v97;
                                        if (v97 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v175.m256i_i64[2] = v97;
                                        v175.m256i_i32[6] = 0;
                                        v176 = (int)(SHIBYTE(v175.m256i_u64[1]));
                                        if (v175.m256i_i32[6] >= v97.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v97, v175.m256i_u32[6], 1, v176, String.class);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 1;
                                        v176 = (int)(SBYTE6(v175.m256i_u64[1]));
                                        v101 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v101) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v176);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 2;
                                        v176 = (int)(SBYTE5(v175.m256i_u64[1]));
                                        v103 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v103) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v176);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 3;
                                        v105 = (int)(v175.m256i_u64[1] >>> 32);
                                        v105 = SBYTE4(v175.m256i_u64[1]);
                                        v106 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v106) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v105);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 4;
                                        v108 = v175.m256i_u64[1] >> 24;
                                        v108 = SBYTE3(v175.m256i_u64[1]);
                                        v109 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v109) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v108);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 5;
                                        v111 = v175.m256i_u64[1] >> 16;
                                        v111 = SBYTE2(v175.m256i_u64[1]);
                                        v112 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v112) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v111);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 6;
                                        v114 = v175.m256i_u64[1] >> 8;
                                        v114 = SBYTE1(v175.m256i_u64[1]);
                                        v115 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v115) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v114);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 7;
                                        v176 = (int)(((int)(v175.m256i_u64[1] >>> 32)) >>> 32);
                                        v176 = (byte)v175.m256i_u64[1];
                                        v117 = v175.m256i_i64[1].length;
                                        if ((v175.m256i_i32[6] >= v117) || (v175.m256i_i32[6] < 0)) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v176);
                                        v175.m256i_i64[1] = v173;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v175.m256i_i64[1] == 0) {
                                            // goto LABEL_182;
                                        }
                                        v175.m256i_i64[1] = v175.m256i_i64[1].doFinal(v175.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v175.m256i_i32[4] = 0;
                                        if (v175.m256i_i64[1] == 0) {
                                            // goto LABEL_182;
                                        }
                                        v121 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[4] >= v121) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v122 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[2] = *(v122 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v122, 2);
                                        v175.m256i_i64[1] = ((long)v175.m256i_u32[2]) << 56;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 1;
                                        v123 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v123) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v124 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v124 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v124, 2);
                                        v175.m256i_i64[3] = 2;
                                        v175.m256i_i64[1] = ((long)v175.m256i_u8[16]) << 48;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v125 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v125) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v126 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v126 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v126, 2);
                                        v175.m256i_i64[3] = 3;
                                        v175.m256i_i64[1] = ((long)v175.m256i_u8[16]) << 40;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v127 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v127) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v128 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v128 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v128, 2);
                                        v175.m256i_i64[3] = 4;
                                        v175.m256i_i64[1] = ((long)v175.m256i_u8[16]) << 32;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v129 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v129) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v130 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v130 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v130, 2);
                                        v175.m256i_i64[3] = 5;
                                        v175.m256i_i64[1] = (int)(v175.m256i_i32[4] << 24);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v131 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v131) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v132 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v132 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v132, 2);
                                        v175.m256i_i64[3] = 6;
                                        v175.m256i_i64[1] = v175.m256i_u8[16] << 16;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v133 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v133) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v134 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v134 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v134, 2);
                                        v175.m256i_i64[3] = 7;
                                        v175.m256i_i64[1] = (int)(v175.m256i_i16[8] << 8);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v135 = v175.m256i_i64[1].length;
                                        if ((v175.m256i_i32[6] >= v135) || (v175.m256i_i32[6] < 0)) {
                                            // goto LABEL_185;
                                        }
                                        v136 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v136 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v136, 2);
                                        v175.m256i_i64[3] = 255;
                                        v175.m256i_i64[1] = v175.m256i_u8[16];
                                        *(v175.m256i_u64[1]) = *v175.m256i_i8;
                                        v175.m256i_i64[0] = v175.m256i_i64[2];
                                        v137 = v49 + 1;
                                        if ((v49 + 1) < 0x100) {
        }
                                        if (v64 == 0) {
                                            // goto LABEL_182;
                                        }
                                        if ((((int)v174) >= v64.length) || (((int)v174) < 0)) {
                                            // goto LABEL_185;
                                        }
                                        SetLongArrayRegion(v64, (int)v174, 1, v175.m256i_i64[0], Cipher.class);
                                        v173 = 8;
                                        v174 = v173;
                                        if (8 >= v173) {
                                            v175.m256i_i32[0] = 1;
                                            if (v64 == 0) {
                                                // goto LABEL_182;
                                            }
                                            if ((v175.m256i_i32[0] < v64.length) && (v175.m256i_i32[0] >= 0)) {
                                                v154 = GetPrimitiveArrayCritical(v64, 0);
                                                v174 = *(v154 + (8 * v175.m256i_i32[0]));
                                                ReleasePrimitiveArrayCritical(v64, v154, 2);
                                                if (fN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (fN.Y == 0) {
                                                    // goto LABEL_4;
                                                }
                                                fN.Y = (int)v174;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v175.m256i_i32[0] = 1;
                                                if (v64 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                if ((v175.m256i_i32[0] < v64.length) && (v175.m256i_i32[0] >= 0)) {
                                                    v160 = GetPrimitiveArrayCritical(v64, 0);
                                                    v174 = *(v160 + (8 * v175.m256i_i32[0]));
                                                    ReleasePrimitiveArrayCritical(v64, v160, 2);
                                                    if (fN.a == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    fN.a = (int)v174;
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v175.m256i_i32[0] = 0;
                                                    if (v64 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    if ((v175.m256i_i32[0] < v64.length) && (v175.m256i_i32[0] >= 0)) {
                                                        v165 = GetPrimitiveArrayCritical(v64, 0);
                                                        v174 = *(v165 + (8 * v175.m256i_i32[0]));
                                                        ReleasePrimitiveArrayCritical(v64, v165, 2);
                                                        fN.X = (int)v174;
                                                        // goto LABEL_4;
                                                    }
                                                }
                                            }
                                            // goto LABEL_185;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v147 = 0 + 1;
                                        }
                                        v174 = 8;
                                        v149 = 8 + 8;
                                        v175.m256i_i32[0] = 8 + 8;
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
            // label LABEL_182:
            // goto LABEL_183;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
