package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/JZ
public class JZ extends Enum {

    public static JZ L; // La/JZ;
    public static JZ m; // La/JZ;
    public static JZ f; // La/JZ;
    public static JZ W; // La/JZ;
    public static JZ o; // La/JZ;
    private static JZ[] x; // [La/JZ;

    // native EA: 0x46ef3b90e630  (()[La/JZ;)
    // lift confidence: medium
    public static JZ[] values() {
            long v7;

        if (JZ.x == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = JZ.x.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef3b90e4e0  ((Ljava/lang/String;)La/JZ;)
    // lift confidence: high
    public static JZ valueOf(String arg0) {
        if ((JZ.class != 0) && ((Enum.valueOf(JZ.class, arg0) instanceof JZ) == 0)) {
        }
            return null;
    }

    public JZ(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b90e7f0  (([Ljava/lang/Object;)[La/JZ;)
    // lift confidence: high
    private static JZ[] k(Object[] arg0) {
            long v4;

        v4 = new JZ[5];
        if (v4 != 0) {
            v4[0] = JZ.L;
            v4[1] = JZ.m;
            v4[2] = JZ.f;
            v4[3] = JZ.W;
            v4[4] = JZ.o;
        }
            return v4[4] = JZ.o;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b90eba0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3b90f330  (()V)
    // lift confidence: low
    private static void _192a9fc2827fee207e84d5ce73c3751d() {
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
            long v136;
            long v140;
            long v144;
            long v148;
            long v162;
            long v163;
            long v164;
            long v165;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            int v201;
            Object[] v202 = new Object[2];
            Object[] v204 = new Object[4];
            Object[] v206 = new Object[6];
            Object[] v207 = new Object[10];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v162 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v162 == 0) {
            // goto LABEL_179;
        }
        v162 = v162.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Oj == 0) {
            // goto LABEL_4;
        }
        v162 = odd.Oj(v162);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v162 ^ 0xD32BE39EF27;
        if (((int)(NativeSupport.raw(79822, v178))) != 0) {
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
            v178 = v28.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v30 = NewGlobalRef(v178);
            v11 = sub_46EF4360ED20(env, 79822, v30);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v162 = Cipher.getInstance(v11);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v163 = (int)(((int)(v162 >>> 32)) >>> 32);
        v163 = 2;
        if (((int)(NativeSupport.raw(79823, v177))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v177 = v31.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v33 = NewGlobalRef(v177);
            v16 = sub_46EF4360ED20(env, 79823, v33);
        }
        v164.m256i_i64[0] = v16;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v164.m256i_i64[0] = SecretKeyFactory.getInstance(v164);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v164.m256i_i32[2] = 8;
        v20 = new byte[8];
        v164.m256i_i64[1] = v20;
        if (v20 == 0) {
            // goto LABEL_4;
        }
        v164.m256i_i64[2] = v20;
        v164.m256i_i32[6] = 0;
        v22 = HIBYTE(v162);
        v165 = (int)(((int)(v22 >>> 32)) >>> 32);
        v165 = (byte)v22;
        if ((v164.m256i_i32[6] >= v20.length) || (v164.m256i_i32[6] < 0)) {
            // label LABEL_182:
            // label LABEL_180:
            // goto LABEL_4;
        }
        NativeSupport.setByteArrayRegion(v20, v164.m256i_u32[6], 1, v165);
        do {
            v164.m256i_i64[2] = v164.m256i_i64[1];
            v164.m256i_i32[6] = 1;
            v165 = (int)((byte)(((long)(v10 << 8)) >> 56));
            if (v164.m256i_i64[1] == 0) {
                // goto LABEL_179;
            }
            v38 = v164.m256i_i64[1].length;
            if ((v164.m256i_i32[6] >= v38) || (v164.m256i_i32[6] < 0)) {
                // goto LABEL_182;
            }
            NativeSupport.setByteArrayRegion(v164.m256i_i64[1], v164.m256i_u32[6], 1, v165);
            if (0 >= 0xFF) {
                v201 = *v164.m256i_i8;
                *v164.m256i_i8 = v201;
            } else {
                v35 = 0 + 1;
            }
            v164.m256i_i32[4] = ++v25;
            v164.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v164.m256i_i64[2] = new DESKeySpec();
        if (v164.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v164.m256i_u64[2]) = *(v164.m256i_u64[1]);
        v164.m256i_i64[1] = v164.m256i_i64[3];
        v164.m256i_i64[2] = v164.m256i_i64[3];
        v164.m256i_i64[3] = v164.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v164.m256i_i64[2] == 0) {
            // goto LABEL_179;
        }
        super.<init>(v164.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v164.m256i_i64[0] == 0) {
            // goto LABEL_179;
        }
        v164.m256i_i64[0] = v164.m256i_i64[0].generateSecret(v164.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v45 = new IvParameterSpec();
        v164.m256i_i64[1] = v45;
        if (v45 == 0) {
            // goto LABEL_4;
        }
        v164.m256i_i64[2] = v45;
        v164.m256i_i32[6] = 8;
        v164.m256i_i64[3] = new byte[8];
        if (v164.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v164.m256i_i64[2] == 0) {
            // goto LABEL_179;
        }
        super.<init>(v164.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v162 == 0) {
            // label LABEL_179:
            // goto LABEL_180;
        }
        v162.init(v163);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v162 = 5;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v52 = new String[(int)v162];
        if (v52 == 0) {
            // goto LABEL_4;
        }
        v162 = 0;
        if (((int)(NativeSupport.raw(79824, v176))) != 0) {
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
            v124 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v176 = v124.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v126 = NewGlobalRef(v176);
            v54 = sub_46EF4360ED20(env, 79824, v126);
        }
        v162 = sub_46EF4360F510(env, v54);
        while (2) {
            v68 = (-1) + 1;
            v163 = (-1) + 1;
            v69 = (int)(((int)(v163 >>> 32)) >>> 32);
            v164.m256i_i32[2] = 16;
            v69 = (16 + (-1)) + 1;
            v164.m256i_i64[0] = v69;
            if (v54 != 0) {
                v162 = v54.substring(v163);
                while (1) {
                    v163 = -1;
                    if (((int)(NativeSupport.raw(79826, v174))) != 0) {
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
                        v174 = v83.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v85 = NewGlobalRef(v174);
                        v82 = sub_46EF4360ED20(env, 79826, v85);
                    }
                    v164.m256i_i64[0] = v82;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v162 == 0) {
                        // goto LABEL_179;
                    }
                    v163 = v162.getBytes(v164);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v164.m256i_i64[0] = v163;
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v162 == 0) {
                        // goto LABEL_179;
                    }
                    v163 = v162.doFinal(v164);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (JZ.class == 0) {
                        // goto LABEL_4;
                    }
                    if (JZ.a == 0) {
                        // goto LABEL_4;
                    }
                    v163 = JZ.a(v163);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    if (v163 == 0) {
                        // goto LABEL_179;
                    }
                    v163 = v163.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v35 >= 0xFF) {
                        v94 = v163;
                    } else {
                        v96 = v35 + 1;
                    }
                    v164.m256i_i32[0] = 0;
                    v164.m256i_i64[0] = v163;
                    if (((int)v94) != 0) {
                        break;
                    }
                    if (v52 == 0) {
                        // goto LABEL_179;
                    }
                    v52[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v162 = v68 + 16;
                    v163 = __PAIR64__((int)(v162 >>> 32), v162);
                    if ((v68 + 16) >= v162) {
                        v128 = new JZ();
                        if (v128 != 0) {
                            v164.m256i_i64[0] = v52;
                            v164.m256i_i32[2] = 3;
                            if ((v164.m256i_i32[2] >= v52.length) || (v164.m256i_i32[2] < 0)) {
                                // goto LABEL_182;
                            }
                            v164.m256i_i64[0] = v52[0];
                            v164.m256i_i32[2] = 0;
                            if (v128 == 0) {
                                // goto LABEL_179;
                            }
                            super.<init>(v164);
                            JZ.L = v128;
                            v136 = new JZ();
                            if (v136 != 0) {
                                v164.m256i_i64[0] = v52;
                                v164.m256i_i32[2] = 4;
                                if ((v164.m256i_i32[2] >= v52.length) || (v164.m256i_i32[2] < 0)) {
                                    // goto LABEL_182;
                                }
                                v164.m256i_i64[0] = v52[0];
                                v164.m256i_i32[2] = 1;
                                if (v136 == 0) {
                                    // goto LABEL_179;
                                }
                                super.<init>(v164);
                                JZ.m = v136;
                                v140 = new JZ();
                                if (v140 != 0) {
                                    v164.m256i_i64[0] = v52;
                                    v164.m256i_i32[2] = 1;
                                    if ((v164.m256i_i32[2] >= v52.length) || (v164.m256i_i32[2] < 0)) {
                                        // goto LABEL_182;
                                    }
                                    v164.m256i_i64[0] = v52[0];
                                    v164.m256i_i32[2] = 2;
                                    if (v140 == 0) {
                                        // goto LABEL_179;
                                    }
                                    super.<init>(v164);
                                    JZ.f = v140;
                                    v144 = new JZ();
                                    if (v144 != 0) {
                                        v164.m256i_i64[0] = v52;
                                        v164.m256i_i32[2] = 2;
                                        if ((v164.m256i_i32[2] >= v52.length) || (v164.m256i_i32[2] < 0)) {
                                            // goto LABEL_182;
                                        }
                                        v164.m256i_i64[0] = v52[0];
                                        v164.m256i_i32[2] = 3;
                                        if (v144 == 0) {
                                            // goto LABEL_179;
                                        }
                                        super.<init>(v164);
                                        JZ.W = v144;
                                        v148 = new JZ();
                                        if (v148 != 0) {
                                            v164.m256i_i64[0] = v52;
                                            v164.m256i_i32[2] = 0;
                                            if ((v164.m256i_i32[2] >= v52.length) || (v164.m256i_i32[2] < 0)) {
                                                // goto LABEL_182;
                                            }
                                            v164.m256i_i64[0] = v52[0];
                                            v164.m256i_i32[2] = 4;
                                            if (v148 == 0) {
                                                // goto LABEL_179;
                                            }
                                            super.<init>(v164);
                                            JZ.o = v148;
                                            v162 = 0;
                                            v162 = new Object[(int)v162];
                                            if (v162 != 0) {
                                                v162 = JZ.k(v162);
                                                JZ.x = v162;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        // goto LABEL_4;
                    }
                    v163 = v68 + 16;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v54 == 0) {
                        // goto LABEL_179;
                    }
                    v162 = v54.charAt(v163);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v96 != 255) {
                        ++v100;
                        // label LABEL_120:
                        // goto LABEL_121;
                    }
                    // label LABEL_121:
                    v118 = v162 + 1;
                    v163 = v162 + 1;
                    v119 = (int)(((int)(v163 >>> 32)) >>> 32);
                    v164.m256i_i32[2] = v162;
                    v119 = (v162 + v162) + 1;
                    v164.m256i_i64[0] = v119;
                    if (v54 == 0) {
                        // goto LABEL_179;
                    }
                    v162 = v54.substring(v163);
                    v62 = 0 + 1;
                    continue;
                    // goto LABEL_4;
                }
                if (v52 == 0) {
                    // goto LABEL_179;
                }
                v52[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                v162 = v68 + 16;
                v102 = v68 + 16;
                v163 = __PAIR64__((int)(v162 >>> 32), v162);
                if ((v68 + 16) < v162) {
                    v163 = v102;
                    if (v54 == 0) {
                        // goto LABEL_179;
                    }
                    v162 = v54.charAt(v163);
                    v123 = 0 + 1;
                    v59 = 0 + 1;
                    if (0 == 255) {
                    }
                    continue;
                    break;
                }
                if (((int)(NativeSupport.raw(79825, v175))) != 0) {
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
                    v175 = v112.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v114 = NewGlobalRef(v175);
                    v103 = sub_46EF4360ED20(env, 79825, v114);
                }
                v162 = sub_46EF4360F510(env, v103);
                if (NativeSupport.hasException()) {
                    break;
                }
                // goto LABEL_120;
                break;
            }
            // goto LABEL_179;
            break;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
