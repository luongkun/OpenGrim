package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/d7
public class d7 extends Enum {

    public static d7 x; // La/d7;
    public static d7 B; // La/d7;
    public static d7 I; // La/d7;
    public static d7 Z; // La/d7;
    public static d7 K; // La/d7;
    public static d7 N; // La/d7;
    public static d7 r; // La/d7;
    private double g; // D
    private boolean u; // Z
    private String y; // Ljava/lang/String;
    private static d7[] Y; // [La/d7;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;

    // native EA: 0x46ef37e662d0  (()[La/d7;)
    // lift confidence: medium
    public static d7[] values() {
            long v7;

        if (d7.Y == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = d7.Y.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef37e66490  ((Ljava/lang/String;)La/d7;)
    // lift confidence: high
    public static d7 valueOf(String arg0) {
        if ((d7.class != 0) && ((Enum.valueOf(d7.class, arg0) instanceof d7) == 0)) {
        }
            return null;
    }

    public d7(String arg0, int arg1, double arg2, boolean arg3, String arg4) {
        // non-native constructor; body in original jar
    }

    public double t() {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    // native EA: 0x46ef37e665e0  (()Ljava/lang/String;)
    // lift confidence: high
    public String c() {
            return self.y;
    }

    public boolean N() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef37e666e0  (()[La/d7;)
    // lift confidence: medium
    private static d7[] R() {
            long v6;
            long v10;
            long v14;
            long v18;
            int v20;
            long v25;
            long v45;
            long v49;
            long v53;
            long v57;
            int v59;
            long v65;
            long v67;
            long v74;
            long v83;
            long v90;
            long v92;
            long v98;
            long v104;
            long v107;
            long v112;
            long v120;
            long v127;
            long v129;
            long v135;
            Object[] v138 = new Object[4];
            long v141;
            long v142;

        if (((int)(NativeSupport.raw(55725, v142))) == 0) {
            v65 = Object.lookup();
            return null;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v65.findStatic();
            v83 = new Class[2];
            v83[0] = Integer.TYPE;
            v83[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v65;
            v92[1] = "t";
            v92[2] = v90;
            v142 = InternalUtil.invokeMethodHandle();
            v142 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(a1, 55725, v98);
        }
        v6 = new Object[2];
        v10 = Integer.valueOf();
        v6[0] = v10;
        v14 = Long.valueOf();
        v6[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 < 0) {
            sub_46EF43746ED0(stack, v20);
            if (v138[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v25 = new d7[v20];
            if (v25 != 0) {
                v25[0] = d7.x;
                v25[1] = d7.B;
                v25[2] = d7.I;
                v25[3] = d7.Z;
                v25[4] = d7.K;
                v25[5] = d7.N;
                if (((int)(NativeSupport.raw(55726, v142))) == 0) {
                    v141 = Object.lookup();
                    return null;
                    v104 = new Class[3];
                    v107 = env;
                    NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
                    v104[1] = String.class;
                    v104[2] = MethodType.class;
                    v112 = MethodType.methodType();
                    v141 = v141.findStatic();
                    v120 = new Class[2];
                    v120[0] = Integer.TYPE;
                    v120[1] = Long.TYPE;
                    v127 = MethodType.methodType();
                    v129 = new Object[3];
                    v129[0] = v141;
                    v129[1] = "t";
                    v129[2] = v127;
                    v142 = InternalUtil.invokeMethodHandle();
                    v142 = InternalUtil.spreadOf();
                    v135 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(a1, 55726, v135);
                }
                v45 = new Object[2];
                v49 = Integer.valueOf();
                v45[0] = v49;
                v53 = Long.valueOf();
                v45[1] = v53;
                v57 = InternalUtil.invokeSpread();
                v59 = v57.intValue();
                v25[v59] = d7.r;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37e68050  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37e687e0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7211;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (d7.c == 0) {
            // goto LABEL_206;
        }
        v158 = d7.c.get(v9);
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
        if (d7.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= d7.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(d7.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(d7.b, v40, 2);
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
        if (d7.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = d7.d.get(v158);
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
            if (((int)(NativeSupport.raw(55727, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 55727, v119);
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
            if (((int)(NativeSupport.raw(55728, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 55728, v125);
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
                        if (((int)(NativeSupport.raw(55729, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x370064002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 55729, v155);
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
            if (d7.class == 0) {
                // goto LABEL_185;
            }
            if (d7.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (d7.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, d7.class, d7.d);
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
        if (d7.c == 0) {
            // goto LABEL_206;
        }
        v158 = d7.c.putIfAbsent(v9);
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

    // native EA: 0x46ef37e6aaf0  ((IJIIJ)I)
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

    // native EA: 0x46ef37e6abf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = d7.a(v73);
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

    // native EA: 0x46ef37e6b7f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (d7.class == 0) {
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
        if (((int)(NativeSupport.raw(55730, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 55730, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(55731, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 55731, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(55732, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 55732, v86);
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

    // native EA: 0x46ef37e6ca60  (()V)
    // lift confidence: low
    private static void _19cfcdb6ebf9996f2d21cbcf905f63f4() {
            long v14;
            long v15;
            long v20;
            long v24;
            int v29;
            long v32;
            long v34;
            long v35;
            long v37;
            int v39;
            int v41;
            long v48;
            long v55;
            long v57;
            int v62;
            int v65;
            long v66;
            int v69;
            long v70;
            long v80;
            long v81;
            long v83;
            long v92;
            int v94;
            int v97;
            int v105;
            long v106;
            long v108;
            int v110;
            long v111;
            int v115;
            long v116;
            long v118;
            long v121;
            long v126;
            long v127;
            long v129;
            long v134;
            long v135;
            long v137;
            long v141;
            long v144;
            int v145;
            long v151;
            int v154;
            int v155;
            long v165;
            long v170;
            long v172;
            long v173;
            long v175;
            int v182;
            long v186;
            long v187;
            long v189;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            int v213;
            int v215;
            long v217;
            int v218;
            long v220;
            int v221;
            long v223;
            int v224;
            long v226;
            int v227;
            int v229;
            int v233;
            long v234;
            int v235;
            long v236;
            int v237;
            long v238;
            int v239;
            long v240;
            int v241;
            long v242;
            int v243;
            long v244;
            int v245;
            long v246;
            int v247;
            long v248;
            int v256;
            int v263;
            int v265;
            long v271;
            long v277;
            long v287;
            int v288;
            long v293;
            int v294;
            long v299;
            int v300;
            long v305;
            int v306;
            long v311;
            int v312;
            long v317;
            int v318;
            long v320;
            long v322;
            long v329;
            long v338;
            long v345;
            long v347;
            long v353;
            long v355;
            long v359;
            long v363;
            long v367;
            int v369;
            long v384;
            long v385;
            long v386;
            long v387;
            long v390;
            long v391;
            long v392;
            long v407;
            long v408;
            long v409;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            int v474;
            int v477;
            Object[] v478 = new Object[2];
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[4];
            Object[] v484 = new Object[4];
            Object[] v485 = new Object[8];
            Object[] v487 = new Object[6];
            Object[] v488 = new Object[72];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v384 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v384 == 0) {
            // goto LABEL_409;
        }
        v384 = v384.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.lg == 0) {
            // goto LABEL_4;
        }
        v384 = odd.lg(v384);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (d7.class == 0) {
            // goto LABEL_4;
        }
        if (d7.a == 0) {
            // goto LABEL_4;
        }
        d7.a = v384;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = d7.a ^ 0xE5398A74586;
        if (((int)(NativeSupport.raw(55734, v420))) != 0) {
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
            v420 = v32.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v34 = NewGlobalRef(v420);
            v15 = sub_46EF4360ED20(env, 55734, v34);
        }
        v384 = Cipher.getInstance(v15);
        v385 = (int)(((int)(v384 >>> 32)) >>> 32);
        v385 = 2;
        if (((int)(NativeSupport.raw(55736, v419))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v419 = v35.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v37 = NewGlobalRef(v419);
            v20 = sub_46EF4360ED20(env, 55736, v37);
        }
        v386.m256i_i64[0] = v20;
        v386.m256i_i64[0] = SecretKeyFactory.getInstance(v386);
        v386.m256i_i32[2] = 8;
        v24 = new byte[8];
        v386.m256i_i64[1] = v24;
        if (v24 != 0) {
            v386.m256i_i64[2] = v24;
            v386.m256i_i32[6] = 0;
            v390 = HIBYTE(d7.a);
            v409 = SHIBYTE(d7.a);
            v387 = (int)(SHIBYTE(d7.a));
            if ((v386.m256i_i32[6] >= v24.length) || (v386.m256i_i32[6] < 0)) {
                // label LABEL_412:
                // label LABEL_410:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v24, v386.m256i_u32[6], 1, v387);
            while (1) {
                v386.m256i_i64[2] = v386.m256i_i64[1];
                v386.m256i_i32[6] = 1;
                v387 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v386.m256i_i64[1] == 0) {
                    break;
                }
                v41 = v386.m256i_i64[1].length;
                if ((v386.m256i_i32[6] >= v41) || (v386.m256i_i32[6] < 0)) {
                    // goto LABEL_412;
                }
                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                if (0 >= 0xFF) {
                    v477 = *v386.m256i_i8;
                    *v386.m256i_i8 = v477;
                } else {
                    v39 = 0 + 1;
                }
                v386.m256i_i32[4] = ++v29;
                v386.m256i_i32[6] = 8;
                if (8 == 64) {
                    v386.m256i_i64[2] = new DESKeySpec();
                    if (v386.m256i_i64[2] != 0) {
                        *(v386.m256i_u64[2]) = *(v386.m256i_u64[1]);
                        v386.m256i_i64[1] = v386.m256i_i64[3];
                        v386.m256i_i64[2] = v386.m256i_i64[3];
                        v386.m256i_i64[3] = v386.m256i_i64[2];
                        if (v386.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v386.m256i_u64[3]);
                        if (v386.m256i_i64[0] == 0) {
                            break;
                        }
                        v386.m256i_i64[0] = v386.m256i_i64[0].generateSecret(v386.m256i_u64[1]);
                        v48 = new IvParameterSpec();
                        v386.m256i_i64[1] = v48;
                        if (v48 != 0) {
                            v386.m256i_i64[2] = v48;
                            v386.m256i_i32[6] = 8;
                            v386.m256i_i64[3] = new byte[8];
                            if (v386.m256i_i64[3] != 0) {
                                if (v386.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v386.m256i_u64[3]);
                                if (v384 == 0) {
                                    break;
                                }
                                v384.init(v385);
                                v384 = 14;
                                v55 = new String[(int)v384];
                                if (v55 != 0) {
                                    v384 = 0;
                                    if (((int)(NativeSupport.raw(55738, v418))) != 0) {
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
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v418 = v116.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v118 = NewGlobalRef(v418);
                                        v57 = sub_46EF4360ED20(env, 55738, v118);
                                    }
                                    v384 = sub_46EF4360F510(env, v57);
                                    // label LABEL_73:
                                    v407 = v39;
                                    v69 = (-1) + 1;
                                    v385 = (-1) + 1;
                                    v70 = (int)(((int)(v385 >>> 32)) >>> 32);
                                    v386.m256i_i32[2] = 16;
                                    v70 = (16 + (-1)) + 1;
                                    v386.m256i_i64[0] = v70;
                                    if (v57 == 0) {
                                        break;
                                    }
                                    v384 = v57.substring(v385);
                                    while (1) {
                                        v407 = 0;
                                        v391 = v384;
                                        v408 = 16;
                                        v385 = -1;
                                        if (((int)(NativeSupport.raw(55741, v416))) != 0) {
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
                                            v416 = v81.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v83 = NewGlobalRef(v416);
                                            v80 = sub_46EF4360ED20(env, 55741, v83);
                                        }
                                        v386.m256i_i64[0] = v80;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v384 == 0) {
                                            // goto LABEL_409;
                                        }
                                        v385 = v384.getBytes(v386);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v386.m256i_i64[0] = v385;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v384 == 0) {
                                            // goto LABEL_409;
                                        }
                                        v385 = v384.doFinal(v386);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (d7.class == 0) {
                                            break;
                                        }
                                        if (d7.a == 0) {
                                            break;
                                        }
                                        v385 = d7.a(v385);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v385 == 0) {
                                            // goto LABEL_409;
                                        }
                                        v385 = v385.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (v407 >= 0xFF) {
                                            v92 = v385;
                                        } else {
                                            v94 = v407 + 1;
                                        }
                                        v392 = v94;
                                        v386.m256i_i32[0] = v407;
                                        v386.m256i_i64[0] = v385;
                                        if (((int)v92) != 0) {
                                            if (v55 == 0) {
                                                // goto LABEL_409;
                                            }
                                            v55[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v384 = v69 + v408;
                                            v97 = v69 + v408;
                                            v385 = __PAIR64__((int)(v384 >>> 32), v391);
                                            if ((v69 + ((int)v408)) < ((int)v391)) {
                                                v408 = v69 + v408;
                                                v385 = v97;
                                                if (v57 == 0) {
                                                    // goto LABEL_409;
                                                }
                                                v384 = v57.charAt(v385);
                                                v115 = v407 + 1;
                                                v62 = v392 + 1;
                                                v407 = v384;
                                                if (((int)v392) == 255) {
                                                }
                                                // goto LABEL_73;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(55740, v417))) != 0) {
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
                                                v106 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v417 = v106.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v108 = NewGlobalRef(v417);
                                                v66 = sub_46EF4360ED20(env, 55740, v108);
                                            }
                                            v384 = sub_46EF4360F510(env, v66);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v55 == 0) {
                                                // goto LABEL_409;
                                            }
                                            v55[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v384 = v69 + v408;
                                            v385 = __PAIR64__((int)(v384 >>> 32), v391);
                                            if ((v69 + ((int)v408)) >= ((int)v391)) {
                                                if (HashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v121 = new HashMap();
                                                if (v121 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v386.m256i_i32[0] = 13;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v121 == 0) {
                                                    // goto LABEL_409;
                                                }
                                                super.<init>(v386);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (d7.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (d7.d == 0) {
                                                    // goto LABEL_4;
                                                }
                                                d7.d = v121;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(55743, v415))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v127 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v415 = v127.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v129 = NewGlobalRef(v415);
                                                    v126 = sub_46EF4360ED20(env, 55743, v129);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v384 = Cipher.getInstance(v126);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v385 = (int)(((int)(v384 >>> 32)) >>> 32);
                                                v385 = 2;
                                                if (((int)(NativeSupport.raw(55744, v414))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v135 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v414 = v135.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v137 = NewGlobalRef(v414);
                                                    v134 = sub_46EF4360ED20(env, 55744, v137);
                                                }
                                                v386.m256i_i64[0] = v134;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v386.m256i_i64[0] = SecretKeyFactory.getInstance(v386);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v386.m256i_i32[2] = 8;
                                                v141 = new byte[8];
                                                v386.m256i_i64[1] = v141;
                                                if (v141 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v386.m256i_i64[2] = v141;
                                                v386.m256i_i32[6] = 0;
                                                v387 = __PAIR64__((int)(v390 >>> 32), v409);
                                                if ((v386.m256i_i32[6] >= v141.length) || (v386.m256i_i32[6] < 0)) {
                                                    // goto LABEL_412;
                                                }
                                                NativeSupport.setByteArrayRegion(v141, v386.m256i_u32[6], 1, v387);
                                                while (1) {
                                                    v386.m256i_i64[2] = v386.m256i_i64[1];
                                                    v391 = 1;
                                                    v386.m256i_i32[6] = 1;
                                                    v151 = ((long)(v14 << 8)) >> 56;
                                                    v387 = (int)(((int)(v151 >>> 32)) >>> 32);
                                                    v387 = (byte)v151;
                                                    if (v386.m256i_i64[1] == 0) {
                                                        // goto LABEL_409;
                                                    }
                                                    v154 = v386.m256i_i64[1].length;
                                                    if ((v386.m256i_i32[6] >= v154) || (v386.m256i_i32[6] < 0)) {
                                                        // goto LABEL_412;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                                                    if (v392 >= 0xFF) {
                                                        v474 = *v386.m256i_i8;
                                                        *v386.m256i_i8 = v474;
                                                    } else {
                                                        v155 = v392 + 1;
                                                    }
                                                    v145 = v391 + 1;
                                                    v386.m256i_i32[4] = v391 + 1;
                                                    v386.m256i_i32[6] = 8;
                                                    v144 = 8 + 8;
                                                    v391 = v155;
                                                    if (v144 == 64) {
                                                        v386.m256i_i64[2] = new DESKeySpec();
                                                        if (v386.m256i_i64[2] != 0) {
                                                            *(v386.m256i_u64[2]) = *(v386.m256i_u64[1]);
                                                            v386.m256i_i64[1] = v386.m256i_i64[3];
                                                            v386.m256i_i64[2] = v386.m256i_i64[3];
                                                            v386.m256i_i64[3] = v386.m256i_i64[2];
                                                            if (v386.m256i_i64[2] == 0) {
                                                                // goto LABEL_409;
                                                            }
                                                            super.<init>(v386.m256i_u64[3]);
                                                            if (v386.m256i_i64[0] == 0) {
                                                                // goto LABEL_409;
                                                            }
                                                            v386.m256i_i64[0] = v386.m256i_i64[0].generateSecret(v386.m256i_u64[1]);
                                                            v165 = new IvParameterSpec();
                                                            v386.m256i_i64[1] = v165;
                                                            if (v165 != 0) {
                                                                v386.m256i_i64[2] = v165;
                                                                v386.m256i_i32[6] = 8;
                                                                v386.m256i_i64[3] = new byte[8];
                                                                if (v386.m256i_i64[3] != 0) {
                                                                    if (v386.m256i_i64[2] == 0) {
                                                                        // goto LABEL_409;
                                                                    }
                                                                    super.<init>(v386.m256i_u64[3]);
                                                                    if (v384 == 0) {
                                                                        // goto LABEL_409;
                                                                    }
                                                                    v384.init(v385);
                                                                    v384 = 2;
                                                                    v170 = new long[2];
                                                                    if (v170 != 0) {
                                                                        v384 = 0;
                                                                        if (((int)(NativeSupport.raw(55745, v413))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v173 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v413 = v173.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v175 = NewGlobalRef(v413);
                                                                            v172 = sub_46EF4360ED20(env, 55745, v175);
                                                                        }
                                                                        v384 = sub_46EF4360F510(env, v172);
                                                                        v385 = 0;
                                                                        v386.m256i_i32[0] = 8;
                                                                        while (1) {
                                                                            v409 = 0;
                                                                            v407 = 8;
                                                                            if (self.substring == 0) {
                                                                                break;
                                                                            }
                                                                            if (v172 == 0) {
                                                                                // goto LABEL_409;
                                                                            }
                                                                            v384 = v172.substring(v385);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            if (((int)(NativeSupport.raw(55746, v412))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v187 = NativeSupport.newString(stack);
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v412 = v187.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v189 = NewGlobalRef(v412);
                                                                                v186 = sub_46EF4360ED20(env, 55746, v189);
                                                                            }
                                                                            if (self.getBytes == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (v384 == 0) {
                                                                                // goto LABEL_409;
                                                                            }
                                                                            v384 = v384.getBytes(v186);
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v385 = v409;
                                                                            v386.m256i_i64[0] = v384;
                                                                            v386.m256i_i32[2] = 0;
                                                                            if (v384 == 0) {
                                                                                // goto LABEL_409;
                                                                            }
                                                                            if (v386.m256i_i32[2] >= v384.length) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[2] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v193 = GetPrimitiveArrayCritical(v384, 0);
                                                                            v386.m256i_i32[0] = *(v193 + v386.m256i_i32[2]);
                                                                            ReleasePrimitiveArrayCritical(v384, v193, 2);
                                                                            v386.m256i_i64[0] = ((long)v386.m256i_u32[0]) << 56;
                                                                            v386.m256i_i64[1] = v384;
                                                                            v386.m256i_i32[4] = 1;
                                                                            if (v386.m256i_i32[4] >= v384.length) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[4] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v195 = GetPrimitiveArrayCritical(v384, 0);
                                                                            v386.m256i_i32[2] = *(v195 + v386.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v384, v195, 2);
                                                                            v386.m256i_i64[2] = 2;
                                                                            v386.m256i_i64[0] = ((long)v386.m256i_u8[8]) << 48;
                                                                            v386.m256i_i64[1] = v384;
                                                                            if (v386.m256i_i32[4] >= v384.length) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[4] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v197 = GetPrimitiveArrayCritical(v384, 0);
                                                                            v386.m256i_i32[2] = *(v197 + v386.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v384, v197, 2);
                                                                            v386.m256i_i64[2] = 3;
                                                                            v386.m256i_i64[0] = ((long)v386.m256i_u8[8]) << 40;
                                                                            v386.m256i_i64[1] = v384;
                                                                            if (v386.m256i_i32[4] >= v384.length) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[4] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v199 = GetPrimitiveArrayCritical(v384, 0);
                                                                            v386.m256i_i32[2] = *(v199 + v386.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v384, v199, 2);
                                                                            v386.m256i_i64[2] = 4;
                                                                            v386.m256i_i64[0] = ((long)v386.m256i_u8[8]) << 32;
                                                                            v386.m256i_i64[1] = v384;
                                                                            if (v386.m256i_i32[4] >= v384.length) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[4] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v201 = GetPrimitiveArrayCritical(v384, 0);
                                                                            v386.m256i_i32[2] = *(v201 + v386.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v384, v201, 2);
                                                                            v386.m256i_i64[2] = 5;
                                                                            v386.m256i_i64[0] = (int)(v386.m256i_i32[2] << 24);
                                                                            v386.m256i_i64[1] = v384;
                                                                            if (v386.m256i_i32[4] >= v384.length) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[4] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v203 = GetPrimitiveArrayCritical(v384, 0);
                                                                            v386.m256i_i32[2] = *(v203 + v386.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v384, v203, 2);
                                                                            v386.m256i_i64[2] = 6;
                                                                            v386.m256i_i64[0] = v386.m256i_u8[8] << 16;
                                                                            v386.m256i_i64[1] = v384;
                                                                            if (v386.m256i_i32[4] >= v384.length) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[4] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v205 = GetPrimitiveArrayCritical(v384, 0);
                                                                            v386.m256i_i32[2] = *(v205 + v386.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v384, v205, 2);
                                                                            v386.m256i_i64[2] = 7;
                                                                            v386.m256i_i64[0] = (int)(v386.m256i_i16[4] << 8);
                                                                            v386.m256i_i64[1] = v384;
                                                                            if ((v386.m256i_i32[4] >= v384.length) || (v386.m256i_i32[4] < 0)) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v207 = GetPrimitiveArrayCritical(v384, 0);
                                                                            v386.m256i_i32[2] = *(v207 + v386.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v384, v207, 2);
                                                                            v386.m256i_i64[0] = v386.m256i_u8[8];
                                                                            v386.m256i_i64[1] = 0xFFFFFFFF;
                                                                            *(v386.m256i_u64[1]) = *v386.m256i_i8;
                                                                            v386.m256i_i64[0] = v386.m256i_i64[2];
                                                                            v386.m256i_i32[2] = 8;
                                                                            v209 = new byte[8];
                                                                            v386.m256i_i64[1] = v209;
                                                                            if (v209 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v386.m256i_i64[2] = v209;
                                                                            v386.m256i_i32[6] = 0;
                                                                            v387 = (int)(SHIBYTE(v386.m256i_u64[1]));
                                                                            if (v386.m256i_i32[6] >= v209.length) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v209, v386.m256i_u32[6], 1, v387);
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v386.m256i_i32[6] = 1;
                                                                            v387 = (int)(SBYTE6(v386.m256i_u64[1]));
                                                                            v213 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v213) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v386.m256i_i32[6] = 2;
                                                                            v387 = (int)(SBYTE5(v386.m256i_u64[1]));
                                                                            v215 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v215) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v386.m256i_i32[6] = 3;
                                                                            v217 = (int)(v386.m256i_u64[1] >>> 32);
                                                                            v217 = SBYTE4(v386.m256i_u64[1]);
                                                                            v218 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v218) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v217);
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v386.m256i_i32[6] = 4;
                                                                            v220 = v386.m256i_u64[1] >> 24;
                                                                            v220 = SBYTE3(v386.m256i_u64[1]);
                                                                            v221 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v221) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v220);
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v386.m256i_i32[6] = 5;
                                                                            v223 = v386.m256i_u64[1] >> 16;
                                                                            v223 = SBYTE2(v386.m256i_u64[1]);
                                                                            v224 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v224) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v223);
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v386.m256i_i32[6] = 6;
                                                                            v226 = v386.m256i_u64[1] >> 8;
                                                                            v226 = SBYTE1(v386.m256i_u64[1]);
                                                                            v227 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v227) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v226);
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v386.m256i_i32[6] = 7;
                                                                            v387 = (int)(((int)(v386.m256i_u64[1] >>> 32)) >>> 32);
                                                                            v387 = (byte)v386.m256i_u64[1];
                                                                            v229 = v386.m256i_i64[1].length;
                                                                            if ((v386.m256i_i32[6] >= v229) || (v386.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                                                                            v386.m256i_i64[1] = v384;
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            if (Cipher.class == 0) {
                                                                                break;
                                                                            }
                                                                            if (self.doFinal == 0) {
                                                                                break;
                                                                            }
                                                                            if (v386.m256i_i64[1] == 0) {
                                                                                // goto LABEL_409;
                                                                            }
                                                                            v386.m256i_i64[1] = v386.m256i_i64[1].doFinal(v386.m256i_u64[2]);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            v386.m256i_i32[4] = 0;
                                                                            if (v386.m256i_i64[1] == 0) {
                                                                                // goto LABEL_409;
                                                                            }
                                                                            v233 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[4] >= v233) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[4] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v234 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                            v386.m256i_i32[2] = *(v234 + v386.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v234, 2);
                                                                            v386.m256i_i64[1] = ((long)v386.m256i_u32[2]) << 56;
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v386.m256i_i32[6] = 1;
                                                                            v235 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v235) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v236 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                            v386.m256i_i32[4] = *(v236 + v386.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v236, 2);
                                                                            v386.m256i_i64[3] = 2;
                                                                            v386.m256i_i64[1] = ((long)v386.m256i_u8[16]) << 48;
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v237 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v237) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v238 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                            v386.m256i_i32[4] = *(v238 + v386.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v238, 2);
                                                                            v386.m256i_i64[3] = 3;
                                                                            v386.m256i_i64[1] = ((long)v386.m256i_u8[16]) << 40;
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v239 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v239) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v240 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                            v386.m256i_i32[4] = *(v240 + v386.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v240, 2);
                                                                            v386.m256i_i64[3] = 4;
                                                                            v386.m256i_i64[1] = ((long)v386.m256i_u8[16]) << 32;
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v241 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v241) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v242 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                            v386.m256i_i32[4] = *(v242 + v386.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v242, 2);
                                                                            v386.m256i_i64[3] = 5;
                                                                            v386.m256i_i64[1] = (int)(v386.m256i_i32[4] << 24);
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v243 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v243) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v244 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                            v386.m256i_i32[4] = *(v244 + v386.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v244, 2);
                                                                            v386.m256i_i64[3] = 6;
                                                                            v386.m256i_i64[1] = v386.m256i_u8[16] << 16;
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v245 = v386.m256i_i64[1].length;
                                                                            if (v386.m256i_i32[6] >= v245) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (v386.m256i_i32[6] < 0) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v246 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                            v386.m256i_i32[4] = *(v246 + v386.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v246, 2);
                                                                            v386.m256i_i64[3] = 7;
                                                                            v386.m256i_i64[1] = (int)(v386.m256i_i16[8] << 8);
                                                                            v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                            v247 = v386.m256i_i64[1].length;
                                                                            if ((v386.m256i_i32[6] >= v247) || (v386.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            v248 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                            v386.m256i_i32[4] = *(v248 + v386.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v248, 2);
                                                                            v386.m256i_i64[3] = 255;
                                                                            v386.m256i_i64[1] = v386.m256i_u8[16];
                                                                            *(v386.m256i_u64[1]) = *v386.m256i_i8;
                                                                            v386.m256i_i64[0] = v386.m256i_i64[2];
                                                                            if (v391 < 0xFF) {
                                                                                v256 = v391 + 1;
        }
                                                                            if (v170 == 0) {
                                                                                // goto LABEL_409;
                                                                            }
                                                                            if ((((int)v385) >= v170.length) || (((int)v385) < 0)) {
                                                                                // goto LABEL_412;
                                                                            }
                                                                            SetLongArrayRegion(v170, (int)v385, 1, v386.m256i_i64[0]);
                                                                            v384 = v407;
                                                                            v385 = v384;
                                                                            if (((int)v407) >= v384) {
                                                                                if (d7.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (d7.b == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                d7.b = v170;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (ConcurrentHashMap.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271 = new ConcurrentHashMap();
                                                                                if (v271 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v271 == 0) {
                                                                                    // goto LABEL_409;
                                                                                }
                                                                                super.<init>();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (d7.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (d7.c == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                d7.c = v271;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (d7.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v277 = new d7();
                                                                                if (v277 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v386.m256i_i64[0] = v55;
                                                                                v386.m256i_i32[2] = 0;
                                                                                if (v55 == 0) {
                                                                                    // goto LABEL_409;
                                                                                }
                                                                                if ((v386.m256i_i32[2] < v55.length) && (v386.m256i_i32[2] >= 0)) {
                                                                                    v386.m256i_i64[0] = v55[0];
                                                                                    v386.m256i_i32[2] = 0;
                                                                                    v386.m256i_i64[2] = 0x3FF0000000000000;
                                                                                    v386.m256i_i32[6] = 0;
                                                                                    if ((1 < v55.length) && (1 >= 0)) {
                                                                                        if (v277 == 0) {
                                                                                            // goto LABEL_409;
                                                                                        }
                                                                                        super.<init>(v386);
                                                                                        d7.x = v277;
                                                                                        v287 = new d7();
                                                                                        if (v287 != 0) {
                                                                                            v386.m256i_i64[0] = v55;
                                                                                            v386.m256i_i32[2] = 12;
                                                                                            v288 = jni_558(env);
                                                                                            if (v386.m256i_i32[2] >= v288) {
                                                                                                // goto LABEL_412;
                                                                                            }
                                                                                            if (v386.m256i_i32[2] < 0) {
                                                                                                // goto LABEL_412;
                                                                                            }
                                                                                            v386.m256i_i64[0] = v55[1];
                                                                                            v386.m256i_i32[2] = 1;
                                                                                            v386.m256i_i64[2] = 0x3FF8000000000000;
                                                                                            v386.m256i_i32[6] = 0;
                                                                                            if ((3 >= v55.length) || (3 < 0)) {
                                                                                                // goto LABEL_412;
                                                                                            }
                                                                                            if (v287 == 0) {
                                                                                                // goto LABEL_409;
                                                                                            }
                                                                                            super.<init>(v386);
                                                                                            d7.B = v287;
                                                                                            v293 = new d7();
                                                                                            if (v293 != 0) {
                                                                                                v386.m256i_i64[0] = v55;
                                                                                                v386.m256i_i32[2] = 2;
                                                                                                v294 = jni_558(env);
                                                                                                if (v386.m256i_i32[2] >= v294) {
                                                                                                    // goto LABEL_412;
                                                                                                }
                                                                                                if (v386.m256i_i32[2] < 0) {
                                                                                                    // goto LABEL_412;
                                                                                                }
                                                                                                v386.m256i_i64[0] = v55[3];
                                                                                                v386.m256i_i32[2] = 2;
                                                                                                v386.m256i_i64[2] = 0x3FD3333333333333;
                                                                                                v386.m256i_i32[6] = 0;
                                                                                                if ((7 >= v55.length) || (7 < 0)) {
                                                                                                    // goto LABEL_412;
                                                                                                }
                                                                                                if (v293 == 0) {
                                                                                                    // goto LABEL_409;
                                                                                                }
                                                                                                super.<init>(v386);
                                                                                                d7.I = v293;
                                                                                                v299 = new d7();
                                                                                                if (v299 != 0) {
                                                                                                    v386.m256i_i64[0] = v55;
                                                                                                    v386.m256i_i32[2] = 9;
                                                                                                    v300 = jni_558(env);
                                                                                                    if (v386.m256i_i32[2] >= v300) {
                                                                                                        // goto LABEL_412;
                                                                                                    }
                                                                                                    if (v386.m256i_i32[2] < 0) {
                                                                                                        // goto LABEL_412;
                                                                                                    }
                                                                                                    v386.m256i_i64[0] = v55[7];
                                                                                                    v386.m256i_i32[2] = 3;
                                                                                                    v386.m256i_i64[2] = 0x4018000000000000;
                                                                                                    v386.m256i_i32[6] = 1;
                                                                                                    if ((5 >= v55.length) || (5 < 0)) {
                                                                                                        // goto LABEL_412;
                                                                                                    }
                                                                                                    if (v299 == 0) {
                                                                                                        // goto LABEL_409;
                                                                                                    }
                                                                                                    super.<init>(v386);
                                                                                                    d7.Z = v299;
                                                                                                    v305 = new d7();
                                                                                                    if (v305 != 0) {
                                                                                                        v386.m256i_i64[0] = v55;
                                                                                                        v386.m256i_i32[2] = 13;
                                                                                                        v306 = jni_558(env);
                                                                                                        if (v386.m256i_i32[2] >= v306) {
                                                                                                            // goto LABEL_412;
                                                                                                        }
                                                                                                        if (v386.m256i_i32[2] < 0) {
                                                                                                            // goto LABEL_412;
                                                                                                        }
                                                                                                        v386.m256i_i64[0] = v55[5];
                                                                                                        v386.m256i_i32[2] = 4;
                                                                                                        v386.m256i_i64[2] = 0x4018000000000000;
                                                                                                        v386.m256i_i32[6] = 1;
                                                                                                        if ((10 >= v55.length) || (10 < 0)) {
                                                                                                            // goto LABEL_412;
                                                                                                        }
                                                                                                        if (v305 == 0) {
                                                                                                            // goto LABEL_409;
                                                                                                        }
                                                                                                        super.<init>(v386);
                                                                                                        d7.K = v305;
                                                                                                        v311 = new d7();
                                                                                                        if (v311 != 0) {
                                                                                                            v386.m256i_i64[0] = v55;
                                                                                                            v386.m256i_i32[2] = 4;
                                                                                                            v312 = jni_558(env);
                                                                                                            if (v386.m256i_i32[2] >= v312) {
                                                                                                                // goto LABEL_412;
                                                                                                            }
                                                                                                            if (v386.m256i_i32[2] < 0) {
                                                                                                                // goto LABEL_412;
                                                                                                            }
                                                                                                            v386.m256i_i64[0] = v55[10];
                                                                                                            v386.m256i_i32[2] = 5;
                                                                                                            v386.m256i_i64[2] = 0x4020000000000000;
                                                                                                            v386.m256i_i32[6] = 0;
                                                                                                            if ((8 >= v55.length) || (8 < 0)) {
                                                                                                                // goto LABEL_412;
                                                                                                            }
                                                                                                            if (v311 == 0) {
                                                                                                                // goto LABEL_409;
                                                                                                            }
                                                                                                            super.<init>(v386);
                                                                                                            d7.N = v311;
                                                                                                            v317 = new d7();
                                                                                                            if (v317 != 0) {
                                                                                                                v386.m256i_i64[0] = v55;
                                                                                                                v386.m256i_i32[2] = 11;
                                                                                                                v318 = jni_558(env);
                                                                                                                if ((v386.m256i_i32[2] >= v318) || (v386.m256i_i32[2] < 0)) {
                                                                                                                    // goto LABEL_412;
                                                                                                                }
                                                                                                                v386.m256i_i64[0] = v55[8];
                                                                                                                v386.m256i_i32[2] = 8357;
                                                                                                                v386.m256i_i64[3] = v14;
                                                                                                                v386.m256i_i64[2] = d7.a ^ 0x3E3A2F81FD1D775B;
                                                                                                                if (((int)(NativeSupport.raw(55748, v411))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v320 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v322 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v322[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v322[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v322[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v329 = MethodType.methodType();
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
                                                                                                                    v320.findStatic();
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
                                                                                                                    v338 = new Class[2];
                                                                                                                    v338[0] = Integer.TYPE;
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v338[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v345 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v347 = new Object[3];
                                                                                                                    v347[0] = v320;
                                                                                                                    v347[1] = "t";
                                                                                                                    v347[2] = v345;
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v411 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v411 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v353 = NewGlobalRef(v411);
                                                                                                                    v411 = sub_46EF4360ED20(env, 55748, v353);
                                                                                                                }
                                                                                                                v355 = new Object[2];
                                                                                                                v359 = Integer.valueOf();
                                                                                                                v355[0] = v359;
                                                                                                                v363 = Long.valueOf();
                                                                                                                v355[1] = v363;
                                                                                                                v367 = InternalUtil.invokeSpread();
                                                                                                                v386.m256i_i32[2] = v367.intValue();
                                                                                                                v386.m256i_i64[2] = 0x4000000000000000;
                                                                                                                v386.m256i_i32[6] = 0;
                                                                                                                v369 = jni_558(env);
                                                                                                                if ((6 >= v369) || (6 < 0)) {
                                                                                                                    // goto LABEL_412;
                                                                                                                }
                                                                                                                if (v317 == 0) {
                                                                                                                    // goto LABEL_409;
                                                                                                                }
                                                                                                                super.<init>(v386);
                                                                                                                d7.r = v317;
                                                                                                                v384 = d7.R();
                                                                                                                d7.Y = v384;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                }
                                                                                // goto LABEL_412;
                                                                            }
                                                                            if (0 == 255) {
                                                                            } else {
                                                                                v263 = 0 + 1;
                                                                            }
                                                                            v408 = v263;
                                                                            v385 = v407;
                                                                            v265 = v407 + 8;
                                                                            v386.m256i_i32[0] = v407 + 8;
                                                                            v182 = v409 + 1;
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
                                            v385 = v69 + v408;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v66 == 0) {
                                                // goto LABEL_409;
                                            }
                                            v384 = v66.charAt(v385);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v66) == 255) {
                                            } else {
                                                v105 = v66 + 1;
                                            }
                                        }
                                        v391 = v105;
                                        v110 = v172 + 1;
                                        v385 = v172 + 1;
                                        v111 = (int)(((int)(v385 >>> 32)) >>> 32);
                                        v386.m256i_i32[2] = v384;
                                        v111 = (v384 + v172) + 1;
                                        v386.m256i_i64[0] = v111;
                                        if (v66 == 0) {
                                            // goto LABEL_409;
                                        }
                                        v384 = v66.substring(v385);
                                        v65 = v407 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_409:
            // goto LABEL_410;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
