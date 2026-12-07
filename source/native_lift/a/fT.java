package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/fT
public class fT extends Enum {

    public static fT L; // La/fT;
    public static fT n; // La/fT;
    public static fT J; // La/fT;
    public static fT m; // La/fT;
    public static fT t; // La/fT;
    public static fT X; // La/fT;
    public static fT w; // La/fT;
    public static fT r; // La/fT;
    public static fT Y; // La/fT;
     int p; // I
     int I; // I
    private static fT[] D; // [La/fT;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;

    // native EA: 0x46ef38b99090  (()[La/fT;)
    // lift confidence: medium
    public static fT[] values() {
            long v7;

        if (fT.D == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = fT.D.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef38b99250  ((Ljava/lang/String;)La/fT;)
    // lift confidence: high
    public static fT valueOf(String arg0) {
        if ((fT.class != 0) && ((Enum.valueOf(fT.class, arg0) instanceof fT) == 0)) {
        }
            return null;
    }

    public fT(String arg0, int arg1, int arg2, int arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38b993a0  (([Ljava/lang/Object;)[La/fT;)
    // lift confidence: low
    private static fT[] a(Object[] arg0) {
            byte v7;
            long v14;
            long v18;
            long v22;
            long v26;
            int v28;
            long v33;
            long v37;
            long v54;
            long v58;
            long v62;
            long v66;
            int v68;
            long v75;
            long v81;
            long v90;
            long v97;
            long v99;
            long v105;
            long v107;
            long v111;
            long v115;
            long v119;
            int v121;
            long v128;
            long v134;
            long v143;
            long v150;
            long v152;
            long v158;
            long v160;
            long v164;
            long v168;
            long v172;
            int v174;
            long v184;
            long v186;
            long v189;
            long v194;
            long v202;
            long v209;
            long v211;
            long v217;
            long v222;
            long v224;
            long v227;
            long v232;
            long v240;
            long v247;
            long v249;
            long v255;
            Object[] v260 = new Object[4];
            long v262;
            long v264;
            long v265;

        if (arg0 == 0) {
            // label LABEL_155:
            // goto LABEL_158;
        }
        if (arg0.length <= 0) {
            // goto LABEL_158;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_158:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_155;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(52891, v265))) == 0) {
            v184 = Object.lookup();
            return null;
            v186 = new Class[3];
            v189 = env;
            NativeSupport.raw(a1, v186, 0, MethodHandles.Lookup.class);
            v186[1] = String.class;
            v186[2] = MethodType.class;
            v194 = MethodType.methodType();
            v262 = v184.findStatic();
            v202 = new Class[2];
            v202[0] = Integer.TYPE;
            v202[1] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v184;
            v211[1] = aBxes;
            v211[2] = v209;
            v265 = InternalUtil.invokeMethodHandle();
            v265 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v265);
            v265 = sub_46EF4360ED20(a1, 52891, v217);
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
            if (v260[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v33 = new fT[v28];
            if (v33 != 0) {
                v37 = env;
                NativeSupport.raw(a1, v33, 0, fT.L);
                v33[1] = fT.n;
                v33[2] = fT.J;
                v33[3] = fT.m;
                v33[4] = fT.t;
                v33[5] = fT.X;
                if (((int)(NativeSupport.raw(52892, v265))) == 0) {
                    v222 = Object.lookup();
                    return null;
                    v224 = new Class[3];
                    v227 = env;
                    NativeSupport.raw(a1, v224, 0, MethodHandles.Lookup.class);
                    v224[1] = String.class;
                    v224[2] = MethodType.class;
                    v232 = MethodType.methodType();
                    v262 = v222.findStatic();
                    v240 = new Class[2];
                    v240[0] = Integer.TYPE;
                    v240[1] = Long.TYPE;
                    v247 = MethodType.methodType();
                    v249 = new Object[3];
                    v249[0] = v222;
                    v249[1] = aBxes;
                    v249[2] = v247;
                    v265 = InternalUtil.invokeMethodHandle();
                    v265 = InternalUtil.spreadOf();
                    v255 = NewGlobalRef(v265);
                    v265 = sub_46EF4360ED20(a1, 52892, v255);
                }
                v54 = new Object[2];
                v58 = Integer.valueOf();
                v54[0] = v58;
                v62 = Long.valueOf();
                v54[1] = v62;
                v66 = InternalUtil.invokeSpread();
                v68 = v66.intValue();
                v33[v68] = fT.w;
                if (((int)(NativeSupport.raw(52893, v265))) == 0) {
                    v264 = Object.lookup();
                    return null;
                    v75 = new Class[3];
                    v75[0] = MethodHandles.Lookup.class;
                    v75[1] = String.class;
                    v75[2] = MethodType.class;
                    v81 = MethodType.methodType();
                    v264 = v264.findStatic();
                    v90 = new Class[2];
                    v90[0] = Integer.TYPE;
                    v90[1] = Long.TYPE;
                    v97 = MethodType.methodType();
                    v99 = new Object[3];
                    v99[0] = v264;
                    v99[1] = aBxes;
                    v99[2] = v97;
                    v265 = InternalUtil.invokeMethodHandle();
                    v265 = InternalUtil.spreadOf();
                    v105 = NewGlobalRef(v265);
                    v265 = sub_46EF4360ED20(a1, 52893, v105);
                }
                v107 = new Object[2];
                v111 = Integer.valueOf();
                v107[0] = v111;
                v115 = Long.valueOf();
                v107[1] = v115;
                v119 = InternalUtil.invokeSpread();
                v121 = v119.intValue();
                v33[v121] = fT.r;
                if (((int)(NativeSupport.raw(52894, v265))) == 0) {
                    v264 = Object.lookup();
                    return null;
                    v128 = new Class[3];
                    v128[0] = MethodHandles.Lookup.class;
                    v128[1] = String.class;
                    v128[2] = MethodType.class;
                    v134 = MethodType.methodType();
                    v264 = v264.findStatic();
                    v143 = new Class[2];
                    v143[0] = Integer.TYPE;
                    v143[1] = Long.TYPE;
                    v150 = MethodType.methodType();
                    v152 = new Object[3];
                    v152[0] = v264;
                    v152[1] = aBxes;
                    v152[2] = v150;
                    v265 = InternalUtil.invokeMethodHandle();
                    v265 = InternalUtil.spreadOf();
                    v158 = NewGlobalRef(v265);
                    v265 = sub_46EF4360ED20(a1, 52894, v158);
                }
                v160 = new Object[2];
                v164 = Integer.valueOf();
                v160[0] = v164;
                v168 = Long.valueOf();
                v160[1] = v168;
                v172 = InternalUtil.invokeSpread();
                v174 = v172.intValue();
                v33[v174] = fT.Y;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38b9c210  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef38b9c9a0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x24FB;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (fT.c == 0) {
            // goto LABEL_206;
        }
        v158 = fT.c.get(v9);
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
        if (fT.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= fT.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(fT.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(fT.b, v40, 2);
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
        if (fT.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = fT.d.get(v158);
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
            if (((int)(NativeSupport.raw(52895, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 52895, v119);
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
            if (((int)(NativeSupport.raw(52896, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 52896, v125);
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
                        if (((int)(NativeSupport.raw(52897, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x540066002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 52897, v155);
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
            if (fT.class == 0) {
                // goto LABEL_185;
            }
            if (fT.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (fT.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, fT.class, fT.d);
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
        if (fT.c == 0) {
            // goto LABEL_206;
        }
        v158 = fT.c.putIfAbsent(v9);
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

    // native EA: 0x46ef38b9ec80  ((IJIIJ)I)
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

    // native EA: 0x46ef38b9ed80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = fT.a(v73);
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

    // native EA: 0x46ef38b9f980  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fT.class == 0) {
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
        if (((int)(NativeSupport.raw(52898, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 52898, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(52899, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 52899, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(52900, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 52900, v86);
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

    // native EA: 0x46ef38ba0bf0  (()V)
    // lift confidence: low
    private static void _5cf38e3879ba1e12b948dbdf229edab5() {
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
            int v100;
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
            long v193;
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
            long v214;
            long v215;
            long v216;
            long v217;
            int v231;
            long v237;
            long v240;
            long v243;
            long v246;
            long v252;
            int v253;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            int v269;
            long v272;
            int v279;
            int v284;
            long v285;
            long v287;
            long v289;
            long v290;
            long v292;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v310;
            int v315;
            int v318;
            long v324;
            long v330;
            long v338;
            int v339;
            long v342;
            int v343;
            long v346;
            int v347;
            long v350;
            int v351;
            long v354;
            int v355;
            long v358;
            int v359;
            long v361;
            long v363;
            long v370;
            long v379;
            long v386;
            long v388;
            long v394;
            long v396;
            long v400;
            long v404;
            long v408;
            long v415;
            int v416;
            long v418;
            long v420;
            long v427;
            long v436;
            long v443;
            long v445;
            long v451;
            long v453;
            long v457;
            long v461;
            long v465;
            long v472;
            int v473;
            long v475;
            long v477;
            long v484;
            long v493;
            long v500;
            long v502;
            long v508;
            long v510;
            long v514;
            long v518;
            long v522;
            long v533;
            long v547;
            long v550;
            long v551;
            long v552;
            long v554;
            long v556;
            long v557;
            long v570;
            long v571;
            long v573;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v582;
            long v583;
            long v613;
            long v614;
            long v615;
            long v650;
            int v651;
            long v653;
            int v654;
            Object[] v655 = new Object[2];
            Object[] v657 = new Object[2];
            Object[] v659 = new Object[2];
            Object[] v661 = new Object[4];
            Object[] v663 = new Object[6];
            Object[] v665 = new Object[4];
            Object[] v666 = new Object[4];
            Object[] v667 = new Object[6];
            Object[] v668 = new Object[21];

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
            // goto LABEL_553;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.vA == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fT.class == 0) {
            // goto LABEL_4;
        }
        if (fT.a == 0) {
            // goto LABEL_4;
        }
        fT.a = odd.vA(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v571 = fT.a ^ 0x4D77C23892FD;
        v613 = fT.a ^ 0x1A929645D362;
        if (((int)(NativeSupport.raw(52901, v583))) != 0) {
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
            v583 = v30.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v32 = NewGlobalRef(v583);
            v14 = sub_46EF4360ED20(env, 52901, v32);
        }
        v18 = Cipher.getInstance(v14);
        if (((int)(NativeSupport.raw(52902, v582))) != 0) {
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v582 = v33.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v35 = NewGlobalRef(v582);
            v19 = sub_46EF4360ED20(env, 52902, v35);
        }
        v23 = new byte[8];
        if (v23 != 0) {
            v550 = HIBYTE(fT.a);
            v557 = SHIBYTE(fT.a);
            v547 = (int)(SHIBYTE(fT.a));
            if ((((int)0) >= v23.length) || (((int)0) < 0)) {
                // goto LABEL_556;
            }
            NativeSupport.setByteArrayRegion(v23, (int)0, 1, v547);
            do {
                v547 = (int)((byte)(((long)(v571 << 8)) >> 56));
                if (v23 == 0) {
                    // goto LABEL_553;
                }
                if ((((int)1) >= v23.length) || (((int)1) < 0)) {
                    // goto LABEL_556;
                }
                NativeSupport.setByteArrayRegion(v23, (int)1, 1, v547);
                if (0 >= 0xFF) {
                    v653 = Cipher.getInstance(v14);
                    v654 = SecretKeyFactory.getInstance(v19);
                    SecretKeyFactory.getInstance(v19) = v654;
                } else {
                    v37 = 0 + 1;
                }
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v23 == 0) {
                // goto LABEL_553;
            }
            super.<init>(v23);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if ((SecretKeyFactory.getInstance(v19)) == 0) {
                // goto LABEL_553;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v46 = new IvParameterSpec();
            if (v46 == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v46 == 0) {
                // goto LABEL_553;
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
            if (v653 == 0) {
                // goto LABEL_553;
            }
            v653.init(2, SecretKeyFactory.getInstance(v19).generateSecret(v23), v46);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v53 = new String[(int)9];
            if (v53 == 0) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(52903, v581))) != 0) {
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
                v118 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v581 = v118.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v120 = NewGlobalRef(v581);
                v55 = sub_46EF4360ED20(env, 52903, v120);
            }
            v57 = sub_46EF4360F510(env, v55);
            // label LABEL_73:
            v556 = v37;
            v69 = (-1) + 1;
            v70 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
            v70 = (8 + (-1)) + 1;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v55 == 0) {
                // goto LABEL_553;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v556 = 0;
                v552 = v57;
                v78 = v55.substring((-1) + 1, v70);
                if (((int)(NativeSupport.raw(52905, v579))) != 0) {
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
                    v579 = v80.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v82 = NewGlobalRef(v579);
                    v79 = sub_46EF4360ED20(env, 52905, v82);
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v78 == 0) {
                    // goto LABEL_553;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v84 = v78.getBytes(v79);
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v18 == 0) {
                    // goto LABEL_553;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = v18.doFinal(v84);
                if (fT.class == 0) {
                    // goto LABEL_4;
                }
                if (fT.a == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if ((fT.a(v18.doFinal(v84))) == 0) {
                    // goto LABEL_553;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v92 = fT.a(v18.doFinal(v84)).intern();
                if (v556 >= 0xFF) {
                    v91 = -1;
                } else {
                    v93 = v556 + 1;
                }
                v551 = v93;
                if (((int)v91) == 0) {
                    break;
                }
                if (v53 == 0) {
                    // goto LABEL_553;
                }
                v53[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v97 = v69 + 8;
                if ((v69 + 8) < ((int)v552)) {
                    v114 = v69 + 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v55 == 0) {
                        // goto LABEL_553;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v116 = v556 + 1;
                    v117 = v55.charAt(v97);
                    v61 = v551 + 1;
                    v63 = v55.charAt(v97);
                    v64 = v556 + 1;
                    if (((int)v551) == 255) {
                    }
                    // goto LABEL_73;
                }
                if (((int)(NativeSupport.raw(52904, v580))) != 0) {
                } else {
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
                    v580 = v106.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v108 = NewGlobalRef(v580);
                    v98 = sub_46EF4360ED20(env, 52904, v108);
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = sub_46EF4360F510(env, v98);
                // label LABEL_124:
                v110 = (-1) + 1;
                v111 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                v111 = (16 + (-1)) + 1;
                if (v98 == 0) {
                    // goto LABEL_553;
                }
                v67 = v556 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v53 == 0) {
                // goto LABEL_553;
            }
            v53[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = v69 + 8;
            if ((v69 + 8) < ((int)v552)) {
                v100 = v69 + 8;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v55 == 0) {
                    // goto LABEL_553;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v102 = v55.charAt(v99);
                if (((int)v551) == 255) {
                } else {
                    v105 = v551 + 1;
                }
                // goto LABEL_124;
            }
            v123 = new HashMap();
            if (v123 != 0) {
                if (v123 == 0) {
                    // goto LABEL_553;
                }
                super.<init>(13);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (fT.class == 0) {
                    // goto LABEL_4;
                }
                if (fT.d == 0) {
                    // goto LABEL_4;
                }
                fT.d = v123;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(52906, v578))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v129 = NativeSupport.newString(stack);
                    v578 = v129.intern();
                    v131 = NewGlobalRef(v578);
                    v128 = sub_46EF4360ED20(env, 52906, v131);
                    // goto LABEL_152;
                    // goto LABEL_4;
                }
                // label LABEL_152:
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
                if (((int)(NativeSupport.raw(52907, v577))) == 0) {
                    __rdtsc();
                    v137 = NativeSupport.newString(&4522052);
                    v577 = v137.intern();
                    v139 = NewGlobalRef(v577);
                    v136 = sub_46EF4360ED20(env, 52907, v139);
                    // goto LABEL_161;
                    // goto LABEL_4;
                }
                // label LABEL_161:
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
                v547 = __PAIR64__((int)(v550 >>> 32), v557);
                if ((((int)0) < v143.length) && (((int)0) >= 0)) {
                    NativeSupport.setByteArrayRegion(v143, (int)0, 1, v547);
                    do {
                        v557 = 1;
                        v154 = ((long)(v571 << 8)) >> 56;
                        v547 = (int)(((int)(v154 >>> 32)) >>> 32);
                        v547 = (byte)v154;
                        if (v143 == 0) {
                            // goto LABEL_553;
                        }
                        if ((((int)1) >= v143.length) || (((int)1) < 0)) {
                            // goto LABEL_556;
                        }
                        NativeSupport.setByteArrayRegion(v143, (int)1, 1, v547);
                        if (v551 >= 0xFF) {
                            v650 = Cipher.getInstance(v128);
                            v651 = SecretKeyFactory.getInstance(v136);
                            SecretKeyFactory.getInstance(v136) = v651;
                        } else {
                            v160 = v551 + 1;
                        }
                        v147 = v557 + 1;
                        v146 = 8 + 8;
                        v556 = v160;
                    } while (v146 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v143 != 0) {
                        super.<init>(v143);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if ((SecretKeyFactory.getInstance(v136)) != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v170 = new IvParameterSpec();
                            if (v170 == 0) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v170 != 0) {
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
                                if (v650 != 0) {
                                    v650.init(2, SecretKeyFactory.getInstance(v136).generateSecret(v143), v170);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v175 = new long[4];
                                    if (v175 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(52908, v576))) != 0) {
                                        // goto LABEL_202;
                                    }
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
                                    v576 = v178.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v180 = NewGlobalRef(v576);
                                    v177 = sub_46EF4360ED20(env, 52908, v180);
                                    // label LABEL_202:
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v181 = sub_46EF4360F510(env, v177);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_205:
                                    v550 = v181;
                                    v552 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v177 != 0) {
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(52909, v575))) != 0) {
                                            // goto LABEL_213;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v194 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v575 = v194.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v196 = NewGlobalRef(v575);
                                        v193 = sub_46EF4360ED20(env, 52909, v196);
                                        // label LABEL_213:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if ((v177.substring(0, 8)) != 0) {
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v198 = v177.substring(0, 8).getBytes(v193);
                                            if (v198 != 0) {
                                                if ((((int)0) < v198.length) && (((int)0) >= 0)) {
                                                    v200 = GetPrimitiveArrayCritical(v198, 0);
                                                    ReleasePrimitiveArrayCritical(v198, v200, 2);
                                                    if ((((int)1) < v198.length) && (((int)1) >= 0)) {
                                                        v202 = GetPrimitiveArrayCritical(v198, 0);
                                                        ReleasePrimitiveArrayCritical(v198, v202, 2);
                                                        if ((((int)2) < v198.length) && (((int)2) >= 0)) {
                                                            v204 = GetPrimitiveArrayCritical(v198, 0);
                                                            ReleasePrimitiveArrayCritical(v198, v204, 2);
                                                            if ((((int)3) < v198.length) && (((int)3) >= 0)) {
                                                                v206 = GetPrimitiveArrayCritical(v198, 0);
                                                                ReleasePrimitiveArrayCritical(v198, v206, 2);
                                                                if ((((int)4) < v198.length) && (((int)4) >= 0)) {
                                                                    v208 = GetPrimitiveArrayCritical(v198, 0);
                                                                    ReleasePrimitiveArrayCritical(v198, v208, 2);
                                                                    if ((((int)5) < v198.length) && (((int)5) >= 0)) {
                                                                        v210 = GetPrimitiveArrayCritical(v198, 0);
                                                                        ReleasePrimitiveArrayCritical(v198, v210, 2);
                                                                        if ((((int)6) < v198.length) && (((int)6) >= 0)) {
                                                                            v212 = GetPrimitiveArrayCritical(v198, 0);
                                                                            ReleasePrimitiveArrayCritical(v198, v212, 2);
                                                                            if ((((int)7) < v198.length) && (((int)7) >= 0)) {
                                                                                v214 = GetPrimitiveArrayCritical(v198, 0);
                                                                                ReleasePrimitiveArrayCritical(v198, v214, 2);
                                                                                v215 = LOBYTE(*(v214 + ((int)7)));
                                                                                v216 = new byte[8];
                                                                                if (v216 != 0) {
                                                                                    v570 = 0 + 1;
                                                                                    while (1) {
                                                                                        v556 = v552;
                                                                                        v557 = v550;
                                                                                        v547 = (int)(SHIBYTE(v215));
                                                                                        v231 = jni_558(env);
                                                                                        if (((int)0) >= v231) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)0) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v216, (int)0, 1, v547);
                                                                                        v547 = (int)(SBYTE6(v215));
                                                                                        if (((int)1) >= v216.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)1) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v216, (int)1, 1, v547);
                                                                                        v547 = (int)(SBYTE5(v215));
                                                                                        if (((int)2) >= v216.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)2) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v216, (int)2, 1, v547);
                                                                                        v237 = (int)(v215 >>> 32);
                                                                                        v237 = SBYTE4(v215);
                                                                                        if (((int)3) >= v216.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)3) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v216, (int)3, 1, v237);
                                                                                        v240 = v215 >> 24;
                                                                                        v240 = SBYTE3(v215);
                                                                                        if (((int)4) >= v216.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)4) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v216, (int)4, 1, v240);
                                                                                        v243 = v215 >> 16;
                                                                                        v243 = SBYTE2(v215);
                                                                                        if (((int)5) >= v216.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)5) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v216, (int)5, 1, v243);
                                                                                        v246 = v215 >> 8;
                                                                                        v246 = SBYTE1(v215);
                                                                                        if (((int)6) >= v216.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)6) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v216, (int)6, 1, v246);
                                                                                        v547 = (int)(((int)(v215 >>> 32)) >>> 32);
                                                                                        v547 = (byte)v215;
                                                                                        if ((((int)7) >= v216.length) || (((int)7) < 0)) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v216, (int)7, 1, v547);
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v135 == 0) {
                                                                                            // goto LABEL_553;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v252 = v135.doFinal(v216);
                                                                                        if ((v135.doFinal(v216)) == 0) {
                                                                                            // goto LABEL_553;
                                                                                        }
                                                                                        v253 = v135.doFinal(v216).length;
                                                                                        if (((int)0) >= v253) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)0) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v254 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v254, 2);
                                                                                        if (((int)1) >= v252.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)1) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v256 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v256, 2);
                                                                                        if (((int)2) >= v252.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)2) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v258 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v258, 2);
                                                                                        if (((int)3) >= v252.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)3) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v260 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v260, 2);
                                                                                        if (((int)4) >= v252.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)4) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v262 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v262, 2);
                                                                                        if (((int)5) >= v252.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)5) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v264 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v264, 2);
                                                                                        if (((int)6) >= v252.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)6) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v266 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v266, 2);
                                                                                        if ((((int)7) >= v252.length) || (((int)7) < 0)) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v268 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v268, 2);
                                                                                        if (v556 >= 0xFF) {
                                                                                        } else {
                                                                                            v269 = v556 + 1;
                                                                                        }
                                                                                        if (((int)(LOBYTE(*(v214 + ((int)7))))) != 0) {
                                                                                            if (v175 == 0) {
                                                                                                // goto LABEL_553;
                                                                                            }
                                                                                            if ((((int)0) >= v175.length) || (((int)0) < 0)) {
                                                                                                // goto LABEL_556;
                                                                                            }
                                                                                            v615 = LOBYTE(*(v214 + ((int)7)));
                                                                                            SetLongArrayRegion(v175, (int)0, 1, v615);
                                                                                            if (((int)v556) < ((int)v557)) {
                                                                                                if (v269 == 255) {
                                                                                                } else {
                                                                                                    v315 = v269 + 1;
                                                                                                }
                                                                                                v318 = v556 + 8;
                                                                                                // goto LABEL_205;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(52910, v574))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v285 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v574 = v285.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v287 = NewGlobalRef(v574);
                                                                                                v272 = sub_46EF4360ED20(env, 52910, v287);
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v284 = sub_46EF4360F510(env, v272);
                                                                                        } else {
                                                                                            if ((sub_46EF4360F510(env, v272)) == 0) {
                                                                                                // goto LABEL_553;
                                                                                            }
                                                                                            v279 = sub_46EF4360F510(env, v272).length;
                                                                                            if ((((int)v272) >= v279) || (((int)v272) < 0)) {
                                                                                                // goto LABEL_556;
                                                                                            }
                                                                                            v614 = v556 + 8;
                                                                                            SetLongArrayRegion(v175, (int)v272, 1, v614);
                                                                                            if (((int)v556) >= ((int)v557)) {
                                                                                                if (fT.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (fT.b == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                fT.b = v175;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (ConcurrentHashMap.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v324 = new ConcurrentHashMap();
                                                                                                if (v324 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self. >= init>) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v324 == 0) {
                                                                                                    // goto LABEL_553;
                                                                                                }
                                                                                                super.<init>();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (fT.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (fT.c == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                fT.c = v324;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (fT.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v330 = new fT();
                                                                                                if (v330 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v175 == 0) {
                                                                                                    // goto LABEL_553;
                                                                                                }
                                                                                                if ((((int)4) < v175.length) && (((int)4) >= 0)) {
                                                                                                    if (v330 == 0) {
                                                                                                        // goto LABEL_553;
                                                                                                    }
                                                                                                    super.<init>(v175[4], 0, 0, 0);
                                                                                                    fT.L = v330;
                                                                                                    v338 = new fT();
                                                                                                    if (v338 != 0) {
                                                                                                        v339 = jni_558(env);
                                                                                                        if ((((int)5) >= v339) || (((int)5) < 0)) {
                                                                                                            // goto LABEL_556;
                                                                                                        }
                                                                                                        if (v338 == 0) {
                                                                                                            // goto LABEL_553;
                                                                                                        }
                                                                                                        super.<init>(v175[4], 1, -1, -1);
                                                                                                        fT.n = v338;
                                                                                                        v342 = new fT();
                                                                                                        if (v342 != 0) {
                                                                                                            v343 = jni_558(env);
                                                                                                            if ((((int)1) >= v343) || (((int)1) < 0)) {
                                                                                                                // goto LABEL_556;
                                                                                                            }
                                                                                                            if (v342 == 0) {
                                                                                                                // goto LABEL_553;
                                                                                                            }
                                                                                                            super.<init>(v175[4], 2, -1, 0);
                                                                                                            fT.J = v342;
                                                                                                            v346 = new fT();
                                                                                                            if (v346 != 0) {
                                                                                                                v347 = jni_558(env);
                                                                                                                if ((((int)7) >= v347) || (((int)7) < 0)) {
                                                                                                                    // goto LABEL_556;
                                                                                                                }
                                                                                                                if (v346 == 0) {
                                                                                                                    // goto LABEL_553;
                                                                                                                }
                                                                                                                super.<init>(v175[4], 3, -1, 1);
                                                                                                                fT.m = v346;
                                                                                                                v350 = new fT();
                                                                                                                if (v350 != 0) {
                                                                                                                    v351 = jni_558(env);
                                                                                                                    if ((((int)6) >= v351) || (((int)6) < 0)) {
                                                                                                                        // goto LABEL_556;
                                                                                                                    }
                                                                                                                    if (v350 == 0) {
                                                                                                                        // goto LABEL_553;
                                                                                                                    }
                                                                                                                    super.<init>(v175[4], 4, 0, -1);
                                                                                                                    fT.t = v350;
                                                                                                                    v354 = new fT();
                                                                                                                    if (v354 != 0) {
                                                                                                                        v355 = jni_558(env);
                                                                                                                        if ((((int)8) >= v355) || (((int)8) < 0)) {
                                                                                                                            // goto LABEL_556;
                                                                                                                        }
                                                                                                                        if (v354 == 0) {
                                                                                                                            // goto LABEL_553;
                                                                                                                        }
                                                                                                                        super.<init>(v175[4], 5, 0, 1);
                                                                                                                        fT.X = v354;
                                                                                                                        v358 = new fT();
                                                                                                                        if (v358 != 0) {
                                                                                                                            v359 = jni_558(env);
                                                                                                                            if ((((int)3) >= v359) || (((int)3) < 0)) {
                                                                                                                                // goto LABEL_556;
                                                                                                                            }
                                                                                                                            if (((int)(NativeSupport.raw(52912, v554))) == 0) {
                                                                                                                                if (Object.class == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                if (lookup == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v361 = Object.lookup();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                // goto LABEL_4;
                                                                                                                                if (Class.class == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v363 = new Class[3];
                                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v363[0] = MethodHandles.Lookup.class;
                                                                                                                                if (String.class == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v363[1] = String.class;
                                                                                                                                if (MethodType.class == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v363[2] = MethodType.class;
                                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v370 = MethodType.methodType();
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
                                                                                                                                v361.findStatic();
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
                                                                                                                                v379 = new Class[2];
                                                                                                                                v379[0] = Integer.TYPE;
                                                                                                                                if (Long.class == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                if (Long.TYPE == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v379[1] = Long.TYPE;
                                                                                                                                if (MethodType.class == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v386 = MethodType.methodType();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                if (Object.class == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v388 = new Object[3];
                                                                                                                                v388[0] = v361;
                                                                                                                                v388[1] = aBxes;
                                                                                                                                v388[2] = v386;
                                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v554 = InternalUtil.invokeMethodHandle();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v554 = InternalUtil.spreadOf();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v394 = NewGlobalRef(v554);
                                                                                                                                v554 = sub_46EF4360ED20(env, 52912, v394);
                                                                                                                            }
                                                                                                                            v396 = new Object[2];
                                                                                                                            v400 = Integer.valueOf();
                                                                                                                            v396[0] = v400;
                                                                                                                            v404 = Long.valueOf();
                                                                                                                            v396[1] = v404;
                                                                                                                            v408 = InternalUtil.invokeSpread();
                                                                                                                            if (v358 == 0) {
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            super.<init>(v175[4], v408.intValue(), 1, -1);
                                                                                                                            fT.w = v358;
                                                                                                                            v415 = new fT();
                                                                                                                            if (v415 != 0) {
                                                                                                                                v416 = jni_558(env);
                                                                                                                                if ((((int)0) >= v416) || (((int)0) < 0)) {
                                                                                                                                    // goto LABEL_556;
                                                                                                                                }
                                                                                                                                if (((int)(NativeSupport.raw(52913, v554))) == 0) {
                                                                                                                                    if (Object.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (lookup == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v418 = Object.lookup();
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    // goto LABEL_4;
                                                                                                                                    if (Class.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v420 = new Class[3];
                                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v420[0] = MethodHandles.Lookup.class;
                                                                                                                                    if (String.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v420[1] = String.class;
                                                                                                                                    if (MethodType.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v420[2] = MethodType.class;
                                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v427 = MethodType.methodType();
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
                                                                                                                                    v418.findStatic();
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
                                                                                                                                    v436 = new Class[2];
                                                                                                                                    v436[0] = Integer.TYPE;
                                                                                                                                    if (Long.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v436[1] = Long.TYPE;
                                                                                                                                    if (MethodType.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v443 = MethodType.methodType();
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (Object.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v445 = new Object[3];
                                                                                                                                    v445[0] = v418;
                                                                                                                                    v445[1] = aBxes;
                                                                                                                                    v445[2] = v443;
                                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v554 = InternalUtil.invokeMethodHandle();
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v554 = InternalUtil.spreadOf();
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v451 = NewGlobalRef(v554);
                                                                                                                                    v554 = sub_46EF4360ED20(env, 52913, v451);
                                                                                                                                }
                                                                                                                                v453 = new Object[2];
                                                                                                                                v457 = Integer.valueOf();
                                                                                                                                v453[0] = v457;
                                                                                                                                v461 = Long.valueOf();
                                                                                                                                v453[1] = v461;
                                                                                                                                v465 = InternalUtil.invokeSpread();
                                                                                                                                if (v415 == 0) {
                                                                                                                                    // goto LABEL_553;
                                                                                                                                }
                                                                                                                                super.<init>(v175[4], v465.intValue(), 1, 0);
                                                                                                                                fT.r = v415;
                                                                                                                                v472 = new fT();
                                                                                                                                if (v472 != 0) {
                                                                                                                                    v473 = jni_558(env);
                                                                                                                                    if ((((int)2) >= v473) || (((int)2) < 0)) {
                                                                                                                                        // goto LABEL_556;
                                                                                                                                    }
                                                                                                                                    if (((int)(NativeSupport.raw(52914, v554))) == 0) {
                                                                                                                                        if (Object.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (lookup == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v475 = Object.lookup();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        // goto LABEL_4;
                                                                                                                                        if (Class.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v477 = new Class[3];
                                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v477[0] = MethodHandles.Lookup.class;
                                                                                                                                        if (String.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v477[1] = String.class;
                                                                                                                                        if (MethodType.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v477[2] = MethodType.class;
                                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v484 = MethodType.methodType();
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
                                                                                                                                        v475.findStatic();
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
                                                                                                                                        v493 = new Class[2];
                                                                                                                                        v493[0] = Integer.TYPE;
                                                                                                                                        if (Long.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v493[1] = Long.TYPE;
                                                                                                                                        if (MethodType.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v500 = MethodType.methodType();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (Object.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v502 = new Object[3];
                                                                                                                                        v502[0] = v475;
                                                                                                                                        v502[1] = aBxes;
                                                                                                                                        v502[2] = v500;
                                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v554 = InternalUtil.invokeMethodHandle();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v554 = InternalUtil.spreadOf();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v508 = NewGlobalRef(v554);
                                                                                                                                        v554 = sub_46EF4360ED20(env, 52914, v508);
                                                                                                                                    }
                                                                                                                                    v510 = new Object[2];
                                                                                                                                    v514 = Integer.valueOf();
                                                                                                                                    v510[0] = v514;
                                                                                                                                    v518 = Long.valueOf();
                                                                                                                                    v510[1] = v518;
                                                                                                                                    v522 = InternalUtil.invokeSpread();
                                                                                                                                    if (v472 == 0) {
                                                                                                                                        // goto LABEL_553;
                                                                                                                                    }
                                                                                                                                    super.<init>(v175[4], v522.intValue(), 1, 1);
                                                                                                                                    fT.Y = v472;
                                                                                                                                    v533 = Long.valueOf(v613);
                                                                                                                                    v613[0] = /*value unresolved*/ null;
                                                                                                                                    fT.D = fT.a(v613);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_556;
                                                                                            }
                                                                                            if (v269 == 255) {
                                                                                                // goto LABEL_296;
                                                                                            }
                                                                                            ++v269;
                                                                                        }
                                                                                        // label LABEL_296:
                                                                                        v552 = 0;
                                                                                        v551 = v556 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v272 == 0) {
                                                                                            // goto LABEL_553;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(52911, v573))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v290 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v573 = v290.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v292 = NewGlobalRef(v573);
                                                                                            v289 = sub_46EF4360ED20(env, 52911, v292);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if ((v272.substring(v556, v556 + 8)) == 0) {
                                                                                            // goto LABEL_553;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v198 = v272.substring(v556, v556 + 8).getBytes(v289);
                                                                                        if (v198 == 0) {
                                                                                            // goto LABEL_553;
                                                                                        }
                                                                                        if (((int)0) >= v198.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)0) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v295 = GetPrimitiveArrayCritical(v198, 0);
                                                                                        ReleasePrimitiveArrayCritical(v198, v295, 2);
                                                                                        if (((int)1) >= v198.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)1) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v297 = GetPrimitiveArrayCritical(v198, 0);
                                                                                        ReleasePrimitiveArrayCritical(v198, v297, 2);
                                                                                        if (((int)2) >= v198.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)2) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v299 = GetPrimitiveArrayCritical(v198, 0);
                                                                                        ReleasePrimitiveArrayCritical(v198, v299, 2);
                                                                                        if (((int)3) >= v198.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)3) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v301 = GetPrimitiveArrayCritical(v198, 0);
                                                                                        ReleasePrimitiveArrayCritical(v198, v301, 2);
                                                                                        if (((int)4) >= v198.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)4) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v303 = GetPrimitiveArrayCritical(v198, 0);
                                                                                        ReleasePrimitiveArrayCritical(v198, v303, 2);
                                                                                        if (((int)5) >= v198.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)5) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v305 = GetPrimitiveArrayCritical(v198, 0);
                                                                                        ReleasePrimitiveArrayCritical(v198, v305, 2);
                                                                                        if (((int)6) >= v198.length) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        if (((int)6) < 0) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v307 = GetPrimitiveArrayCritical(v198, 0);
                                                                                        ReleasePrimitiveArrayCritical(v198, v307, 2);
                                                                                        if ((((int)7) >= v198.length) || (((int)7) < 0)) {
                                                                                            // goto LABEL_556;
                                                                                        }
                                                                                        v309 = GetPrimitiveArrayCritical(v198, 0);
                                                                                        ReleasePrimitiveArrayCritical(v198, v309, 2);
        // [invalid target] (int)((LOWORD(*(v307 + ((int)6)))) << 8) = (LOBYTE(*(v309 + ((int)7)))) | ((int)((int)((LOWORD(*(v307 + ((int)6)))) << 8)));
                                                                                        v310 = (int)((LOWORD(*(v307 + ((int)6)))) << 8);
                                                                                        v217 = new byte[8];
                                                                                        v570 = v570 + 1;
                                                                                        // goto LABEL_4;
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
                                                // goto LABEL_556;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_553:
                    // goto LABEL_554;
                }
                // label LABEL_556:
                // label LABEL_554:
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
