package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nx
public class nx extends Enum {

    public static nx j; // La/nx;
    public static nx W; // La/nx;
    private String p; // Ljava/lang/String;
    private static nx[] O; // [La/nx;

    // native EA: 0x46ef3d5a8540  (()[La/nx;)
    // lift confidence: medium
    public static nx[] values() {
            long v7;

        if (nx.O == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = nx.O.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef3d5a8700  ((Ljava/lang/String;)La/nx;)
    // lift confidence: high
    public static nx valueOf(String arg0) {
        if ((nx.class != 0) && ((Enum.valueOf(nx.class, arg0) instanceof nx) == 0)) {
        }
            return null;
    }

    // native EA: 0x46ef3d5a8850  (()Ljava/lang/String;)
    // lift confidence: medium
    public String W() {
            long v5;

        v5 = self.name();
        if (v5 != 0) {
            v5.toLowerCase();
            return null;
        }
        // goto LABEL_9;
    }

    // native EA: 0x46ef3d5a89c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String i() {
            return self.p;
    }

    public nx(String arg0, int arg1, String arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d5a8ac0  (([Ljava/lang/Object;)[La/nx;)
    // lift confidence: high
    private static nx[] x(Object[] arg0) {
            long v4;

        v4 = new nx[2];
        if (v4 != 0) {
            v4[0] = nx.j;
            v4[1] = nx.W;
        }
            return v4[1] = nx.W;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d5a8cc0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3d5a9450  (()V)
    // lift confidence: low
    private static void _78232169110e6365c20c6088cec14e8b() {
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
            int v59;
            int v62;
            int v68;
            long v69;
            long v82;
            long v83;
            long v85;
            long v94;
            int v96;
            int v100;
            int v102;
            long v103;
            long v112;
            long v114;
            int v118;
            long v119;
            int v123;
            long v124;
            long v126;
            long v128;
            long v137;
            long v152;
            long v153;
            long v154;
            long v155;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            int v191;
            Object[] v192 = new Object[2];
            Object[] v194 = new Object[4];
            Object[] v196 = new Object[4];
            Object[] v198 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v152 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v152 == 0) {
            // goto LABEL_162;
        }
        v152 = v152.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ae == 0) {
            // goto LABEL_4;
        }
        v152 = odd.ae(v152);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v152 ^ 0x2BAB7D3BB03;
        if (((int)(NativeSupport.raw(27024, v168))) != 0) {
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
            v168 = v28.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v30 = NewGlobalRef(v168);
            v11 = sub_46EF4360ED20(env, 27024, v30);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v152 = Cipher.getInstance(v11);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v153 = (int)(((int)(v152 >>> 32)) >>> 32);
        v153 = 2;
        if (((int)(NativeSupport.raw(27026, v167))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v167 = v31.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v33 = NewGlobalRef(v167);
            v16 = sub_46EF4360ED20(env, 27026, v33);
        }
        v154.m256i_i64[0] = v16;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v154.m256i_i64[0] = SecretKeyFactory.getInstance(v154);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v154.m256i_i32[2] = 8;
        v20 = new byte[8];
        v154.m256i_i64[1] = v20;
        if (v20 == 0) {
            // goto LABEL_4;
        }
        v154.m256i_i64[2] = v20;
        v154.m256i_i32[6] = 0;
        v22 = HIBYTE(v152);
        v155 = (int)(((int)(v22 >>> 32)) >>> 32);
        v155 = (byte)v22;
        if ((v154.m256i_i32[6] >= v20.length) || (v154.m256i_i32[6] < 0)) {
            // label LABEL_165:
            // label LABEL_163:
            // goto LABEL_4;
        }
        NativeSupport.setByteArrayRegion(v20, v154.m256i_u32[6], 1, v155);
        do {
            v154.m256i_i64[2] = v154.m256i_i64[1];
            v154.m256i_i32[6] = 1;
            v155 = (int)((byte)(((long)(v10 << 8)) >> 56));
            if (v154.m256i_i64[1] == 0) {
                // goto LABEL_162;
            }
            v38 = v154.m256i_i64[1].length;
            if ((v154.m256i_i32[6] >= v38) || (v154.m256i_i32[6] < 0)) {
                // goto LABEL_165;
            }
            NativeSupport.setByteArrayRegion(v154.m256i_i64[1], v154.m256i_u32[6], 1, v155);
            if (0 >= 0xFF) {
                v191 = *v154.m256i_i8;
                *v154.m256i_i8 = v191;
            } else {
                v35 = 0 + 1;
            }
            v154.m256i_i32[4] = ++v25;
            v154.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v154.m256i_i64[2] = new DESKeySpec();
        if (v154.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v154.m256i_u64[2]) = *(v154.m256i_u64[1]);
        v154.m256i_i64[1] = v154.m256i_i64[3];
        v154.m256i_i64[2] = v154.m256i_i64[3];
        v154.m256i_i64[3] = v154.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v154.m256i_i64[2] == 0) {
            // goto LABEL_162;
        }
        super.<init>(v154.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v154.m256i_i64[0] == 0) {
            // goto LABEL_162;
        }
        v154.m256i_i64[0] = v154.m256i_i64[0].generateSecret(v154.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v45 = new IvParameterSpec();
        v154.m256i_i64[1] = v45;
        if (v45 == 0) {
            // goto LABEL_4;
        }
        v154.m256i_i64[2] = v45;
        v154.m256i_i32[6] = 8;
        v154.m256i_i64[3] = new byte[8];
        if (v154.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v154.m256i_i64[2] == 0) {
            // goto LABEL_162;
        }
        super.<init>(v154.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v152 == 0) {
            // label LABEL_162:
            // goto LABEL_163;
        }
        v152.init(v153);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v152 = 4;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v52 = new String[(int)v152];
        if (v52 == 0) {
            // goto LABEL_4;
        }
        v152 = 0;
        if (((int)(NativeSupport.raw(27027, v166))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v124 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v166 = v124.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v126 = NewGlobalRef(v166);
            v54 = sub_46EF4360ED20(env, 27027, v126);
        }
        v152 = sub_46EF4360F510(env, v54);
        while (2) {
            v68 = (-1) + 1;
            v153 = (-1) + 1;
            v69 = (int)(((int)(v153 >>> 32)) >>> 32);
            v154.m256i_i32[2] = 8;
            v69 = (8 + (-1)) + 1;
            v154.m256i_i64[0] = v69;
            if (v54 != 0) {
                v152 = v54.substring(v153);
                while (1) {
                    v153 = -1;
                    if (((int)(NativeSupport.raw(27030, v164))) != 0) {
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
                        v164 = v83.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v85 = NewGlobalRef(v164);
                        v82 = sub_46EF4360ED20(env, 27030, v85);
                    }
                    v154.m256i_i64[0] = v82;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v152 == 0) {
                        // goto LABEL_162;
                    }
                    v153 = v152.getBytes(v154);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v154.m256i_i64[0] = v153;
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v152 == 0) {
                        // goto LABEL_162;
                    }
                    v153 = v152.doFinal(v154);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (nx.class == 0) {
                        // goto LABEL_4;
                    }
                    if (nx.a == 0) {
                        // goto LABEL_4;
                    }
                    v153 = nx.a(v153);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    if (v153 == 0) {
                        // goto LABEL_162;
                    }
                    v153 = v153.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v35 >= 0xFF) {
                        v94 = v153;
                    } else {
                        v96 = v35 + 1;
                    }
                    v154.m256i_i32[0] = 0;
                    v154.m256i_i64[0] = v153;
                    if (((int)v94) != 0) {
                        break;
                    }
                    if (v52 == 0) {
                        // goto LABEL_162;
                    }
                    v52[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v152 = v68 + 8;
                    v153 = __PAIR64__((int)(v152 >>> 32), v152);
                    if ((v68 + 8) >= v152) {
                        v128 = new nx();
                        if (v128 != 0) {
                            v154.m256i_i64[0] = v52;
                            v154.m256i_i32[2] = 1;
                            if (v154.m256i_i32[2] >= v52.length) {
                                // goto LABEL_165;
                            }
                            if (v154.m256i_i32[2] < 0) {
                                // goto LABEL_165;
                            }
                            v154.m256i_i64[0] = v52[0];
                            v154.m256i_i32[2] = 0;
                            v154.m256i_i64[2] = v52;
                            v154.m256i_i32[6] = 3;
                            if ((v154.m256i_i32[6] >= v52.length) || (v154.m256i_i32[6] < 0)) {
                                // goto LABEL_165;
                            }
                            v154.m256i_i64[2] = v52[0];
                            if (v128 == 0) {
                                // goto LABEL_162;
                            }
                            super.<init>(v154);
                            nx.j = v128;
                            v137 = new nx();
                            if (v137 != 0) {
                                v154.m256i_i64[0] = v52;
                                v154.m256i_i32[2] = 0;
                                if (v154.m256i_i32[2] >= v52.length) {
                                    // goto LABEL_165;
                                }
                                if (v154.m256i_i32[2] < 0) {
                                    // goto LABEL_165;
                                }
                                v154.m256i_i64[0] = v52[0];
                                v154.m256i_i32[2] = 1;
                                v154.m256i_i64[2] = v52;
                                v154.m256i_i32[6] = 2;
                                if ((v154.m256i_i32[6] >= v52.length) || (v154.m256i_i32[6] < 0)) {
                                    // goto LABEL_165;
                                }
                                v154.m256i_i64[2] = v52[0];
                                if (v137 == 0) {
                                    // goto LABEL_162;
                                }
                                super.<init>(v154);
                                nx.W = v137;
                                v152 = 0;
                                v152 = new Object[(int)v152];
                                if (v152 != 0) {
                                    v152 = nx.x(v152);
                                    nx.O = v152;
                                }
                            }
                        }
                        // goto LABEL_4;
                    }
                    v153 = v68 + 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v54 == 0) {
                        // goto LABEL_162;
                    }
                    v152 = v54.charAt(v153);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v96 != 255) {
                        ++v100;
                        // label LABEL_120:
                        // goto LABEL_121;
                    }
                    // label LABEL_121:
                    v118 = v152 + 1;
                    v153 = v152 + 1;
                    v119 = (int)(((int)(v153 >>> 32)) >>> 32);
                    v154.m256i_i32[2] = v152;
                    v119 = (v152 + v152) + 1;
                    v154.m256i_i64[0] = v119;
                    if (v54 == 0) {
                        // goto LABEL_162;
                    }
                    v152 = v54.substring(v153);
                    v62 = 0 + 1;
                    continue;
                    // goto LABEL_4;
                }
                if (v52 == 0) {
                    // goto LABEL_162;
                }
                v52[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                v152 = v68 + 8;
                v102 = v68 + 8;
                v153 = __PAIR64__((int)(v152 >>> 32), v152);
                if ((v68 + 8) < v152) {
                    v153 = v102;
                    if (v54 == 0) {
                        // goto LABEL_162;
                    }
                    v152 = v54.charAt(v153);
                    v123 = 0 + 1;
                    v59 = 0 + 1;
                    if (0 == 255) {
                    }
                    continue;
                    break;
                }
                if (((int)(NativeSupport.raw(27029, v165))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v112 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v165 = v112.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v114 = NewGlobalRef(v165);
                    v103 = sub_46EF4360ED20(env, 27029, v114);
                }
                v152 = sub_46EF4360F510(env, v103);
                if (NativeSupport.hasException()) {
                    break;
                }
                // goto LABEL_120;
                break;
            }
            // goto LABEL_162;
            break;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
