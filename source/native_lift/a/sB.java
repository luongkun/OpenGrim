package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sB
public class sB extends Enum {

    public static sB R; // La/sB;
    public static sB p; // La/sB;
    public static sB L; // La/sB;
    public static sB j; // La/sB;
    public static sB Y; // La/sB;
    public static sB a; // La/sB;
    public static sB q; // La/sB;
    public static sB N; // La/sB;
    private static sB[] B; // [La/sB;
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;

    // native EA: 0x46ef400369a0  (()[La/sB;)
    // lift confidence: medium
    public static sB[] values() {
            long v7;

        if (sB.B == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = sB.B.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef40036b60  ((Ljava/lang/String;)La/sB;)
    // lift confidence: high
    public static sB valueOf(String arg0) {
        if ((sB.class != 0) && ((Enum.valueOf(sB.class, arg0) instanceof sB) == 0)) {
        }
            return null;
    }

    public sB(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40036cb0  (([Ljava/lang/Object;)[La/sB;)
    // lift confidence: low
    private static sB[] U(Object[] arg0) {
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
            long v73;
            long v79;
            long v87;
            long v94;
            long v96;
            long v97;
            long v102;
            long v104;
            long v108;
            long v112;
            long v116;
            int v118;
            long v128;
            long v130;
            long v133;
            long v138;
            long v146;
            long v153;
            long v155;
            long v156;
            long v161;
            long v167;
            long v170;
            long v175;
            long v183;
            long v190;
            long v192;
            long v193;
            long v198;
            Object[] v203 = new Object[4];
            long v204;
            long v206;
            long v207;

        if (arg0 == 0) {
            // label LABEL_110:
            // goto LABEL_113;
        }
        if (arg0.length <= 0) {
            // goto LABEL_113;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_113:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_110;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(20315, v207))) == 0) {
            v128 = Object.lookup();
            return null;
            v130 = new Class[3];
            v133 = env;
            NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v138 = MethodType.methodType();
            v204 = v128.findStatic();
            v146 = new Class[2];
            v146[0] = Integer.TYPE;
            v146[1] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v128;
            v156 = &aBxes[2];
            v155[1] = v156;
            v155[2] = v153;
            v207 = InternalUtil.invokeMethodHandle();
            v207 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(a1, 20315, v161);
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
            if (v203[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v33 = new sB[v28];
            if (v33 != 0) {
                v33[0] = sB.R;
                v33[1] = sB.p;
                v33[2] = sB.L;
                v33[3] = sB.j;
                v33[4] = sB.Y;
                v33[5] = sB.a;
                if (((int)(NativeSupport.raw(20316, v207))) == 0) {
                    v206 = Object.lookup();
                    return null;
                    v167 = new Class[3];
                    v170 = env;
                    NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
                    v167[1] = String.class;
                    v167[2] = MethodType.class;
                    v175 = MethodType.methodType();
                    v206 = v206.findStatic();
                    v183 = new Class[2];
                    v183[0] = Integer.TYPE;
                    v183[1] = Long.TYPE;
                    v190 = MethodType.methodType();
                    v192 = new Object[3];
                    v192[0] = v206;
                    v193 = &aBxes[2];
                    v192[1] = v193;
                    v192[2] = v190;
                    v207 = InternalUtil.invokeMethodHandle();
                    v207 = InternalUtil.spreadOf();
                    v198 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(a1, 20316, v198);
                }
                v53 = new Object[2];
                v57 = Integer.valueOf();
                v53[0] = v57;
                v61 = Long.valueOf();
                v53[1] = v61;
                v65 = InternalUtil.invokeSpread();
                v67 = v65.intValue();
                v33[v67] = sB.q;
                if (((int)(NativeSupport.raw(20317, v207))) == 0) {
                    v204 = Object.lookup();
                    return null;
                    v73 = new Class[3];
                    v73[0] = MethodHandles.Lookup.class;
                    v73[1] = String.class;
                    v73[2] = MethodType.class;
                    v79 = MethodType.methodType();
                    v206 = v204.findStatic();
                    v87 = new Class[2];
                    v87[0] = Integer.TYPE;
                    v87[1] = Long.TYPE;
                    v94 = MethodType.methodType();
                    v96 = new Object[3];
                    v96[0] = v204;
                    v97 = &aBxes[2];
                    v96[1] = v97;
                    v96[2] = v94;
                    v207 = InternalUtil.invokeMethodHandle();
                    v207 = InternalUtil.spreadOf();
                    v102 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(a1, 20317, v102);
                }
                v104 = new Object[2];
                v108 = Integer.valueOf();
                v104[0] = v108;
                v112 = Long.valueOf();
                v104[1] = v112;
                v116 = InternalUtil.invokeSpread();
                v118 = v116.intValue();
                v33[v118] = sB.N;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40039190  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef40039920  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5CE1;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (sB.d == 0) {
            // goto LABEL_206;
        }
        v158 = sB.d.get(v9);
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
        if (sB.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= sB.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(sB.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(sB.c, v40, 2);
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
        if (sB.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = sB.e.get(v158);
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
            if (((int)(NativeSupport.raw(20318, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 20318, v119);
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
            if (((int)(NativeSupport.raw(20320, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 20320, v125);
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
                        if (((int)(NativeSupport.raw(20323, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x420073002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 20323, v155);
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
            if (sB.class == 0) {
                // goto LABEL_185;
            }
            if (sB.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (sB.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, sB.class, sB.e);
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
        if (sB.d == 0) {
            // goto LABEL_206;
        }
        v158 = sB.d.putIfAbsent(v9);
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

    // native EA: 0x46ef4003bc00  ((IJIIJ)I)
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

    // native EA: 0x46ef4003bd00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = sB.a(v73);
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

    // native EA: 0x46ef4003c900  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (sB.class == 0) {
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
        if (((int)(NativeSupport.raw(20319, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 20319, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(20321, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 20321, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(20322, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 20322, v86);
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

    // native EA: 0x46ef4003db70  (()V)
    // lift confidence: low
    private static void _8f0e00557a419f96d18f0fef7a89c246() {
            long v14;
            long v18;
            long v19;
            long v23;
            long v30;
            long v32;
            long v33;
            long v35;
            int v37;
            long v46;
            long v53;
            long v55;
            int v57;
            int v61;
            int v63;
            int v64;
            int v67;
            int v69;
            long v70;
            long v78;
            long v79;
            long v80;
            long v82;
            long v84;
            long v86;
            long v91;
            long v92;
            int v93;
            int v97;
            long v98;
            int v99;
            int v102;
            int v104;
            int v105;
            long v106;
            long v108;
            int v110;
            long v111;
            int v114;
            int v116;
            int v117;
            long v118;
            long v120;
            long v123;
            long v128;
            long v129;
            long v131;
            long v135;
            long v136;
            long v137;
            long v139;
            long v143;
            long v146;
            int v147;
            long v154;
            int v160;
            long v170;
            long v175;
            long v177;
            long v178;
            long v180;
            int v181;
            int v189;
            long v191;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v213;
            long v214;
            long v222;
            long v225;
            long v228;
            long v231;
            long v237;
            int v238;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            int v262;
            int v267;
            long v273;
            long v279;
            long v287;
            int v288;
            long v291;
            int v292;
            long v295;
            int v296;
            long v299;
            int v300;
            long v303;
            int v304;
            long v307;
            int v308;
            long v310;
            long v312;
            long v319;
            long v328;
            long v335;
            long v337;
            long v338;
            long v343;
            long v345;
            long v349;
            long v353;
            long v357;
            long v364;
            int v365;
            long v367;
            long v369;
            long v376;
            long v385;
            long v392;
            long v394;
            long v395;
            long v400;
            long v402;
            long v406;
            long v410;
            long v414;
            long v425;
            long v438;
            long v441;
            long v444;
            long v457;
            long v458;
            long v460;
            long v462;
            long v463;
            long v464;
            long v465;
            long v466;
            long v467;
            long v468;
            long v469;
            long v470;
            long v471;
            int v473;
            long v501;
            long v502;
            long v526;
            int v527;
            long v529;
            int v530;
            Object[] v531 = new Object[2];
            Object[] v533 = new Object[2];
            Object[] v535 = new Object[4];
            Object[] v537 = new Object[8];
            Object[] v539 = new Object[6];
            Object[] v540 = new Object[6];
            Object[] v541 = new Object[19];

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
            // goto LABEL_453;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Em == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sB.class == 0) {
            // goto LABEL_4;
        }
        if (sB.b == 0) {
            // goto LABEL_4;
        }
        sB.b = odd.Em(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v462 = sB.b ^ 0x6AB8AB56570D;
        v501 = sB.b ^ 0xAF0B32BF162;
        if (((int)(NativeSupport.raw(20329, v471))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v30 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v471 = v30.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v32 = NewGlobalRef(v471);
            v14 = sub_46EF4360ED20(env, 20329, v32);
        }
        v18 = Cipher.getInstance(v14);
        if (((int)(NativeSupport.raw(20330, v470))) != 0) {
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v470 = v33.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v35 = NewGlobalRef(v470);
            v19 = sub_46EF4360ED20(env, 20330, v35);
        }
        v23 = new byte[8];
        if (v23 != 0) {
            v441 = HIBYTE(sB.b);
            v460 = SHIBYTE(sB.b);
            v438 = (int)(SHIBYTE(sB.b));
            if ((((int)0) >= v23.length) || (((int)0) < 0)) {
                // label LABEL_456:
                // label LABEL_454:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v23, (int)0, 1, v438);
            while (1) {
                v438 = (int)((byte)(((long)(v462 << 8)) >> 56));
                if (v23 == 0) {
                    break;
                }
                if ((((int)1) >= v23.length) || (((int)1) < 0)) {
                    // goto LABEL_456;
                }
                NativeSupport.setByteArrayRegion(v23, (int)1, 1, v438);
                if (0 >= 0xFF) {
                    v529 = Cipher.getInstance(v14);
                    v530 = SecretKeyFactory.getInstance(v19);
                    SecretKeyFactory.getInstance(v19) = v530;
                } else {
                    v37 = 0 + 1;
                }
                if (8 == 64) {
                    if (v23 == 0) {
                        break;
                    }
                    super.<init>(v23);
                    if ((SecretKeyFactory.getInstance(v19)) == 0) {
                        break;
                    }
                    v46 = new IvParameterSpec();
                    if (v46 != 0) {
                        if (v46 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v529 == 0) {
                            break;
                        }
                        v529.init(2, SecretKeyFactory.getInstance(v19).generateSecret(v23), v46);
                        v53 = new String[(int)8];
                        if (v53 != 0) {
                            if (((int)(NativeSupport.raw(20331, v469))) != 0) {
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
                                v118 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v469 = v118.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v120 = NewGlobalRef(v469);
                                v55 = sub_46EF4360ED20(env, 20331, v120);
                            }
                            v57 = sub_46EF4360F510(env, v55);
                            // label LABEL_73:
                            v69 = (-1) + 1;
                            v70 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v70 = (8 + (-1)) + 1;
                            if (v55 == 0) {
                                break;
                            }
                            while (1) {
                                v457 = v57;
                                v78 = v55.substring((-1) + 1, v70);
                                if (((int)(NativeSupport.raw(20335, v467))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v80 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v467 = v80.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v82 = NewGlobalRef(v467);
                                    v79 = sub_46EF4360ED20(env, 20335, v82);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v78 == 0) {
                                    // goto LABEL_453;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v84 = v78.getBytes(v79);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v18 == 0) {
                                    // goto LABEL_453;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v86 = v18.doFinal(v84);
                                if (sB.class == 0) {
                                    break;
                                }
                                if (sB.a == 0) {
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
                                if ((sB.a(v18.doFinal(v84))) == 0) {
                                    // goto LABEL_453;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v92 = sB.a(v18.doFinal(v84)).intern();
                                if (v37 >= 0xFF) {
                                    v91 = -1;
                                } else {
                                    v93 = v37 + 1;
                                }
                                v444 = v93;
                                if (((int)v91) != 0) {
                                    if (v53 == 0) {
                                        // goto LABEL_453;
                                    }
                                    v53[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v97 = v69 + 8;
                                    if ((v69 + 8) < ((int)v457)) {
                                        v114 = v69 + 8;
                                        if (v55 == 0) {
                                            // goto LABEL_453;
                                        }
                                        v116 = 0 + 1;
                                        v117 = v55.charAt(v97);
                                        v61 = v444 + 1;
                                        v63 = v55.charAt(v97);
                                        v64 = 0 + 1;
                                        if (((int)v444) == 255) {
                                        }
                                        // goto LABEL_73;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(20333, v468))) != 0) {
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
                                        v468 = v106.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v108 = NewGlobalRef(v468);
                                        v98 = sub_46EF4360ED20(env, 20333, v108);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v104 = sub_46EF4360F510(env, v98);
                                } else {
                                    if (v53 == 0) {
                                        // goto LABEL_453;
                                    }
                                    v53[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v99 = v69 + 8;
                                    if ((v69 + 8) >= ((int)v457)) {
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v123 = new HashMap();
                                        if (v123 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v123 == 0) {
                                            // goto LABEL_453;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (sB.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (sB.e == 0) {
                                            // goto LABEL_4;
                                        }
                                        sB.e = v123;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(20336, v466))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v129 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v466 = v129.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v131 = NewGlobalRef(v466);
                                            v128 = sub_46EF4360ED20(env, 20336, v131);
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
                                        v135 = Cipher.getInstance(v128);
                                        if (((int)(NativeSupport.raw(20337, v465))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v137 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v465 = v137.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v139 = NewGlobalRef(v465);
                                            v136 = sub_46EF4360ED20(env, 20337, v139);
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
                                        v143 = new byte[8];
                                        if (v143 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v438 = __PAIR64__((int)(v441 >>> 32), v460);
                                        if ((((int)0) >= v143.length) || (((int)0) < 0)) {
                                            // goto LABEL_456;
                                        }
                                        NativeSupport.setByteArrayRegion(v143, (int)0, 1, v438);
                                        while (1) {
                                            v460 = 1;
                                            v154 = ((long)(v462 << 8)) >> 56;
                                            v438 = (int)(((int)(v154 >>> 32)) >>> 32);
                                            v438 = (byte)v154;
                                            if (v143 == 0) {
                                                // goto LABEL_453;
                                            }
                                            if ((((int)1) >= v143.length) || (((int)1) < 0)) {
                                                // goto LABEL_456;
                                            }
                                            NativeSupport.setByteArrayRegion(v143, (int)1, 1, v438);
                                            if (v444 >= 0xFF) {
                                                v526 = Cipher.getInstance(v128);
                                                v527 = SecretKeyFactory.getInstance(v136);
                                                SecretKeyFactory.getInstance(v136) = v527;
                                            } else {
                                                v160 = v444 + 1;
                                            }
                                            v147 = v460 + 1;
                                            v146 = 8 + 8;
                                            if (v146 == 64) {
                                                if (v143 == 0) {
                                                    // goto LABEL_453;
                                                }
                                                super.<init>(v143);
                                                if ((SecretKeyFactory.getInstance(v136)) == 0) {
                                                    // goto LABEL_453;
                                                }
                                                v170 = new IvParameterSpec();
                                                if (v170 != 0) {
                                                    if (v170 == 0) {
                                                        // goto LABEL_453;
                                                    }
                                                    super.<init>(new byte[8]);
                                                    if (v526 == 0) {
                                                        // goto LABEL_453;
                                                    }
                                                    v526.init(2, SecretKeyFactory.getInstance(v136).generateSecret(v143), v170);
                                                    v175 = new long[3];
                                                    if (v175 != 0) {
                                                        if (((int)(NativeSupport.raw(20338, v464))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v178 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v464 = v178.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v180 = NewGlobalRef(v464);
                                                            v177 = sub_46EF4360ED20(env, 20338, v180);
                                                        }
                                                        v473 = sub_46EF4360F510(env, v177);
                                                        while (1) {
                                                            v460 = 0;
                                                            if (self.substring == 0) {
                                                                break;
                                                            }
                                                            if (v177 == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            if (((int)(NativeSupport.raw(20339, v463))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v192 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v463 = v192.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v194 = NewGlobalRef(v463);
                                                                v191 = sub_46EF4360ED20(env, 20339, v194);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if ((v177.substring(0, 8)) == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v196 = v177.substring(0, 8).getBytes(v191);
                                                            if (v196 == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if (((int)0) >= v196.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v198 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v198, 2);
                                                            if (((int)1) >= v196.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v200 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v200, 2);
                                                            if (((int)2) >= v196.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v202 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v202, 2);
                                                            if (((int)3) >= v196.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v204 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v204, 2);
                                                            if (((int)4) >= v196.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v206 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v206, 2);
                                                            if (((int)5) >= v196.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v208 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v208, 2);
                                                            if (((int)6) >= v196.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v210 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v210, 2);
                                                            if ((((int)7) >= v196.length) || (((int)7) < 0)) {
                                                                // goto LABEL_456;
                                                            }
                                                            v212 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v212, 2);
                                                            v213 = LOBYTE(*(v212 + ((int)7)));
                                                            v214 = new byte[8];
                                                            if (v214 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v438 = (int)(SHIBYTE(v213));
                                                            if (((int)0) >= v214.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)0, 1, v438);
                                                            v438 = (int)(SBYTE6(v213));
                                                            if (((int)1) >= v214.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)1, 1, v438);
                                                            v438 = (int)(SBYTE5(v213));
                                                            if (((int)2) >= v214.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)2, 1, v438);
                                                            v222 = (int)(v213 >>> 32);
                                                            v222 = SBYTE4(v213);
                                                            if (((int)3) >= v214.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)3, 1, v222);
                                                            v225 = v213 >> 24;
                                                            v225 = SBYTE3(v213);
                                                            if (((int)4) >= v214.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)4, 1, v225);
                                                            v228 = v213 >> 16;
                                                            v228 = SBYTE2(v213);
                                                            if (((int)5) >= v214.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)5, 1, v228);
                                                            v231 = v213 >> 8;
                                                            v231 = SBYTE1(v213);
                                                            if (((int)6) >= v214.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)6, 1, v231);
                                                            v438 = (int)(((int)(v213 >>> 32)) >>> 32);
                                                            v438 = (byte)v213;
                                                            if ((((int)7) >= v214.length) || (((int)7) < 0)) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)7, 1, v438);
                                                            if (Cipher.class == 0) {
                                                                break;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                break;
                                                            }
                                                            if (v135 == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            v237 = v135.doFinal(v214);
                                                            if ((v135.doFinal(v214)) == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            v238 = v135.doFinal(v214).length;
                                                            if (((int)0) >= v238) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v239, 2);
                                                            if (((int)1) >= v237.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v241, 2);
                                                            if (((int)2) >= v237.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v243, 2);
                                                            if (((int)3) >= v237.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v245 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v245, 2);
                                                            if (((int)4) >= v237.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v247, 2);
                                                            if (((int)5) >= v237.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v249, 2);
                                                            if (((int)6) >= v237.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v251 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v251, 2);
                                                            if ((((int)7) >= v237.length) || (((int)7) < 0)) {
                                                                // goto LABEL_456;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v253, 2);
                                                            if (v160 < 0xFF) {
                                                                v262 = v160 + 1;
        }
                                                            if (v175 == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if ((((int)v460) >= v175.length) || (((int)v460) < 0)) {
                                                                // goto LABEL_456;
                                                            }
                                                            v502 = LOBYTE(*(v212 + ((int)7)));
                                                            SetLongArrayRegion(v175, (int)v460, 1, v502);
                                                            if (8 >= v473) {
                                                                if (sB.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (sB.c == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                sB.c = v175;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (ConcurrentHashMap.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v273 = new ConcurrentHashMap();
                                                                if (v273 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v273 == 0) {
                                                                    // goto LABEL_453;
                                                                }
                                                                super.<init>();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (sB.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (sB.d == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                sB.d = v273;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (sB.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v279 = new sB();
                                                                if (v279 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v53 == 0) {
                                                                    // goto LABEL_453;
                                                                }
                                                                if ((((int)0) < v53.length) && (((int)0) >= 0)) {
                                                                    if (v279 == 0) {
                                                                        // goto LABEL_453;
                                                                    }
                                                                    super.<init>(v53[0], 0);
                                                                    sB.R = v279;
                                                                    v287 = new sB();
                                                                    if (v287 != 0) {
                                                                        v288 = jni_558(env);
                                                                        if ((((int)5) >= v288) || (((int)5) < 0)) {
                                                                            // goto LABEL_456;
                                                                        }
                                                                        if (v287 == 0) {
                                                                            // goto LABEL_453;
                                                                        }
                                                                        super.<init>(v53[0], 1);
                                                                        sB.p = v287;
                                                                        v291 = new sB();
                                                                        if (v291 != 0) {
                                                                            v292 = jni_558(env);
                                                                            if ((((int)4) >= v292) || (((int)4) < 0)) {
                                                                                // goto LABEL_456;
                                                                            }
                                                                            if (v291 == 0) {
                                                                                // goto LABEL_453;
                                                                            }
                                                                            super.<init>(v53[0], 2);
                                                                            sB.L = v291;
                                                                            v295 = new sB();
                                                                            if (v295 != 0) {
                                                                                v296 = jni_558(env);
                                                                                if ((((int)7) >= v296) || (((int)7) < 0)) {
                                                                                    // goto LABEL_456;
                                                                                }
                                                                                if (v295 == 0) {
                                                                                    // goto LABEL_453;
                                                                                }
                                                                                super.<init>(v53[0], 3);
                                                                                sB.j = v295;
                                                                                v299 = new sB();
                                                                                if (v299 != 0) {
                                                                                    v300 = jni_558(env);
                                                                                    if ((((int)1) >= v300) || (((int)1) < 0)) {
                                                                                        // goto LABEL_456;
                                                                                    }
                                                                                    if (v299 == 0) {
                                                                                        // goto LABEL_453;
                                                                                    }
                                                                                    super.<init>(v53[0], 4);
                                                                                    sB.Y = v299;
                                                                                    v303 = new sB();
                                                                                    if (v303 != 0) {
                                                                                        v304 = jni_558(env);
                                                                                        if ((((int)6) >= v304) || (((int)6) < 0)) {
                                                                                            // goto LABEL_456;
                                                                                        }
                                                                                        if (v303 == 0) {
                                                                                            // goto LABEL_453;
                                                                                        }
                                                                                        super.<init>(v53[0], 5);
                                                                                        sB.a = v303;
                                                                                        v307 = new sB();
                                                                                        if (v307 != 0) {
                                                                                            v308 = jni_558(env);
                                                                                            if ((((int)2) >= v308) || (((int)2) < 0)) {
                                                                                                // goto LABEL_456;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(20340, v458))) == 0) {
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (lookup == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v310 = Object.lookup();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v312 = new Class[3];
                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v312[0] = MethodHandles.Lookup.class;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v312[1] = String.class;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v312[2] = MethodType.class;
                                                                                                if (MethodType.methodType == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v319 = MethodType.methodType();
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
                                                                                                v310.findStatic();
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
                                                                                                v328 = new Class[2];
                                                                                                v328[0] = Integer.TYPE;
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.TYPE == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v328[1] = Long.TYPE;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v335 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v337 = new Object[3];
                                                                                                v337[0] = v310;
                                                                                                v338 = &aBxes[2];
                                                                                                v337[1] = v338;
                                                                                                v337[2] = v335;
                                                                                                if (InternalUtil.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v458 = InternalUtil.invokeMethodHandle();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v458 = InternalUtil.spreadOf();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v343 = NewGlobalRef(v458);
                                                                                                v458 = sub_46EF4360ED20(env, 20340, v343);
                                                                                            }
                                                                                            v345 = new Object[2];
                                                                                            v349 = Integer.valueOf();
                                                                                            v345[0] = v349;
                                                                                            v353 = Long.valueOf();
                                                                                            v345[1] = v353;
                                                                                            v357 = InternalUtil.invokeSpread();
                                                                                            if (v307 == 0) {
                                                                                                // goto LABEL_453;
                                                                                            }
                                                                                            super.<init>(v53[0], v357.intValue());
                                                                                            sB.q = v307;
                                                                                            v364 = new sB();
                                                                                            if (v364 != 0) {
                                                                                                v365 = jni_558(env);
                                                                                                if ((((int)3) >= v365) || (((int)3) < 0)) {
                                                                                                    // goto LABEL_456;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(20342, v458))) == 0) {
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (lookup == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v367 = Object.lookup();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    // goto LABEL_4;
                                                                                                    if (Class.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v369 = new Class[3];
                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v369[0] = MethodHandles.Lookup.class;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v369[1] = String.class;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v369[2] = MethodType.class;
                                                                                                    if (MethodType.methodType == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v376 = MethodType.methodType();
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
                                                                                                    v367.findStatic();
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
                                                                                                    v385 = new Class[2];
                                                                                                    v385[0] = Integer.TYPE;
                                                                                                    if (Long.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.TYPE == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v385[1] = Long.TYPE;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v392 = MethodType.methodType();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v394 = new Object[3];
                                                                                                    v394[0] = v367;
                                                                                                    v395 = &aBxes[2];
                                                                                                    v394[1] = v395;
                                                                                                    v394[2] = v392;
                                                                                                    if (InternalUtil.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v458 = InternalUtil.invokeMethodHandle();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v458 = InternalUtil.spreadOf();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v400 = NewGlobalRef(v458);
                                                                                                    v458 = sub_46EF4360ED20(env, 20342, v400);
                                                                                                }
                                                                                                v402 = new Object[2];
                                                                                                v406 = Integer.valueOf();
                                                                                                v402[0] = v406;
                                                                                                v410 = Long.valueOf();
                                                                                                v402[1] = v410;
                                                                                                v414 = InternalUtil.invokeSpread();
                                                                                                if (v364 == 0) {
                                                                                                    // goto LABEL_453;
                                                                                                }
                                                                                                super.<init>(v53[0], v414.intValue());
                                                                                                sB.N = v364;
                                                                                                v425 = Long.valueOf(v501);
                                                                                                v501[0] = /*value unresolved*/ null;
                                                                                                sB.B = sB.U(v501);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_456;
                                                            }
                                                            if (0 == 255) {
                                                            } else {
                                                                v181 = 0 + 1;
                                                            }
                                                            v267 = 8 + 8;
                                                            v189 = v460 + 1;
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
                                    if (v55 == 0) {
                                        // goto LABEL_453;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v102 = v55.charAt(v99);
                                    if (((int)v18) == 255) {
                                    } else {
                                        v105 = v18 + 1;
                                    }
                                }
                                v110 = v177 + 1;
                                v111 = (int)(((int)((v177 + 1) >>> 32)) >>> 32);
                                v111 = (v102 + v177) + 1;
                                if (v55 == 0) {
                                    // goto LABEL_453;
                                }
                                v67 = 8 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_453:
            // goto LABEL_454;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
