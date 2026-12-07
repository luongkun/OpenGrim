package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/o5
public class o5 {

    static String U; // Ljava/lang/String;

    public o5() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d7a7f50  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3d7a8760  (()V)
    // lift confidence: low
    private static void _75baef7caaec8a67633fe6003aed0915() {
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
            long v48;
            long v53;
            long v54;
            long v70;
            long v72;
            long v73;
            long v75;
            long v80;
            long v81;
            long v82;
            long v83;
            long v86;
            long v87;
            long v88;
            long v89;
            int v98;
            Object[] v101 = new Object[2];
            Object[] v103 = new Object[6];
            Object[] v104 = new Object[27];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v80 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v80 == 0) {
            // goto LABEL_89;
        }
        v80 = v80.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.KM == 0) {
            // goto LABEL_4;
        }
        v80 = odd.KM(v80);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v80 ^ 0x6330CF82C31;
        if (((int)(NativeSupport.raw(26260, v89))) != 0) {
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
            v89 = v28.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v30 = NewGlobalRef(v89);
            v11 = sub_46EF4360ED20(env, 26260, v30);
        }
        v80 = Cipher.getInstance(v11);
        v81 = (int)(((int)(v80 >>> 32)) >>> 32);
        v81 = 2;
        if (((int)(NativeSupport.raw(26261, v88))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v88 = v31.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v33 = NewGlobalRef(v88);
            v16 = sub_46EF4360ED20(env, 26261, v33);
        }
        v82.m256i_i64[0] = v16;
        v82.m256i_i64[0] = SecretKeyFactory.getInstance(v82);
        v82.m256i_i32[2] = 8;
        v20 = new byte[8];
        v82.m256i_i64[1] = v20;
        if (v20 != 0) {
            v82.m256i_i64[2] = v20;
            v82.m256i_i32[6] = 0;
            v22 = HIBYTE(v80);
            v83 = (int)(((int)(v22 >>> 32)) >>> 32);
            v83 = (byte)v22;
            if ((v82.m256i_i32[6] >= v20.length) || (v82.m256i_i32[6] < 0)) {
                // label LABEL_43:
                // goto LABEL_90;
            }
            NativeSupport.setByteArrayRegion(v20, v82.m256i_u32[6], 1, v83);
            while (1) {
                v82.m256i_i64[2] = v82.m256i_i64[1];
                v82.m256i_i32[6] = 1;
                v83 = (int)((byte)(((long)(v10 << 8)) >> 56));
                if (v82.m256i_i64[1] == 0) {
                    break;
                }
                v38 = v82.m256i_i64[1].length;
                if ((v82.m256i_i32[6] >= v38) || (v82.m256i_i32[6] < 0)) {
                    // goto LABEL_43;
                }
                NativeSupport.setByteArrayRegion(v82.m256i_i64[1], v82.m256i_u32[6], 1, v83);
                if (0 >= 0xFF) {
                    v98 = *v82.m256i_i8;
                    *v82.m256i_i8 = v98;
                } else {
                    v35 = 0 + 1;
                }
                v82.m256i_i32[4] = ++v25;
                v82.m256i_i32[6] = 8;
                if (8 == 64) {
                    v82.m256i_i64[2] = new DESKeySpec();
                    if (v82.m256i_i64[2] != 0) {
                        *(v82.m256i_u64[2]) = *(v82.m256i_u64[1]);
                        v82.m256i_i64[1] = v82.m256i_i64[3];
                        v82.m256i_i64[2] = v82.m256i_i64[3];
                        v82.m256i_i64[3] = v82.m256i_i64[2];
                        if (v82.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v82.m256i_u64[3]);
                        if (v82.m256i_i64[0] == 0) {
                            break;
                        }
                        v82.m256i_i64[0] = v82.m256i_i64[0].generateSecret(v82.m256i_u64[1]);
                        v48 = new IvParameterSpec();
                        v82.m256i_i64[1] = v48;
                        if (v48 != 0) {
                            v82.m256i_i64[2] = v48;
                            v82.m256i_i32[6] = 8;
                            v82.m256i_i64[3] = new byte[8];
                            if (v82.m256i_i64[3] != 0) {
                                if (v82.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v82.m256i_u64[3]);
                                if (v80 == 0) {
                                    break;
                                }
                                v80.init(v81);
                                if (((int)(NativeSupport.raw(26263, v87))) != 0) {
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
                                    v70 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v87 = v70.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v72 = NewGlobalRef(v87);
                                    v53 = sub_46EF4360ED20(env, 26263, v72);
                                }
                                v81 = -1;
                                if (((int)(NativeSupport.raw(26265, v86))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v86 = v73.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v75 = NewGlobalRef(v86);
                                    v54 = sub_46EF4360ED20(env, 26265, v75);
                                }
                                v82.m256i_i64[0] = v54;
                                if (v53 == 0) {
                                    break;
                                }
                                v81 = v53.getBytes(v82);
                                v82.m256i_i64[0] = v81;
                                if (v80 == 0) {
                                    break;
                                }
                                v81 = v80.doFinal(v82);
                                v81 = o5.a(v81);
                                if (v81 == 0) {
                                    break;
                                }
                                v81 = v81.intern();
                                if ((v35 - 255) <= 0xFFFFFEFF) {
                                }
                                o5.U = v81;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_89:
            // label LABEL_90:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
