package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Se
public class Se extends Enum {

    public static Se U; // La/Se;
    public static Se A; // La/Se;
    private static Se[] G; // [La/Se;

    // native EA: 0x46ef40066680  (()[La/Se;)
    // lift confidence: medium
    public static Se[] values() {
            long v7;

        if (Se.G == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = Se.G.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef40066840  ((Ljava/lang/String;)La/Se;)
    // lift confidence: high
    public static Se valueOf(String arg0) {
        if ((Se.class != 0) && ((Enum.valueOf(Se.class, arg0) instanceof Se) == 0)) {
        }
            return null;
    }

    public Se(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40066990  (()Z)
    // lift confidence: medium
    public boolean C() {
            long v5;
            long v7;
            long v8;
            long v10;
            long v13;
            long v17;

        v7 = env;
        v8 = NativeSupport.raw(a1, v5, A);
        v7 = env;
        NativeSupport.raw(a1, self, v8);
        return false;
        v10 = NativeSupport.raw(a1);
        v13 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_15;
        }
        if ((NativeSupport.raw(a1, v10, Pl.class)) == 0) {
            // label LABEL_15:
            v17 = env;
            // goto LABEL_16;
        }
        if ((Se.a(v10)) != 0) {
            v17 = env;
            // label LABEL_16:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef40066bd0  (([Ljava/lang/Object;)[La/Se;)
    // lift confidence: high
    private static Se[] y(Object[] arg0) {
            long v4;

        v4 = new Se[2];
        if (v4 != 0) {
            v4[0] = Se.U;
            v4[1] = Se.A;
        }
            return v4[1] = Se.A;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40066dd0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40066de0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef40067570  (()V)
    // lift confidence: low
    private static void _8cdb970be0bbdd0559c820a860bee5ef() {
            long v10;
            long v11;
            long v16;
            long v20;
            long v22;
            int v26;
            long v29;
            long v31;
            long v32;
            long v34;
            int v36;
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
            Object[] v148 = new Object[6];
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
        if (odd.Ie == 0) {
            // goto LABEL_4;
        }
        v114 = odd.Ie(v114);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v114 ^ 0x7A9BE3B642C8;
        if (((int)(NativeSupport.raw(63451, v125))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v29 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v125 = v29.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v31 = NewGlobalRef(v125);
            v11 = sub_46EF4360ED20(env, 63451, v31);
        }
        v114 = Cipher.getInstance(v11);
        v115 = (int)(((int)(v114 >>> 32)) >>> 32);
        v115 = 2;
        if (((int)(NativeSupport.raw(63453, v124))) != 0) {
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v124 = v32.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v34 = NewGlobalRef(v124);
            v16 = sub_46EF4360ED20(env, 63453, v34);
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
                    v36 = 0 + 1;
                }
                v116.m256i_i32[4] = ++v26;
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
                                    if (((int)(NativeSupport.raw(63455, v123))) != 0) {
                                    } else {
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
                                        v54 = sub_46EF4360ED20(env, 63455, v88);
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
                                    if (((int)(NativeSupport.raw(63456, v122))) != 0) {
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
                                        v64 = sub_46EF4360ED20(env, 63456, v67);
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
                                    if (Se.class == 0) {
                                        break;
                                    }
                                    if (Se.a == 0) {
                                        break;
                                    }
                                    v115 = Se.a(v115);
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
                                    if (v36 < 0xFF) {
                                        v83 = v36 + 1;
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
                                        v90 = new Se();
                                        if (v90 != 0) {
                                            v116.m256i_i64[0] = v52;
                                            v116.m256i_i32[2] = 0;
                                            if ((v116.m256i_i32[2] >= v52.length) || (v116.m256i_i32[2] < 0)) {
                                                // goto LABEL_137;
                                            }
                                            v116.m256i_i64[0] = v52[0];
                                            v116.m256i_i32[2] = 0;
                                            if (v90 == 0) {
                                                // goto LABEL_134;
                                            }
                                            super.<init>(v116);
                                            Se.U = v90;
                                            v98 = new Se();
                                            if (v98 != 0) {
                                                v116.m256i_i64[0] = v52;
                                                v116.m256i_i32[2] = 1;
                                                if ((v116.m256i_i32[2] >= v52.length) || (v116.m256i_i32[2] < 0)) {
                                                    // goto LABEL_137;
                                                }
                                                v116.m256i_i64[0] = v52[0];
                                                v116.m256i_i32[2] = 1;
                                                if (v98 == 0) {
                                                    // goto LABEL_134;
                                                }
                                                super.<init>(v116);
                                                Se.A = v98;
                                                v114 = 0;
                                                v114 = new Object[(int)v114];
                                                if (v114 != 0) {
                                                    v114 = Se.y(v114);
                                                    Se.G = v114;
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
