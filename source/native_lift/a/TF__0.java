package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/TF
public abstract class TF extends Enum {

    public static TF D; // La/TF;
    public static TF e; // La/TF;
    public static TF M; // La/TF;
    public static TF i; // La/TF;
    public static TF v; // La/TF;
    public static TF x; // La/TF;
    public static TF X; // La/TF;
    public static TF I; // La/TF;
    private static TF[] T; // [La/TF;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;

    // native EA: 0x46ef406efea0  (()[La/TF;)
    // lift confidence: medium
    public static TF[] values() {
            long v7;

        if (TF.T == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = TF.T.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef406f0060  ((Ljava/lang/String;)La/TF;)
    // lift confidence: high
    public static TF valueOf(String arg0) {
        if ((TF.class != 0) && ((Enum.valueOf(TF.class, arg0) instanceof TF) == 0)) {
        }
            return null;
    }

    public TF(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

     o9 A(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef406f01b0  (([Ljava/lang/Object;)[La/TF;)
    // lift confidence: low
    private static TF[] P(Object[] arg0) {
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
            long v161;
            long v167;
            long v170;
            long v175;
            long v183;
            long v190;
            long v192;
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
        if (((int)(NativeSupport.raw(63002, v207))) == 0) {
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
            v155[1] = "v";
            v155[2] = v153;
            v207 = InternalUtil.invokeMethodHandle();
            v207 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(a1, 63002, v161);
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
            v33 = new TF[v28];
            if (v33 != 0) {
                v33[0] = TF.D;
                v33[1] = TF.e;
                v33[2] = TF.M;
                v33[3] = TF.i;
                v33[4] = TF.v;
                v33[5] = TF.x;
                if (((int)(NativeSupport.raw(63003, v207))) == 0) {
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
                    v192[1] = "v";
                    v192[2] = v190;
                    v207 = InternalUtil.invokeMethodHandle();
                    v207 = InternalUtil.spreadOf();
                    v198 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(a1, 63003, v198);
                }
                v53 = new Object[2];
                v57 = Integer.valueOf();
                v53[0] = v57;
                v61 = Long.valueOf();
                v53[1] = v61;
                v65 = InternalUtil.invokeSpread();
                v67 = v65.intValue();
                v33[v67] = TF.X;
                if (((int)(NativeSupport.raw(63004, v207))) == 0) {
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
                    v96[1] = "v";
                    v96[2] = v94;
                    v207 = InternalUtil.invokeMethodHandle();
                    v207 = InternalUtil.spreadOf();
                    v102 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(a1, 63004, v102);
                }
                v104 = new Object[2];
                v108 = Integer.valueOf();
                v104[0] = v108;
                v112 = Long.valueOf();
                v104[1] = v112;
                v116 = InternalUtil.invokeSpread();
                v118 = v116.intValue();
                v33[v118] = TF.I;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef406f2690  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef406f2e20  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7EDA;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (TF.c == 0) {
            // goto LABEL_206;
        }
        v158 = TF.c.get(v9);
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
        if (TF.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= TF.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(TF.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(TF.b, v40, 2);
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
        if (TF.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = TF.d.get(v158);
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
            if (((int)(NativeSupport.raw(63005, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 63005, v119);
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
            if (((int)(NativeSupport.raw(63006, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 63006, v125);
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
                        if (((int)(NativeSupport.raw(63007, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460054002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 63007, v155);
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
            if (TF.class == 0) {
                // goto LABEL_185;
            }
            if (TF.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (TF.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, TF.class, TF.d);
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
        if (TF.c == 0) {
            // goto LABEL_206;
        }
        v158 = TF.c.putIfAbsent(v9);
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

    // native EA: 0x46ef406f5100  ((IJIIJ)I)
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

    // native EA: 0x46ef406f5200  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = TF.a(v73);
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

    // native EA: 0x46ef406f5e00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (TF.class == 0) {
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
        if (((int)(NativeSupport.raw(63008, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 63008, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(63009, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 63009, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(63010, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 63010, v86);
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

    // native EA: 0x46ef406f7070  (()V)
    // lift confidence: low
    private static void _f639cbabee608a17520cb8433a812fb3() {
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
            int v66;
            int v70;
            long v71;
            long v81;
            long v82;
            long v83;
            long v85;
            long v87;
            long v89;
            long v94;
            long v95;
            int v96;
            long v100;
            int v103;
            int v105;
            int v106;
            int v108;
            long v109;
            long v111;
            int v114;
            long v115;
            int v118;
            int v120;
            long v121;
            long v123;
            long v126;
            long v131;
            long v132;
            long v134;
            long v138;
            long v139;
            long v140;
            long v142;
            long v146;
            long v149;
            int v150;
            long v158;
            int v162;
            long v173;
            long v178;
            long v180;
            long v181;
            long v183;
            int v191;
            long v195;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v217;
            long v218;
            long v226;
            long v229;
            long v232;
            long v235;
            long v241;
            int v242;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            int v267;
            int v273;
            int v274;
            long v280;
            long v286;
            long v295;
            int v296;
            long v304;
            int v305;
            long v313;
            int v314;
            long v322;
            int v323;
            long v331;
            int v332;
            long v340;
            int v341;
            long v343;
            long v345;
            long v352;
            long v361;
            long v368;
            long v370;
            long v376;
            long v378;
            long v382;
            long v386;
            long v390;
            long v399;
            int v400;
            long v402;
            long v404;
            long v411;
            long v420;
            long v427;
            long v429;
            long v435;
            long v437;
            long v441;
            long v445;
            long v449;
            long v461;
            long v474;
            long v477;
            int v478;
            long v480;
            long v481;
            long v482;
            long v495;
            long v496;
            long v497;
            long v498;
            long v499;
            long v500;
            long v501;
            long v502;
            long v503;
            long v504;
            long v505;
            long v506;
            int v508;
            long v536;
            long v537;
            long v561;
            int v562;
            long v564;
            int v565;
            Object[] v566 = new Object[2];
            Object[] v568 = new Object[2];
            Object[] v570 = new Object[4];
            Object[] v572 = new Object[6];
            Object[] v574 = new Object[6];
            Object[] v575 = new Object[6];
            Object[] v576 = new Object[23];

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
            // goto LABEL_478;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ti == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (TF.class == 0) {
            // goto LABEL_4;
        }
        if (TF.a == 0) {
            // goto LABEL_4;
        }
        TF.a = odd.ti(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = TF.a ^ 0x4072ADCF6165;
        v536 = TF.a ^ 0x60DF2415C6EB;
        if (((int)(NativeSupport.raw(63016, v506))) != 0) {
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
            v506 = v32.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v34 = NewGlobalRef(v506);
            v15 = sub_46EF4360ED20(env, 63016, v34);
        }
        v19 = Cipher.getInstance(v15);
        if (((int)(NativeSupport.raw(63017, v505))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v505 = v35.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v37 = NewGlobalRef(v505);
            v20 = sub_46EF4360ED20(env, 63017, v37);
        }
        v24 = new byte[8];
        if (v24 != 0) {
            v477 = HIBYTE(TF.a);
            v497 = SHIBYTE(TF.a);
            v474 = (int)(SHIBYTE(TF.a));
            if ((((int)0) >= v24.length) || (((int)0) < 0)) {
                // label LABEL_481:
                // label LABEL_479:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v24, (int)0, 1, v474);
            while (1) {
                v474 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v24 == 0) {
                    break;
                }
                if ((((int)1) >= v24.length) || (((int)1) < 0)) {
                    // goto LABEL_481;
                }
                NativeSupport.setByteArrayRegion(v24, (int)1, 1, v474);
                if (0 >= 0xFF) {
                    v564 = Cipher.getInstance(v15);
                    v565 = SecretKeyFactory.getInstance(v20);
                    SecretKeyFactory.getInstance(v20) = v565;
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
                        if (v564 == 0) {
                            break;
                        }
                        v564.init(2, SecretKeyFactory.getInstance(v20).generateSecret(v24), v48);
                        v55 = new String[(int)8];
                        if (v55 != 0) {
                            if (((int)(NativeSupport.raw(63019, v504))) != 0) {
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
                                v121 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v504 = v121.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v123 = NewGlobalRef(v504);
                                v57 = sub_46EF4360ED20(env, 63019, v123);
                            }
                            v58 = sub_46EF4360F510(env, v57);
                            // label LABEL_73:
                            v70 = (-1) + 1;
                            v71 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v71 = (16 + (-1)) + 1;
                            if (v57 == 0) {
                                break;
                            }
                            while (1) {
                                v480 = v58;
                                v81 = v57.substring((-1) + 1, v71);
                                if (((int)(NativeSupport.raw(63023, v502))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v83 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v502 = v83.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v85 = NewGlobalRef(v502);
                                    v82 = sub_46EF4360ED20(env, 63023, v85);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v81 == 0) {
                                    // goto LABEL_478;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v87 = v81.getBytes(v82);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v19 == 0) {
                                    // goto LABEL_478;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v89 = v19.doFinal(v87);
                                if (TF.class == 0) {
                                    break;
                                }
                                if (TF.a == 0) {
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
                                if ((TF.a(v19.doFinal(v87))) == 0) {
                                    // goto LABEL_478;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v95 = TF.a(v19.doFinal(v87)).intern();
                                if (v39 >= 0xFF) {
                                    v94 = -1;
                                } else {
                                    v96 = v39 + 1;
                                }
                                v482 = v96;
                                if (((int)v94) != 0) {
                                    if (v55 == 0) {
                                        // goto LABEL_478;
                                    }
                                    v55[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v70 + 16) < ((int)v480)) {
                                        v118 = v70 + 16;
                                        if (v57 == 0) {
                                            // goto LABEL_478;
                                        }
                                        v120 = 0 + 1;
                                        v63 = v57.charAt(v70 + 16);
                                        v61 = v482 + 1;
                                        v478 = v57.charAt(v70 + 16);
                                        if (((int)v482) == 255) {
                                        }
                                        // goto LABEL_73;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(63021, v503))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v109 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v503 = v109.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v111 = NewGlobalRef(v503);
                                        v100 = sub_46EF4360ED20(env, 63021, v111);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v106 = sub_46EF4360F510(env, v100);
                                } else {
                                    if (v55 == 0) {
                                        // goto LABEL_478;
                                    }
                                    v55[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v70 + 16) >= ((int)v480)) {
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v126 = new HashMap();
                                        if (v126 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v126 == 0) {
                                            // goto LABEL_478;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (TF.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (TF.d == 0) {
                                            // goto LABEL_4;
                                        }
                                        TF.d = v126;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(63025, v501))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v132 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v501 = v132.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v134 = NewGlobalRef(v501);
                                            v131 = sub_46EF4360ED20(env, 63025, v134);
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
                                        v138 = Cipher.getInstance(v131);
                                        if (((int)(NativeSupport.raw(63026, v500))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v140 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v500 = v140.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v142 = NewGlobalRef(v500);
                                            v139 = sub_46EF4360ED20(env, 63026, v142);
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
                                        v146 = new byte[8];
                                        if (v146 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v474 = __PAIR64__((int)(v477 >>> 32), v497);
                                        if ((((int)0) >= v146.length) || (((int)0) < 0)) {
                                            // goto LABEL_481;
                                        }
                                        NativeSupport.setByteArrayRegion(v146, (int)0, 1, v474);
                                        while (1) {
                                            v158 = ((long)(v14 << 8)) >> 56;
                                            v474 = (int)(((int)(v158 >>> 32)) >>> 32);
                                            v474 = (byte)v158;
                                            if (v146 == 0) {
                                                // goto LABEL_478;
                                            }
                                            if ((((int)1) >= v146.length) || (((int)1) < 0)) {
                                                // goto LABEL_481;
                                            }
                                            NativeSupport.setByteArrayRegion(v146, (int)1, 1, v474);
                                            if (v482 >= 0xFF) {
                                                v561 = Cipher.getInstance(v131);
                                                v562 = SecretKeyFactory.getInstance(v139);
                                                SecretKeyFactory.getInstance(v139) = v562;
                                            } else {
                                                v162 = v482 + 1;
                                            }
                                            v150 = 1 + 1;
                                            v149 = 8 + 8;
                                            if (v149 == 64) {
                                                if (v146 == 0) {
                                                    // goto LABEL_478;
                                                }
                                                super.<init>(v146);
                                                if ((SecretKeyFactory.getInstance(v139)) == 0) {
                                                    // goto LABEL_478;
                                                }
                                                v173 = new IvParameterSpec();
                                                if (v173 != 0) {
                                                    if (v173 == 0) {
                                                        // goto LABEL_478;
                                                    }
                                                    super.<init>(new byte[8]);
                                                    if (v561 == 0) {
                                                        // goto LABEL_478;
                                                    }
                                                    v561.init(2, SecretKeyFactory.getInstance(v139).generateSecret(v146), v173);
                                                    v178 = new long[3];
                                                    if (v178 != 0) {
                                                        if (((int)(NativeSupport.raw(63028, v499))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v181 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v499 = v181.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v183 = NewGlobalRef(v499);
                                                            v180 = sub_46EF4360ED20(env, 63028, v183);
                                                        }
                                                        v508 = sub_46EF4360F510(env, v180);
                                                        while (1) {
                                                            v497 = 0;
                                                            v496 = v162;
                                                            if (self.substring == 0) {
                                                                break;
                                                            }
                                                            if (v180 == 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            if (((int)(NativeSupport.raw(63030, v498))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v196 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v498 = v196.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v198 = NewGlobalRef(v498);
                                                                v195 = sub_46EF4360ED20(env, 63030, v198);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if ((v180.substring(0, 8)) == 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v200 = v180.substring(0, 8).getBytes(v195);
                                                            if (v200 == 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (((int)0) >= v200.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v202 = GetPrimitiveArrayCritical(v200, 0);
                                                            ReleasePrimitiveArrayCritical(v200, v202, 2);
                                                            if (((int)1) >= v200.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v204 = GetPrimitiveArrayCritical(v200, 0);
                                                            ReleasePrimitiveArrayCritical(v200, v204, 2);
                                                            if (((int)2) >= v200.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v206 = GetPrimitiveArrayCritical(v200, 0);
                                                            ReleasePrimitiveArrayCritical(v200, v206, 2);
                                                            if (((int)3) >= v200.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v208 = GetPrimitiveArrayCritical(v200, 0);
                                                            ReleasePrimitiveArrayCritical(v200, v208, 2);
                                                            if (((int)4) >= v200.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v210 = GetPrimitiveArrayCritical(v200, 0);
                                                            ReleasePrimitiveArrayCritical(v200, v210, 2);
                                                            if (((int)5) >= v200.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v212 = GetPrimitiveArrayCritical(v200, 0);
                                                            ReleasePrimitiveArrayCritical(v200, v212, 2);
                                                            if (((int)6) >= v200.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v214 = GetPrimitiveArrayCritical(v200, 0);
                                                            ReleasePrimitiveArrayCritical(v200, v214, 2);
                                                            if ((((int)7) >= v200.length) || (((int)7) < 0)) {
                                                                // goto LABEL_481;
                                                            }
                                                            v216 = GetPrimitiveArrayCritical(v200, 0);
                                                            ReleasePrimitiveArrayCritical(v200, v216, 2);
                                                            v217 = LOBYTE(*(v216 + ((int)7)));
                                                            v218 = new byte[8];
                                                            if (v218 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v474 = (int)(SHIBYTE(v217));
                                                            if (((int)0) >= v218.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218, (int)0, 1, v474);
                                                            v474 = (int)(SBYTE6(v217));
                                                            if (((int)1) >= v218.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218, (int)1, 1, v474);
                                                            v474 = (int)(SBYTE5(v217));
                                                            if (((int)2) >= v218.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218, (int)2, 1, v474);
                                                            v226 = (int)(v217 >>> 32);
                                                            v226 = SBYTE4(v217);
                                                            if (((int)3) >= v218.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218, (int)3, 1, v226);
                                                            v229 = v217 >> 24;
                                                            v229 = SBYTE3(v217);
                                                            if (((int)4) >= v218.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218, (int)4, 1, v229);
                                                            v232 = v217 >> 16;
                                                            v232 = SBYTE2(v217);
                                                            if (((int)5) >= v218.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218, (int)5, 1, v232);
                                                            v235 = v217 >> 8;
                                                            v235 = SBYTE1(v217);
                                                            if (((int)6) >= v218.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218, (int)6, 1, v235);
                                                            v474 = (int)(((int)(v217 >>> 32)) >>> 32);
                                                            v474 = (byte)v217;
                                                            if ((((int)7) >= v218.length) || (((int)7) < 0)) {
                                                                // goto LABEL_481;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218, (int)7, 1, v474);
                                                            if (Cipher.class == 0) {
                                                                break;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                break;
                                                            }
                                                            if (v138 == 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            v241 = v138.doFinal(v218);
                                                            if ((v138.doFinal(v218)) == 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v242 = v138.doFinal(v218).length;
                                                            if (((int)0) >= v242) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v241, 0);
                                                            ReleasePrimitiveArrayCritical(v241, v243, 2);
                                                            if (((int)1) >= v241.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v245 = GetPrimitiveArrayCritical(v241, 0);
                                                            ReleasePrimitiveArrayCritical(v241, v245, 2);
                                                            if (((int)2) >= v241.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v241, 0);
                                                            ReleasePrimitiveArrayCritical(v241, v247, 2);
                                                            if (((int)3) >= v241.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v241, 0);
                                                            ReleasePrimitiveArrayCritical(v241, v249, 2);
                                                            if (((int)4) >= v241.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v251 = GetPrimitiveArrayCritical(v241, 0);
                                                            ReleasePrimitiveArrayCritical(v241, v251, 2);
                                                            if (((int)5) >= v241.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v241, 0);
                                                            ReleasePrimitiveArrayCritical(v241, v253, 2);
                                                            if (((int)6) >= v241.length) {
                                                                // goto LABEL_481;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_481;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v241, 0);
                                                            ReleasePrimitiveArrayCritical(v241, v255, 2);
                                                            if ((((int)7) >= v241.length) || (((int)7) < 0)) {
                                                                // goto LABEL_481;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v241, 0);
                                                            ReleasePrimitiveArrayCritical(v241, v257, 2);
                                                            if (((int)v496) < 0xFF) {
                                                                v267 = v496 + 1;
        }
                                                            if (v178 == 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            if ((((int)v497) >= v178.length) || (((int)v497) < 0)) {
                                                                // goto LABEL_481;
                                                            }
                                                            v537 = LOBYTE(*(v216 + ((int)7)));
                                                            SetLongArrayRegion(v178, (int)v497, 1, v537);
                                                            if (8 >= v508) {
                                                                if (TF.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (TF.b == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                TF.b = v178;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (ConcurrentHashMap.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v280 = new ConcurrentHashMap();
                                                                if (v280 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v280 == 0) {
                                                                    // goto LABEL_478;
                                                                }
                                                                super.<init>();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (TF.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (TF.c == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                TF.c = v280;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (TP.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v286 = new TP();
                                                                if (v286 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v55 == 0) {
                                                                    // goto LABEL_478;
                                                                }
                                                                if ((((int)3) < v55.length) && (((int)3) >= 0)) {
                                                                    if (v286 == 0) {
                                                                        // goto LABEL_478;
                                                                    }
                                                                    super.<init>(v55[3], 0);
                                                                    TF.D = v286;
                                                                    v295 = new Tu();
                                                                    if (v295 != 0) {
                                                                        v296 = jni_558(env);
                                                                        if ((((int)6) >= v296) || (((int)6) < 0)) {
                                                                            // goto LABEL_481;
                                                                        }
                                                                        if (v295 == 0) {
                                                                            // goto LABEL_478;
                                                                        }
                                                                        super.<init>(v55[3], 1);
                                                                        TF.e = v295;
                                                                        v304 = new TM();
                                                                        if (v304 != 0) {
                                                                            v305 = jni_558(env);
                                                                            if ((((int)0) >= v305) || (((int)0) < 0)) {
                                                                                // goto LABEL_481;
                                                                            }
                                                                            if (v304 == 0) {
                                                                                // goto LABEL_478;
                                                                            }
                                                                            super.<init>(v55[3], 2);
                                                                            TF.M = v304;
                                                                            v313 = new TZ();
                                                                            if (v313 != 0) {
                                                                                v314 = jni_558(env);
                                                                                if ((((int)4) >= v314) || (((int)4) < 0)) {
                                                                                    // goto LABEL_481;
                                                                                }
                                                                                if (v313 == 0) {
                                                                                    // goto LABEL_478;
                                                                                }
                                                                                super.<init>(v55[3], 3);
                                                                                TF.i = v313;
                                                                                v322 = new Tt();
                                                                                if (v322 != 0) {
                                                                                    v323 = jni_558(env);
                                                                                    if ((((int)7) >= v323) || (((int)7) < 0)) {
                                                                                        // goto LABEL_481;
                                                                                    }
                                                                                    if (v322 == 0) {
                                                                                        // goto LABEL_478;
                                                                                    }
                                                                                    super.<init>(v55[3], 4);
                                                                                    TF.v = v322;
                                                                                    v331 = new T2();
                                                                                    if (v331 != 0) {
                                                                                        v332 = jni_558(env);
                                                                                        if ((((int)1) >= v332) || (((int)1) < 0)) {
                                                                                            // goto LABEL_481;
                                                                                        }
                                                                                        if (v331 == 0) {
                                                                                            // goto LABEL_478;
                                                                                        }
                                                                                        super.<init>(v55[3], 5);
                                                                                        TF.x = v331;
                                                                                        v340 = new Tv();
                                                                                        if (v340 != 0) {
                                                                                            v341 = jni_558(env);
                                                                                            if ((((int)2) >= v341) || (((int)2) < 0)) {
                                                                                                // goto LABEL_481;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(63037, v495))) == 0) {
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (lookup == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v343 = Object.lookup();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v345 = new Class[3];
                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v345[0] = MethodHandles.Lookup.class;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v345[1] = String.class;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v345[2] = MethodType.class;
                                                                                                if (MethodType.methodType == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v352 = MethodType.methodType();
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
                                                                                                v343.findStatic();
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
                                                                                                v361 = new Class[2];
                                                                                                v361[0] = Integer.TYPE;
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.TYPE == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v361[1] = Long.TYPE;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v368 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v370 = new Object[3];
                                                                                                v370[0] = v343;
                                                                                                v370[1] = "v";
                                                                                                v370[2] = v368;
                                                                                                if (InternalUtil.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v495 = InternalUtil.invokeMethodHandle();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v495 = InternalUtil.spreadOf();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v376 = NewGlobalRef(v495);
                                                                                                v495 = sub_46EF4360ED20(env, 63037, v376);
                                                                                            }
                                                                                            v378 = new Object[2];
                                                                                            v382 = Integer.valueOf();
                                                                                            v378[0] = v382;
                                                                                            v386 = Long.valueOf();
                                                                                            v378[1] = v386;
                                                                                            v390 = InternalUtil.invokeSpread();
                                                                                            if (v340 == 0) {
                                                                                                // goto LABEL_478;
                                                                                            }
                                                                                            super.<init>(v55[3], v390.intValue());
                                                                                            TF.X = v340;
                                                                                            v399 = new TA();
                                                                                            if (v399 != 0) {
                                                                                                v400 = jni_558(env);
                                                                                                if ((((int)5) >= v400) || (((int)5) < 0)) {
                                                                                                    // goto LABEL_481;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(63038, v495))) == 0) {
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (lookup == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v402 = Object.lookup();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    // goto LABEL_4;
                                                                                                    if (Class.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v404 = new Class[3];
                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v404[0] = MethodHandles.Lookup.class;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v404[1] = String.class;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v404[2] = MethodType.class;
                                                                                                    if (MethodType.methodType == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v411 = MethodType.methodType();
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
                                                                                                    v402.findStatic();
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
                                                                                                    v420 = new Class[2];
                                                                                                    v420[0] = Integer.TYPE;
                                                                                                    if (Long.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.TYPE == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v420[1] = Long.TYPE;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v427 = MethodType.methodType();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v429 = new Object[3];
                                                                                                    v429[0] = v402;
                                                                                                    v429[1] = "v";
                                                                                                    v429[2] = v427;
                                                                                                    if (InternalUtil.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v495 = InternalUtil.invokeMethodHandle();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v495 = InternalUtil.spreadOf();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v435 = NewGlobalRef(v495);
                                                                                                    v495 = sub_46EF4360ED20(env, 63038, v435);
                                                                                                }
                                                                                                v437 = new Object[2];
                                                                                                v441 = Integer.valueOf();
                                                                                                v437[0] = v441;
                                                                                                v445 = Long.valueOf();
                                                                                                v437[1] = v445;
                                                                                                v449 = InternalUtil.invokeSpread();
                                                                                                if (v399 == 0) {
                                                                                                    // goto LABEL_478;
                                                                                                }
                                                                                                super.<init>(v55[3], v449.intValue());
                                                                                                TF.I = v399;
                                                                                                v461 = Long.valueOf(v536);
                                                                                                v536[0] = /*value unresolved*/ null;
                                                                                                TF.T = TF.P(v536);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_481;
                                                            }
                                                            if (0 == 255) {
                                                            } else {
                                                                v273 = 0 + 1;
                                                            }
                                                            v481 = v273;
                                                            v274 = 8 + 8;
                                                            v191 = v497 + 1;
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
                                    if (v57 == 0) {
                                        // goto LABEL_478;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v103 = v57.charAt(v70 + 16);
                                    if (((int)v19) == 255) {
                                    } else {
                                        v108 = v19 + 1;
                                        v105 = v57.charAt(v70 + 16);
                                    }
                                }
                                v480 = v108;
                                v114 = v180 + 1;
                                v115 = (int)(((int)(v114 >>> 32)) >>> 32);
                                v115 = v105 + v114;
                                if (v57 == 0) {
                                    // goto LABEL_478;
                                }
                                v66 = 8 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_478:
            // goto LABEL_479;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
