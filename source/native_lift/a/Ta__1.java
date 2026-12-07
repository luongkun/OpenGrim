package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Ta
public class Ta extends Enum {

    public static Ta t; // La/Ta;
    public static Ta O; // La/Ta;
    public static Ta T; // La/Ta;
    private static Ta[] G; // [La/Ta;

    // native EA: 0x46ef4062c5e0  (()[La/Ta;)
    // lift confidence: medium
    public static Ta[] values() {
            long v7;

        if (Ta.G == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = Ta.G.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef4062c7a0  ((Ljava/lang/String;)La/Ta;)
    // lift confidence: high
    public static Ta valueOf(String arg0) {
        if ((Ta.class != 0) && ((Enum.valueOf(Ta.class, arg0) instanceof Ta) == 0)) {
        }
            return null;
    }

    public Ta(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4062c8f0  (([Ljava/lang/Object;)[La/Ta;)
    // lift confidence: high
    private static Ta[] v(Object[] arg0) {
            long v4;

        v4 = new Ta[3];
        if (v4 != 0) {
            v4[0] = Ta.t;
            v4[1] = Ta.O;
            v4[2] = Ta.T;
        }
            return v4[2] = Ta.T;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4062cb80  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef4062d310  (()V)
    // lift confidence: low
    private static void _f82f8e35aa20a88b97f53ba1db79fbb1() {
            long v10;
            long v11;
            long v16;
            long v20;
            long v22;
            int v25;
            long v28;
            long v30;
            long v31;
            long v33;
            int v35;
            int v38;
            long v45;
            long v52;
            long v54;
            int v58;
            int v59;
            long v60;
            long v63;
            long v64;
            long v66;
            int v80;
            int v81;
            long v87;
            long v89;
            long v91;
            int v92;
            long v99;
            int v100;
            long v103;
            int v104;
            long v119;
            long v120;
            long v121;
            long v122;
            long v125;
            long v128;
            long v129;
            long v130;
            long v131;
            int v150;
            Object[] v151 = new Object[2];
            Object[] v153 = new Object[6];
            Object[] v154 = new Object[12];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v119 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v119 == 0) {
            // goto LABEL_141;
        }
        v119 = v119.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.We == 0) {
            // goto LABEL_4;
        }
        v119 = odd.We(v119);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v119 ^ 0x258DD2F9EF21;
        if (((int)(NativeSupport.raw(62837, v131))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v28 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v131 = v28.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v30 = NewGlobalRef(v131);
            v11 = sub_46EF4360ED20(env, 62837, v30);
        }
        v119 = Cipher.getInstance(v11);
        v120 = (int)(((int)(v119 >>> 32)) >>> 32);
        v120 = 2;
        if (((int)(NativeSupport.raw(62839, v130))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v130 = v31.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v33 = NewGlobalRef(v130);
            v16 = sub_46EF4360ED20(env, 62839, v33);
        }
        v121.m256i_i64[0] = v16;
        v121.m256i_i64[0] = SecretKeyFactory.getInstance(v121);
        v121.m256i_i32[2] = 8;
        v20 = new byte[8];
        v121.m256i_i64[1] = v20;
        if (v20 != 0) {
            v121.m256i_i64[2] = v20;
            v121.m256i_i32[6] = 0;
            v22 = HIBYTE(v119);
            v122 = (int)(((int)(v22 >>> 32)) >>> 32);
            v122 = (byte)v22;
            if ((v121.m256i_i32[6] >= v20.length) || (v121.m256i_i32[6] < 0)) {
                // label LABEL_144:
                // label LABEL_142:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v20, v121.m256i_u32[6], 1, v122);
            while (1) {
                v121.m256i_i64[2] = v121.m256i_i64[1];
                v121.m256i_i32[6] = 1;
                v122 = (int)((byte)(((long)(v10 << 8)) >> 56));
                if (v121.m256i_i64[1] == 0) {
                    break;
                }
                v38 = v121.m256i_i64[1].length;
                if ((v121.m256i_i32[6] >= v38) || (v121.m256i_i32[6] < 0)) {
                    // goto LABEL_144;
                }
                NativeSupport.setByteArrayRegion(v121.m256i_i64[1], v121.m256i_u32[6], 1, v122);
                if (0 >= 0xFF) {
                    v150 = *v121.m256i_i8;
                    *v121.m256i_i8 = v150;
                } else {
                    v35 = 0 + 1;
                }
                v121.m256i_i32[4] = ++v25;
                v121.m256i_i32[6] = 8;
                if (8 == 64) {
                    v121.m256i_i64[2] = new DESKeySpec();
                    if (v121.m256i_i64[2] != 0) {
                        *(v121.m256i_u64[2]) = *(v121.m256i_u64[1]);
                        v121.m256i_i64[1] = v121.m256i_i64[3];
                        v121.m256i_i64[2] = v121.m256i_i64[3];
                        v121.m256i_i64[3] = v121.m256i_i64[2];
                        if (v121.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v121.m256i_u64[3]);
                        if (v121.m256i_i64[0] == 0) {
                            break;
                        }
                        v121.m256i_i64[0] = v121.m256i_i64[0].generateSecret(v121.m256i_u64[1]);
                        v45 = new IvParameterSpec();
                        v121.m256i_i64[1] = v45;
                        if (v45 != 0) {
                            v121.m256i_i64[2] = v45;
                            v121.m256i_i32[6] = 8;
                            v121.m256i_i64[3] = new byte[8];
                            if (v121.m256i_i64[3] != 0) {
                                if (v121.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v121.m256i_u64[3]);
                                if (v119 == 0) {
                                    break;
                                }
                                v119.init(v120);
                                v119 = 3;
                                v52 = new String[(int)v119];
                                if (v52 != 0) {
                                    v119 = 0;
                                    if (((int)(NativeSupport.raw(62840, v129))) != 0) {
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
                                        v87 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v129 = v87.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v89 = NewGlobalRef(v129);
                                        v54 = sub_46EF4360ED20(env, 62840, v89);
                                    }
                                    v119 = sub_46EF4360F510(env, v54);
                                    while (1) {
                                        v125 = v35;
                                        v59 = (-1) + 1;
                                        v120 = (-1) + 1;
                                        v60 = (int)(((int)(v120 >>> 32)) >>> 32);
                                        v121.m256i_i32[2] = 16;
                                        v60 = (16 + (-1)) + 1;
                                        v121.m256i_i64[0] = v60;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v54 == 0) {
                                            // goto LABEL_141;
                                        }
                                        v119 = v54.substring(v120);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v120 = -1;
                                        if (((int)(NativeSupport.raw(62843, v128))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v64 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v128 = v64.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v66 = NewGlobalRef(v128);
                                            v63 = sub_46EF4360ED20(env, 62843, v66);
                                        }
                                        v121.m256i_i64[0] = v63;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v119 == 0) {
                                            // goto LABEL_141;
                                        }
                                        v120 = v119.getBytes(v121);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v121.m256i_i64[0] = v120;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v119 == 0) {
                                            // goto LABEL_141;
                                        }
                                        v120 = v119.doFinal(v121);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (Ta.class == 0) {
                                            break;
                                        }
                                        if (Ta.a == 0) {
                                            break;
                                        }
                                        v120 = Ta.a(v120);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v120 == 0) {
                                            // goto LABEL_141;
                                        }
                                        v120 = v120.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v125) < 0xFF) {
                                            v80 = v125 + 1;
        }
                                        v121.m256i_i32[0] = 0;
                                        v121.m256i_i64[0] = v120;
                                        if (v52 == 0) {
                                            // goto LABEL_141;
                                        }
                                        v52[0] = v120;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v119 = 16 + v59;
                                        v81 = 16 + v59;
                                        v120 = __PAIR64__((int)(v119 >>> 32), v119);
                                        if ((16 + v59) >= v119) {
                                            v91 = new Ta();
                                            if (v91 != 0) {
                                                v121.m256i_i64[0] = v52;
                                                v121.m256i_i32[2] = 1;
                                                v92 = jni_558(env);
                                                if ((v121.m256i_i32[2] >= v92) || (v121.m256i_i32[2] < 0)) {
                                                    // goto LABEL_144;
                                                }
                                                v121.m256i_i64[0] = v52[0];
                                                v121.m256i_i32[2] = 0;
                                                if (v91 == 0) {
                                                    // goto LABEL_141;
                                                }
                                                super.<init>(v121);
                                                Ta.t = v91;
                                                v99 = new Ta();
                                                if (v99 != 0) {
                                                    v121.m256i_i64[0] = v52;
                                                    v121.m256i_i32[2] = 0;
                                                    v100 = jni_558(env);
                                                    if ((v121.m256i_i32[2] >= v100) || (v121.m256i_i32[2] < 0)) {
                                                        // goto LABEL_144;
                                                    }
                                                    v121.m256i_i64[0] = v52[0];
                                                    v121.m256i_i32[2] = 1;
                                                    if (v99 == 0) {
                                                        // goto LABEL_141;
                                                    }
                                                    super.<init>(v121);
                                                    Ta.O = v99;
                                                    v103 = new Ta();
                                                    if (v103 != 0) {
                                                        v121.m256i_i64[0] = v52;
                                                        v121.m256i_i32[2] = 2;
                                                        v104 = jni_558(env);
                                                        if ((v121.m256i_i32[2] >= v104) || (v121.m256i_i32[2] < 0)) {
                                                            // goto LABEL_144;
                                                        }
                                                        v121.m256i_i64[0] = v52[0];
                                                        v121.m256i_i32[2] = 2;
                                                        if (v103 == 0) {
                                                            // goto LABEL_141;
                                                        }
                                                        super.<init>(v121);
                                                        Ta.T = v103;
                                                        v119 = 0;
                                                        v119 = new Object[(int)v119];
                                                        if (v119 != 0) {
                                                            v119 = Ta.v(v119);
                                                            Ta.G = v119;
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        v120 = v81;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v54 == 0) {
                                            // goto LABEL_141;
                                        }
                                        v119 = v54.charAt(v120);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v35 = 0 + 1;
                                        }
                                        v58 = 0 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_141:
            // goto LABEL_142;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
