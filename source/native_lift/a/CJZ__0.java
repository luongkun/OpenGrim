package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJZ
public class CJZ extends Enum {

    public static CJZ w; // La/CJZ;
    public static CJZ n; // La/CJZ;
    public static CJZ R; // La/CJZ;
    public static CJZ r; // La/CJZ;
    public static CJZ J; // La/CJZ;
    private static CJZ[] N; // [La/CJZ;

    // native EA: 0x46ef3779d4e0  (()[La/CJZ;)
    // lift confidence: medium
    public static CJZ[] values() {
            long v7;

        if (CJZ.N == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = CJZ.N.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef3779d6a0  ((Ljava/lang/String;)La/CJZ;)
    // lift confidence: high
    public static CJZ valueOf(String arg0) {
        if ((CJZ.class != 0) && ((Enum.valueOf(CJZ.class, arg0) instanceof CJZ) == 0)) {
        }
            return null;
    }

    public CJZ(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3779d7f0  (([Ljava/lang/Object;)[La/CJZ;)
    // lift confidence: high
    private static CJZ[] L(Object[] arg0) {
            long v4;

        v4 = new CJZ[5];
        if (v4 != 0) {
            v4[0] = CJZ.w;
            v4[1] = CJZ.n;
            v4[2] = CJZ.R;
            v4[3] = CJZ.r;
            v4[4] = CJZ.J;
        }
            return v4[4] = CJZ.J;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3779dba0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3779e330  (()V)
    // lift confidence: low
    private static void _98b517543dbd09802a154451e719bc04() {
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
            int v101;
            long v102;
            long v110;
            long v112;
            int v117;
            long v118;
            int v122;
            long v123;
            long v125;
            long v127;
            long v135;
            long v139;
            long v143;
            long v147;
            long v161;
            long v162;
            long v163;
            long v164;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            int v200;
            Object[] v201 = new Object[2];
            Object[] v203 = new Object[8];
            Object[] v205 = new Object[6];
            Object[] v206 = new Object[14];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v161 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v161 == 0) {
            // goto LABEL_179;
        }
        v161 = v161.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ki == 0) {
            // goto LABEL_4;
        }
        v161 = odd.ki(v161);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v161 ^ 0x772F736334EE;
        if (((int)(NativeSupport.raw(88854, v177))) != 0) {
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
            v177 = v28.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v30 = NewGlobalRef(v177);
            v11 = sub_46EF4360ED20(env, 88854, v30);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v161 = Cipher.getInstance(v11);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v162 = (int)(((int)(v161 >>> 32)) >>> 32);
        v162 = 2;
        if (((int)(NativeSupport.raw(88855, v176))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v176 = v31.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v33 = NewGlobalRef(v176);
            v16 = sub_46EF4360ED20(env, 88855, v33);
        }
        v163.m256i_i64[0] = v16;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v163.m256i_i64[0] = SecretKeyFactory.getInstance(v163);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v163.m256i_i32[2] = 8;
        v20 = new byte[8];
        v163.m256i_i64[1] = v20;
        if (v20 == 0) {
            // goto LABEL_4;
        }
        v163.m256i_i64[2] = v20;
        v163.m256i_i32[6] = 0;
        v22 = HIBYTE(v161);
        v164 = (int)(((int)(v22 >>> 32)) >>> 32);
        v164 = (byte)v22;
        if ((v163.m256i_i32[6] >= v20.length) || (v163.m256i_i32[6] < 0)) {
            // label LABEL_182:
            // label LABEL_180:
            // goto LABEL_4;
        }
        NativeSupport.setByteArrayRegion(v20, v163.m256i_u32[6], 1, v164);
        do {
            v163.m256i_i64[2] = v163.m256i_i64[1];
            v163.m256i_i32[6] = 1;
            v164 = (int)((byte)(((long)(v10 << 8)) >> 56));
            if (v163.m256i_i64[1] == 0) {
                // goto LABEL_179;
            }
            v38 = v163.m256i_i64[1].length;
            if ((v163.m256i_i32[6] >= v38) || (v163.m256i_i32[6] < 0)) {
                // goto LABEL_182;
            }
            NativeSupport.setByteArrayRegion(v163.m256i_i64[1], v163.m256i_u32[6], 1, v164);
            if (0 >= 0xFF) {
                v200 = *v163.m256i_i8;
                *v163.m256i_i8 = v200;
            } else {
                v35 = 0 + 1;
            }
            v163.m256i_i32[4] = ++v25;
            v163.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v163.m256i_i64[2] = new DESKeySpec();
        if (v163.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v163.m256i_u64[2]) = *(v163.m256i_u64[1]);
        v163.m256i_i64[1] = v163.m256i_i64[3];
        v163.m256i_i64[2] = v163.m256i_i64[3];
        v163.m256i_i64[3] = v163.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v163.m256i_i64[2] == 0) {
            // goto LABEL_179;
        }
        super.<init>(v163.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v163.m256i_i64[0] == 0) {
            // goto LABEL_179;
        }
        v163.m256i_i64[0] = v163.m256i_i64[0].generateSecret(v163.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v45 = new IvParameterSpec();
        v163.m256i_i64[1] = v45;
        if (v45 == 0) {
            // goto LABEL_4;
        }
        v163.m256i_i64[2] = v45;
        v163.m256i_i32[6] = 8;
        v163.m256i_i64[3] = new byte[8];
        if (v163.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v163.m256i_i64[2] == 0) {
            // goto LABEL_179;
        }
        super.<init>(v163.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v161 == 0) {
            // label LABEL_179:
            // goto LABEL_180;
        }
        v161.init(v162);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v161 = 5;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v52 = new String[(int)v161];
        if (v52 == 0) {
            // goto LABEL_4;
        }
        v161 = 0;
        if (((int)(NativeSupport.raw(88856, v175))) != 0) {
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
            v123 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v175 = v123.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v125 = NewGlobalRef(v175);
            v54 = sub_46EF4360ED20(env, 88856, v125);
        }
        v161 = sub_46EF4360F510(env, v54);
        while (2) {
            v68 = (-1) + 1;
            v162 = (-1) + 1;
            v69 = (int)(((int)(v162 >>> 32)) >>> 32);
            v163.m256i_i32[2] = 16;
            v69 = (16 + (-1)) + 1;
            v163.m256i_i64[0] = v69;
            if (v54 != 0) {
                v161 = v54.substring(v162);
                while (1) {
                    v162 = -1;
                    if (((int)(NativeSupport.raw(88858, v173))) != 0) {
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
                        v173 = v83.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v85 = NewGlobalRef(v173);
                        v82 = sub_46EF4360ED20(env, 88858, v85);
                    }
                    v163.m256i_i64[0] = v82;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v161 == 0) {
                        // goto LABEL_179;
                    }
                    v162 = v161.getBytes(v163);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v163.m256i_i64[0] = v162;
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v161 == 0) {
                        // goto LABEL_179;
                    }
                    v162 = v161.doFinal(v163);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (CJZ.class == 0) {
                        // goto LABEL_4;
                    }
                    if (CJZ.a == 0) {
                        // goto LABEL_4;
                    }
                    v162 = CJZ.a(v162);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    if (v162 == 0) {
                        // goto LABEL_179;
                    }
                    v162 = v162.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v35 >= 0xFF) {
                        v94 = v162;
                    } else {
                        v96 = v35 + 1;
                    }
                    v163.m256i_i32[0] = 0;
                    v163.m256i_i64[0] = v162;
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
                    v161 = v68 + 16;
                    v162 = __PAIR64__((int)(v161 >>> 32), v161);
                    if ((v68 + 16) >= v161) {
                        v127 = new CJZ();
                        if (v127 != 0) {
                            v163.m256i_i64[0] = v52;
                            v163.m256i_i32[2] = 4;
                            if ((v163.m256i_i32[2] >= v52.length) || (v163.m256i_i32[2] < 0)) {
                                // goto LABEL_182;
                            }
                            v163.m256i_i64[0] = v52[0];
                            v163.m256i_i32[2] = 0;
                            if (v127 == 0) {
                                // goto LABEL_179;
                            }
                            super.<init>(v163);
                            CJZ.w = v127;
                            v135 = new CJZ();
                            if (v135 != 0) {
                                v163.m256i_i64[0] = v52;
                                v163.m256i_i32[2] = 0;
                                if ((v163.m256i_i32[2] >= v52.length) || (v163.m256i_i32[2] < 0)) {
                                    // goto LABEL_182;
                                }
                                v163.m256i_i64[0] = v52[0];
                                v163.m256i_i32[2] = 1;
                                if (v135 == 0) {
                                    // goto LABEL_179;
                                }
                                super.<init>(v163);
                                CJZ.n = v135;
                                v139 = new CJZ();
                                if (v139 != 0) {
                                    v163.m256i_i64[0] = v52;
                                    v163.m256i_i32[2] = 3;
                                    if ((v163.m256i_i32[2] >= v52.length) || (v163.m256i_i32[2] < 0)) {
                                        // goto LABEL_182;
                                    }
                                    v163.m256i_i64[0] = v52[0];
                                    v163.m256i_i32[2] = 2;
                                    if (v139 == 0) {
                                        // goto LABEL_179;
                                    }
                                    super.<init>(v163);
                                    CJZ.R = v139;
                                    v143 = new CJZ();
                                    if (v143 != 0) {
                                        v163.m256i_i64[0] = v52;
                                        v163.m256i_i32[2] = 2;
                                        if ((v163.m256i_i32[2] >= v52.length) || (v163.m256i_i32[2] < 0)) {
                                            // goto LABEL_182;
                                        }
                                        v163.m256i_i64[0] = v52[0];
                                        v163.m256i_i32[2] = 3;
                                        if (v143 == 0) {
                                            // goto LABEL_179;
                                        }
                                        super.<init>(v163);
                                        CJZ.r = v143;
                                        v147 = new CJZ();
                                        if (v147 != 0) {
                                            v163.m256i_i64[0] = v52;
                                            v163.m256i_i32[2] = 1;
                                            if ((v163.m256i_i32[2] >= v52.length) || (v163.m256i_i32[2] < 0)) {
                                                // goto LABEL_182;
                                            }
                                            v163.m256i_i64[0] = v52[0];
                                            v163.m256i_i32[2] = 4;
                                            if (v147 == 0) {
                                                // goto LABEL_179;
                                            }
                                            super.<init>(v163);
                                            CJZ.J = v147;
                                            v161 = 0;
                                            v161 = new Object[(int)v161];
                                            if (v161 != 0) {
                                                v161 = CJZ.L(v161);
                                                CJZ.N = v161;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        // goto LABEL_4;
                    }
                    v162 = v68 + 16;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v54 == 0) {
                        // goto LABEL_179;
                    }
                    v161 = v54.charAt(v162);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v96 != 255) {
                        ++v100;
                        // label LABEL_120:
                        // goto LABEL_121;
                    }
                    // label LABEL_121:
                    v117 = v161 + 1;
                    v162 = v161 + 1;
                    v118 = (int)(((int)(v162 >>> 32)) >>> 32);
                    v163.m256i_i32[2] = v161;
                    v118 = (v161 + v161) + 1;
                    v163.m256i_i64[0] = v118;
                    if (v54 == 0) {
                        // goto LABEL_179;
                    }
                    v161 = v54.substring(v162);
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
                v161 = v68 + 16;
                v101 = v68 + 16;
                v162 = __PAIR64__((int)(v161 >>> 32), v161);
                if ((v68 + 16) < v161) {
                    v162 = v101;
                    if (v54 == 0) {
                        // goto LABEL_179;
                    }
                    v161 = v54.charAt(v162);
                    v122 = 0 + 1;
                    v59 = v96 + 1;
                    if (v96 == 255) {
                    }
                    continue;
                    break;
                }
                if (((int)(NativeSupport.raw(88857, v174))) != 0) {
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
                    v110 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v174 = v110.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v112 = NewGlobalRef(v174);
                    v102 = sub_46EF4360ED20(env, 88857, v112);
                }
                v161 = sub_46EF4360F510(env, v102);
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
