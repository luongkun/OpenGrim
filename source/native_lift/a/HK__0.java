package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/HK
public class HK extends Enum {

    public static HK G; // La/HK;
    public static HK v; // La/HK;
    public static HK x; // La/HK;
    public static HK e; // La/HK;
    public static HK K; // La/HK;
    public static HK H; // La/HK;
    public static HK g; // La/HK;
    public static HK Q; // La/HK;
    private String D; // Ljava/lang/String;
    private static HK[] w; // [La/HK;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;

    // native EA: 0x46ef3a422e70  (()[La/HK;)
    // lift confidence: medium
    public static HK[] values() {
            long v7;

        if (HK.w == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = HK.w.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef3a423030  ((Ljava/lang/String;)La/HK;)
    // lift confidence: high
    public static HK valueOf(String arg0) {
        if ((HK.class != 0) && ((Enum.valueOf(HK.class, arg0) instanceof HK) == 0)) {
        }
            return null;
    }

    public HK(String arg0, int arg1, String arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a423180  (()Ljava/lang/String;)
    // lift confidence: high
    public String V() {
            return self.D;
    }

    // native EA: 0x46ef3a423280  (([Ljava/lang/Object;)[La/HK;)
    // lift confidence: low
    private static HK[] C(Object[] arg0) {
            byte v7;
            long v14;
            long v18;
            long v22;
            long v26;
            int v28;
            long v33;
            long v53;
            long v57;
            long v61;
            long v65;
            int v67;
            long v73;
            long v79;
            long v87;
            long v94;
            long v96;
            long v102;
            long v104;
            long v108;
            long v112;
            long v116;
            int v118;
            long v128;
            long v130;
            long v133;
            long v138;
            long v146;
            long v153;
            long v155;
            long v161;
            long v167;
            long v170;
            long v175;
            long v183;
            long v190;
            long v192;
            long v198;
            Object[] v203 = new Object[4];
            long v204;
            long v206;
            long v207;

        if (arg0 == 0) {
            // label LABEL_110:
            // goto LABEL_113;
        }
        if (arg0.length <= 0) {
            // goto LABEL_113;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_113:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_110;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(81211, v207))) == 0) {
            v128 = Object.lookup();
            return null;
            v130 = new Class[3];
            v133 = env;
            NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v138 = MethodType.methodType();
            v204 = v128.findStatic();
            v146 = new Class[2];
            v146[0] = Integer.TYPE;
            v146[1] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v128;
            v155[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v155[2] = v153;
            v207 = InternalUtil.invokeMethodHandle();
            v207 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(a1, 81211, v161);
        }
        v14 = new Object[2];
        v18 = Integer.valueOf();
        v14[0] = v18;
        v22 = Long.valueOf();
        v14[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v28 = v26.intValue();
        if (v28 < 0) {
            sub_46EF43746ED0(stack, v28);
            if (v203[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v33 = new HK[v28];
            if (v33 != 0) {
                v33[0] = HK.G;
                v33[1] = HK.v;
                v33[2] = HK.x;
                v33[3] = HK.e;
                v33[4] = HK.K;
                v33[5] = HK.H;
                if (((int)(NativeSupport.raw(81212, v207))) == 0) {
                    v206 = Object.lookup();
                    return null;
                    v167 = new Class[3];
                    v170 = env;
                    NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
                    v167[1] = String.class;
                    v167[2] = MethodType.class;
                    v175 = MethodType.methodType();
                    v206 = v206.findStatic();
                    v183 = new Class[2];
                    v183[0] = Integer.TYPE;
                    v183[1] = Long.TYPE;
                    v190 = MethodType.methodType();
                    v192 = new Object[3];
                    v192[0] = v206;
                    v192[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v192[2] = v190;
                    v207 = InternalUtil.invokeMethodHandle();
                    v207 = InternalUtil.spreadOf();
                    v198 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(a1, 81212, v198);
                }
                v53 = new Object[2];
                v57 = Integer.valueOf();
                v53[0] = v57;
                v61 = Long.valueOf();
                v53[1] = v61;
                v65 = InternalUtil.invokeSpread();
                v67 = v65.intValue();
                v33[v67] = HK.g;
                if (((int)(NativeSupport.raw(81213, v207))) == 0) {
                    v204 = Object.lookup();
                    return null;
                    v73 = new Class[3];
                    v73[0] = MethodHandles.Lookup.class;
                    v73[1] = String.class;
                    v73[2] = MethodType.class;
                    v79 = MethodType.methodType();
                    v206 = v204.findStatic();
                    v87 = new Class[2];
                    v87[0] = Integer.TYPE;
                    v87[1] = Long.TYPE;
                    v94 = MethodType.methodType();
                    v96 = new Object[3];
                    v96[0] = v204;
                    v96[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v96[2] = v94;
                    v207 = InternalUtil.invokeMethodHandle();
                    v207 = InternalUtil.spreadOf();
                    v102 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(a1, 81213, v102);
                }
                v104 = new Object[2];
                v108 = Integer.valueOf();
                v104[0] = v108;
                v112 = Long.valueOf();
                v104[1] = v112;
                v116 = InternalUtil.invokeSpread();
                v118 = v116.intValue();
                v33[v118] = HK.Q;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a425760  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef3a425ef0  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
            int v6;
            long v9;
            byte v17;
            long v20;
            long v25;
            long v27;
            long v29;
            long v31;
            long v40;
            long v42;
            long v47;
            long v49;
            long v51;
            long v53;
            long v72;
            long v73;
            byte v87;
            long v93;
            long v95;
            long v97;
            long v99;
            long v112;
            long v114;
            long v119;
            long v121;
            long v122;
            long v123;
            long v125;
            long v130;
            long v137;
            long v141;
            long v144;
            long v148;
            long v149;
            long v150;
            long v153;
            long v155;
            long v158;
            long v159;
            long v160;
            long v161;
            long v180;
            long v181;
            long v182;
            long v183;
            Object[] v190 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x20F0;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (HK.c == 0) {
            // goto LABEL_206;
        }
        v158 = HK.c.get(v9);
        if (v158 != 0) {
            // goto LABEL_13;
        }
        v158 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v25);
        v160 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v27);
        v160 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v29);
        v160 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v31);
        v160 = 7;
        v161 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v161 = (byte)arg1;
        if ((((int)v160) >= v20.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v159 = v6;
        if (HK.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= HK.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(HK.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(HK.b, v40, 2);
        v158 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 3;
        v47 = (int)(v158 >>> 32);
        v47 = SBYTE4(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v47);
        v160 = 4;
        v49 = v158 >> 24;
        v49 = SBYTE3(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v49);
        v160 = 5;
        v51 = v158 >> 16;
        v51 = SBYTE2(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v51);
        v160 = 6;
        v53 = v158 >> 8;
        v53 = SBYTE1(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v53);
        v160 = 7;
        v161 = (int)(((int)(v158 >>> 32)) >>> 32);
        v161 = (byte)v158;
        if ((((int)v160) >= v42.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v158 = Thread.currentThread();
        if (v158 == 0) {
            // goto LABEL_206;
        }
        v158 = v158.threadId();
        v158 = Long.valueOf(v158);
        if (HK.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = HK.d.get(v158);
        if ((v158 instanceof Object[]) == 0) {
            // goto LABEL_131;
        }
        if (v158 == 0) {
            v158 = 3;
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            v112 = new Object[(int)v158];
            if (v112 == 0) {
                // goto LABEL_185;
            }
            v159 = 0;
            if (((int)(NativeSupport.raw(81226, v183))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v180 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v183 = v180.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v119 = NewGlobalRef(v183);
                v114 = sub_46EF4360ED20(a1, 81226, v119);
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_188;
            }
            v160 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v114);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 1;
            if (((int)(NativeSupport.raw(81228, v182))) != 0) {
            } else {
                __rdtsc();
                v123 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v182 = v123.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v125 = NewGlobalRef(v182);
                v122 = sub_46EF4360ED20(a1, 81228, v125);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_188:
                v141 = NativeSupport.raw(a1);
                // label LABEL_189:
                v144 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v141, Exception.class)) != 0) {
                        v148 = new RuntimeException();
                        if (v148 == 0) {
                            return 0;
                        }
                        if (((int)(NativeSupport.raw(81233, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4B0048002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 81233, v155);
                        }
                        if (v148 == 0) {
                            // goto LABEL_206;
                        }
                        super.<init>(v149);
                        v150 = env;
                        // label LABEL_197:
                        NativeSupport.raw(a1, v148);
                        return 0;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v150 = env;
                // goto LABEL_197;
            }
            v160 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v149);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v148 == 0) {
                // goto LABEL_182;
            }
            v148[(int)v148] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_187:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v130 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v130 == 0) {
                // goto LABEL_185;
            }
            // goto LABEL_185;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (self. >= init>) {
                // goto LABEL_185;
            }
            if (v130 == 0) {
                // goto LABEL_182;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (HK.class == 0) {
                // goto LABEL_185;
            }
            if (HK.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (HK.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, HK.class, HK.d);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (Map.class == 0) {
                // goto LABEL_185;
            }
            if (self.put == 0) {
                // goto LABEL_185;
            }
            if (v158 == 0) {
                // goto LABEL_182;
            }
            v158 = v158.put(v158);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_187;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (self. >= init>) {
            // goto LABEL_185;
        }
        if (v73 == 0) {
            // goto LABEL_182;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 1;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if ((v158 instanceof SecretKeyFactory) == 0) {
            // label LABEL_138:
            // label LABEL_140:
            // goto LABEL_183;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // label LABEL_182:
            // label LABEL_183:
            v137 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_185;
            // goto LABEL_186;
        }
        v158 = v158.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 0;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (Cipher.class == 0) {
            // label LABEL_185:
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_189;
        }
        if ((v158 instanceof Cipher) == 0) {
            // goto LABEL_138;
        }
        v159 = 2;
        if ((((int)2) >= v112.length) || (((int)2) < 0)) {
            // label LABEL_137:
            // goto LABEL_183;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_185;
        }
        v87 = v112[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_140;
        }
        if (Cipher.class == 0) {
            // goto LABEL_185;
        }
        if (self.init == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158.init(v159);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        if (self.doFinal == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158 = v158.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 4;
        if (v158 == 0) {
            // goto LABEL_206;
        }
        if (((int)v159) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v159) < 0) {
            // goto LABEL_129;
        }
        v93 = GetPrimitiveArrayCritical(v158, 0);
        v158 = *(v93 + ((int)v159));
        ReleasePrimitiveArrayCritical(v158, v93, 2);
        v158 = ((int)v158) << 24;
        v160 = 5;
        if (((int)v160) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        v95 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v95 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v95, 2);
        v158 = (((int)v159) << 16) | v158;
        v160 = 6;
        if ((((((int)v160) >= v158.length) || (((int)v160) < 0)) || (v97 = GetPrimitiveArrayCritical(v158, 0), v159 = *(v97 + ((int)v160)), ReleasePrimitiveArrayCritical(v158, v97, 2), v158 = ((int)(((int)v159) << 8)) | ((int)v158), , v160 = 7, , ((int)v160) >= v158.length)) || (((int)v160) < 0)) {
            // label LABEL_129:
            // goto LABEL_207;
        }
        v99 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v99 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v99, 2);
        v160 = 255;
        v159 = (int)v159;
        v158 = ((int)v159) | ((int)v158);
        v158 = Integer.valueOf(v158);
        if (HK.c == 0) {
            // goto LABEL_206;
        }
        v158 = HK.c.putIfAbsent(v9);
        if (v158 == 0) {
        }
        // label LABEL_13:
        v17 = v158 instanceof Integer;
        if (v17 == 0) {
            // label LABEL_131:
            // goto LABEL_207;
        }
        if (v158 != 0) {
            v158 = v158.intValue();
            return 0;
        }
        // goto LABEL_206;
    }

    // native EA: 0x46ef3a4281d0  ((IJIIJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1, int arg2, int arg3, long arg4) {
            long v10;

        if ((arg0 != arg3) || (arg1 != arg4)) {
            v10 = new IllegalArgumentException();
            if (v10 != 0) {
                super.<init>();
                Throw(v10);
            }
        }
            return Throw(v10);
    }

    // native EA: 0x46ef3a4282d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v32;
            long v38;
            long v52;
            long v54;
            long v70;
            long v73;
            long v74;
            long v76;

        v74 = 0;
        if (arg3 == 0) {
            // goto LABEL_55;
        }
        if (arg3.length <= 0) {
            // goto LABEL_56;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_57:
            // label LABEL_58:
            return 0;
        }
        if (arg3[0] == 0) {
            // label LABEL_55:
            // goto LABEL_58;
        }
        v73 = arg3[0].intValue();
        v74 = 1;
        if ((((int)v74) >= arg3.length) || (((int)v74) < 0)) {
            // label LABEL_56:
            // goto LABEL_58;
        }
        v73 = arg3[v74];
        v16 = v73 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_57;
        }
        if (v73 == 0) {
            // goto LABEL_55;
        }
        v73 = v73.longValue();
        v73 = v73;
        v73 = HK.a(v73);
        v32 = new Class[5];
        v32[0] = Integer.TYPE;
        v38 = env;
        NativeSupport.raw(a1, v32, 1, Long.TYPE);
        v32[2] = Integer.TYPE;
        v32[3] = Integer.TYPE;
        v32[4] = Long.TYPE;
        v70 = (int)(((int)(v32 >>> 32)) >>> 32);
        v52 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v54 = new Object[(int)v76];
        if (v54 != 0) {
            v54[0] = Integer.valueOf(v73);
            v54[1] = Long.valueOf(v73);
            v54[2] = Integer.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3a428ed0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v14;
            long v16;
            long v18;
            long v21;
            long v23;
            long v24;
            long v26;
            long v28;
            long v33;
            long v34;
            long v35;
            long v36;
            long v38;
            long v41;
            long v44;
            long v46;
            long v48;
            long v51;
            long v60;
            long v63;
            long v65;
            long v67;
            long v71;
            long v79;
            long v81;
            long v83;
            long v84;
            long v86;
            long v88;
            long v92;
            long v93;
            long v94;
            long v98;
            long v99;
            long v100;
            Object[] v112 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_63:
            return null;
        }
        super.<init>(arg2);
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_21;
        v21 = env;
        if (TYPE == 0) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_21;
        }
        NativeSupport.raw(a1, v18, TYPE);
        v23 = env;
        if (Class.class == 0) {
            v35 = NativeSupport.raw(a1);
            // label LABEL_21:
            v38 = env;
            if (Exception.class == 0) {
                // goto LABEL_102;
            }
            // goto LABEL_22;
        }
        v24 = NativeSupport.raw(a1, 4, Class.class, 0);
        v26 = env;
        NativeSupport.raw(a1, v24, 0, MethodHandles.Lookup.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 1, MutableCallSite.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 2, String.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v33 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v67 = env;
        if (HK.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
        v92 = v16.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        if (arg2 == 0) {
            // goto LABEL_111;
        }
        v94 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v92 == 0) {
            // label LABEL_111:
            v83 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_19;
            v34 = NativeSupport.raw(a1);
            // label LABEL_99:
            v38 = env;
            if ((NativeSupport.raw(a1, v34, Exception.class)) != 0) {
                // goto LABEL_24;
            }
            // label LABEL_103:
            v60 = env;
            // label LABEL_104:
            NativeSupport.raw(a1, v34);
            return null;
            // label LABEL_102:
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v92 = v92.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v93 = 0;
        v94 = 3;
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v71 = new Object[(int)v94];
        if (v71 == 0) {
            // goto LABEL_19;
        }
        v71[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, insertArguments, v92);
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v34 = NativeSupport.exceptionOccurred();
            // goto LABEL_99;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v92);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_19;
        }
        if (self.setTarget == 0) {
            // goto LABEL_19;
        }
        if (v34 != 0) {
            v34.setTarget(v92);
            return null;
            // goto LABEL_19;
        }
        // goto LABEL_111;
        v34 = NativeSupport.raw(a1);
        // goto LABEL_99;
        v36 = NativeSupport.raw(a1);
        v38 = env;
        if (Exception.class == 0) {
            // goto LABEL_102;
        }
        // label LABEL_22:
        if ((NativeSupport.raw(a1, v36, Exception.class)) == 0) {
            // goto LABEL_103;
        }
        // label LABEL_24:
        v41 = new RuntimeException();
        if (v41 == 0) {
            return null;
        }
        v44 = new StringBuilder();
        if (v44 == 0) {
            return null;
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(81214, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 81214, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(81215, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 81215, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(81216, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 81216, v86);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v51);
        if (arg2 == 0) {
            // goto LABEL_63;
        }
        v94 = arg2.toString();
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v94);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.toString();
        if (v41 != 0) {
            super.<init>(v93, v14, v88, v33);
            v60 = env;
            // goto LABEL_104;
        }
        // goto LABEL_63;
    }

    // native EA: 0x46ef3a42a140  (()V)
    // lift confidence: low
    private static void _f0374636f954fdee4cc9d5690f91e640() {
            long v14;
            long v18;
            long v19;
            long v23;
            long v30;
            long v32;
            long v33;
            long v35;
            int v37;
            long v46;
            long v53;
            long v55;
            int v57;
            int v61;
            int v63;
            int v64;
            int v67;
            int v69;
            long v70;
            long v78;
            long v79;
            long v80;
            long v82;
            long v84;
            long v86;
            long v91;
            long v92;
            int v93;
            int v97;
            long v98;
            int v99;
            int v102;
            int v104;
            int v105;
            long v106;
            long v108;
            int v110;
            long v111;
            int v114;
            int v116;
            int v117;
            long v118;
            long v120;
            long v123;
            long v128;
            long v129;
            long v131;
            long v135;
            long v136;
            long v137;
            long v139;
            long v143;
            long v146;
            int v147;
            long v154;
            int v160;
            long v170;
            long v175;
            long v177;
            long v178;
            long v180;
            int v181;
            int v189;
            long v191;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v213;
            long v214;
            long v222;
            long v225;
            long v228;
            long v231;
            long v237;
            int v238;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            int v262;
            int v267;
            long v273;
            long v279;
            long v289;
            int v290;
            long v295;
            int v296;
            long v301;
            int v302;
            long v307;
            int v308;
            long v313;
            int v314;
            long v319;
            int v320;
            long v322;
            long v324;
            long v331;
            long v340;
            long v347;
            long v349;
            long v355;
            long v357;
            long v361;
            long v365;
            long v369;
            int v371;
            long v377;
            int v378;
            long v380;
            long v382;
            long v389;
            long v398;
            long v405;
            long v407;
            long v413;
            long v415;
            long v419;
            long v423;
            long v427;
            int v429;
            long v439;
            long v453;
            long v456;
            long v459;
            long v472;
            long v473;
            long v475;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            int v488;
            long v516;
            long v517;
            long v541;
            int v542;
            long v544;
            int v545;
            Object[] v546 = new Object[2];
            Object[] v548 = new Object[2];
            Object[] v550 = new Object[4];
            Object[] v552 = new Object[8];
            Object[] v554 = new Object[6];
            Object[] v555 = new Object[6];
            Object[] v556 = new Object[55];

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
            // goto LABEL_469;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Th == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HK.class == 0) {
            // goto LABEL_4;
        }
        if (HK.a == 0) {
            // goto LABEL_4;
        }
        HK.a = odd.Th(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v477 = HK.a ^ 0x22B6E679AF46;
        v516 = HK.a ^ 0x3C75FCEC56D9;
        if (((int)(NativeSupport.raw(81217, v486))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v30 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v486 = v30.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v32 = NewGlobalRef(v486);
            v14 = sub_46EF4360ED20(env, 81217, v32);
        }
        v18 = Cipher.getInstance(v14);
        if (((int)(NativeSupport.raw(81218, v485))) != 0) {
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v485 = v33.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v35 = NewGlobalRef(v485);
            v19 = sub_46EF4360ED20(env, 81218, v35);
        }
        v23 = new byte[8];
        if (v23 != 0) {
            v456 = HIBYTE(HK.a);
            v475 = SHIBYTE(HK.a);
            v453 = (int)(SHIBYTE(HK.a));
            if ((((int)0) >= v23.length) || (((int)0) < 0)) {
                // label LABEL_472:
                // label LABEL_470:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v23, (int)0, 1, v453);
            while (1) {
                v453 = (int)((byte)(((long)(v477 << 8)) >> 56));
                if (v23 == 0) {
                    break;
                }
                if ((((int)1) >= v23.length) || (((int)1) < 0)) {
                    // goto LABEL_472;
                }
                NativeSupport.setByteArrayRegion(v23, (int)1, 1, v453);
                if (0 >= 0xFF) {
                    v544 = Cipher.getInstance(v14);
                    v545 = SecretKeyFactory.getInstance(v19);
                    SecretKeyFactory.getInstance(v19) = v545;
                } else {
                    v37 = 0 + 1;
                }
                if (8 == 64) {
                    if (v23 == 0) {
                        break;
                    }
                    super.<init>(v23);
                    if ((SecretKeyFactory.getInstance(v19)) == 0) {
                        break;
                    }
                    v46 = new IvParameterSpec();
                    if (v46 != 0) {
                        if (v46 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v544 == 0) {
                            break;
                        }
                        v544.init(2, SecretKeyFactory.getInstance(v19).generateSecret(v23), v46);
                        v53 = new String[(int)16];
                        if (v53 != 0) {
                            if (((int)(NativeSupport.raw(81219, v484))) != 0) {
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
                                __rdtsc();
                                __rdtsc();
                                v118 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v484 = v118.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v120 = NewGlobalRef(v484);
                                v55 = sub_46EF4360ED20(env, 81219, v120);
                            }
                            v57 = sub_46EF4360F510(env, v55);
                            // label LABEL_73:
                            v69 = (-1) + 1;
                            v70 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v70 = (16 + (-1)) + 1;
                            if (v55 == 0) {
                                break;
                            }
                            while (1) {
                                v472 = v57;
                                v78 = v55.substring((-1) + 1, v70);
                                if (((int)(NativeSupport.raw(81221, v482))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v80 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v482 = v80.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v82 = NewGlobalRef(v482);
                                    v79 = sub_46EF4360ED20(env, 81221, v82);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v78 == 0) {
                                    // goto LABEL_469;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v84 = v78.getBytes(v79);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v18 == 0) {
                                    // goto LABEL_469;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v86 = v18.doFinal(v84);
                                if (HK.class == 0) {
                                    break;
                                }
                                if (HK.a == 0) {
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
                                if ((HK.a(v18.doFinal(v84))) == 0) {
                                    // goto LABEL_469;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v92 = HK.a(v18.doFinal(v84)).intern();
                                if (v37 >= 0xFF) {
                                    v91 = -1;
                                } else {
                                    v93 = v37 + 1;
                                }
                                v459 = v93;
                                if (((int)v91) != 0) {
                                    if (v53 == 0) {
                                        // goto LABEL_469;
                                    }
                                    v53[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v97 = v69 + 16;
                                    if ((v69 + 16) < ((int)v472)) {
                                        v114 = v69 + 16;
                                        if (v55 == 0) {
                                            // goto LABEL_469;
                                        }
                                        v116 = 0 + 1;
                                        v117 = v55.charAt(v97);
                                        v61 = v459 + 1;
                                        v63 = v55.charAt(v97);
                                        v64 = 0 + 1;
                                        if (((int)v459) == 255) {
                                        }
                                        // goto LABEL_73;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(81220, v483))) != 0) {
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
                                        v106 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v483 = v106.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v108 = NewGlobalRef(v483);
                                        v98 = sub_46EF4360ED20(env, 81220, v108);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v104 = sub_46EF4360F510(env, v98);
                                } else {
                                    if (v53 == 0) {
                                        // goto LABEL_469;
                                    }
                                    v53[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v99 = v69 + 16;
                                    if ((v69 + 16) >= ((int)v472)) {
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v123 = new HashMap();
                                        if (v123 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v123 == 0) {
                                            // goto LABEL_469;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (HK.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (HK.d == 0) {
                                            // goto LABEL_4;
                                        }
                                        HK.d = v123;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(81222, v481))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v129 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v481 = v129.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v131 = NewGlobalRef(v481);
                                            v128 = sub_46EF4360ED20(env, 81222, v131);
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
                                        v135 = Cipher.getInstance(v128);
                                        if (((int)(NativeSupport.raw(81223, v480))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v137 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v480 = v137.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v139 = NewGlobalRef(v480);
                                            v136 = sub_46EF4360ED20(env, 81223, v139);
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
                                        v143 = new byte[8];
                                        if (v143 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v453 = __PAIR64__((int)(v456 >>> 32), v475);
                                        if ((((int)0) >= v143.length) || (((int)0) < 0)) {
                                            // goto LABEL_472;
                                        }
                                        NativeSupport.setByteArrayRegion(v143, (int)0, 1, v453);
                                        while (1) {
                                            v475 = 1;
                                            v154 = ((long)(v477 << 8)) >> 56;
                                            v453 = (int)(((int)(v154 >>> 32)) >>> 32);
                                            v453 = (byte)v154;
                                            if (v143 == 0) {
                                                // goto LABEL_469;
                                            }
                                            if ((((int)1) >= v143.length) || (((int)1) < 0)) {
                                                // goto LABEL_472;
                                            }
                                            NativeSupport.setByteArrayRegion(v143, (int)1, 1, v453);
                                            if (v459 >= 0xFF) {
                                                v541 = Cipher.getInstance(v128);
                                                v542 = SecretKeyFactory.getInstance(v136);
                                                SecretKeyFactory.getInstance(v136) = v542;
                                            } else {
                                                v160 = v459 + 1;
                                            }
                                            v147 = v475 + 1;
                                            v146 = 8 + 8;
                                            if (v146 == 64) {
                                                if (v143 == 0) {
                                                    // goto LABEL_469;
                                                }
                                                super.<init>(v143);
                                                if ((SecretKeyFactory.getInstance(v136)) == 0) {
                                                    // goto LABEL_469;
                                                }
                                                v170 = new IvParameterSpec();
                                                if (v170 != 0) {
                                                    if (v170 == 0) {
                                                        // goto LABEL_469;
                                                    }
                                                    super.<init>(new byte[8]);
                                                    if (v541 == 0) {
                                                        // goto LABEL_469;
                                                    }
                                                    v541.init(2, SecretKeyFactory.getInstance(v136).generateSecret(v143), v170);
                                                    v175 = new long[3];
                                                    if (v175 != 0) {
                                                        if (((int)(NativeSupport.raw(81224, v479))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v178 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v479 = v178.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v180 = NewGlobalRef(v479);
                                                            v177 = sub_46EF4360ED20(env, 81224, v180);
                                                        }
                                                        v488 = sub_46EF4360F510(env, v177);
                                                        while (1) {
                                                            v475 = 0;
                                                            if (self.substring == 0) {
                                                                break;
                                                            }
                                                            if (v177 == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            if (((int)(NativeSupport.raw(81225, v478))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v192 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v478 = v192.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v194 = NewGlobalRef(v478);
                                                                v191 = sub_46EF4360ED20(env, 81225, v194);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if ((v177.substring(0, 8)) == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v196 = v177.substring(0, 8).getBytes(v191);
                                                            if (v196 == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            if (((int)0) >= v196.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v198 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v198, 2);
                                                            if (((int)1) >= v196.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v200 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v200, 2);
                                                            if (((int)2) >= v196.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v202 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v202, 2);
                                                            if (((int)3) >= v196.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v204 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v204, 2);
                                                            if (((int)4) >= v196.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v206 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v206, 2);
                                                            if (((int)5) >= v196.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v208 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v208, 2);
                                                            if (((int)6) >= v196.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v210 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v210, 2);
                                                            if ((((int)7) >= v196.length) || (((int)7) < 0)) {
                                                                // goto LABEL_472;
                                                            }
                                                            v212 = GetPrimitiveArrayCritical(v196, 0);
                                                            ReleasePrimitiveArrayCritical(v196, v212, 2);
                                                            v213 = LOBYTE(*(v212 + ((int)7)));
                                                            v214 = new byte[8];
                                                            if (v214 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v453 = (int)(SHIBYTE(v213));
                                                            if (((int)0) >= v214.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)0, 1, v453);
                                                            v453 = (int)(SBYTE6(v213));
                                                            if (((int)1) >= v214.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)1, 1, v453);
                                                            v453 = (int)(SBYTE5(v213));
                                                            if (((int)2) >= v214.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)2, 1, v453);
                                                            v222 = (int)(v213 >>> 32);
                                                            v222 = SBYTE4(v213);
                                                            if (((int)3) >= v214.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)3, 1, v222);
                                                            v225 = v213 >> 24;
                                                            v225 = SBYTE3(v213);
                                                            if (((int)4) >= v214.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)4, 1, v225);
                                                            v228 = v213 >> 16;
                                                            v228 = SBYTE2(v213);
                                                            if (((int)5) >= v214.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)5, 1, v228);
                                                            v231 = v213 >> 8;
                                                            v231 = SBYTE1(v213);
                                                            if (((int)6) >= v214.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)6, 1, v231);
                                                            v453 = (int)(((int)(v213 >>> 32)) >>> 32);
                                                            v453 = (byte)v213;
                                                            if ((((int)7) >= v214.length) || (((int)7) < 0)) {
                                                                // goto LABEL_472;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, (int)7, 1, v453);
                                                            if (Cipher.class == 0) {
                                                                break;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                break;
                                                            }
                                                            if (v135 == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            v237 = v135.doFinal(v214);
                                                            if ((v135.doFinal(v214)) == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            v238 = v135.doFinal(v214).length;
                                                            if (((int)0) >= v238) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v239, 2);
                                                            if (((int)1) >= v237.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v241, 2);
                                                            if (((int)2) >= v237.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v243, 2);
                                                            if (((int)3) >= v237.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v245 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v245, 2);
                                                            if (((int)4) >= v237.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v247, 2);
                                                            if (((int)5) >= v237.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v249, 2);
                                                            if (((int)6) >= v237.length) {
                                                                // goto LABEL_472;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_472;
                                                            }
                                                            v251 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v251, 2);
                                                            if ((((int)7) >= v237.length) || (((int)7) < 0)) {
                                                                // goto LABEL_472;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v253, 2);
                                                            if (v160 < 0xFF) {
                                                                v262 = v160 + 1;
        }
                                                            if (v175 == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            if ((((int)v475) >= v175.length) || (((int)v475) < 0)) {
                                                                // goto LABEL_472;
                                                            }
                                                            v517 = LOBYTE(*(v212 + ((int)7)));
                                                            SetLongArrayRegion(v175, (int)v475, 1, v517);
                                                            if (8 >= v488) {
                                                                if (HK.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (HK.b == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                HK.b = v175;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (ConcurrentHashMap.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v273 = new ConcurrentHashMap();
                                                                if (v273 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v273 == 0) {
                                                                    // goto LABEL_469;
                                                                }
                                                                super.<init>();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (HK.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (HK.c == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                HK.c = v273;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (HK.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v279 = new HK();
                                                                if (v279 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v53 == 0) {
                                                                    // goto LABEL_469;
                                                                }
                                                                if ((((int)2) < v53.length) && (((int)2) >= 0)) {
                                                                    if ((((int)1) < v53.length) && (((int)1) >= 0)) {
                                                                        if (v279 == 0) {
                                                                            // goto LABEL_469;
                                                                        }
                                                                        super.<init>(v53[2], 0, v53[1]);
                                                                        HK.G = v279;
                                                                        v289 = new HK();
                                                                        if (v289 != 0) {
                                                                            v290 = jni_558(env);
                                                                            if (((int)10) >= v290) {
                                                                                // goto LABEL_472;
                                                                            }
                                                                            if (((int)10) < 0) {
                                                                                // goto LABEL_472;
                                                                            }
                                                                            if ((((int)3) >= v53.length) || (((int)3) < 0)) {
                                                                                // goto LABEL_472;
                                                                            }
                                                                            if (v289 == 0) {
                                                                                // goto LABEL_469;
                                                                            }
                                                                            super.<init>(v53[1], 1, v53[3]);
                                                                            HK.v = v289;
                                                                            v295 = new HK();
                                                                            if (v295 != 0) {
                                                                                v296 = jni_558(env);
                                                                                if (((int)5) >= v296) {
                                                                                    // goto LABEL_472;
                                                                                }
                                                                                if (((int)5) < 0) {
                                                                                    // goto LABEL_472;
                                                                                }
                                                                                if ((((int)7) >= v53.length) || (((int)7) < 0)) {
                                                                                    // goto LABEL_472;
                                                                                }
                                                                                if (v295 == 0) {
                                                                                    // goto LABEL_469;
                                                                                }
                                                                                super.<init>(v53[3], 2, v53[7]);
                                                                                HK.x = v295;
                                                                                v301 = new HK();
                                                                                if (v301 != 0) {
                                                                                    v302 = jni_558(env);
                                                                                    if (((int)6) >= v302) {
                                                                                        // goto LABEL_472;
                                                                                    }
                                                                                    if (((int)6) < 0) {
                                                                                        // goto LABEL_472;
                                                                                    }
                                                                                    if ((((int)4) >= v53.length) || (((int)4) < 0)) {
                                                                                        // goto LABEL_472;
                                                                                    }
                                                                                    if (v301 == 0) {
                                                                                        // goto LABEL_469;
                                                                                    }
                                                                                    super.<init>(v53[7], 3, v53[4]);
                                                                                    HK.e = v301;
                                                                                    v307 = new HK();
                                                                                    if (v307 != 0) {
                                                                                        v308 = jni_558(env);
                                                                                        if (((int)9) >= v308) {
                                                                                            // goto LABEL_472;
                                                                                        }
                                                                                        if (((int)9) < 0) {
                                                                                            // goto LABEL_472;
                                                                                        }
                                                                                        if ((((int)11) >= v53.length) || (((int)11) < 0)) {
                                                                                            // goto LABEL_472;
                                                                                        }
                                                                                        if (v307 == 0) {
                                                                                            // goto LABEL_469;
                                                                                        }
                                                                                        super.<init>(v53[4], 4, v53[11]);
                                                                                        HK.K = v307;
                                                                                        v313 = new HK();
                                                                                        if (v313 != 0) {
                                                                                            v314 = jni_558(env);
                                                                                            if (((int)0) >= v314) {
                                                                                                // goto LABEL_472;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                // goto LABEL_472;
                                                                                            }
                                                                                            if ((((int)8) >= v53.length) || (((int)8) < 0)) {
                                                                                                // goto LABEL_472;
                                                                                            }
                                                                                            if (v313 == 0) {
                                                                                                // goto LABEL_469;
                                                                                            }
                                                                                            super.<init>(v53[11], 5, v53[8]);
                                                                                            HK.H = v313;
                                                                                            v319 = new HK();
                                                                                            if (v319 != 0) {
                                                                                                v320 = jni_558(env);
                                                                                                if ((((int)14) >= v320) || (((int)14) < 0)) {
                                                                                                    // goto LABEL_472;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(81227, v473))) == 0) {
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (lookup == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v322 = Object.lookup();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    // goto LABEL_4;
                                                                                                    if (Class.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v324 = new Class[3];
                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v324[0] = MethodHandles.Lookup.class;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v324[1] = String.class;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v324[2] = MethodType.class;
                                                                                                    if (MethodType.methodType == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v331 = MethodType.methodType();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    // goto LABEL_4;
                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.findStatic == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v322.findStatic();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Integer.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Integer.TYPE == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Class.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v340 = new Class[2];
                                                                                                    v340[0] = Integer.TYPE;
                                                                                                    if (Long.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.TYPE == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v340[1] = Long.TYPE;
                                                                                                    if (MethodType.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v347 = MethodType.methodType();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v349 = new Object[3];
                                                                                                    v349[0] = v322;
                                                                                                    v349[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                                                                                    v349[2] = v347;
                                                                                                    if (InternalUtil.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v473 = InternalUtil.invokeMethodHandle();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v473 = InternalUtil.spreadOf();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v355 = NewGlobalRef(v473);
                                                                                                    v473 = sub_46EF4360ED20(env, 81227, v355);
                                                                                                }
                                                                                                v357 = new Object[2];
                                                                                                v361 = Integer.valueOf();
                                                                                                v357[0] = v361;
                                                                                                v365 = Long.valueOf();
                                                                                                v357[1] = v365;
                                                                                                v369 = InternalUtil.invokeSpread();
                                                                                                v371 = jni_558(env);
                                                                                                if ((((int)12) >= v371) || (((int)12) < 0)) {
                                                                                                    // goto LABEL_472;
                                                                                                }
                                                                                                if (v319 == 0) {
                                                                                                    // goto LABEL_469;
                                                                                                }
                                                                                                super.<init>(v53[8], v369.intValue(), v53[8]);
                                                                                                HK.g = v319;
                                                                                                v377 = new HK();
                                                                                                if (v377 != 0) {
                                                                                                    v378 = jni_558(env);
                                                                                                    if ((((int)13) >= v378) || (((int)13) < 0)) {
                                                                                                        // goto LABEL_472;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(81229, v473))) == 0) {
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (lookup == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v380 = Object.lookup();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v382 = new Class[3];
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v382[0] = MethodHandles.Lookup.class;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v382[1] = String.class;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v382[2] = MethodType.class;
                                                                                                        if (MethodType.methodType == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v389 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.findStatic == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v380.findStatic();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Integer.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Integer.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v398 = new Class[2];
                                                                                                        v398[0] = Integer.TYPE;
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Long.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v398[1] = Long.TYPE;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v405 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v407 = new Object[3];
                                                                                                        v407[0] = v380;
                                                                                                        v407[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                                                                                        v407[2] = v405;
                                                                                                        if (InternalUtil.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v473 = InternalUtil.invokeMethodHandle();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v473 = InternalUtil.spreadOf();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v413 = NewGlobalRef(v473);
                                                                                                        v473 = sub_46EF4360ED20(env, 81229, v413);
                                                                                                    }
                                                                                                    v415 = new Object[2];
                                                                                                    v419 = Integer.valueOf();
                                                                                                    v415[0] = v419;
                                                                                                    v423 = Long.valueOf();
                                                                                                    v415[1] = v423;
                                                                                                    v427 = InternalUtil.invokeSpread();
                                                                                                    v429 = jni_558(env);
                                                                                                    if ((((int)15) >= v429) || (((int)15) < 0)) {
                                                                                                        // goto LABEL_472;
                                                                                                    }
                                                                                                    if (v377 == 0) {
                                                                                                        // goto LABEL_469;
                                                                                                    }
                                                                                                    super.<init>(v53[8], v427.intValue(), v53[8]);
                                                                                                    HK.Q = v377;
                                                                                                    v439 = Long.valueOf(v516);
                                                                                                    v516[0] = /*value unresolved*/ null;
                                                                                                    HK.w = HK.C(v516);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                }
                                                                // goto LABEL_472;
                                                            }
                                                            if (0 == 255) {
                                                            } else {
                                                                v181 = 0 + 1;
                                                            }
                                                            v267 = 8 + 8;
                                                            v189 = v475 + 1;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_4;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v55 == 0) {
                                        // goto LABEL_469;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v102 = v55.charAt(v99);
                                    if (((int)v18) == 255) {
                                    } else {
                                        v105 = v18 + 1;
                                    }
                                }
                                v110 = v177 + 1;
                                v111 = (int)(((int)((v177 + 1) >>> 32)) >>> 32);
                                v111 = (v102 + v177) + 1;
                                if (v55 == 0) {
                                    // goto LABEL_469;
                                }
                                v67 = 8 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_469:
            // goto LABEL_470;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
