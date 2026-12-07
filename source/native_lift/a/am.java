package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/am
public class am {

    private static MethodHandle l; // Ljava/lang/invoke/MethodHandle;
    private static MethodHandle b; // Ljava/lang/invoke/MethodHandle;

    public am() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef35dd3420  (([Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: medium
    static MethodHandle U(Object[] arg0) {
            long v15;

        if (arg0.length <= 0) {
            // label LABEL_13:
            return null;
        }
        if (am.b != 0) {
            v15 = am.b.bindTo(arg0[0]);
            return null;
        }
        // goto LABEL_13;
    }

    // native EA: 0x46ef35dd35f0  (([Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    static MethodHandle q(Object[] arg0) {
            byte v10;
            long v23;
            long v25;

        if (arg0 == 0) {
            // goto LABEL_26;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_27;
        }
        v10 = arg0[1] instanceof MethodType;
        if (v10 == 0) {
            // label LABEL_27:
            return null;
        }
        v25 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (am.l == 0) {
            // goto LABEL_26;
        }
        v23 = am.l.bindTo(arg0[0]);
        if (arg0[1] == 0) {
            // goto LABEL_26;
        }
        v25 = arg0[1].parameterCount();
        if (v23 == 0) {
            // label LABEL_26:
            // goto LABEL_27;
        }
        v23 = v23.asCollector(Object[].class);
        if (v23 != 0) {
            v23 = v23.asType(arg0[1]);
            return null;
        }
        // goto LABEL_26;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef35dd3a50  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef35dd4260  (()V)
    // lift confidence: low
    private static void _37cb4529d322ead52e95ac367816a03b() {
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
            long v35;
            int v36;
            int v38;
            long v48;
            long v55;
            long v56;
            long v57;
            int v58;
            int i;
            long v61;
            int v62;
            long v63;
            long v66;
            long v67;
            long v69;
            int v83;
            long v86;
            long v88;
            long v92;
            long v95;
            int v97;
            long v103;
            int v106;
            int v111;
            long v115;
            int v116;
            long v122;
            int v132;
            long v139;
            int v145;
            int v150;
            int v154;
            long v169;
            long v170;
            long v172;
            long v176;
            long v179;
            long v187;
            long v188;
            long v189;
            long v192;
            int v194;
            int v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v203;
            int v219;
            Object[] v220 = new Object[2];
            Object[] v222 = new Object[6];
            Object[] v224 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v187 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v187 == 0) {
            // goto LABEL_228;
        }
        v187 = v187.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Xu == 0) {
            // goto LABEL_4;
        }
        v187 = odd.Xu(v187);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v188.m512i_i64[0] = 0x7579E5864D4F;
        v10 = v187 ^ 0x7579E5864D4F;
        if (((int)(NativeSupport.raw(59061, v199))) != 0) {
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
            v199 = v29.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v31 = NewGlobalRef(v199);
            v11 = sub_46EF4360ED20(a1, 59061, v31);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v187 = Cipher.getInstance(v11);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v188.m512i_i32[1] = (int)(v187 >>> 32);
        v188.m512i_i32[0] = 2;
        if (((int)(NativeSupport.raw(59062, v198))) != 0) {
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v198 = v32.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v34 = NewGlobalRef(v198);
            v16 = sub_46EF4360ED20(a1, 59062, v34);
        }
        v188.m512i_i64[1] = v16;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v188.m512i_i64[1] = SecretKeyFactory.getInstance(v188.m512i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v188.m512i_i32[4] = 8;
        v20 = new byte[8];
        v188.m512i_i64[2] = v20;
        if (v20 == 0) {
            // goto LABEL_4;
        }
        v188.m512i_i64[3] = v20;
        v188.m512i_i32[8] = 0;
        v22 = HIBYTE(v187);
        *((v188.m512i_i64[5]) + 4) = ((int)(v22 >>> 32)) | 0x3800000000;
        v188.m512i_i32[10] = (byte)v22;
        if ((v188.m512i_i32[8] >= v20.length) || (v188.m512i_i32[8] < 0)) {
            // label LABEL_43:
            // goto LABEL_229;
        }
        NativeSupport.setByteArrayRegion(v20, v188.m512i_u32[8], 1, v188.m512i_i8[40]);
        do {
            v188.m512i_i64[3] = v188.m512i_i64[2];
            v188.m512i_i32[8] = 1;
            v188.m512i_i32[14] = 8;
            v188.m512i_i32[12] = 56;
            v188.m512i_i64[5] = (int)((byte)(((long)(v10 << 8)) >> 56));
            if (v188.m512i_i64[2] == 0) {
                // goto LABEL_228;
            }
            v38 = v188.m512i_i64[2].length;
            if ((v188.m512i_i32[8] >= v38) || (v188.m512i_i32[8] < 0)) {
                // goto LABEL_43;
            }
            NativeSupport.setByteArrayRegion(v188.m512i_i64[2], v188.m512i_u32[8], 1, v188.m512i_i8[40]);
            if (0 >= 0xFF) {
                v219 = *(v188.m512i_u64[1]);
                *(v188.m512i_u64[1]) = v219;
            } else {
                v36 = 0 + 1;
            }
            v188.m512i_i32[6] = ++v26;
            v188.m512i_i32[8] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v188.m512i_i64[3] = new DESKeySpec();
        if (v188.m512i_i64[3] == 0) {
            // goto LABEL_4;
        }
        *(v188.m512i_u64[3]) = *(v188.m512i_u64[2]);
        v188.m512i_i64[2] = v188.m512i_i64[4];
        v188.m512i_i64[3] = v188.m512i_i64[4];
        v188.m512i_i64[4] = v188.m512i_i64[3];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v188.m512i_i64[3] == 0) {
            // goto LABEL_228;
        }
        super.<init>(v188.m512i_u64[4]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v188.m512i_i64[1] == 0) {
            // goto LABEL_228;
        }
        v188.m512i_i64[1] = v188.m512i_i64[1].generateSecret(v188.m512i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v48 = new IvParameterSpec();
        v188.m512i_i64[2] = v48;
        if (v48 == 0) {
            // goto LABEL_4;
        }
        v188.m512i_i64[3] = v48;
        v188.m512i_i32[8] = 8;
        v188.m512i_i64[4] = new byte[8];
        if (v188.m512i_i64[4] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v188.m512i_i64[3] == 0) {
            // goto LABEL_228;
        }
        super.<init>(v188.m512i_u64[4]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v187 == 0) {
            // label LABEL_228:
            // label LABEL_229:
            // goto LABEL_4;
        }
        v187.init(v188);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v187 = 2;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v55 = new String[(int)v187];
        if (v55 == 0) {
            // goto LABEL_4;
        }
        v187 = 0;
        if (((int)(NativeSupport.raw(59063, v197))) != 0) {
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
            v197 = v86.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v88 = NewGlobalRef(v197);
            v57 = sub_46EF4360ED20(a1, 59063, v88);
        }
        v188.m512i_i64[0] = v57;
        v187 = sub_46EF4360F510(a1, v57);
        // [for] for ( i = 0; ; i = v195 + 1 )     {       v194 = v36;       v192 = v35;       v203 = v56;       v195 = i;       v61 = v57;       v62 = v58 + 1;       v187 = v61;       v188.m512i_i32[0] = v58 + 1;    
        v62 = (-1) + 1;
        v188.m512i_i32[0] = (-1) + 1;
        v63 = (int)(v188.m512i_i32[1] >>> 32);
        v188.m512i_i32[4] = 16;
        v63 = (16 + (-1)) + 1;
        v188.m512i_i64[1] = v63;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (v57 == 0) {
            // goto LABEL_228;
        }
        v187 = v57.substring(v188);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v188.m512i_i32[0] = -1;
        v188.m512i_i64[0] = v187;
        if (((int)(NativeSupport.raw(59064, v196))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v67 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v196 = v67.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v69 = NewGlobalRef(v196);
            v66 = sub_46EF4360ED20(a1, 59064, v69);
        }
        v188.m512i_i64[1] = v66;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.getBytes == 0) {
            // goto LABEL_4;
        }
        if (v188.m512i_i64[0] == 0) {
            // goto LABEL_228;
        }
        v188.m512i_i64[0] = v188.m512i_i64[0].getBytes(v188.m512i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v188.m512i_i64[0] = v187;
        v188.m512i_i64[1] = v188.m512i_i64[0];
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.doFinal == 0) {
            // goto LABEL_4;
        }
        if (v188.m512i_i64[0] == 0) {
            // goto LABEL_228;
        }
        v188.m512i_i64[0] = v188.m512i_i64[0].doFinal(v188.m512i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (am.class == 0) {
            // goto LABEL_4;
        }
        if (am.a == 0) {
            // goto LABEL_4;
        }
        v188.m512i_i64[0] = am.a(v188);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.intern == 0) {
            // goto LABEL_4;
        }
        if (v188.m512i_i64[0] == 0) {
            // goto LABEL_228;
        }
        v188.m512i_i64[0] = v188.m512i_i64[0].intern();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v188.m512i_i64[0] = v188.m512i_i64[0];
        if (v36 < 0xFF) {
            v83 = v36 + 1;
        }
        v188.m512i_i32[2] = i;
        v188.m512i_i64[0] = v188.m512i_i64[1];
        v188.m512i_i64[1] = v188.m512i_i64[0];
        if (v55 == 0) {
            // goto LABEL_228;
        }
        v55[i] = v188.m512i_i64[0];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v187 = 16 + v62;
        v188.m512i_i64[0] = __PAIR64__((int)(v187 >>> 32), v187);
        if ((16 + v62) >= v187) {
            break;
        }
        v188.m512i_i32[0] = 16 + v62;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.charAt == 0) {
            // goto LABEL_4;
        }
        if (v57 == 0) {
            // goto LABEL_228;
        }
        v187 = v57.charAt(v188);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 == 255) {
        } else {
            v36 = 0 + 1;
        }
        if (Object.class == 0) {
            // goto LABEL_219;
        }
        if (Object.class == 0) {
            // goto LABEL_219;
        }
        if (lookup == 0) {
            // goto LABEL_219;
        }
        v187 = Object.lookup();
        if (NativeSupport.hasException()) {
            // label LABEL_116:
            v92 = NativeSupport.exceptionOccurred();
            // label LABEL_117:
            v95 = env;
            if (ReflectiveOperationException.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_215:
                Throw(v92);
                // goto LABEL_4;
            }
            if ((NativeSupport.raw(a1, v92, ReflectiveOperationException.class)) == 0) {
                // goto LABEL_215;
            }
            // label LABEL_222:
            if (ExceptionInInitializerError.class == 0) {
                // goto LABEL_4;
            }
            v176 = new ExceptionInInitializerError();
            if (v176 == 0) {
                // goto LABEL_4;
            }
            v188.m512i_i64[0] = v176;
            v188.m512i_i64[1] = v92;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v188.m512i_i64[0] != 0) {
                super.<init>(v188.m512i_u64[1]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v179 = env;
                // goto LABEL_233;
            }
            // goto LABEL_228;
        }
        if (Function.class == 0) {
            // goto LABEL_219;
        }
        v188.m512i_i64[0] = Function.class;
        v188.m512i_i64[1] = v55;
        v188.m512i_i32[4] = 1;
        v97 = jni_558(a1);
        if ((v188.m512i_i32[4] >= v97) || (v188.m512i_i32[4] < 0)) {
        } else {
            v188.m512i_i64[1] = v55[0];
            if (Object.class == 0) {
                // goto LABEL_219;
            }
            v188.m512i_i64[2] = Object.class;
            if (Object.class == 0) {
                // goto LABEL_219;
            }
            v188.m512i_i64[3] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_219;
            }
            if (MethodType.class == 0) {
                // goto LABEL_219;
            }
            v103 = env;
            if (MethodType.methodType == 0) {
                // label LABEL_239:
                v170 = NativeSupport.raw(a1);
                // label LABEL_220:
                v172 = env;
                if (ReflectiveOperationException.class != 0) {
                    if ((NativeSupport.raw(a1, v170, ReflectiveOperationException.class)) != 0) {
                        // goto LABEL_222;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v179 = env;
                // label LABEL_233:
                NativeSupport.raw(a1, v170);
                // goto LABEL_4;
            }
            v188.m512i_i64[2] = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v188.m512i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v188.m512i_i64[1] = v188.m512i_i64[2];
            *(v188.m512i_u64[1]) = *v188.m512i_i8;
            v188.m512i_i64[0] = v188.m512i_i64[1];
            v188.m512i_i64[4] = v188.m512i_i64[2];
            *(v188.m512i_u64[2]) = *v188.m512i_i8;
            *v188.m512i_i8 = *(v188.m512i_u64[3]);
            v188.m512i_i64[5] = v188.m512i_i64[4];
            if (self.parameterArray == 0) {
                // label LABEL_219:
                v170 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
            if (v188.m512i_i64[5] != 0) {
                v188.m512i_i64[5] = v188.m512i_i64[5].parameterArray();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v188.m512i_i64[6] = v188.m512i_i64[5];
                if (v188.m512i_i64[5] != 0) {
                    v106 = jni_558(a1);
                    v188.m512i_i32[14] = 2;
                    v188.m512i_i32[12] = v106 + 2;
                    v103 = env;
                    v188.m512i_i64[5] = NativeSupport.raw(a1, Arrays.class, Arrays.copyOf, v188.m512i_u64[5]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_116;
                    }
                    if (Class[].class == 0) {
                        // goto LABEL_116;
                    }
                    if ((v188.m512i_i64[5] instanceof Class[]) != 0) {
                        v188.m512i_i64[6] = v188.m512i_i64[5];
                        v188.m512i_i64[7] = v188.m512i_i64[5];
                        v111 = jni_558(a1);
                        v189 = 2;
                        v188.m512i_i32[14] = v111 - 2;
                        if (Void.class == 0) {
                            // goto LABEL_116;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_116;
                        }
                        v115 = env;
                        if (Void.TYPE == 0) {
                            // goto LABEL_243;
                        }
                        v189 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i64[6][v188.m512i_u32[14]] = v189;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        *(v188.m512i_u64[5]) = *(v188.m512i_u64[4]);
                        v188.m512i_i64[4] = v188.m512i_i64[6];
                        *(v188.m512i_u64[6]) = *(v188.m512i_u64[5]);
                        v188.m512i_i64[5] = v188.m512i_i64[7];
                        v116 = jni_558(a1);
                        v189 = 1;
                        v188.m512i_i32[14] = v116 - 1;
                        v188.m512i_i64[6] = v188.m512i_i64[7];
                        v188.m512i_i64[7] = v188.m512i_i64[6];
                        if (MethodType.class == 0) {
                            // goto LABEL_116;
                        }
                        if (self.returnType == 0) {
                            // goto LABEL_116;
                        }
                        if (v188.m512i_i64[7] == 0) {
                            // goto LABEL_234;
                        }
                        v188.m512i_i64[7] = v188.m512i_i64[7].returnType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i64[5][v188.m512i_u32[12]] = v188.m512i_i64[7];
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        if (jzz.class == 0) {
                            // goto LABEL_116;
                        }
                        if (jzz.class == 0) {
                            // goto LABEL_116;
                        }
                        v122 = env;
                        if (jzz.b == 0) {
                            // goto LABEL_236;
                        }
                        v188.m512i_i64[2] = NativeSupport.raw(a1, jzz.class, jzz.b, v188.m512i_u64[2]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i64[1] = v188.m512i_i64[2];
                        v188.m512i_i64[2] = v188.m512i_i64[1];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_116;
                        }
                        if (self.findVirtual == 0) {
                            // goto LABEL_116;
                        }
                        if (v176 == 0) {
                            // label LABEL_234:
                            // goto LABEL_241;
                        }
                        v187 = v176.findVirtual(v188);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        if (am.class == 0) {
                            // goto LABEL_116;
                        }
                        if (am.class == 0) {
                            // goto LABEL_116;
                        }
                        if (am.l == 0) {
                            // goto LABEL_116;
                        }
                        am.l = v187;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_116;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_116;
                        }
                        if (lookup == 0) {
                            // goto LABEL_116;
                        }
                        v187 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        if (IntBinaryOperator.class == 0) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i64[0] = IntBinaryOperator.class;
                        v188.m512i_i64[1] = v55;
                        v188.m512i_i32[4] = 0;
                        v132 = jni_558(a1);
                        if ((v188.m512i_i32[4] >= v132) || (v188.m512i_i32[4] < 0)) {
                            // label LABEL_241:
                            v115 = env;
                            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                            // goto LABEL_116;
                            // label LABEL_243:
                            v92 = NativeSupport.raw(a1);
                            // goto LABEL_117;
                        }
                        v188.m512i_i64[1] = v55[0];
                        if (Integer.class == 0) {
                            // goto LABEL_116;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_116;
                        }
                        v115 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_243;
                        }
                        v188.m512i_i64[2] = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i64[3] = Integer.TYPE;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i32[8] = 1;
                        if (Class.class == 0) {
                            // goto LABEL_116;
                        }
                        v139 = new Class[v188.m512i_u32[8]];
                        v188.m512i_i64[4] = v139;
                        if (v139 == 0) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i64[5] = v139;
                        v188.m512i_i32[12] = 0;
                        v188.m512i_i64[7] = Integer.TYPE;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i64[5][v188.m512i_u32[12]] = v188.m512i_i64[7];
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        if (MethodType.class == 0) {
                            // goto LABEL_116;
                        }
                        if (MethodType.class == 0) {
                            // goto LABEL_116;
                        }
                        v122 = env;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_236;
                        }
                        v188.m512i_i64[2] = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v188.m512i_u64[2]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i64[1] = v188.m512i_i64[2];
                        *(v188.m512i_u64[1]) = *v188.m512i_i8;
                        v188.m512i_i64[0] = v188.m512i_i64[1];
                        v188.m512i_i64[4] = v188.m512i_i64[2];
                        *(v188.m512i_u64[2]) = *v188.m512i_i8;
                        *v188.m512i_i8 = *(v188.m512i_u64[3]);
                        v188.m512i_i64[5] = v188.m512i_i64[4];
                        if (self.parameterArray == 0) {
                            // goto LABEL_116;
                        }
                        if (v188.m512i_i64[5] == 0) {
                            // goto LABEL_234;
                        }
                        v188.m512i_i64[5] = v188.m512i_i64[5].parameterArray();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        v188.m512i_i64[6] = v188.m512i_i64[5];
                        if (v188.m512i_i64[5] == 0) {
                            // goto LABEL_234;
                        }
                        v145 = jni_558(a1);
                        v188.m512i_i32[14] = 2;
                        v188.m512i_i32[12] = v145 + 2;
                        if (Arrays.class == 0) {
                            // goto LABEL_116;
                        }
                        if (Arrays.class == 0) {
                            // goto LABEL_116;
                        }
                        v122 = env;
                        if (Arrays.copyOf == 0) {
                            // goto LABEL_236;
                        }
                        v188.m512i_i64[5] = NativeSupport.raw(a1, Arrays.class, Arrays.copyOf, v188.m512i_u64[5]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_116;
                        }
                        if (Class[].class == 0) {
                            // goto LABEL_116;
                        }
                        if ((v188.m512i_i64[5] instanceof Class[]) != 0) {
                            v188.m512i_i64[6] = v188.m512i_i64[5];
                            v188.m512i_i64[7] = v188.m512i_i64[5];
                            v150 = jni_558(a1);
                            v189 = 2;
                            v188.m512i_i32[14] = v150 - 2;
                            if (Void.class == 0) {
                                // goto LABEL_116;
                            }
                            if (Void.class == 0) {
                                // goto LABEL_116;
                            }
                            v115 = env;
                            if (Void.TYPE == 0) {
                                // goto LABEL_243;
                            }
                            v189 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_116;
                            }
                            v188.m512i_i64[6][v188.m512i_u32[14]] = v189;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_116;
                            }
                            *(v188.m512i_u64[5]) = *(v188.m512i_u64[4]);
                            v188.m512i_i64[4] = v188.m512i_i64[6];
                            *(v188.m512i_u64[6]) = *(v188.m512i_u64[5]);
                            v188.m512i_i64[5] = v188.m512i_i64[7];
                            v154 = jni_558(a1);
                            v189 = 1;
                            v188.m512i_i32[14] = v154 - 1;
                            v188.m512i_i64[6] = v188.m512i_i64[7];
                            v188.m512i_i64[7] = v188.m512i_i64[6];
                            if (MethodType.class == 0) {
                                // goto LABEL_116;
                            }
                            if (self.returnType == 0) {
                                // goto LABEL_116;
                            }
                            if (v188.m512i_i64[7] == 0) {
                                // goto LABEL_234;
                            }
                            v188.m512i_i64[7] = v188.m512i_i64[7].returnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_116;
                            }
                            v188.m512i_i64[5][v188.m512i_u32[12]] = v188.m512i_i64[7];
                            if (NativeSupport.hasException()) {
                                // goto LABEL_116;
                            }
                            if (jzz.class == 0) {
                                // goto LABEL_116;
                            }
                            if (jzz.class == 0) {
                                // goto LABEL_116;
                            }
                            v122 = env;
                            v188.m512i_i64[2] = NativeSupport.raw(a1, jzz.class, jzz.b, v188.m512i_u64[2]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_116;
                            }
                            v188.m512i_i64[1] = v188.m512i_i64[2];
                            v188.m512i_i64[2] = v188.m512i_i64[1];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_116;
                            }
                            if (self.findVirtual == 0) {
                                // goto LABEL_116;
                            }
                            if (v187 != 0) {
                                v187 = v187.findVirtual(v188);
                                am.b = v187;
                                // goto LABEL_4;
                                // goto LABEL_116;
                            }
                            // goto LABEL_234;
                            // label LABEL_236:
                            v92 = NativeSupport.raw(a1);
                            // goto LABEL_117;
                        }
                    }
                    // goto LABEL_241;
                    // goto LABEL_239;
                    // goto LABEL_219;
                }
            }
        }
        v169 = env;
        if (NullPointerException.class == 0) {
            v170 = NativeSupport.raw(a1);
            // goto LABEL_220;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_219;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
