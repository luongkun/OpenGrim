package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Cu0
public class Cu0 extends Enum {

    public static Cu0 M; // La/Cu0;
    public static Cu0 E; // La/Cu0;
    public static Cu0 s; // La/Cu0;
    private static Cu0[] a; // [La/Cu0;

    // native EA: 0x46ef37ced2e0  (()[La/Cu0;)
    // lift confidence: medium
    public static Cu0[] values() {
            long v7;

        if (Cu0.a == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = Cu0.a.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef37ced4a0  ((Ljava/lang/String;)La/Cu0;)
    // lift confidence: high
    public static Cu0 valueOf(String arg0) {
        if ((Cu0.class != 0) && ((Enum.valueOf(Cu0.class, arg0) instanceof Cu0) == 0)) {
        }
            return null;
    }

    public Cu0(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37cede00  (()[La/Cu0;)
    // lift confidence: high
    private static Cu0[] Q() {
            long v4;

        v4 = new Cu0[3];
        if (v4 != 0) {
            v4[0] = Cu0.M;
            v4[1] = Cu0.E;
            v4[2] = Cu0.s;
        }
            return v4[2] = Cu0.s;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37ced5f0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37cee010  (()V)
    // lift confidence: low
    private static void _e0c2e0f91302a3ae167fa7c54e3c1441() {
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
            long v54;
            int v58;
            int v59;
            long v60;
            long v63;
            long v64;
            long v66;
            int v80;
            int v81;
            long v85;
            long v87;
            long v89;
            int v90;
            long v97;
            int v98;
            long v101;
            int v102;
            long v116;
            long v117;
            long v118;
            long v119;
            long v122;
            long v125;
            long v126;
            long v127;
            long v128;
            int v147;
            Object[] v148 = new Object[2];
            Object[] v150 = new Object[6];
            Object[] v152 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v116 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v116 == 0) {
            // goto LABEL_139;
        }
        v116 = v116.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qg == 0) {
            // goto LABEL_4;
        }
        v116 = odd.qg(v116);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v116 ^ 0x329FE484C1CD;
        if (((int)(NativeSupport.raw(86265, v128))) != 0) {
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
            v128 = v29.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v31 = NewGlobalRef(v128);
            v11 = sub_46EF4360ED20(env, 86265, v31);
        }
        v116 = Cipher.getInstance(v11);
        v117 = (int)(((int)(v116 >>> 32)) >>> 32);
        v117 = 2;
        if (((int)(NativeSupport.raw(86267, v127))) != 0) {
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v127 = v32.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v34 = NewGlobalRef(v127);
            v16 = sub_46EF4360ED20(env, 86267, v34);
        }
        v118.m256i_i64[0] = v16;
        v118.m256i_i64[0] = SecretKeyFactory.getInstance(v118);
        v118.m256i_i32[2] = 8;
        v20 = new byte[8];
        v118.m256i_i64[1] = v20;
        if (v20 != 0) {
            v118.m256i_i64[2] = v20;
            v118.m256i_i32[6] = 0;
            v22 = HIBYTE(v116);
            v119 = (int)(((int)(v22 >>> 32)) >>> 32);
            v119 = (byte)v22;
            if ((v118.m256i_i32[6] >= v20.length) || (v118.m256i_i32[6] < 0)) {
                // label LABEL_142:
                // label LABEL_140:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v20, v118.m256i_u32[6], 1, v119);
            while (1) {
                v118.m256i_i64[2] = v118.m256i_i64[1];
                v118.m256i_i32[6] = 1;
                v119 = (int)((byte)(((long)(v10 << 8)) >> 56));
                if (v118.m256i_i64[1] == 0) {
                    break;
                }
                v38 = v118.m256i_i64[1].length;
                if ((v118.m256i_i32[6] >= v38) || (v118.m256i_i32[6] < 0)) {
                    // goto LABEL_142;
                }
                NativeSupport.setByteArrayRegion(v118.m256i_i64[1], v118.m256i_u32[6], 1, v119);
                if (0 >= 0xFF) {
                    v147 = *v118.m256i_i8;
                    *v118.m256i_i8 = v147;
                } else {
                    v36 = 0 + 1;
                }
                v118.m256i_i32[4] = ++v26;
                v118.m256i_i32[6] = 8;
                if (8 == 64) {
                    v118.m256i_i64[2] = new DESKeySpec();
                    if (v118.m256i_i64[2] != 0) {
                        *(v118.m256i_u64[2]) = *(v118.m256i_u64[1]);
                        v118.m256i_i64[1] = v118.m256i_i64[3];
                        v118.m256i_i64[2] = v118.m256i_i64[3];
                        v118.m256i_i64[3] = v118.m256i_i64[2];
                        if (v118.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v118.m256i_u64[3]);
                        if (v118.m256i_i64[0] == 0) {
                            break;
                        }
                        v118.m256i_i64[0] = v118.m256i_i64[0].generateSecret(v118.m256i_u64[1]);
                        v45 = new IvParameterSpec();
                        v118.m256i_i64[1] = v45;
                        if (v45 != 0) {
                            v118.m256i_i64[2] = v45;
                            v118.m256i_i32[6] = 8;
                            v118.m256i_i64[3] = new byte[8];
                            if (v118.m256i_i64[3] != 0) {
                                if (v118.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v118.m256i_u64[3]);
                                if (v116 == 0) {
                                    break;
                                }
                                v116.init(v117);
                                v116 = 3;
                                v52 = new String[(int)v116];
                                if (v52 != 0) {
                                    v116 = 0;
                                    if (((int)(NativeSupport.raw(86268, v126))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v85 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v126 = v85.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v87 = NewGlobalRef(v126);
                                        v54 = sub_46EF4360ED20(env, 86268, v87);
                                    }
                                    v116 = sub_46EF4360F510(env, v54);
                                    while (1) {
                                        v122 = v36;
                                        v59 = (-1) + 1;
                                        v117 = v59;
                                        v60 = (int)(((int)(v117 >>> 32)) >>> 32);
                                        v118.m256i_i32[2] = 8;
                                        v60 = 8 + v59;
                                        v118.m256i_i64[0] = v60;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v54 == 0) {
                                            // goto LABEL_139;
                                        }
                                        v116 = v54.substring(v117);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v117 = -1;
                                        if (((int)(NativeSupport.raw(86269, v125))) != 0) {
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
                                            v125 = v64.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v66 = NewGlobalRef(v125);
                                            v63 = sub_46EF4360ED20(env, 86269, v66);
                                        }
                                        v118.m256i_i64[0] = v63;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v116 == 0) {
                                            // goto LABEL_139;
                                        }
                                        v117 = v116.getBytes(v118);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v118.m256i_i64[0] = v117;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v116 == 0) {
                                            // goto LABEL_139;
                                        }
                                        v117 = v116.doFinal(v118);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (Cu0.class == 0) {
                                            break;
                                        }
                                        if (Cu0.a == 0) {
                                            break;
                                        }
                                        v117 = Cu0.a(v117);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v117 == 0) {
                                            // goto LABEL_139;
                                        }
                                        v117 = v117.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v122) < 0xFF) {
                                            v80 = v122 + 1;
        }
                                        v118.m256i_i32[0] = 0;
                                        v118.m256i_i64[0] = v117;
                                        if (v52 == 0) {
                                            // goto LABEL_139;
                                        }
                                        v52[0] = v117;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v116 = 8 + v59;
                                        v81 = 8 + v59;
                                        v117 = __PAIR64__((int)(v116 >>> 32), v116);
                                        if ((8 + v59) >= v116) {
                                            v89 = new Cu0();
                                            if (v89 != 0) {
                                                v118.m256i_i64[0] = v52;
                                                v118.m256i_i32[2] = 2;
                                                v90 = jni_558(env);
                                                if ((v118.m256i_i32[2] >= v90) || (v118.m256i_i32[2] < 0)) {
                                                    // goto LABEL_142;
                                                }
                                                v118.m256i_i64[0] = v52[0];
                                                v118.m256i_i32[2] = 0;
                                                if (v89 == 0) {
                                                    // goto LABEL_139;
                                                }
                                                super.<init>(v118);
                                                Cu0.M = v89;
                                                v97 = new Cu0();
                                                if (v97 != 0) {
                                                    v118.m256i_i64[0] = v52;
                                                    v118.m256i_i32[2] = 1;
                                                    v98 = jni_558(env);
                                                    if ((v118.m256i_i32[2] >= v98) || (v118.m256i_i32[2] < 0)) {
                                                        // goto LABEL_142;
                                                    }
                                                    v118.m256i_i64[0] = v52[0];
                                                    v118.m256i_i32[2] = 1;
                                                    if (v97 == 0) {
                                                        // goto LABEL_139;
                                                    }
                                                    super.<init>(v118);
                                                    Cu0.E = v97;
                                                    v101 = new Cu0();
                                                    if (v101 != 0) {
                                                        v118.m256i_i64[0] = v52;
                                                        v118.m256i_i32[2] = 0;
                                                        v102 = jni_558(env);
                                                        if ((v118.m256i_i32[2] >= v102) || (v118.m256i_i32[2] < 0)) {
                                                            // goto LABEL_142;
                                                        }
                                                        v118.m256i_i64[0] = v52[0];
                                                        v118.m256i_i32[2] = 2;
                                                        if (v101 == 0) {
                                                            // goto LABEL_139;
                                                        }
                                                        super.<init>(v118);
                                                        Cu0.s = v101;
                                                        v116 = Cu0.Q();
                                                        Cu0.a = v116;
                                                    }
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        v117 = v81;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v54 == 0) {
                                            // goto LABEL_139;
                                        }
                                        v116 = v54.charAt(v117);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v36 = 0 + 1;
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
            // label LABEL_139:
            // goto LABEL_140;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
