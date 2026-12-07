package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJd
public class CJd {

    private static long a; // J
    private static String b; // Ljava/lang/String;

    public CJd() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef375da250  (()La/le;)
    // lift confidence: medium
    public le R() {
            long v14;
            long v18;
            long v24;
            long v36;
            long v38;
            long v39;
            long v41;
            long v43;
            long v45;
            long v53;
            long v58;
            long v61;
            long v62;
            long v67;
            long v69;
            long v71;
            long v74;
            long v76;
            long v79;

        v76 = QX.E(&CJd.b);
        if (((int)(NativeSupport.raw(88849, v74))) == 0) {
            v18 = Object.lookup();
            v24 = new Class[1];
            v24[0] = sv.class;
            v79 = MethodType.methodType();
            v36 = new Class[1];
            v36[0] = sv.class;
            v69 = (int)(((int)(v36 >>> 32)) >>> 32);
            v38 = MethodType.methodType();
            v69 = 6;
            v39 = MethodHandleNatives.linkMethodHandleConstant();
            v41 = new Class[1];
            v41[0] = sv.class;
            v43 = MethodType.methodType();
            return null;
            v45 = new Class[6];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v45[3] = MethodType.class;
            v45[4] = MethodHandle.class;
            v45[5] = MethodType.class;
            v53 = MethodType.methodType();
            return null;
            v18.findStatic();
            return null;
            v71 = new Class[0];
            v58 = MethodType.methodType();
            v61 = new Object[6];
            v61[0] = v18;
            v62 = &aBxes[2];
            v61[1] = v62;
            v61[2] = v58;
            v61[3] = v79;
            v61[4] = v39;
            v61[5] = v43;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 88849, v67);
        }
        new Object[0];
        v14 = InternalUtil.invokeSpread();
        if (v76 == 0) {
            // label LABEL_65:
            return null;
        }
        v76 = v76.Y(v14);
        if (v76 != 0) {
            v76 = v76.t();
            return null;
        }
        // goto LABEL_65;
    }

    // native EA: 0x46ef375db0c0  ((La/sv;)V)
    // lift confidence: high
    private static void lambda$command$0(sv arg0) {
        yF.O();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef375db180  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef375db990  (()V)
    // lift confidence: low
    private static void _1f38e89ac9fe3ec491d2523eb00c743c() {
            long v14;
            long v15;
            long v20;
            long v24;
            long v26;
            int v29;
            long v32;
            long v34;
            long v35;
            long v37;
            int v39;
            int v42;
            long v52;
            long v57;
            long v58;
            long v73;
            long v75;
            long v76;
            long v78;
            long v83;
            long v84;
            long v85;
            long v86;
            long v89;
            long v90;
            long v91;
            long v92;
            int v101;
            Object[] v104 = new Object[2];
            Object[] v106 = new Object[4];
            Object[] v107 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v83 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v83 == 0) {
            // goto LABEL_92;
        }
        v83 = v83.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ix == 0) {
            // goto LABEL_4;
        }
        v83 = odd.ix(v83);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJd.class == 0) {
            // goto LABEL_4;
        }
        if (CJd.a == 0) {
            // goto LABEL_4;
        }
        CJd.a = v83;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CJd.a ^ 0x1FF26D5398D7;
        if (((int)(NativeSupport.raw(88850, v92))) != 0) {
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
            v92 = v32.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v34 = NewGlobalRef(v92);
            v15 = sub_46EF4360ED20(env, 88850, v34);
        }
        v83 = Cipher.getInstance(v15);
        v84 = (int)(((int)(v83 >>> 32)) >>> 32);
        v84 = 2;
        if (((int)(NativeSupport.raw(88851, v91))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v91 = v35.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v37 = NewGlobalRef(v91);
            v20 = sub_46EF4360ED20(env, 88851, v37);
        }
        v85.m256i_i64[0] = v20;
        v85.m256i_i64[0] = SecretKeyFactory.getInstance(v85);
        v85.m256i_i32[2] = 8;
        v24 = new byte[8];
        v85.m256i_i64[1] = v24;
        if (v24 != 0) {
            v85.m256i_i64[2] = v24;
            v85.m256i_i32[6] = 0;
            v26 = HIBYTE(CJd.a);
            v86 = (int)(((int)(v26 >>> 32)) >>> 32);
            v86 = (byte)v26;
            if ((v85.m256i_i32[6] >= v24.length) || (v85.m256i_i32[6] < 0)) {
                // label LABEL_47:
                // goto LABEL_93;
            }
            NativeSupport.setByteArrayRegion(v24, v85.m256i_u32[6], 1, v86);
            while (1) {
                v85.m256i_i64[2] = v85.m256i_i64[1];
                v85.m256i_i32[6] = 1;
                v86 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v85.m256i_i64[1] == 0) {
                    break;
                }
                v42 = v85.m256i_i64[1].length;
                if ((v85.m256i_i32[6] >= v42) || (v85.m256i_i32[6] < 0)) {
                    // goto LABEL_47;
                }
                NativeSupport.setByteArrayRegion(v85.m256i_i64[1], v85.m256i_u32[6], 1, v86);
                if (0 >= 0xFF) {
                    v101 = *v85.m256i_i8;
                    *v85.m256i_i8 = v101;
                } else {
                    v39 = 0 + 1;
                }
                v85.m256i_i32[4] = ++v29;
                v85.m256i_i32[6] = 8;
                if (8 == 64) {
                    v85.m256i_i64[2] = new DESKeySpec();
                    if (v85.m256i_i64[2] != 0) {
                        *(v85.m256i_u64[2]) = *(v85.m256i_u64[1]);
                        v85.m256i_i64[1] = v85.m256i_i64[3];
                        v85.m256i_i64[2] = v85.m256i_i64[3];
                        v85.m256i_i64[3] = v85.m256i_i64[2];
                        if (v85.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v85.m256i_u64[3]);
                        if (v85.m256i_i64[0] == 0) {
                            break;
                        }
                        v85.m256i_i64[0] = v85.m256i_i64[0].generateSecret(v85.m256i_u64[1]);
                        v52 = new IvParameterSpec();
                        v85.m256i_i64[1] = v52;
                        if (v52 != 0) {
                            v85.m256i_i64[2] = v52;
                            v85.m256i_i32[6] = 8;
                            v85.m256i_i64[3] = new byte[8];
                            if (v85.m256i_i64[3] != 0) {
                                if (v85.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v85.m256i_u64[3]);
                                if (v83 == 0) {
                                    break;
                                }
                                v83.init(v84);
                                if (((int)(NativeSupport.raw(88852, v90))) != 0) {
                                } else {
                                    __rdtsc();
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
                                    v90 = v73.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v75 = NewGlobalRef(v90);
                                    v57 = sub_46EF4360ED20(env, 88852, v75);
                                }
                                v84 = -1;
                                if (((int)(NativeSupport.raw(88853, v89))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v76 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v89 = v76.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v78 = NewGlobalRef(v89);
                                    v58 = sub_46EF4360ED20(env, 88853, v78);
                                }
                                v85.m256i_i64[0] = v58;
                                if (v57 == 0) {
                                    break;
                                }
                                v84 = v57.getBytes(v85);
                                v85.m256i_i64[0] = v84;
                                if (v83 == 0) {
                                    break;
                                }
                                v84 = v83.doFinal(v85);
                                v84 = CJd.a(v84);
                                if (v84 == 0) {
                                    break;
                                }
                                v84 = v84.intern();
                                if ((v39 - 255) <= 0xFFFFFEFF) {
                                }
                                CJd.b = v84;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_92:
            // label LABEL_93:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
