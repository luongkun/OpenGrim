package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CV
public class CV extends Enum {

    public static CV T; // La/CV;
    public static CV m; // La/CV;
    public static CV j; // La/CV;
    public static CV Q; // La/CV;
    public static CV H; // La/CV;
    public static CV C; // La/CV;
    public static CV h; // La/CV;
    private static CV[] G; // [La/CV;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;

    // native EA: 0x46ef37d1add0  (()[La/CV;)
    // lift confidence: medium
    public static CV[] values() {
            long v7;

        if (CV.G == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = CV.G.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef37d1af90  ((Ljava/lang/String;)La/CV;)
    // lift confidence: high
    public static CV valueOf(String arg0) {
        if ((CV.class != 0) && ((Enum.valueOf(CV.class, arg0) instanceof CV) == 0)) {
        }
            return null;
    }

    public CV(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37d1b0e0  (([Ljava/lang/Object;)[La/CV;)
    // lift confidence: low
    private static CV[] r(Object[] arg0) {
            byte v7;
            long v14;
            long v18;
            long v22;
            long v26;
            int v28;
            long v33;
            long v53;
            long v57;
            long v61;
            long v65;
            int v67;
            long v77;
            long v79;
            long v82;
            long v87;
            long v95;
            long v102;
            long v104;
            long v105;
            long v110;
            long v116;
            long v119;
            long v124;
            long v132;
            long v139;
            long v141;
            long v142;
            long v147;
            Object[] v151 = new Object[4];
            long v152;
            long v154;
            long v155;

        if (arg0 == 0) {
            // label LABEL_65:
            // goto LABEL_68;
        }
        if (arg0.length <= 0) {
            // goto LABEL_68;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_68:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_65;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(86368, v155))) == 0) {
            v77 = Object.lookup();
            return null;
            v79 = new Class[3];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v87 = MethodType.methodType();
            v152 = v77.findStatic();
            v95 = new Class[2];
            v95[0] = Integer.TYPE;
            v95[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v77;
            v105 = &aBxes[2];
            v104[1] = v105;
            v104[2] = v102;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 86368, v110);
        }
        v14 = new Object[2];
        v18 = Integer.valueOf();
        v14[0] = v18;
        v22 = Long.valueOf();
        v14[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v28 = v26.intValue();
        if (v28 < 0) {
            sub_46EF43746ED0(stack, v28);
            if (v151[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v33 = new CV[v28];
            if (v33 != 0) {
                v33[0] = CV.T;
                v33[1] = CV.m;
                v33[2] = CV.j;
                v33[3] = CV.Q;
                v33[4] = CV.H;
                v33[5] = CV.C;
                if (((int)(NativeSupport.raw(86369, v155))) == 0) {
                    v154 = Object.lookup();
                    return null;
                    v116 = new Class[3];
                    v119 = env;
                    NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
                    v116[1] = String.class;
                    v116[2] = MethodType.class;
                    v124 = MethodType.methodType();
                    v154 = v154.findStatic();
                    v132 = new Class[2];
                    v132[0] = Integer.TYPE;
                    v132[1] = Long.TYPE;
                    v139 = MethodType.methodType();
                    v141 = new Object[3];
                    v141[0] = v154;
                    v142 = &aBxes[2];
                    v141[1] = v142;
                    v141[2] = v139;
                    v155 = InternalUtil.invokeMethodHandle();
                    v155 = InternalUtil.spreadOf();
                    v147 = NewGlobalRef(v155);
                    v155 = sub_46EF4360ED20(a1, 86369, v147);
                }
                v53 = new Object[2];
                v57 = Integer.valueOf();
                v53[0] = v57;
                v61 = Long.valueOf();
                v53[1] = v61;
                v65 = InternalUtil.invokeSpread();
                v67 = v65.intValue();
                v33[v67] = CV.h;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37d1cc10  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37d1d3a0  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7DEB;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CV.c == 0) {
            // goto LABEL_206;
        }
        v158 = CV.c.get(v9);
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
        if (CV.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CV.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CV.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CV.b, v40, 2);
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
        if (CV.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CV.d.get(v158);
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
            if (((int)(NativeSupport.raw(86370, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 86370, v119);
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
            if (((int)(NativeSupport.raw(86371, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 86371, v125);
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
                        if (((int)(NativeSupport.raw(86372, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x560043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 86372, v155);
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
            if (CV.class == 0) {
                // goto LABEL_185;
            }
            if (CV.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CV.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CV.class, CV.d);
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
        if (CV.c == 0) {
            // goto LABEL_206;
        }
        v158 = CV.c.putIfAbsent(v9);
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

    // native EA: 0x46ef37d1f680  ((IJIIJ)I)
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

    // native EA: 0x46ef37d1f780  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = CV.a(v73);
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

    // native EA: 0x46ef37d20380  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (CV.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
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
        if (((int)(NativeSupport.raw(86373, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 86373, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(86374, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 86374, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(86375, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 86375, v86);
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

    // native EA: 0x46ef37d215f0  (()V)
    // lift confidence: low
    private static void _1cbb6ca9129d737c6e3c6399586147b9() {
            long v14;
            long v15;
            long v19;
            long v20;
            long v24;
            long v32;
            long v34;
            long v35;
            long v37;
            int v39;
            long v48;
            long v55;
            long v57;
            int v58;
            int v61;
            int v63;
            int v65;
            long v66;
            int v69;
            long v70;
            long v79;
            long v80;
            long v81;
            long v83;
            long v85;
            long v87;
            long v92;
            long v93;
            int v94;
            int v97;
            int v100;
            int v104;
            int v105;
            int v106;
            long v107;
            long v109;
            int v111;
            long v112;
            int v116;
            long v117;
            long v119;
            long v122;
            long v127;
            long v128;
            long v130;
            long v134;
            long v135;
            long v136;
            long v138;
            long v142;
            long v145;
            int v146;
            long v153;
            int v157;
            long v167;
            long v172;
            long v174;
            long v175;
            long v177;
            int v184;
            long v187;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v209;
            long v210;
            long v218;
            long v221;
            long v224;
            long v227;
            long v233;
            int v234;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            int v258;
            int v265;
            int v268;
            long v274;
            long v280;
            long v288;
            int v289;
            long v292;
            int v293;
            long v296;
            int v297;
            long v300;
            int v301;
            long v304;
            int v305;
            long v308;
            int v309;
            long v311;
            long v313;
            long v320;
            long v329;
            long v336;
            long v338;
            long v339;
            long v344;
            long v346;
            long v350;
            long v354;
            long v358;
            long v369;
            long v381;
            long v384;
            long v385;
            long v386;
            long v401;
            long v402;
            long v403;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;
            int v415;
            long v443;
            long v444;
            long v468;
            int v469;
            long v471;
            int v472;
            Object[] v473 = new Object[2];
            Object[] v475 = new Object[2];
            Object[] v477 = new Object[4];
            Object[] v479 = new Object[4];
            Object[] v480 = new Object[6];
            Object[] v481 = new Object[10];
            Object[] v483 = new Object[29];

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
            // goto LABEL_402;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.my == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CV.class == 0) {
            // goto LABEL_4;
        }
        if (CV.a == 0) {
            // goto LABEL_4;
        }
        CV.a = odd.my(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CV.a ^ 0xC6CD85BA119;
        v443 = CV.a ^ 0x28C845E0B0FD;
        if (((int)(NativeSupport.raw(86383, v414))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v32 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v414 = v32.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v34 = NewGlobalRef(v414);
            v15 = sub_46EF4360ED20(env, 86383, v34);
        }
        v19 = Cipher.getInstance(v15);
        if (((int)(NativeSupport.raw(86385, v413))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v413 = v35.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v37 = NewGlobalRef(v413);
            v20 = sub_46EF4360ED20(env, 86385, v37);
        }
        v24 = new byte[8];
        if (v24 != 0) {
            v384 = HIBYTE(CV.a);
            v403 = SHIBYTE(CV.a);
            v381 = (int)(SHIBYTE(CV.a));
            if ((((int)0) >= v24.length) || (((int)0) < 0)) {
                // label LABEL_405:
                // label LABEL_403:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v24, (int)0, 1, v381);
            while (1) {
                v381 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v24 == 0) {
                    break;
                }
                if ((((int)1) >= v24.length) || (((int)1) < 0)) {
                    // goto LABEL_405;
                }
                NativeSupport.setByteArrayRegion(v24, (int)1, 1, v381);
                if (0 >= 0xFF) {
                    v471 = Cipher.getInstance(v15);
                    v472 = SecretKeyFactory.getInstance(v20);
                    SecretKeyFactory.getInstance(v20) = v472;
                } else {
                    v39 = 0 + 1;
                }
                if (8 == 64) {
                    if (v24 == 0) {
                        break;
                    }
                    super.<init>(v24);
                    if ((SecretKeyFactory.getInstance(v20)) == 0) {
                        break;
                    }
                    v48 = new IvParameterSpec();
                    if (v48 != 0) {
                        if (v48 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v471 == 0) {
                            break;
                        }
                        v471.init(2, SecretKeyFactory.getInstance(v20).generateSecret(v24), v48);
                        v55 = new String[(int)7];
                        if (v55 != 0) {
                            if (((int)(NativeSupport.raw(86387, v412))) != 0) {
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
                                v117 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v412 = v117.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v119 = NewGlobalRef(v412);
                                v57 = sub_46EF4360ED20(env, 86387, v119);
                            }
                            v58 = sub_46EF4360F510(env, v57);
                            // label LABEL_73:
                            v401 = v39;
                            v69 = (-1) + 1;
                            v70 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v70 = (16 + (-1)) + 1;
                            if (v57 == 0) {
                                break;
                            }
                            while (1) {
                                v401 = 0;
                                v386 = v58;
                                v402 = 16;
                                v79 = v57.substring((-1) + 1, v70);
                                if (((int)(NativeSupport.raw(86392, v410))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v410 = v81.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v83 = NewGlobalRef(v410);
                                    v80 = sub_46EF4360ED20(env, 86392, v83);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v79 == 0) {
                                    // goto LABEL_402;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v85 = v79.getBytes(v80);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v19 == 0) {
                                    // goto LABEL_402;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v87 = v19.doFinal(v85);
                                if (CV.class == 0) {
                                    break;
                                }
                                if (CV.a == 0) {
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
                                if ((CV.a(v19.doFinal(v85))) == 0) {
                                    // goto LABEL_402;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v93 = CV.a(v19.doFinal(v85)).intern();
                                if (v401 >= 0xFF) {
                                    v92 = -1;
                                } else {
                                    v94 = v401 + 1;
                                }
                                v385 = v94;
                                if (((int)v92) != 0) {
                                    if (v55 == 0) {
                                        // goto LABEL_402;
                                    }
                                    v55[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v97 = v69 + v402;
                                    if ((v69 + ((int)v402)) < ((int)v386)) {
                                        v402 = v69 + v402;
                                        if (v57 == 0) {
                                            // goto LABEL_402;
                                        }
                                        v116 = v401 + 1;
                                        v63 = v57.charAt(v97);
                                        v61 = v385 + 1;
                                        v401 = v57.charAt(v97);
                                        if (((int)v385) == 255) {
                                        }
                                        // goto LABEL_73;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(86390, v411))) != 0) {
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
                                        v107 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = v107.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v109 = NewGlobalRef(v411);
                                        v66 = sub_46EF4360ED20(env, 86390, v109);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v105 = sub_46EF4360F510(env, v66);
                                } else {
                                    if (v55 == 0) {
                                        // goto LABEL_402;
                                    }
                                    v55[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v69 + ((int)v402)) >= ((int)v386)) {
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v122 = new HashMap();
                                        if (v122 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v122 == 0) {
                                            // goto LABEL_402;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (CV.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (CV.d == 0) {
                                            // goto LABEL_4;
                                        }
                                        CV.d = v122;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(86393, v409))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v409 = v128.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v130 = NewGlobalRef(v409);
                                            v127 = sub_46EF4360ED20(env, 86393, v130);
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
                                        v134 = Cipher.getInstance(v127);
                                        if (((int)(NativeSupport.raw(86395, v408))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v136 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v408 = v136.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v138 = NewGlobalRef(v408);
                                            v135 = sub_46EF4360ED20(env, 86395, v138);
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
                                        v142 = new byte[8];
                                        if (v142 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v381 = __PAIR64__((int)(v384 >>> 32), v403);
                                        if ((((int)0) >= v142.length) || (((int)0) < 0)) {
                                            // goto LABEL_405;
                                        }
                                        NativeSupport.setByteArrayRegion(v142, (int)0, 1, v381);
                                        while (1) {
                                            v386 = 1;
                                            v153 = ((long)(v14 << 8)) >> 56;
                                            v381 = (int)(((int)(v153 >>> 32)) >>> 32);
                                            v381 = (byte)v153;
                                            if (v142 == 0) {
                                                // goto LABEL_402;
                                            }
                                            if ((((int)1) >= v142.length) || (((int)1) < 0)) {
                                                // goto LABEL_405;
                                            }
                                            NativeSupport.setByteArrayRegion(v142, (int)1, 1, v381);
                                            if (v385 >= 0xFF) {
                                                v468 = Cipher.getInstance(v127);
                                                v469 = SecretKeyFactory.getInstance(v135);
                                                SecretKeyFactory.getInstance(v135) = v469;
                                            } else {
                                                v157 = v385 + 1;
                                            }
                                            v146 = v386 + 1;
                                            v145 = 8 + 8;
                                            v401 = v157;
                                            if (v145 == 64) {
                                                if (v142 == 0) {
                                                    // goto LABEL_402;
                                                }
                                                super.<init>(v142);
                                                if ((SecretKeyFactory.getInstance(v135)) == 0) {
                                                    // goto LABEL_402;
                                                }
                                                v167 = new IvParameterSpec();
                                                if (v167 != 0) {
                                                    if (v167 == 0) {
                                                        // goto LABEL_402;
                                                    }
                                                    super.<init>(new byte[8]);
                                                    if (v468 == 0) {
                                                        // goto LABEL_402;
                                                    }
                                                    v468.init(2, SecretKeyFactory.getInstance(v135).generateSecret(v142), v167);
                                                    v172 = new long[2];
                                                    if (v172 != 0) {
                                                        if (((int)(NativeSupport.raw(86396, v407))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v175 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v407 = v175.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v177 = NewGlobalRef(v407);
                                                            v174 = sub_46EF4360ED20(env, 86396, v177);
                                                        }
                                                        v415 = sub_46EF4360F510(env, v174);
                                                        while (1) {
                                                            v403 = 0;
                                                            v401 = 8;
                                                            if (self.substring == 0) {
                                                                break;
                                                            }
                                                            if (v174 == 0) {
                                                                // goto LABEL_402;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            if (((int)(NativeSupport.raw(86398, v406))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v188 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v406 = v188.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v190 = NewGlobalRef(v406);
                                                                v187 = sub_46EF4360ED20(env, 86398, v190);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if ((v174.substring(0, 8)) == 0) {
                                                                // goto LABEL_402;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v192 = v174.substring(0, 8).getBytes(v187);
                                                            if (v192 == 0) {
                                                                // goto LABEL_402;
                                                            }
                                                            if (((int)0) >= v192.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v194 = GetPrimitiveArrayCritical(v192, 0);
                                                            ReleasePrimitiveArrayCritical(v192, v194, 2);
                                                            if (((int)1) >= v192.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v196 = GetPrimitiveArrayCritical(v192, 0);
                                                            ReleasePrimitiveArrayCritical(v192, v196, 2);
                                                            if (((int)2) >= v192.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v198 = GetPrimitiveArrayCritical(v192, 0);
                                                            ReleasePrimitiveArrayCritical(v192, v198, 2);
                                                            if (((int)3) >= v192.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v200 = GetPrimitiveArrayCritical(v192, 0);
                                                            ReleasePrimitiveArrayCritical(v192, v200, 2);
                                                            if (((int)4) >= v192.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v202 = GetPrimitiveArrayCritical(v192, 0);
                                                            ReleasePrimitiveArrayCritical(v192, v202, 2);
                                                            if (((int)5) >= v192.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v204 = GetPrimitiveArrayCritical(v192, 0);
                                                            ReleasePrimitiveArrayCritical(v192, v204, 2);
                                                            if (((int)6) >= v192.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v206 = GetPrimitiveArrayCritical(v192, 0);
                                                            ReleasePrimitiveArrayCritical(v192, v206, 2);
                                                            if ((((int)7) >= v192.length) || (((int)7) < 0)) {
                                                                // goto LABEL_405;
                                                            }
                                                            v208 = GetPrimitiveArrayCritical(v192, 0);
                                                            ReleasePrimitiveArrayCritical(v192, v208, 2);
                                                            v209 = LOBYTE(*(v208 + ((int)7)));
                                                            v210 = new byte[8];
                                                            if (v210 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v381 = (int)(SHIBYTE(v209));
                                                            if (((int)0) >= v210.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v210, (int)0, 1, v381);
                                                            v381 = (int)(SBYTE6(v209));
                                                            if (((int)1) >= v210.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v210, (int)1, 1, v381);
                                                            v381 = (int)(SBYTE5(v209));
                                                            if (((int)2) >= v210.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v210, (int)2, 1, v381);
                                                            v218 = (int)(v209 >>> 32);
                                                            v218 = SBYTE4(v209);
                                                            if (((int)3) >= v210.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v210, (int)3, 1, v218);
                                                            v221 = v209 >> 24;
                                                            v221 = SBYTE3(v209);
                                                            if (((int)4) >= v210.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v210, (int)4, 1, v221);
                                                            v224 = v209 >> 16;
                                                            v224 = SBYTE2(v209);
                                                            if (((int)5) >= v210.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v210, (int)5, 1, v224);
                                                            v227 = v209 >> 8;
                                                            v227 = SBYTE1(v209);
                                                            if (((int)6) >= v210.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v210, (int)6, 1, v227);
                                                            v381 = (int)(((int)(v209 >>> 32)) >>> 32);
                                                            v381 = (byte)v209;
                                                            if ((((int)7) >= v210.length) || (((int)7) < 0)) {
                                                                // goto LABEL_405;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v210, (int)7, 1, v381);
                                                            if (Cipher.class == 0) {
                                                                break;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                break;
                                                            }
                                                            if (v134 == 0) {
                                                                // goto LABEL_402;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            v233 = v134.doFinal(v210);
                                                            if ((v134.doFinal(v210)) == 0) {
                                                                // goto LABEL_402;
                                                            }
                                                            v234 = v134.doFinal(v210).length;
                                                            if (((int)0) >= v234) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v235 = GetPrimitiveArrayCritical(v233, 0);
                                                            ReleasePrimitiveArrayCritical(v233, v235, 2);
                                                            if (((int)1) >= v233.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v237 = GetPrimitiveArrayCritical(v233, 0);
                                                            ReleasePrimitiveArrayCritical(v233, v237, 2);
                                                            if (((int)2) >= v233.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v233, 0);
                                                            ReleasePrimitiveArrayCritical(v233, v239, 2);
                                                            if (((int)3) >= v233.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v233, 0);
                                                            ReleasePrimitiveArrayCritical(v233, v241, 2);
                                                            if (((int)4) >= v233.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v233, 0);
                                                            ReleasePrimitiveArrayCritical(v233, v243, 2);
                                                            if (((int)5) >= v233.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v245 = GetPrimitiveArrayCritical(v233, 0);
                                                            ReleasePrimitiveArrayCritical(v233, v245, 2);
                                                            if (((int)6) >= v233.length) {
                                                                // goto LABEL_405;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_405;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v233, 0);
                                                            ReleasePrimitiveArrayCritical(v233, v247, 2);
                                                            if ((((int)7) >= v233.length) || (((int)7) < 0)) {
                                                                // goto LABEL_405;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v233, 0);
                                                            ReleasePrimitiveArrayCritical(v233, v249, 2);
                                                            if (v401 < 0xFF) {
                                                                v258 = v401 + 1;
        }
                                                            if (v172 == 0) {
                                                                // goto LABEL_402;
                                                            }
                                                            if ((((int)v403) >= v172.length) || (((int)v403) < 0)) {
                                                                // goto LABEL_405;
                                                            }
                                                            v444 = LOBYTE(*(v208 + ((int)7)));
                                                            SetLongArrayRegion(v172, (int)v403, 1, v444);
                                                            if (((int)v401) >= v415) {
                                                                if (CV.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (CV.b == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                CV.b = v172;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (ConcurrentHashMap.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v274 = new ConcurrentHashMap();
                                                                if (v274 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v274 == 0) {
                                                                    // goto LABEL_402;
                                                                }
                                                                super.<init>();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (CV.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (CV.c == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                CV.c = v274;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (CV.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v280 = new CV();
                                                                if (v280 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v55 == 0) {
                                                                    // goto LABEL_402;
                                                                }
                                                                if ((((int)6) < v55.length) && (((int)6) >= 0)) {
                                                                    if (v280 == 0) {
                                                                        // goto LABEL_402;
                                                                    }
                                                                    super.<init>(v55[6], 0);
                                                                    CV.T = v280;
                                                                    v288 = new CV();
                                                                    if (v288 != 0) {
                                                                        v289 = jni_558(env);
                                                                        if ((((int)5) >= v289) || (((int)5) < 0)) {
                                                                            // goto LABEL_405;
                                                                        }
                                                                        if (v288 == 0) {
                                                                            // goto LABEL_402;
                                                                        }
                                                                        super.<init>(v55[6], 1);
                                                                        CV.m = v288;
                                                                        v292 = new CV();
                                                                        if (v292 != 0) {
                                                                            v293 = jni_558(env);
                                                                            if ((((int)0) >= v293) || (((int)0) < 0)) {
                                                                                // goto LABEL_405;
                                                                            }
                                                                            if (v292 == 0) {
                                                                                // goto LABEL_402;
                                                                            }
                                                                            super.<init>(v55[6], 2);
                                                                            CV.j = v292;
                                                                            v296 = new CV();
                                                                            if (v296 != 0) {
                                                                                v297 = jni_558(env);
                                                                                if ((((int)2) >= v297) || (((int)2) < 0)) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                if (v296 == 0) {
                                                                                    // goto LABEL_402;
                                                                                }
                                                                                super.<init>(v55[6], 3);
                                                                                CV.Q = v296;
                                                                                v300 = new CV();
                                                                                if (v300 != 0) {
                                                                                    v301 = jni_558(env);
                                                                                    if ((((int)1) >= v301) || (((int)1) < 0)) {
                                                                                        // goto LABEL_405;
                                                                                    }
                                                                                    if (v300 == 0) {
                                                                                        // goto LABEL_402;
                                                                                    }
                                                                                    super.<init>(v55[6], 4);
                                                                                    CV.H = v300;
                                                                                    v304 = new CV();
                                                                                    if (v304 != 0) {
                                                                                        v305 = jni_558(env);
                                                                                        if ((((int)3) >= v305) || (((int)3) < 0)) {
                                                                                            // goto LABEL_405;
                                                                                        }
                                                                                        if (v304 == 0) {
                                                                                            // goto LABEL_402;
                                                                                        }
                                                                                        super.<init>(v55[6], 5);
                                                                                        CV.C = v304;
                                                                                        v308 = new CV();
                                                                                        if (v308 != 0) {
                                                                                            v309 = jni_558(env);
                                                                                            if ((((int)4) >= v309) || (((int)4) < 0)) {
                                                                                                // goto LABEL_405;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(86401, v405))) == 0) {
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (lookup == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v311 = Object.lookup();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v313 = new Class[3];
                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v313[0] = MethodHandles.Lookup.class;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v313[1] = String.class;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v313[2] = MethodType.class;
                                                                                                if (MethodType.methodType == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v320 = MethodType.methodType();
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
                                                                                                v311.findStatic();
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
                                                                                                v329 = new Class[2];
                                                                                                v329[0] = Integer.TYPE;
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.TYPE == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v329[1] = Long.TYPE;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v336 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v338 = new Object[3];
                                                                                                v338[0] = v311;
                                                                                                v339 = &aBxes[2];
                                                                                                v338[1] = v339;
                                                                                                v338[2] = v336;
                                                                                                if (InternalUtil.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v405 = InternalUtil.invokeMethodHandle();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v405 = InternalUtil.spreadOf();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v344 = NewGlobalRef(v405);
                                                                                                v405 = sub_46EF4360ED20(env, 86401, v344);
                                                                                            }
                                                                                            v346 = new Object[2];
                                                                                            v350 = Integer.valueOf();
                                                                                            v346[0] = v350;
                                                                                            v354 = Long.valueOf();
                                                                                            v346[1] = v354;
                                                                                            v358 = InternalUtil.invokeSpread();
                                                                                            if (v308 == 0) {
                                                                                                // goto LABEL_402;
                                                                                            }
                                                                                            super.<init>(v55[6], v358.intValue());
                                                                                            CV.h = v308;
                                                                                            v369 = Long.valueOf(v443);
                                                                                            v443[0] = /*value unresolved*/ null;
                                                                                            CV.G = CV.r(v443);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_405;
                                                            }
                                                            if (0 == 255) {
                                                            } else {
                                                                v265 = 0 + 1;
                                                            }
                                                            v268 = v401 + 8;
                                                            v184 = v403 + 1;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_4;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v66 == 0) {
                                        // goto LABEL_402;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v100 = v66.charAt(v69 + v233);
                                    if (((int)v66) == 255) {
                                    } else {
                                        v106 = v66 + 1;
                                        v104 = v66.charAt(v69 + v233);
                                    }
                                }
                                v386 = v106;
                                v111 = v174 + 1;
                                v112 = (int)(((int)((v174 + 1) >>> 32)) >>> 32);
                                v112 = (v104 + v174) + 1;
                                if (v66 == 0) {
                                    // goto LABEL_402;
                                }
                                v65 = v401 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_402:
            // goto LABEL_403;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
