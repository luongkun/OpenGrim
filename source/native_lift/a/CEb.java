package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CEb
public class CEb extends Enum {

    public static CEb x; // La/CEb;
    public static CEb W; // La/CEb;
    public static CEb y; // La/CEb;
    public static CEb a; // La/CEb;
    public static CEb C; // La/CEb;
    public static CEb I; // La/CEb;
    private static CEb[] B; // [La/CEb;
    private static long b; // J
    private static long c; // J

    // native EA: 0x46ef36fbca50  (()[La/CEb;)
    // lift confidence: medium
    public static CEb[] values() {
            long v7;

        if (CEb.B == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = CEb.B.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef36fbcc10  ((Ljava/lang/String;)La/CEb;)
    // lift confidence: high
    public static CEb valueOf(String arg0) {
        if ((CEb.class != 0) && ((Enum.valueOf(CEb.class, arg0) instanceof CEb) == 0)) {
        }
            return null;
    }

    public CEb(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36fbcd60  (([Ljava/lang/Object;)[La/CEb;)
    // lift confidence: medium
    private static CEb[] A(Object[] arg0) {
            byte v7;
            long v17;
            Object[] v43 = new Object[4];

        if (arg0 == 0) {
            // label LABEL_34:
            // goto LABEL_37;
        }
        if (arg0.length <= 0) {
        } else {
            v7 = arg0[0] instanceof Long;
            if (v7 != 0) {
                if (arg0[0] != 0) {
                    arg0[0].longValue();
                    if (CEb.c < 0) {
                        sub_46EF43746ED0(stack, CEb.c);
                        if (v43[3] >= 0x10) {
                        }
                        NativeSupport.raw(stack);
                    } else {
                        v17 = new CEb[(int)CEb.c];
                        if (v17 != 0) {
                            v17[0] = CEb.x;
                            v17[1] = CEb.W;
                            v17[2] = CEb.y;
                            v17[3] = CEb.a;
                            v17[4] = CEb.C;
                            v17[5] = CEb.I;
                        }
                    }
                    return null;
                }
                // goto LABEL_34;
            }
        }
        // label LABEL_37:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36fbd590  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef36fbdd20  (()V)
    // lift confidence: low
    private static void _dfbe09fa4a576646bfaf8326b5c1ea30() {
            long v14;
            long v15;
            long v16;
            long v20;
            long v21;
            long v25;
            long v27;
            long v33;
            long v35;
            long v36;
            long v38;
            int v40;
            long v49;
            long v56;
            long v58;
            int v59;
            int v63;
            int v65;
            int v66;
            int v70;
            long v71;
            long v80;
            long v81;
            long v82;
            long v84;
            long v86;
            long v88;
            long v93;
            long v94;
            int v95;
            long v96;
            int v98;
            int v99;
            int v101;
            int v104;
            int v105;
            int v106;
            long v107;
            long v109;
            int v112;
            long v113;
            int v117;
            long v118;
            long v120;
            long v121;
            long v125;
            long v126;
            long v127;
            long v129;
            long v130;
            long v132;
            long v136;
            long v140;
            int v141;
            long v148;
            int v152;
            long v161;
            long v167;
            long v175;
            long v178;
            long v181;
            long v184;
            long v190;
            int v191;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v212;
            long v220;
            long v224;
            long v228;
            long v232;
            long v236;
            long v244;
            long v256;
            byte v265;
            byte v266;
            byte v267;
            long v272;
            long v273;
            long v274;
            long v277;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v316;
            int v317;
            long v319;
            int v320;
            Object[] v321 = new Object[2];
            Object[] v323 = new Object[4];
            Object[] v331 = new Object[8];
            Object[] v333 = new Object[6];
            Object[] v334 = new Object[14];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_288;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.wf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEb.class == 0) {
            // goto LABEL_4;
        }
        if (CEb.b == 0) {
            // goto LABEL_4;
        }
        CEb.b = odd.wf(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CEb.b ^ 0x204764D0FB31;
        v15 = CEb.b ^ 0x18EAE6C78914;
        if (((int)(NativeSupport.raw(91835, v285))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v33 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v285 = v33.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v35 = NewGlobalRef(v285);
            v16 = sub_46EF4360ED20(env, 91835, v35);
        }
        v20 = Cipher.getInstance(v16);
        if (((int)(NativeSupport.raw(91837, v284))) != 0) {
        } else {
            __rdtsc();
            v36 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v284 = v36.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v38 = NewGlobalRef(v284);
            v21 = sub_46EF4360ED20(env, 91837, v38);
        }
        v25 = new byte[8];
        if (v25 != 0) {
            v27 = HIBYTE(CEb.b);
            v256 = (int)(((int)(v27 >>> 32)) >>> 32);
            v277 = (byte)v27;
            v256 = (byte)v27;
            if ((((int)0) >= v25.length) || (((int)0) < 0)) {
                // label LABEL_291:
                // label LABEL_289:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v25, (int)0, 1, v256);
            while (1) {
                v256 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v25 == 0) {
                    break;
                }
                if ((((int)1) >= v25.length) || (((int)1) < 0)) {
                    // goto LABEL_291;
                }
                NativeSupport.setByteArrayRegion(v25, (int)1, 1, v256);
                if (0 >= 0xFF) {
                    v319 = Cipher.getInstance(v16);
                    v320 = SecretKeyFactory.getInstance(v21);
                    SecretKeyFactory.getInstance(v21) = v320;
                } else {
                    v40 = 0 + 1;
                }
                if (8 == 64) {
                    if (v25 == 0) {
                        break;
                    }
                    super.<init>(v25);
                    if ((SecretKeyFactory.getInstance(v21)) == 0) {
                        break;
                    }
                    v49 = new IvParameterSpec();
                    if (v49 != 0) {
                        if (v49 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v319 == 0) {
                            break;
                        }
                        v319.init(2, SecretKeyFactory.getInstance(v21).generateSecret(v25), v49);
                        v56 = new String[(int)6];
                        if (v56 != 0) {
                            if (((int)(NativeSupport.raw(91839, v283))) != 0) {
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
                                v118 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v283 = v118.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v120 = NewGlobalRef(v283);
                                v58 = sub_46EF4360ED20(env, 91839, v120);
                            }
                            v59 = sub_46EF4360F510(env, v58);
                            // label LABEL_73:
                            v274 = v40;
                            v70 = (-1) + 1;
                            v71 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v71 = (16 + (-1)) + 1;
                            if (v58 == 0) {
                                break;
                            }
                            while (1) {
                                v274 = 0;
                                v272 = v59;
                                v80 = v58.substring((-1) + 1, v71);
                                if (((int)(NativeSupport.raw(91842, v281))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v82 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v281 = v82.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v84 = NewGlobalRef(v281);
                                    v81 = sub_46EF4360ED20(env, 91842, v84);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v80 == 0) {
                                    // goto LABEL_288;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v86 = v80.getBytes(v81);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v20 == 0) {
                                    // goto LABEL_288;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v88 = v20.doFinal(v86);
                                if (CEb.class == 0) {
                                    break;
                                }
                                if (CEb.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((CEb.a(v20.doFinal(v86))) == 0) {
                                    // goto LABEL_288;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v94 = CEb.a(v20.doFinal(v86)).intern();
                                if (v274 >= 0xFF) {
                                    v93 = -1;
                                } else {
                                    v95 = v274 + 1;
                                }
                                v273 = v95;
                                if (((int)v93) != 0) {
                                    if (v56 == 0) {
                                        // goto LABEL_288;
                                    }
                                    v56[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v98 = v70 + 16;
                                    if ((v70 + 16) < ((int)v272)) {
                                        if (v58 == 0) {
                                            // goto LABEL_288;
                                        }
                                        v117 = v274 + 1;
                                        v65 = v58.charAt(v98);
                                        v63 = v273 + 1;
                                        v274 = v58.charAt(v98);
                                        if (((int)v273) == 255) {
                                        }
                                        // goto LABEL_73;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(91841, v282))) != 0) {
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
                                        v107 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v282 = v107.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v109 = NewGlobalRef(v282);
                                        v96 = sub_46EF4360ED20(env, 91841, v109);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v105 = sub_46EF4360F510(env, v96);
                                } else {
                                    if (v56 == 0) {
                                        // goto LABEL_288;
                                    }
                                    v56[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v70 + v70) >= ((int)v272)) {
                                        if (((int)(NativeSupport.raw(91843, v280))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v280 = v127.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v129 = NewGlobalRef(v280);
                                            v121 = sub_46EF4360ED20(env, 91843, v129);
                                        }
                                        if (Cipher.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Cipher.getInstance == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v125 = Cipher.getInstance(v121);
                                        if (((int)(NativeSupport.raw(91844, v279))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v130 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v279 = v130.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v132 = NewGlobalRef(v279);
                                            v126 = sub_46EF4360ED20(env, 91844, v132);
                                        }
                                        if (SecretKeyFactory.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (SecretKeyFactory.getInstance == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v136 = new byte[8];
                                        if (v136 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v256 = __PAIR64__((int)(v27 >>> 32), v277);
                                        if ((((int)0) >= v136.length) || (((int)0) < 0)) {
                                            // goto LABEL_291;
                                        }
                                        NativeSupport.setByteArrayRegion(v136, (int)0, 1, v256);
                                        while (1) {
                                            v272 = 1;
                                            v148 = ((long)(v14 << 8)) >> 56;
                                            v256 = (int)(((int)(v148 >>> 32)) >>> 32);
                                            v256 = (byte)v148;
                                            if (v136 == 0) {
                                                // goto LABEL_288;
                                            }
                                            if ((((int)1) >= v136.length) || (((int)1) < 0)) {
                                                // goto LABEL_291;
                                            }
                                            NativeSupport.setByteArrayRegion(v136, (int)1, 1, v256);
                                            if (v273 >= 0xFF) {
                                                v316 = Cipher.getInstance(v121);
                                                v317 = SecretKeyFactory.getInstance(v126);
                                                SecretKeyFactory.getInstance(v126) = v317;
                                            } else {
                                                v152 = v273 + 1;
                                            }
                                            v141 = v272 + 1;
                                            v140 = 8 + 8;
                                            v272 = v152;
                                            if (v140 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v136 == 0) {
                                                    // goto LABEL_288;
                                                }
                                                super.<init>(v136);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v126)) == 0) {
                                                    // goto LABEL_288;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v161 = new IvParameterSpec();
                                                if (v161 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v161 == 0) {
                                                    // goto LABEL_288;
                                                }
                                                super.<init>(new byte[8]);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.init == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v316 == 0) {
                                                    // goto LABEL_288;
                                                }
                                                v316.init(2, SecretKeyFactory.getInstance(v126).generateSecret(v136), v161);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v167 = new byte[8];
                                                if (v167 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)0) >= v167.length) {
                                                    // goto LABEL_291;
                                                }
                                                if (((int)0) < 0) {
                                                    // goto LABEL_291;
                                                }
                                                v267 = (int)(SHIBYTE(0xC075912C79693BCB));
                                                NativeSupport.setByteArrayRegion(v167, (int)0, 1, v267, Cipher.class);
                                                if (((int)1) >= v167.length) {
                                                    // goto LABEL_291;
                                                }
                                                if (((int)1) < 0) {
                                                    // goto LABEL_291;
                                                }
                                                v266 = (int)(SBYTE6(0xC075912C79693BCB));
                                                NativeSupport.setByteArrayRegion(v167, (int)1, 1, v266);
                                                if (((int)2) >= v167.length) {
                                                    // goto LABEL_291;
                                                }
                                                if (((int)2) < 0) {
                                                    // goto LABEL_291;
                                                }
                                                v265 = (int)(SBYTE5(0xC075912C79693BCB));
                                                NativeSupport.setByteArrayRegion(v167, (int)2, 1, v265);
                                                v175 = (int)(0xC075912C79693BCB >>> 32);
                                                v175 = SBYTE4(0xC075912C79693BCB);
                                                if (((int)3) >= v167.length) {
                                                    // goto LABEL_291;
                                                }
                                                if (((int)3) < 0) {
                                                    // goto LABEL_291;
                                                }
                                                NativeSupport.setByteArrayRegion(v167, (int)3, 1, v175);
                                                v178 = 0xC075912C79693BCB >> 24;
                                                v178 = SBYTE3(0xC075912C79693BCB);
                                                if (((int)4) >= v167.length) {
                                                    // goto LABEL_291;
                                                }
                                                if (((int)4) < 0) {
                                                    // goto LABEL_291;
                                                }
                                                NativeSupport.setByteArrayRegion(v167, (int)4, 1, v178);
                                                v181 = 0xC075912C79693BCB >> 16;
                                                v181 = SBYTE2(0xC075912C79693BCB);
                                                if (((int)5) >= v167.length) {
                                                    // goto LABEL_291;
                                                }
                                                if (((int)5) < 0) {
                                                    // goto LABEL_291;
                                                }
                                                NativeSupport.setByteArrayRegion(v167, (int)5, 1, v181);
                                                v184 = 0xC075912C79693BCB >> 8;
                                                v184 = SBYTE1(0xC075912C79693BCB);
                                                if (((int)6) >= v167.length) {
                                                    // goto LABEL_291;
                                                }
                                                if (((int)6) < 0) {
                                                    // goto LABEL_291;
                                                }
                                                NativeSupport.setByteArrayRegion(v167, (int)6, 1, v184);
                                                if ((((int)7) >= v167.length) || (((int)7) < 0)) {
                                                    // goto LABEL_291;
                                                }
                                                NativeSupport.setByteArrayRegion(v167, (int)7, 1, &0xC075912C79693BCB);
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.doFinal == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v125 == 0) {
                                                    // goto LABEL_288;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v190 = v125.doFinal(v167);
                                                if ((v125.doFinal(v167)) == 0) {
                                                    // goto LABEL_288;
                                                }
                                                v191 = v125.doFinal(v167).length;
                                                if ((((int)0) < v191) && (((int)0) >= 0)) {
                                                    v192 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v192, 2);
                                                    if ((((int)1) < v190.length) && (((int)1) >= 0)) {
                                                        v194 = GetPrimitiveArrayCritical(v190, 0);
                                                        ReleasePrimitiveArrayCritical(v190, v194, 2);
                                                        if ((((int)2) < v190.length) && (((int)2) >= 0)) {
                                                            v196 = GetPrimitiveArrayCritical(v190, 0);
                                                            ReleasePrimitiveArrayCritical(v190, v196, 2);
                                                            if ((((int)3) < v190.length) && (((int)3) >= 0)) {
                                                                v198 = GetPrimitiveArrayCritical(v190, 0);
                                                                ReleasePrimitiveArrayCritical(v190, v198, 2);
                                                                if ((((int)4) < v190.length) && (((int)4) >= 0)) {
                                                                    v200 = GetPrimitiveArrayCritical(v190, 0);
                                                                    ReleasePrimitiveArrayCritical(v190, v200, 2);
                                                                    if ((((int)5) < v190.length) && (((int)5) >= 0)) {
                                                                        v202 = GetPrimitiveArrayCritical(v190, 0);
                                                                        ReleasePrimitiveArrayCritical(v190, v202, 2);
                                                                        if ((((int)6) < v190.length) && (((int)6) >= 0)) {
                                                                            v204 = GetPrimitiveArrayCritical(v190, 0);
                                                                            ReleasePrimitiveArrayCritical(v190, v204, 2);
                                                                            if ((((int)7) < v190.length) && (((int)7) >= 0)) {
                                                                                v206 = GetPrimitiveArrayCritical(v190, 0);
                                                                                ReleasePrimitiveArrayCritical(v190, v206, 2);
                                                                                if (((int)(v272 - 255)) > 0xFFFFFEFF) {
        }
                                                                                if (CEb.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (CEb.c == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                CEb.c = 0xC075912C79693BCB;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (CEb.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v212 = new CEb();
                                                                                if (v212 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v56 == 0) {
                                                                                    // goto LABEL_288;
                                                                                }
                                                                                if ((((int)3) < v56.length) && (((int)3) >= 0)) {
                                                                                    if (v212 == 0) {
                                                                                        // goto LABEL_288;
                                                                                    }
                                                                                    super.<init>(v56[3], 0);
                                                                                    CEb.x = v212;
                                                                                    v220 = new CEb();
                                                                                    if (v220 != 0) {
                                                                                        if ((((int)4) >= v56.length) || (((int)4) < 0)) {
                                                                                            // goto LABEL_291;
                                                                                        }
                                                                                        if (v220 == 0) {
                                                                                            // goto LABEL_288;
                                                                                        }
                                                                                        super.<init>(v56[4], 1);
                                                                                        CEb.W = v220;
                                                                                        v224 = new CEb();
                                                                                        if (v224 != 0) {
                                                                                            if ((((int)2) >= v56.length) || (((int)2) < 0)) {
                                                                                                // goto LABEL_291;
                                                                                            }
                                                                                            if (v224 == 0) {
                                                                                                // goto LABEL_288;
                                                                                            }
                                                                                            super.<init>(v56[2], 2);
                                                                                            CEb.y = v224;
                                                                                            v228 = new CEb();
                                                                                            if (v228 != 0) {
                                                                                                if ((((int)0) >= v56.length) || (((int)0) < 0)) {
                                                                                                    // goto LABEL_291;
                                                                                                }
                                                                                                if (v228 == 0) {
                                                                                                    // goto LABEL_288;
                                                                                                }
                                                                                                super.<init>(v56[0], 3);
                                                                                                CEb.a = v228;
                                                                                                v232 = new CEb();
                                                                                                if (v232 != 0) {
                                                                                                    if ((((int)1) >= v56.length) || (((int)1) < 0)) {
                                                                                                        // goto LABEL_291;
                                                                                                    }
                                                                                                    if (v232 == 0) {
                                                                                                        // goto LABEL_288;
                                                                                                    }
                                                                                                    super.<init>(v56[1], 4);
                                                                                                    CEb.C = v232;
                                                                                                    v236 = new CEb();
                                                                                                    if (v236 != 0) {
                                                                                                        if ((((int)5) >= v56.length) || (((int)5) < 0)) {
                                                                                                            // goto LABEL_291;
                                                                                                        }
                                                                                                        if (v236 == 0) {
                                                                                                            // goto LABEL_288;
                                                                                                        }
                                                                                                        super.<init>(v56[5], 5);
                                                                                                        CEb.I = v236;
                                                                                                        v244 = Long.valueOf(v15);
                                                                                                        v15[0] = /*value unresolved*/ null;
                                                                                                        CEb.B = CEb.A(v15);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_291;
                                            }
                                        }
                                    }
                                    v99 = CEb.A(v15);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v96 == 0) {
                                        // goto LABEL_288;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v101 = v96.charAt(v70 + v70);
                                    if (((int)v273) == 255) {
                                    } else {
                                        v106 = v273 + 1;
                                        v104 = v96.charAt(v70 + v70);
                                    }
                                }
                                v272 = v106;
                                v112 = v99 + 1;
                                v113 = (int)(((int)((v99 + 1) >>> 32)) >>> 32);
                                v113 = (v104 + v99) + 1;
                                if (v96 == 0) {
                                    // goto LABEL_288;
                                }
                                v66 = v20 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_288:
            // goto LABEL_289;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
