package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0f
public class C0f extends Enum {

    public static C0f C; // La/C0f;
    public static C0f B; // La/C0f;
    private static C0f[] r; // [La/C0f;

    // native EA: 0x46ef36b20310  (()[La/C0f;)
    // lift confidence: medium
    public static C0f[] values() {
            long v7;

        if (C0f.r == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = C0f.r.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef36b204d0  ((Ljava/lang/String;)La/C0f;)
    // lift confidence: high
    public static C0f valueOf(String arg0) {
        if ((C0f.class != 0) && ((Enum.valueOf(C0f.class, arg0) instanceof C0f) == 0)) {
        }
            return null;
    }

    public C0f(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36b20620  (([Ljava/lang/Object;)[La/C0f;)
    // lift confidence: high
    private static C0f[] g(Object[] arg0) {
            long v4;

        v4 = new C0f[2];
        if (v4 != 0) {
            v4[0] = C0f.C;
            v4[1] = C0f.B;
        }
            return v4[1] = C0f.B;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36b20820  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef36b20fb0  (()V)
    // lift confidence: low
    private static void _6a679ef1eb65ecb43aa4a73feaffd628() {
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
            long v53;
            long v54;
            int v56;
            int i;
            int v60;
            long v61;
            long v64;
            long v65;
            long v67;
            int v83;
            int v84;
            long v86;
            long v88;
            long v90;
            long v98;
            long v114;
            long v115;
            long v116;
            long v117;
            int v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v129;
            int v145;
            Object[] v146 = new Object[2];
            Object[] v148 = new Object[8];
            Object[] v150 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v114 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v114 == 0) {
            // goto LABEL_134;
        }
        v114 = v114.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qi == 0) {
            // goto LABEL_4;
        }
        v114 = odd.qi(v114);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v114 ^ 0x1E9D0770004C;
        if (((int)(NativeSupport.raw(93703, v125))) != 0) {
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
            v125 = v28.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v30 = NewGlobalRef(v125);
            v11 = sub_46EF4360ED20(env, 93703, v30);
        }
        v114 = Cipher.getInstance(v11);
        v115 = (int)(((int)(v114 >>> 32)) >>> 32);
        v115 = 2;
        if (((int)(NativeSupport.raw(93704, v124))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v124 = v31.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v33 = NewGlobalRef(v124);
            v16 = sub_46EF4360ED20(env, 93704, v33);
        }
        v116.m256i_i64[0] = v16;
        v116.m256i_i64[0] = SecretKeyFactory.getInstance(v116);
        v116.m256i_i32[2] = 8;
        v20 = new byte[8];
        v116.m256i_i64[1] = v20;
        if (v20 != 0) {
            v116.m256i_i64[2] = v20;
            v116.m256i_i32[6] = 0;
            v22 = HIBYTE(v114);
            v117 = (int)(((int)(v22 >>> 32)) >>> 32);
            v117 = (byte)v22;
            if ((v116.m256i_i32[6] >= v20.length) || (v116.m256i_i32[6] < 0)) {
                // label LABEL_137:
                // label LABEL_135:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v20, v116.m256i_u32[6], 1, v117);
            while (1) {
                v116.m256i_i64[2] = v116.m256i_i64[1];
                v116.m256i_i32[6] = 1;
                v117 = (int)((byte)(((long)(v10 << 8)) >> 56));
                if (v116.m256i_i64[1] == 0) {
                    break;
                }
                v38 = v116.m256i_i64[1].length;
                if ((v116.m256i_i32[6] >= v38) || (v116.m256i_i32[6] < 0)) {
                    // goto LABEL_137;
                }
                NativeSupport.setByteArrayRegion(v116.m256i_i64[1], v116.m256i_u32[6], 1, v117);
                if (0 >= 0xFF) {
                    v145 = *v116.m256i_i8;
                    *v116.m256i_i8 = v145;
                } else {
                    v35 = 0 + 1;
                }
                v116.m256i_i32[4] = ++v25;
                v116.m256i_i32[6] = 8;
                if (8 == 64) {
                    v116.m256i_i64[2] = new DESKeySpec();
                    if (v116.m256i_i64[2] != 0) {
                        *(v116.m256i_u64[2]) = *(v116.m256i_u64[1]);
                        v116.m256i_i64[1] = v116.m256i_i64[3];
                        v116.m256i_i64[2] = v116.m256i_i64[3];
                        v116.m256i_i64[3] = v116.m256i_i64[2];
                        if (v116.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v116.m256i_u64[3]);
                        if (v116.m256i_i64[0] == 0) {
                            break;
                        }
                        v116.m256i_i64[0] = v116.m256i_i64[0].generateSecret(v116.m256i_u64[1]);
                        v45 = new IvParameterSpec();
                        v116.m256i_i64[1] = v45;
                        if (v45 != 0) {
                            v116.m256i_i64[2] = v45;
                            v116.m256i_i32[6] = 8;
                            v116.m256i_i64[3] = new byte[8];
                            if (v116.m256i_i64[3] != 0) {
                                if (v116.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v116.m256i_u64[3]);
                                if (v114 == 0) {
                                    break;
                                }
                                v114.init(v115);
                                v114 = 2;
                                v52 = new String[(int)v114];
                                if (v52 != 0) {
                                    v114 = 0;
                                    if (((int)(NativeSupport.raw(93705, v123))) != 0) {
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
                                        v86 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v123 = v86.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v88 = NewGlobalRef(v123);
                                        v54 = sub_46EF4360ED20(env, 93705, v88);
                                    }
                                    v114 = sub_46EF4360F510(env, v54);
                                    // [for] for ( i = 0; ; i = v121 + 1 )                                                           {                                                             v129 = v53;                                       
                                    v60 = (-1) + 1;
                                    v115 = v60;
                                    v61 = (int)(((int)(v115 >>> 32)) >>> 32);
                                    v116.m256i_i32[2] = 16;
                                    v61 = 16 + v60;
                                    v116.m256i_i64[0] = v61;
                                    if (String.class == 0) {
                                        break;
                                    }
                                    if (self.substring == 0) {
                                        break;
                                    }
                                    if (v54 == 0) {
                                        // goto LABEL_134;
                                    }
                                    v114 = v54.substring(v115);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    v115 = -1;
                                    if (((int)(NativeSupport.raw(93708, v122))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v65 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v122 = v65.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v67 = NewGlobalRef(v122);
                                        v64 = sub_46EF4360ED20(env, 93708, v67);
                                    }
                                    v116.m256i_i64[0] = v64;
                                    if (String.class == 0) {
                                        break;
                                    }
                                    if (self.getBytes == 0) {
                                        break;
                                    }
                                    if (v114 == 0) {
                                        // goto LABEL_134;
                                    }
                                    v115 = v114.getBytes(v116);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    v116.m256i_i64[0] = v115;
                                    if (Cipher.class == 0) {
                                        break;
                                    }
                                    if (self.doFinal == 0) {
                                        break;
                                    }
                                    if (v114 == 0) {
                                        // goto LABEL_134;
                                    }
                                    v115 = v114.doFinal(v116);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (C0f.class == 0) {
                                        break;
                                    }
                                    if (C0f.a == 0) {
                                        break;
                                    }
                                    v115 = C0f.a(v115);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (String.class == 0) {
                                        break;
                                    }
                                    if (self.intern == 0) {
                                        break;
                                    }
                                    if (v115 == 0) {
                                        // goto LABEL_134;
                                    }
                                    v115 = v115.intern();
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (v35 < 0xFF) {
                                        v83 = v35 + 1;
        }
                                    v116.m256i_i32[0] = i;
                                    v116.m256i_i64[0] = v115;
                                    if (v52 == 0) {
                                        // goto LABEL_134;
                                    }
                                    v52[i] = v115;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v114 = 16 + v60;
                                    v84 = 16 + v60;
                                    v115 = __PAIR64__((int)(v114 >>> 32), v114);
                                    if ((16 + v60) >= v114) {
                                        v90 = new C0f();
                                        if (v90 != 0) {
                                            v116.m256i_i64[0] = v52;
                                            v116.m256i_i32[2] = 1;
                                            if ((v116.m256i_i32[2] >= v52.length) || (v116.m256i_i32[2] < 0)) {
                                                // goto LABEL_137;
                                            }
                                            v116.m256i_i64[0] = v52[0];
                                            v116.m256i_i32[2] = 0;
                                            if (v90 == 0) {
                                                // goto LABEL_134;
                                            }
                                            super.<init>(v116);
                                            C0f.C = v90;
                                            v98 = new C0f();
                                            if (v98 != 0) {
                                                v116.m256i_i64[0] = v52;
                                                v116.m256i_i32[2] = 0;
                                                if ((v116.m256i_i32[2] >= v52.length) || (v116.m256i_i32[2] < 0)) {
                                                    // goto LABEL_137;
                                                }
                                                v116.m256i_i64[0] = v52[0];
                                                v116.m256i_i32[2] = 1;
                                                if (v98 == 0) {
                                                    // goto LABEL_134;
                                                }
                                                super.<init>(v116);
                                                C0f.B = v98;
                                                v114 = 0;
                                                v114 = new Object[(int)v114];
                                                if (v114 != 0) {
                                                    v114 = C0f.g(v114);
                                                    C0f.r = v114;
                                                }
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                    v115 = v84;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v54 == 0) {
                                        // goto LABEL_134;
                                    }
                                    v114 = v54.charAt(v115);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (0 == 255) {
                                    } else {
                                        v56 = 0 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_134:
            // goto LABEL_135;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
